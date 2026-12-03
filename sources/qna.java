// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qna extends lc9 {
    public final Context c;
    public kca e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ uoa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public qna(uoa uoaVar, Context context, int i) {
        this.w = uoaVar;
        this.c = context;
        this.r = i;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final t87 E(int i) {
        return i < this.d.size() ? (t87) this.d.get(i) : (t87) this.f.get(i - this.d.size());
    }

    public final void F(final int i, long j, long j2, final String str) {
        e eVar = this.w.y1;
        if (uh3.B(j)) {
            return;
        }
        if (this.h != 0) {
            eVar.getConnectionsManager().cancelRequest(this.h, true);
            this.h = 0;
            this.s--;
        }
        if (str == null || str.length() == 0) {
            this.f.clear();
            this.n = 0;
            f();
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = 50;
        tL_messages_search.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterDocument();
        } else if (b == 3) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterUrl();
        } else if (b == 4) {
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterMusic();
        }
        tL_messages_search.q = str;
        tL_messages_search.peer = eVar.getMessagesController().j1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = tL_messages_search.flags;
            if (j == e) {
                tL_messages_search.flags = i2 | 4;
                tL_messages_search.saved_peer_id = eVar.getMessagesController().j1(j2);
            } else {
                tL_messages_search.flags = i2 | 2;
                tL_messages_search.top_msg_id = (int) j2;
            }
        }
        if (tL_messages_search.peer == null) {
            return;
        }
        final int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() { // from class: pna
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ArrayList arrayList = new ArrayList();
                qna qnaVar = qna.this;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i4 = 0; i4 < messages_messages.messages.size(); i4++) {
                        TLRPC.Message message = messages_messages.messages.get(i4);
                        int i5 = i;
                        if (i5 == 0 || message.id <= i5) {
                            arrayList.add(new t87(qnaVar.w.y1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                ol.d3(new tka(qnaVar, i3, arrayList, str, (byte) 3));
            }
        }, 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        kca kcaVar = this.e;
        if (kcaVar != null) {
            ol.r(kcaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        uoa uoaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                uoaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            ona[] onaVarArr = uoaVar.n0;
            if (i >= onaVarArr.length) {
                kca kcaVar2 = new kca((Object) this, (Object) str, (byte) 12);
                this.e = kcaVar2;
                ol.e3(kcaVar2, 300L);
                return;
            } else {
                ona onaVar = onaVarArr[i];
                if (onaVar.F == this.r) {
                    onaVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // sc9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // sc9
    public final int d(int i) {
        return 24;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        View view = pd9Var.a;
        uoa uoaVar = this.w;
        long j = uoaVar.m1;
        SparseArray[] sparseArrayArr = uoaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof oka) {
                oka okaVar = (oka) view;
                t87 E = E(i);
                okaVar.c(E, i != b() - 1);
                if (uoaVar.F1) {
                    okaVar.b(sparseArrayArr[(t87.B0(E.k) > j ? 1 : (t87.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.e1()) >= 0, !uoaVar.e1);
                    return;
                } else {
                    okaVar.b(false, !uoaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof kka)) {
                kka kkaVar = (kka) view;
                t87 E2 = E(i);
                kkaVar.f(E2, i != b() - 1);
                if (uoaVar.F1) {
                    kkaVar.e(sparseArrayArr[(t87.B0(E2.k) > j ? 1 : (t87.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.e1()) >= 0, !uoaVar.e1);
                    return;
                } else {
                    kkaVar.e(false, !uoaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof rka) {
            rka rkaVar = (rka) view;
            t87 E3 = E(i);
            rkaVar.E = i != b() - 1;
            rkaVar.e();
            rkaVar.c0 = E3;
            rkaVar.requestLayout();
            if (uoaVar.F1) {
                rkaVar.f(sparseArrayArr[(t87.B0(E3.k) > j ? 1 : (t87.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.e1()) >= 0, !uoaVar.e1);
            } else {
                rkaVar.f(false, !uoaVar.e1);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout oj4Var;
        uoa uoaVar = this.w;
        stb stbVar = uoaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            oj4Var = new oka(0, stbVar, context);
        } else if (b == 4) {
            oj4Var = new oj4(this, context, stbVar, b2);
        } else {
            rka rkaVar = new rka(0, stbVar, context);
            rkaVar.setDelegate(uoaVar.W1);
            oj4Var = rkaVar;
        }
        oj4Var.setLayoutParams(new bd9(-1, -2));
        return new wb9(oj4Var);
    }
}

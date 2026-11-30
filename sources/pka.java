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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pka extends k99 {
    public final Context c;
    public x9a e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ sla w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public pka(sla slaVar, Context context, int i) {
        this.w = slaVar;
        this.c = context;
        this.r = i;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final y57 E(int i) {
        return i < this.d.size() ? (y57) this.d.get(i) : (y57) this.f.get(i - this.d.size());
    }

    public final void F(final int i, long j, long j2, final String str) {
        e eVar = this.w.y1;
        if (fg3.B(j)) {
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
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() { // from class: oka
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ArrayList arrayList = new ArrayList();
                pka pkaVar = pka.this;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i4 = 0; i4 < messages_messages.messages.size(); i4++) {
                        TLRPC.Message message = messages_messages.messages.get(i4);
                        int i5 = i;
                        if (i5 == 0 || message.id <= i5) {
                            arrayList.add(new y57(pkaVar.w.y1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                gl.d3(new fia((byte) 2, i3, str, pkaVar, arrayList));
            }
        }, 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        x9a x9aVar = this.e;
        if (x9aVar != null) {
            gl.r(x9aVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        sla slaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                slaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            nka[] nkaVarArr = slaVar.n0;
            if (i >= nkaVarArr.length) {
                x9a x9aVar2 = new x9a((Object) this, (Object) str, (byte) 10);
                this.e = x9aVar2;
                gl.e3(x9aVar2, 300L);
                return;
            } else {
                nka nkaVar = nkaVarArr[i];
                if (nkaVar.F == this.r) {
                    nkaVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // r99
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // r99
    public final int d(int i) {
        return 24;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        View view = na9Var.a;
        sla slaVar = this.w;
        long j = slaVar.m1;
        SparseArray[] sparseArrayArr = slaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof mha) {
                mha mhaVar = (mha) view;
                y57 E = E(i);
                mhaVar.c(E, i != b() - 1);
                if (slaVar.F1) {
                    mhaVar.b(sparseArrayArr[(y57.B0(E.k) > j ? 1 : (y57.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.e1()) >= 0, !slaVar.e1);
                    return;
                } else {
                    mhaVar.b(false, !slaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof iha)) {
                iha ihaVar = (iha) view;
                y57 E2 = E(i);
                ihaVar.f(E2, i != b() - 1);
                if (slaVar.F1) {
                    ihaVar.e(sparseArrayArr[(y57.B0(E2.k) > j ? 1 : (y57.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.e1()) >= 0, !slaVar.e1);
                    return;
                } else {
                    ihaVar.e(false, !slaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof pha) {
            pha phaVar = (pha) view;
            y57 E3 = E(i);
            phaVar.E = i != b() - 1;
            phaVar.e();
            phaVar.c0 = E3;
            phaVar.requestLayout();
            if (slaVar.F1) {
                phaVar.f(sparseArrayArr[(y57.B0(E3.k) > j ? 1 : (y57.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.e1()) >= 0, !slaVar.e1);
            } else {
                phaVar.f(false, !slaVar.e1);
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout ph4Var;
        sla slaVar = this.w;
        kqb kqbVar = slaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            ph4Var = new mha(0, kqbVar, context);
        } else if (b == 4) {
            ph4Var = new ph4(this, context, kqbVar, b2);
        } else {
            pha phaVar = new pha(0, kqbVar, context);
            phaVar.setDelegate(slaVar.W1);
            ph4Var = phaVar;
        }
        ph4Var.setLayoutParams(new z99(-1, -2));
        return new v89(ph4Var);
    }
}

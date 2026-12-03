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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pna extends kc9 {
    public final Context c;
    public jca e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ toa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public pna(toa toaVar, Context context, int i) {
        this.w = toaVar;
        this.c = context;
        this.r = i;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final s87 E(int i) {
        return i < this.d.size() ? (s87) this.d.get(i) : (s87) this.f.get(i - this.d.size());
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
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new RequestDelegate() { // from class: ona
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ArrayList arrayList = new ArrayList();
                pna pnaVar = pna.this;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    for (int i4 = 0; i4 < messages_messages.messages.size(); i4++) {
                        TLRPC.Message message = messages_messages.messages.get(i4);
                        int i5 = i;
                        if (i5 == 0 || message.id <= i5) {
                            arrayList.add(new s87(pnaVar.w.y1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                ol.d3(new ska(pnaVar, i3, arrayList, str, (byte) 3));
            }
        }, 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        jca jcaVar = this.e;
        if (jcaVar != null) {
            ol.r(jcaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        toa toaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                toaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            nna[] nnaVarArr = toaVar.n0;
            if (i >= nnaVarArr.length) {
                jca jcaVar2 = new jca((Object) this, (Object) str, (byte) 12);
                this.e = jcaVar2;
                ol.e3(jcaVar2, 300L);
                return;
            } else {
                nna nnaVar = nnaVarArr[i];
                if (nnaVar.F == this.r) {
                    nnaVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // rc9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // rc9
    public final int d(int i) {
        return 24;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        View view = od9Var.a;
        toa toaVar = this.w;
        long j = toaVar.m1;
        SparseArray[] sparseArrayArr = toaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof nka) {
                nka nkaVar = (nka) view;
                s87 E = E(i);
                nkaVar.c(E, i != b() - 1);
                if (toaVar.F1) {
                    nkaVar.b(sparseArrayArr[(s87.B0(E.k) > j ? 1 : (s87.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.e1()) >= 0, !toaVar.e1);
                    return;
                } else {
                    nkaVar.b(false, !toaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof jka)) {
                jka jkaVar = (jka) view;
                s87 E2 = E(i);
                jkaVar.f(E2, i != b() - 1);
                if (toaVar.F1) {
                    jkaVar.e(sparseArrayArr[(s87.B0(E2.k) > j ? 1 : (s87.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.e1()) >= 0, !toaVar.e1);
                    return;
                } else {
                    jkaVar.e(false, !toaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof qka) {
            qka qkaVar = (qka) view;
            s87 E3 = E(i);
            qkaVar.E = i != b() - 1;
            qkaVar.e();
            qkaVar.c0 = E3;
            qkaVar.requestLayout();
            if (toaVar.F1) {
                qkaVar.f(sparseArrayArr[(s87.B0(E3.k) > j ? 1 : (s87.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.e1()) >= 0, !toaVar.e1);
            } else {
                qkaVar.f(false, !toaVar.e1);
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout nj4Var;
        toa toaVar = this.w;
        rtb rtbVar = toaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            nj4Var = new nka(0, rtbVar, context);
        } else if (b == 4) {
            nj4Var = new nj4(this, context, rtbVar, b2);
        } else {
            qka qkaVar = new qka(0, rtbVar, context);
            qkaVar.setDelegate(toaVar.W1);
            nj4Var = qkaVar;
        }
        nj4Var.setLayoutParams(new ad9(-1, -2));
        return new vb9(nj4Var);
    }
}

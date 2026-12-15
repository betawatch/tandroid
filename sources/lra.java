// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lra extends cg9 {
    public final Context c;
    public ara e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ qsa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public lra(qsa qsaVar, Context context, int i) {
        this.w = qsaVar;
        this.c = context;
        this.r = i;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final ab7 E(int i) {
        return i < this.d.size() ? (ab7) this.d.get(i) : (ab7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.y1;
        if (si3.B(j)) {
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
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new yf7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        ara araVar = this.e;
        if (araVar != null) {
            bm.r(araVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        qsa qsaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                qsaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            kra[] kraVarArr = qsaVar.n0;
            if (i >= kraVarArr.length) {
                ara araVar2 = new ara(this, str, (byte) 1);
                this.e = araVar2;
                bm.g3(araVar2, 300L);
                return;
            } else {
                kra kraVar = kraVarArr[i];
                if (kraVar.F == this.r) {
                    kraVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // ig9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // ig9
    public final int d(int i) {
        return 24;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        View view = eh9Var.a;
        qsa qsaVar = this.w;
        long j = qsaVar.m1;
        SparseArray[] sparseArrayArr = qsaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof ioa) {
                ioa ioaVar = (ioa) view;
                ab7 E = E(i);
                ioaVar.c(E, i != b() - 1);
                if (qsaVar.F1) {
                    ioaVar.b(sparseArrayArr[(ab7.B0(E.k) > j ? 1 : (ab7.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.f1()) >= 0, !qsaVar.e1);
                    return;
                } else {
                    ioaVar.b(false, !qsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof eoa)) {
                eoa eoaVar = (eoa) view;
                ab7 E2 = E(i);
                eoaVar.f(E2, i != b() - 1);
                if (qsaVar.F1) {
                    eoaVar.e(sparseArrayArr[(ab7.B0(E2.k) > j ? 1 : (ab7.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.f1()) >= 0, !qsaVar.e1);
                    return;
                } else {
                    eoaVar.e(false, !qsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof loa) {
            loa loaVar = (loa) view;
            ab7 E3 = E(i);
            loaVar.E = i != b() - 1;
            loaVar.e();
            loaVar.c0 = E3;
            loaVar.requestLayout();
            if (qsaVar.F1) {
                loaVar.f(sparseArrayArr[(ab7.B0(E3.k) > j ? 1 : (ab7.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.f1()) >= 0, !qsaVar.e1);
            } else {
                loaVar.f(false, !qsaVar.e1);
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout sk4Var;
        qsa qsaVar = this.w;
        yxb yxbVar = qsaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            sk4Var = new ioa(0, yxbVar, context);
        } else if (b == 4) {
            sk4Var = new sk4(this, context, yxbVar, b2);
        } else {
            loa loaVar = new loa(0, yxbVar, context);
            loaVar.setDelegate(qsaVar.Y1);
            sk4Var = loaVar;
        }
        sk4Var.setLayoutParams(new qg9(-1, -2));
        return new nf9(sk4Var);
    }
}

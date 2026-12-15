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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mra extends dg9 {
    public final Context c;
    public bra e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ rsa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public mra(rsa rsaVar, Context context, int i) {
        this.w = rsaVar;
        this.c = context;
        this.r = i;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final bb7 E(int i) {
        return i < this.d.size() ? (bb7) this.d.get(i) : (bb7) this.f.get(i - this.d.size());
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
        this.h = eVar.getConnectionsManager().sendRequest(tL_messages_search, new zf7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        bra braVar = this.e;
        if (braVar != null) {
            bm.r(braVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        rsa rsaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                rsaVar.y1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            lra[] lraVarArr = rsaVar.n0;
            if (i >= lraVarArr.length) {
                bra braVar2 = new bra(this, str, (byte) 1);
                this.e = braVar2;
                bm.g3(braVar2, 300L);
                return;
            } else {
                lra lraVar = lraVarArr[i];
                if (lraVar.F == this.r) {
                    lraVar.w.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // jg9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // jg9
    public final int d(int i) {
        return 24;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        View view = fh9Var.a;
        rsa rsaVar = this.w;
        long j = rsaVar.m1;
        SparseArray[] sparseArrayArr = rsaVar.c1;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof joa) {
                joa joaVar = (joa) view;
                bb7 E = E(i);
                joaVar.c(E, i != b() - 1);
                if (rsaVar.F1) {
                    joaVar.b(sparseArrayArr[(bb7.B0(E.k) > j ? 1 : (bb7.B0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.f1()) >= 0, !rsaVar.e1);
                    return;
                } else {
                    joaVar.b(false, !rsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof foa)) {
                foa foaVar = (foa) view;
                bb7 E2 = E(i);
                foaVar.f(E2, i != b() - 1);
                if (rsaVar.F1) {
                    foaVar.e(sparseArrayArr[(bb7.B0(E2.k) > j ? 1 : (bb7.B0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.f1()) >= 0, !rsaVar.e1);
                    return;
                } else {
                    foaVar.e(false, !rsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (view instanceof moa) {
            moa moaVar = (moa) view;
            bb7 E3 = E(i);
            moaVar.E = i != b() - 1;
            moaVar.e();
            moaVar.c0 = E3;
            moaVar.requestLayout();
            if (rsaVar.F1) {
                moaVar.f(sparseArrayArr[(bb7.B0(E3.k) > j ? 1 : (bb7.B0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.f1()) >= 0, !rsaVar.e1);
            } else {
                moaVar.f(false, !rsaVar.e1);
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout tk4Var;
        rsa rsaVar = this.w;
        ayb aybVar = rsaVar.I1;
        Context context = this.c;
        byte b = this.r;
        byte b2 = 1;
        if (b == 1) {
            tk4Var = new joa(0, aybVar, context);
        } else if (b == 4) {
            tk4Var = new tk4(this, context, aybVar, b2);
        } else {
            moa moaVar = new moa(0, aybVar, context);
            moaVar.setDelegate(rsaVar.Y1);
            tk4Var = moaVar;
        }
        tk4Var.setLayoutParams(new rg9(-1, -2));
        return new of9(tk4Var);
    }
}

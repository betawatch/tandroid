// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tpa extends jf9 {
    public final Context c;
    public mda e;
    public int n;
    public final byte r;
    public int s;
    public final /* synthetic */ uqa w;
    public ArrayList d = new ArrayList();
    public ArrayList f = new ArrayList();
    public int h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public tpa(uqa uqaVar, Context context, int i) {
        this.w = uqaVar;
        this.c = context;
        this.r = i;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return this.f.size() + this.d.size() != 0;
    }

    public final xa7 E(int i) {
        return i < this.d.size() ? (xa7) this.d.get(i) : (xa7) this.f.get(i - this.d.size());
    }

    public final void F(int i, long j, long j2, String str) {
        e eVar = this.w.k1;
        if (fj3.B(j)) {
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
        n2e n2eVar = new n2e();
        n2eVar.limit = 50;
        n2eVar.offset_id = i;
        byte b = this.r;
        if (b == 1) {
            n2eVar.filter = new cgc();
        } else if (b == 3) {
            n2eVar.filter = new kgc();
        } else if (b == 4) {
            n2eVar.filter = new egc();
        }
        n2eVar.q = str;
        n2eVar.peer = eVar.getMessagesController().n1(j);
        if (j2 != 0) {
            long e = eVar.getUserConfig().e();
            int i2 = n2eVar.flags;
            if (j == e) {
                n2eVar.flags = i2 | 4;
                n2eVar.saved_peer_id = eVar.getMessagesController().n1(j2);
            } else {
                n2eVar.flags = i2 | 2;
                n2eVar.top_msg_id = (int) j2;
            }
        }
        if (n2eVar.peer == null) {
            return;
        }
        int i3 = this.n + 1;
        this.n = i3;
        this.s++;
        this.h = eVar.getConnectionsManager().sendRequest(n2eVar, new rf7(this, i, i3, str, (byte) 1), 2);
        eVar.getConnectionsManager().bindRequestToGuid(this.h, eVar.getClassGuid());
    }

    public final void G(String str, boolean z) {
        mda mdaVar = this.e;
        if (mdaVar != null) {
            nm.r(mdaVar);
            this.e = null;
        }
        if (!this.d.isEmpty() || !this.f.isEmpty()) {
            this.d.clear();
            this.f.clear();
            f();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = 0;
        uqa uqaVar = this.w;
        if (isEmpty) {
            if (this.d.isEmpty() && this.f.isEmpty() && this.s == 0) {
                return;
            }
            this.d.clear();
            this.f.clear();
            if (this.h != 0) {
                uqaVar.k1.getConnectionsManager().cancelRequest(this.h, true);
                this.h = 0;
                this.s--;
                return;
            }
            return;
        }
        while (true) {
            spa[] spaVarArr = uqaVar.b0;
            if (i >= spaVarArr.length) {
                mda mdaVar2 = new mda((Object) this, (Object) str, (byte) 14);
                this.e = mdaVar2;
                nm.i3(mdaVar2, 300L);
                return;
            } else {
                spa spaVar = spaVarArr[i];
                if (spaVar.y == this.r) {
                    spaVar.r.e(true, z);
                }
                i++;
            }
        }
    }

    @Override // of9
    public final int b() {
        int size = this.d.size();
        int size2 = this.f.size();
        return size2 != 0 ? size + size2 : size;
    }

    @Override // of9
    public final int d(int i) {
        return 24;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        View view = kg9Var.a;
        uqa uqaVar = this.w;
        long j = uqaVar.c1;
        SparseArray[] sparseArrayArr = uqaVar.S0;
        byte b = this.r;
        if (b == 1) {
            if (view instanceof hna) {
                hna hnaVar = (hna) view;
                xa7 E = E(i);
                hnaVar.c(E, i != b() - 1);
                if (uqaVar.r1) {
                    hnaVar.b(sparseArrayArr[(xa7.E0(E.k) > j ? 1 : (xa7.E0(E.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E.j1()) >= 0, !uqaVar.U0);
                    return;
                } else {
                    hnaVar.b(false, !uqaVar.U0);
                    return;
                }
            }
            return;
        }
        if (b != 3) {
            if (b == 4 && (view instanceof dna)) {
                dna dnaVar = (dna) view;
                xa7 E2 = E(i);
                dnaVar.f(E2, i != b() - 1);
                if (uqaVar.r1) {
                    dnaVar.e(sparseArrayArr[(xa7.E0(E2.k) > j ? 1 : (xa7.E0(E2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E2.j1()) >= 0, !uqaVar.U0);
                    return;
                } else {
                    dnaVar.e(false, !uqaVar.U0);
                    return;
                }
            }
            return;
        }
        if (view instanceof kna) {
            kna knaVar = (kna) view;
            xa7 E3 = E(i);
            knaVar.H = i != b() - 1;
            knaVar.e();
            knaVar.f0 = E3;
            knaVar.requestLayout();
            if (uqaVar.r1) {
                knaVar.f(sparseArrayArr[(xa7.E0(E3.k) > j ? 1 : (xa7.E0(E3.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(E3.j1()) >= 0, !uqaVar.U0);
            } else {
                knaVar.f(false, !uqaVar.U0);
            }
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout pl4Var;
        uqa uqaVar = this.w;
        wie wieVar = uqaVar.u1;
        Context context = this.c;
        byte b = this.r;
        if (b == 1) {
            pl4Var = new hna(0, wieVar, context);
        } else if (b == 4) {
            pl4Var = new pl4(this, context, wieVar, (byte) 2);
        } else {
            kna knaVar = new kna(0, wieVar, context);
            knaVar.setDelegate(uqaVar.J1);
            pl4Var = knaVar;
        }
        pl4Var.setLayoutParams(new wf9(-1, -2));
        return new ue9(pl4Var);
    }
}

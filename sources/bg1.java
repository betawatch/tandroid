// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bg1 extends cg9 {
    public final /* synthetic */ ig1 c;

    public bg1(ig1 ig1Var) {
        this.c = ig1Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 4;
    }

    @Override // ig9
    public final int b() {
        ig1 ig1Var = this.c;
        dg9 dg9Var = ig1Var.b;
        ArrayList arrayList = ig1Var.w;
        if (dg9Var != null) {
            ArrayList arrayList2 = dg9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                dg9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                ig1Var.b.L2.add(Long.valueOf(bm.x2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 0;
        }
        return i != b() - 1 ? 4 : 2;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        ig1 ig1Var = this.c;
        long j = ig1Var.y;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            ((vl5) view).setText(hi6.M0(i == 0 ? j != 0 ? 2131752960 : 2131745132 : 2131743200, null));
            return;
        }
        if (i2 == 2) {
            ((mvb) view).setText(hi6.M0(j != 0 ? 2131752912 : 2131743199, null));
            return;
        }
        if (i2 == 3) {
            ig1Var.n = true;
            cg1 cg1Var = (cg1) view;
            ig1Var.E = cg1Var;
            cg1Var.a.setText(ig1Var.r);
            ig1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) ig1Var.w.get(i - 4);
        eg1 eg1Var = (eg1) view;
        if (tL_username.editable) {
            ig1Var.F = eg1Var;
        } else if (ig1Var.F == eg1Var) {
            ig1Var.F = null;
        }
        eg1Var.a(tL_username, i < b() - 2, false, ig1Var.y);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        ig1 ig1Var = this.c;
        if (i == 0) {
            return new nf9(new vl5(ig1Var.getParentActivity()));
        }
        if (i == 1) {
            hg1 hg1Var = new hg1(ig1Var, ig1Var.getParentActivity());
            hg1Var.setTag(-33024);
            return new nf9(hg1Var);
        }
        if (i == 2) {
            return new nf9(new mvb(ig1Var.getParentActivity()));
        }
        if (i == 3) {
            return new nf9(new cg1(ig1Var, ig1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new nf9(new ag1(this, ig1Var.getParentActivity(), ig1Var.getResourceProvider()));
    }
}

// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bg1 extends dg9 {
    public final /* synthetic */ ig1 c;

    public bg1(ig1 ig1Var) {
        this.c = ig1Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return fh9Var.f == 4;
    }

    @Override // jg9
    public final int b() {
        ig1 ig1Var = this.c;
        eg9 eg9Var = ig1Var.b;
        ArrayList arrayList = ig1Var.w;
        if (eg9Var != null) {
            ArrayList arrayList2 = eg9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                eg9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                ig1Var.b.L2.add(Long.valueOf(bm.x2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // jg9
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

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        ig1 ig1Var = this.c;
        long j = ig1Var.y;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 0) {
            ((wl5) view).setText(ii6.M0(i == 0 ? j != 0 ? 2131752960 : 2131745132 : 2131743200, null));
            return;
        }
        if (i2 == 2) {
            ((ovb) view).setText(ii6.M0(j != 0 ? 2131752912 : 2131743199, null));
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

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        ig1 ig1Var = this.c;
        if (i == 0) {
            return new of9(new wl5(ig1Var.getParentActivity()));
        }
        if (i == 1) {
            hg1 hg1Var = new hg1(ig1Var, ig1Var.getParentActivity());
            hg1Var.setTag(-33024);
            return new of9(hg1Var);
        }
        if (i == 2) {
            return new of9(new ovb(ig1Var.getParentActivity()));
        }
        if (i == 3) {
            return new of9(new cg1(ig1Var, ig1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new of9(new ag1(this, ig1Var.getParentActivity(), ig1Var.getResourceProvider()));
    }
}

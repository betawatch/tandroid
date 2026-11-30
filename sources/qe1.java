// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qe1 extends qa9 {
    public final /* synthetic */ xe1 c;

    public qe1(xe1 xe1Var) {
        this.c = xe1Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 4;
    }

    @Override // xa9
    public final int b() {
        xe1 xe1Var = this.c;
        ra9 ra9Var = xe1Var.b;
        ArrayList arrayList = xe1Var.w;
        if (ra9Var != null) {
            ArrayList arrayList2 = ra9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                ra9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                xe1Var.b.L2.add(Long.valueOf(hl.v2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // xa9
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

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        xe1 xe1Var = this.c;
        long j = xe1Var.y;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            ((oh5) view).setText(xd6.M0(i == 0 ? j != 0 ? 2131752958 : 2131745218 : 2131743289, null));
            return;
        }
        if (i2 == 2) {
            ((fpb) view).setText(xd6.M0(j != 0 ? 2131752910 : 2131743288, null));
            return;
        }
        if (i2 == 3) {
            xe1Var.n = true;
            re1 re1Var = (re1) view;
            xe1Var.E = re1Var;
            re1Var.a.setText(xe1Var.r);
            xe1Var.n = false;
            return;
        }
        if (i2 != 4) {
            return;
        }
        TLRPC.TL_username tL_username = (TLRPC.TL_username) xe1Var.w.get(i - 4);
        te1 te1Var = (te1) view;
        if (tL_username.editable) {
            xe1Var.F = te1Var;
        } else if (xe1Var.F == te1Var) {
            xe1Var.F = null;
        }
        te1Var.a(tL_username, i < b() - 2, false, xe1Var.y);
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        xe1 xe1Var = this.c;
        if (i == 0) {
            return new ba9(new oh5(xe1Var.getParentActivity()));
        }
        if (i == 1) {
            we1 we1Var = new we1(xe1Var, xe1Var.getParentActivity());
            we1Var.setTag(-33024);
            return new ba9(we1Var);
        }
        if (i == 2) {
            return new ba9(new fpb(xe1Var.getParentActivity()));
        }
        if (i == 3) {
            return new ba9(new re1(xe1Var, xe1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new ba9(new pe1(this, xe1Var.getParentActivity(), xe1Var.getResourceProvider()));
    }
}

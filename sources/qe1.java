// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qe1 extends k99 {
    public final /* synthetic */ xe1 c;

    public qe1(xe1 xe1Var) {
        this.c = xe1Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 4;
    }

    @Override // r99
    public final int b() {
        xe1 xe1Var = this.c;
        l99 l99Var = xe1Var.b;
        ArrayList arrayList = xe1Var.w;
        if (l99Var != null) {
            ArrayList arrayList2 = l99Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                l99Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                xe1Var.b.L2.add(Long.valueOf(gl.v2(3, arrayList.size() + 3)));
            }
        }
        return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
    }

    @Override // r99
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

    @Override // r99
    public final void t(na9 na9Var, int i) {
        xe1 xe1Var = this.c;
        long j = xe1Var.y;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 0) {
            ((kg5) view).setText(sc6.M0(i == 0 ? j != 0 ? 2131752958 : 2131745218 : 2131743289, null));
            return;
        }
        if (i2 == 2) {
            ((xnb) view).setText(sc6.M0(j != 0 ? 2131752910 : 2131743288, null));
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

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        xe1 xe1Var = this.c;
        if (i == 0) {
            return new v89(new kg5(xe1Var.getParentActivity()));
        }
        if (i == 1) {
            we1 we1Var = new we1(xe1Var, xe1Var.getParentActivity());
            we1Var.setTag(-33024);
            return new v89(we1Var);
        }
        if (i == 2) {
            return new v89(new xnb(xe1Var.getParentActivity()));
        }
        if (i == 3) {
            return new v89(new re1(xe1Var, xe1Var.getParentActivity()));
        }
        if (i != 4) {
            return null;
        }
        return new v89(new pe1(this, xe1Var.getParentActivity(), xe1Var.getResourceProvider()));
    }
}

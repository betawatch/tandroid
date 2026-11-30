// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ug3 extends ka {
    public final boolean d;
    public final /* synthetic */ ri3 e;

    public ug3(ri3 ri3Var, boolean z) {
        this.e = ri3Var;
        this.d = z;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override // r99
    public final int b() {
        boolean z = this.d;
        ri3 ri3Var = this.e;
        return (z ? ri3Var.E : ri3Var.y).size();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        xg3 xg3Var = (xg3) na9Var.a;
        xg3Var.b = i;
        boolean z = this.d;
        ri3 ri3Var = this.e;
        if (z) {
            xg3Var.setDialogId(((vg3) ri3Var.E.get(i)).c);
        } else {
            xg3Var.setDialogId(((vg3) ri3Var.y.get(i)).c);
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        xg3 xg3Var = new xg3(this.e, viewGroup.getContext());
        boolean z = this.d;
        xg3Var.O = z;
        if (z) {
            xg3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new v89(xg3Var);
    }
}

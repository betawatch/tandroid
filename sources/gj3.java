// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gj3 extends oa {
    public final boolean d;
    public final /* synthetic */ cl3 e;

    public gj3(cl3 cl3Var, boolean z) {
        this.e = cl3Var;
        this.d = z;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override // fg9
    public final int b() {
        boolean z = this.d;
        cl3 cl3Var = this.e;
        return (z ? cl3Var.E : cl3Var.y).size();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        jj3 jj3Var = (jj3) bh9Var.a;
        jj3Var.b = i;
        boolean z = this.d;
        cl3 cl3Var = this.e;
        if (z) {
            jj3Var.setDialogId(((hj3) cl3Var.E.get(i)).c);
        } else {
            jj3Var.setDialogId(((hj3) cl3Var.y.get(i)).c);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        jj3 jj3Var = new jj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        jj3Var.O = z;
        if (z) {
            jj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new kf9(jj3Var);
    }
}

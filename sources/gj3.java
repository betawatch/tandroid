// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class gj3 extends oa {
    public final boolean d;
    public final /* synthetic */ cl3 e;

    public gj3(cl3 cl3Var, boolean z) {
        this.e = cl3Var;
        this.d = z;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override // gi9
    public final int b() {
        boolean z = this.d;
        cl3 cl3Var = this.e;
        return (z ? cl3Var.E : cl3Var.y).size();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        jj3 jj3Var = (jj3) cj9Var.a;
        jj3Var.b = i;
        boolean z = this.d;
        cl3 cl3Var = this.e;
        if (z) {
            jj3Var.setDialogId(((hj3) cl3Var.E.get(i)).c);
        } else {
            jj3Var.setDialogId(((hj3) cl3Var.y.get(i)).c);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        jj3 jj3Var = new jj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        jj3Var.O = z;
        if (z) {
            jj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new lh9(jj3Var);
    }
}

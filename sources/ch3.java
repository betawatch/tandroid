// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ch3 extends oa {
    public final boolean d;
    public final /* synthetic */ xi3 e;

    public ch3(xi3 xi3Var, boolean z) {
        this.e = xi3Var;
        this.d = z;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    @Override // d89
    public final int b() {
        boolean z = this.d;
        xi3 xi3Var = this.e;
        return (z ? xi3Var.H : xi3Var.y).size();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        fh3 fh3Var = (fh3) z89Var.a;
        fh3Var.b = i;
        boolean z = this.d;
        xi3 xi3Var = this.e;
        if (z) {
            fh3Var.setDialogId(((dh3) xi3Var.H.get(i)).c);
        } else {
            fh3Var.setDialogId(((dh3) xi3Var.y.get(i)).c);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        fh3 fh3Var = new fh3(this.e, viewGroup.getContext());
        boolean z = this.d;
        fh3Var.R = z;
        if (z) {
            fh3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new k79(fh3Var);
    }
}

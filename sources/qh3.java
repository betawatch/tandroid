// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qh3 extends ka {
    public final boolean d;
    public final /* synthetic */ nj3 e;

    public qh3(nj3 nj3Var, boolean z) {
        this.e = nj3Var;
        this.d = z;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override // cc9
    public final int b() {
        boolean z = this.d;
        nj3 nj3Var = this.e;
        return (z ? nj3Var.E : nj3Var.y).size();
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        th3 th3Var = (th3) zc9Var.a;
        th3Var.b = i;
        boolean z = this.d;
        nj3 nj3Var = this.e;
        if (z) {
            th3Var.setDialogId(((rh3) nj3Var.E.get(i)).c);
        } else {
            th3Var.setDialogId(((rh3) nj3Var.y.get(i)).c);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        th3 th3Var = new th3(this.e, viewGroup.getContext());
        boolean z = this.d;
        th3Var.O = z;
        if (z) {
            th3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new eb9(th3Var);
    }
}

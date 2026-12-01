// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qh3 extends ka {
    public final boolean d;
    public final /* synthetic */ nj3 e;

    public qh3(nj3 nj3Var, boolean z) {
        this.e = nj3Var;
        this.d = z;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override // bc9
    public final int b() {
        boolean z = this.d;
        nj3 nj3Var = this.e;
        return (z ? nj3Var.E : nj3Var.y).size();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        th3 th3Var = (th3) yc9Var.a;
        th3Var.b = i;
        boolean z = this.d;
        nj3 nj3Var = this.e;
        if (z) {
            th3Var.setDialogId(((rh3) nj3Var.E.get(i)).c);
        } else {
            th3Var.setDialogId(((rh3) nj3Var.y.get(i)).c);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        th3 th3Var = new th3(this.e, viewGroup.getContext());
        boolean z = this.d;
        th3Var.O = z;
        if (z) {
            th3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new db9(th3Var);
    }
}

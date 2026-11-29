// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uh3 extends la {
    public final boolean d;
    public final /* synthetic */ pj3 e;

    public uh3(pj3 pj3Var, boolean z) {
        this.e = pj3Var;
        this.d = z;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override // aa9
    public final int b() {
        boolean z = this.d;
        pj3 pj3Var = this.e;
        return (z ? pj3Var.E : pj3Var.y).size();
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        xh3 xh3Var = (xh3) xa9Var.a;
        xh3Var.b = i;
        boolean z = this.d;
        pj3 pj3Var = this.e;
        if (z) {
            xh3Var.setDialogId(((vh3) pj3Var.E.get(i)).c);
        } else {
            xh3Var.setDialogId(((vh3) pj3Var.y.get(i)).c);
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        xh3 xh3Var = new xh3(this.e, viewGroup.getContext());
        boolean z = this.d;
        xh3Var.O = z;
        if (z) {
            xh3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new e99(xh3Var);
    }
}

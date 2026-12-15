// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hj3 extends oa {
    public final boolean d;
    public final /* synthetic */ dl3 e;

    public hj3(dl3 dl3Var, boolean z) {
        this.e = dl3Var;
        this.d = z;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return false;
    }

    @Override // jg9
    public final int b() {
        boolean z = this.d;
        dl3 dl3Var = this.e;
        return (z ? dl3Var.E : dl3Var.y).size();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        kj3 kj3Var = (kj3) fh9Var.a;
        kj3Var.b = i;
        boolean z = this.d;
        dl3 dl3Var = this.e;
        if (z) {
            kj3Var.setDialogId(((ij3) dl3Var.E.get(i)).c);
        } else {
            kj3Var.setDialogId(((ij3) dl3Var.y.get(i)).c);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        kj3 kj3Var = new kj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        kj3Var.O = z;
        if (z) {
            kj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new of9(kj3Var);
    }
}

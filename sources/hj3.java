// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hj3 extends oa {
    public final boolean d;
    public final /* synthetic */ dl3 e;

    public hj3(dl3 dl3Var, boolean z) {
        this.e = dl3Var;
        this.d = z;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override // lg9
    public final int b() {
        boolean z = this.d;
        dl3 dl3Var = this.e;
        return (z ? dl3Var.E : dl3Var.y).size();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        kj3 kj3Var = (kj3) hh9Var.a;
        kj3Var.b = i;
        boolean z = this.d;
        dl3 dl3Var = this.e;
        if (z) {
            kj3Var.setDialogId(((ij3) dl3Var.E.get(i)).c);
        } else {
            kj3Var.setDialogId(((ij3) dl3Var.y.get(i)).c);
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        kj3 kj3Var = new kj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        kj3Var.O = z;
        if (z) {
            kj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new qf9(kj3Var);
    }
}

// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hj3 extends oa {
    public final boolean d;
    public final /* synthetic */ dl3 e;

    public hj3(dl3 dl3Var, boolean z) {
        this.e = dl3Var;
        this.d = z;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override // ig9
    public final int b() {
        boolean z = this.d;
        dl3 dl3Var = this.e;
        return (z ? dl3Var.E : dl3Var.y).size();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        kj3 kj3Var = (kj3) eh9Var.a;
        kj3Var.b = i;
        boolean z = this.d;
        dl3 dl3Var = this.e;
        if (z) {
            kj3Var.setDialogId(((ij3) dl3Var.E.get(i)).c);
        } else {
            kj3Var.setDialogId(((ij3) dl3Var.y.get(i)).c);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        kj3 kj3Var = new kj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        kj3Var.O = z;
        if (z) {
            kj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new nf9(kj3Var);
    }
}

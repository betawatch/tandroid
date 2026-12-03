// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ji3 extends la {
    public final boolean d;
    public final /* synthetic */ gk3 e;

    public ji3(gk3 gk3Var, boolean z) {
        this.e = gk3Var;
        this.d = z;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override // sc9
    public final int b() {
        boolean z = this.d;
        gk3 gk3Var = this.e;
        return (z ? gk3Var.E : gk3Var.y).size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        mi3 mi3Var = (mi3) pd9Var.a;
        mi3Var.b = i;
        boolean z = this.d;
        gk3 gk3Var = this.e;
        if (z) {
            mi3Var.setDialogId(((ki3) gk3Var.E.get(i)).c);
        } else {
            mi3Var.setDialogId(((ki3) gk3Var.y.get(i)).c);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        mi3 mi3Var = new mi3(this.e, viewGroup.getContext());
        boolean z = this.d;
        mi3Var.O = z;
        if (z) {
            mi3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new wb9(mi3Var);
    }
}

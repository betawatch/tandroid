// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ji3 extends la {
    public final boolean d;
    public final /* synthetic */ gk3 e;

    public ji3(gk3 gk3Var, boolean z) {
        this.e = gk3Var;
        this.d = z;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return false;
    }

    @Override // rc9
    public final int b() {
        boolean z = this.d;
        gk3 gk3Var = this.e;
        return (z ? gk3Var.E : gk3Var.y).size();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        mi3 mi3Var = (mi3) od9Var.a;
        mi3Var.b = i;
        boolean z = this.d;
        gk3 gk3Var = this.e;
        if (z) {
            mi3Var.setDialogId(((ki3) gk3Var.E.get(i)).c);
        } else {
            mi3Var.setDialogId(((ki3) gk3Var.y.get(i)).c);
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        mi3 mi3Var = new mi3(this.e, viewGroup.getContext());
        boolean z = this.d;
        mi3Var.O = z;
        if (z) {
            mi3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new vb9(mi3Var);
    }
}

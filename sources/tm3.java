// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class tm3 extends oa {
    public final boolean d;
    public final /* synthetic */ oo3 e;

    public tm3(oo3 oo3Var, boolean z) {
        this.e = oo3Var;
        this.d = z;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    @Override // to9
    public final int b() {
        boolean z = this.d;
        oo3 oo3Var = this.e;
        return (z ? oo3Var.H : oo3Var.y).size();
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        wm3 wm3Var = (wm3) pp9Var.a;
        wm3Var.b = i;
        boolean z = this.d;
        oo3 oo3Var = this.e;
        if (z) {
            wm3Var.setDialogId(((um3) oo3Var.H.get(i)).c);
        } else {
            wm3Var.setDialogId(((um3) oo3Var.y.get(i)).c);
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        wm3 wm3Var = new wm3(this.e, viewGroup.getContext());
        boolean z = this.d;
        wm3Var.R = z;
        if (z) {
            wm3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new yn9(wm3Var);
    }
}

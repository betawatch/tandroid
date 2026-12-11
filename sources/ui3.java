// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ui3 extends na {
    public final boolean d;
    public final /* synthetic */ pk3 e;

    public ui3(pk3 pk3Var, boolean z) {
        this.e = pk3Var;
        this.d = z;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override // df9
    public final int b() {
        boolean z = this.d;
        pk3 pk3Var = this.e;
        return (z ? pk3Var.E : pk3Var.y).size();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        xi3 xi3Var = (xi3) zf9Var.a;
        xi3Var.b = i;
        boolean z = this.d;
        pk3 pk3Var = this.e;
        if (z) {
            xi3Var.setDialogId(((vi3) pk3Var.E.get(i)).c);
        } else {
            xi3Var.setDialogId(((vi3) pk3Var.y.get(i)).c);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        xi3 xi3Var = new xi3(this.e, viewGroup.getContext());
        boolean z = this.d;
        xi3Var.O = z;
        if (z) {
            xi3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new ie9(xi3Var);
    }
}

// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pi3 extends na {
    public final boolean d;
    public final /* synthetic */ mk3 e;

    public pi3(mk3 mk3Var, boolean z) {
        this.e = mk3Var;
        this.d = z;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override // ie9
    public final int b() {
        boolean z = this.d;
        mk3 mk3Var = this.e;
        return (z ? mk3Var.E : mk3Var.y).size();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        si3 si3Var = (si3) ef9Var.a;
        si3Var.b = i;
        boolean z = this.d;
        mk3 mk3Var = this.e;
        if (z) {
            si3Var.setDialogId(((qi3) mk3Var.E.get(i)).c);
        } else {
            si3Var.setDialogId(((qi3) mk3Var.y.get(i)).c);
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        si3 si3Var = new si3(this.e, viewGroup.getContext());
        boolean z = this.d;
        si3Var.O = z;
        if (z) {
            si3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new md9(si3Var);
    }
}

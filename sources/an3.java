// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class an3 extends oa {
    public final boolean d;
    public final /* synthetic */ vo3 e;

    public an3(vo3 vo3Var, boolean z) {
        this.e = vo3Var;
        this.d = z;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override // zo9
    public final int b() {
        boolean z = this.d;
        vo3 vo3Var = this.e;
        return (z ? vo3Var.H : vo3Var.y).size();
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        dn3 dn3Var = (dn3) vp9Var.a;
        dn3Var.b = i;
        boolean z = this.d;
        vo3 vo3Var = this.e;
        if (z) {
            dn3Var.setDialogId(((bn3) vo3Var.H.get(i)).c);
        } else {
            dn3Var.setDialogId(((bn3) vo3Var.y.get(i)).c);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        dn3 dn3Var = new dn3(this.e, viewGroup.getContext());
        boolean z = this.d;
        dn3Var.R = z;
        if (z) {
            dn3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new eo9(dn3Var);
    }
}

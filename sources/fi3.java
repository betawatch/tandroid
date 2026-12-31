// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fi3 extends oa {
    public final boolean d;
    public final /* synthetic */ bk3 e;

    public fi3(bk3 bk3Var, boolean z) {
        this.e = bk3Var;
        this.d = z;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override // vb9
    public final int b() {
        boolean z = this.d;
        bk3 bk3Var = this.e;
        return (z ? bk3Var.H : bk3Var.y).size();
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        ii3 ii3Var = (ii3) rc9Var.a;
        ii3Var.b = i;
        boolean z = this.d;
        bk3 bk3Var = this.e;
        if (z) {
            ii3Var.setDialogId(((gi3) bk3Var.H.get(i)).c);
        } else {
            ii3Var.setDialogId(((gi3) bk3Var.y.get(i)).c);
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        ii3 ii3Var = new ii3(this.e, viewGroup.getContext());
        boolean z = this.d;
        ii3Var.R = z;
        if (z) {
            ii3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new bb9(ii3Var);
    }
}

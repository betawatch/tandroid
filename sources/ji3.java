// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ji3 extends la {
    public final boolean d;
    public final /* synthetic */ gk3 e;

    public ji3(gk3 gk3Var, boolean z) {
        this.e = gk3Var;
        this.d = z;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override // yd9
    public final int b() {
        boolean z = this.d;
        gk3 gk3Var = this.e;
        return (z ? gk3Var.E : gk3Var.y).size();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        mi3 mi3Var = (mi3) ue9Var.a;
        mi3Var.b = i;
        boolean z = this.d;
        gk3 gk3Var = this.e;
        if (z) {
            mi3Var.setDialogId(((ki3) gk3Var.E.get(i)).c);
        } else {
            mi3Var.setDialogId(((ki3) gk3Var.y.get(i)).c);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        mi3 mi3Var = new mi3(this.e, viewGroup.getContext());
        boolean z = this.d;
        mi3Var.O = z;
        if (z) {
            mi3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new dd9(mi3Var);
    }
}

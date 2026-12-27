// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class sm3 extends oa {
    public final boolean d;
    public final /* synthetic */ no3 e;

    public sm3(no3 no3Var, boolean z) {
        this.e = no3Var;
        this.d = z;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    @Override // un9
    public final int b() {
        boolean z = this.d;
        no3 no3Var = this.e;
        return (z ? no3Var.H : no3Var.y).size();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        vm3 vm3Var = (vm3) qo9Var.a;
        vm3Var.b = i;
        boolean z = this.d;
        no3 no3Var = this.e;
        if (z) {
            vm3Var.setDialogId(((tm3) no3Var.H.get(i)).c);
        } else {
            vm3Var.setDialogId(((tm3) no3Var.y.get(i)).c);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        vm3 vm3Var = new vm3(this.e, viewGroup.getContext());
        boolean z = this.d;
        vm3Var.R = z;
        if (z) {
            vm3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new zm9(vm3Var);
    }
}

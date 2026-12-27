// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class tm0 implements pie {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm0 b;

    public /* synthetic */ tm0(vm0 vm0Var, byte b) {
        this.a = b;
        this.b = vm0Var;
    }

    @Override // pie
    public final void run() {
        byte b = this.a;
        vm0 vm0Var = this.b;
        switch (b) {
            case 0:
                if (!vm0Var.d.isEmpty()) {
                    vm0Var.s = true;
                    break;
                } else {
                    gi3 gi3Var = vm0Var.h;
                    gi3Var.getClass();
                    gi3Var.b();
                    ie3.c();
                    break;
                }
            case 1:
                vm0Var.r++;
                vm0Var.u();
                break;
            default:
                n95 n95Var = vm0Var.n;
                if (n95Var != null) {
                    n95Var.a();
                }
                vm0Var.d.clear();
                break;
        }
    }
}

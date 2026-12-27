// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class tm0 implements eke {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm0 b;

    public /* synthetic */ tm0(vm0 vm0Var, byte b) {
        this.a = b;
        this.b = vm0Var;
    }

    @Override // eke
    public final void run() {
        byte b = this.a;
        vm0 vm0Var = this.b;
        switch (b) {
            case 0:
                if (!vm0Var.d.isEmpty()) {
                    vm0Var.s = true;
                    break;
                } else {
                    hi3 hi3Var = vm0Var.h;
                    hi3Var.getClass();
                    hi3Var.b();
                    je3.c();
                    break;
                }
            case 1:
                vm0Var.r++;
                vm0Var.u();
                break;
            default:
                o95 o95Var = vm0Var.n;
                if (o95Var != null) {
                    o95Var.a();
                }
                vm0Var.d.clear();
                break;
        }
    }
}

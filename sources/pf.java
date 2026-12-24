// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm7 b;

    public /* synthetic */ pf(vm7 vm7Var, byte b) {
        this.a = b;
        this.b = vm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vm7 vm7Var = this.b;
        switch (b) {
            case 0:
                vm7Var.p(false);
                break;
            case 1:
                vm7Var.p(false);
                break;
            default:
                vm7Var.p(true);
                break;
        }
    }
}

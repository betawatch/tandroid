// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm4 b;

    public /* synthetic */ um4(vm4 vm4Var, byte b) {
        this.a = b;
        this.b = vm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vm4 vm4Var = this.b;
        switch (b) {
            case 0:
                vm4Var.d();
                break;
            case 1:
                vm4Var.a();
                break;
            default:
                vm4Var.b(vm4Var.H);
                break;
        }
    }
}

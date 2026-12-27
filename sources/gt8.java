// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt8 b;

    public /* synthetic */ gt8(kt8 kt8Var, byte b) {
        this.a = b;
        this.b = kt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kt8 kt8Var = this.b;
        switch (b) {
            case 0:
                kt8Var.d();
                break;
            default:
                kt8Var.f();
                break;
        }
    }
}

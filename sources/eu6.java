// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq3 b;

    public /* synthetic */ eu6(dq3 dq3Var, byte b) {
        this.a = b;
        this.b = dq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dq3 dq3Var = this.b;
        switch (b) {
            case 0:
                an.h3(new eu6(dq3Var, (byte) 1));
                break;
            default:
                dq3Var.a("CANCELLED");
                break;
        }
    }
}

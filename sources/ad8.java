// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd8 b;
    public final /* synthetic */ rz c;

    public /* synthetic */ ad8(cd8 cd8Var, rz rzVar, byte b) {
        this.a = b;
        this.b = cd8Var;
        this.c = rzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz rzVar = this.c;
        cd8 cd8Var = this.b;
        switch (b) {
            case 0:
                cd8Var.p(rzVar, true);
                break;
            default:
                cd8Var.f.f(new ad8(cd8Var, rzVar, (byte) 0));
                break;
        }
    }
}

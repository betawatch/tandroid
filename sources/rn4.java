// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sn4 b;

    public /* synthetic */ rn4(sn4 sn4Var, byte b) {
        this.a = b;
        this.b = sn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sn4 sn4Var = this.b;
        switch (b) {
            case 0:
                sn4Var.d();
                break;
            case 1:
                sn4Var.a();
                break;
            default:
                sn4Var.b(sn4Var.H);
                break;
        }
    }
}

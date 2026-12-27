// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t10 b;

    public /* synthetic */ j10(t10 t10Var, byte b) {
        this.a = b;
        this.b = t10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t10 t10Var = this.b;
        switch (b) {
            case 0:
                t10Var.onBackPressed();
                break;
            default:
                t10Var.W0();
                break;
        }
    }
}

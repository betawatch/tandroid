// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k35 b;

    public /* synthetic */ h35(k35 k35Var, byte b) {
        this.a = b;
        this.b = k35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k35 k35Var = this.b;
        switch (b) {
            case 0:
                k35Var.dismiss();
                break;
            default:
                k35Var.A0();
                break;
        }
    }
}

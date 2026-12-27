// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sv7 b;

    public /* synthetic */ mv7(sv7 sv7Var, byte b) {
        this.a = b;
        this.b = sv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sv7 sv7Var = this.b;
        switch (b) {
            case 0:
                sv7Var.dismiss();
                break;
            case 1:
                sv7Var.X0(true, false);
                break;
            default:
                sv7Var.X0(true, false);
                break;
        }
    }
}

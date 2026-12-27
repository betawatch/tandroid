// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x29 b;

    public /* synthetic */ s29(x29 x29Var, byte b) {
        this.a = b;
        this.b = x29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x29 x29Var = this.b;
        switch (b) {
            case 0:
                ko2 ko2Var = x29Var.h;
                if (ko2Var != null) {
                    ko2Var.close();
                    break;
                }
                break;
            default:
                x29Var.a();
                break;
        }
    }
}

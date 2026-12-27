// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz8 b;

    public /* synthetic */ hz8(kz8 kz8Var, byte b) {
        this.a = b;
        this.b = kz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                kz8Var.a(true);
                break;
            default:
                kz8Var.d();
                break;
        }
    }
}

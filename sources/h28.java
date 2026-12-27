// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q28 b;

    public /* synthetic */ h28(q28 q28Var, byte b) {
        this.a = b;
        this.b = q28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q28 q28Var = this.b;
        switch (b) {
            case 0:
            case 2:
                q28Var.c();
                break;
            case 1:
                q28Var.getClass();
                q28Var.i = new h28(q28Var, (byte) 2);
                break;
            default:
                q28Var.o();
                break;
        }
    }
}

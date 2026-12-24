// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx8 b;

    public /* synthetic */ hx8(mx8 mx8Var, byte b) {
        this.a = b;
        this.b = mx8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mx8 mx8Var = this.b;
        switch (b) {
            case 0:
                nm2 nm2Var = mx8Var.h;
                if (nm2Var != null) {
                    nm2Var.close();
                    break;
                }
                break;
            default:
                mx8Var.a();
                break;
        }
    }
}

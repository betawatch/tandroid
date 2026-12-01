// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty8 b;

    public /* synthetic */ jy8(ty8 ty8Var, byte b) {
        this.a = b;
        this.b = ty8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ty8 ty8Var = this.b;
        switch (b) {
            case 0:
                ty8Var.b();
                break;
            case 1:
                ty8Var.c();
                break;
            case 2:
                ty8Var.f(false);
                break;
            default:
                ty8Var.d();
                break;
        }
    }
}

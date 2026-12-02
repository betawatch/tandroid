// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

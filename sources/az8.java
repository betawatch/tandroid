// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class az8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz8 b;

    public /* synthetic */ az8(kz8 kz8Var, byte b) {
        this.a = b;
        this.b = kz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                kz8Var.b();
                break;
            case 1:
                kz8Var.c();
                break;
            case 2:
                kz8Var.f(false);
                break;
            default:
                kz8Var.d();
                break;
        }
    }
}

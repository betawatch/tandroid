// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs9 b;

    public /* synthetic */ fs9(hs9 hs9Var, byte b) {
        this.a = b;
        this.b = hs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs9 hs9Var = this.b;
        switch (b) {
            case 0:
                hs9Var.g(false);
                break;
            default:
                es7.f(hs9Var.c).k(es7.h5, new Object[0]);
                break;
        }
    }
}

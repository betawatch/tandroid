// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class uv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv9 b;

    public /* synthetic */ uv9(wv9 wv9Var, byte b) {
        this.a = b;
        this.b = wv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wv9 wv9Var = this.b;
        switch (b) {
            case 0:
                wv9Var.g(false);
                break;
            default:
                uv7.f(wv9Var.c).k(uv7.j5, new Object[0]);
                break;
        }
    }
}

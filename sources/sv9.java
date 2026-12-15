// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv9 b;

    public /* synthetic */ sv9(uv9 uv9Var, byte b) {
        this.a = b;
        this.b = uv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv9 uv9Var = this.b;
        switch (b) {
            case 0:
                uv9Var.g(false);
                break;
            default:
                sv7.f(uv9Var.c).k(sv7.j5, new Object[0]);
                break;
        }
    }
}

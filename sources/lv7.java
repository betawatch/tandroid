// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class lv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv7 b;

    public /* synthetic */ lv7(uv7 uv7Var, byte b) {
        this.a = b;
        this.b = uv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uv7 uv7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                uv7Var.c();
                break;
            case 1:
                uv7Var.getClass();
                uv7Var.i = new lv7(uv7Var, (byte) 2);
                break;
            default:
                uv7Var.o();
                break;
        }
    }
}

// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gs8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ js8 b;

    public /* synthetic */ gs8(js8 js8Var, byte b) {
        this.a = b;
        this.b = js8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        js8 js8Var = this.b;
        switch (b) {
            case 0:
                js8Var.a(true);
                break;
            default:
                js8Var.d();
                break;
        }
    }
}

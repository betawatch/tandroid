// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class hx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ hx7(sx7 sx7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = sx7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        sx7 sx7Var = this.b;
        switch (b) {
            case 0:
                sx7Var.G = j2;
                sx7Var.H = j;
                break;
            default:
                sx7Var.i(j2, j);
                break;
        }
    }
}

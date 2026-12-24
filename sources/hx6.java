// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class hx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ hx6(uz6 uz6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                uz6Var.x0[z ? 1 : 0] = false;
                uz6Var.y0[z ? 1 : 0] = true;
                uz6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}

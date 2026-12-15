// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class hw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ hw6(sy6 sy6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                sy6Var.x0[z ? 1 : 0] = false;
                sy6Var.y0[z ? 1 : 0] = true;
                sy6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}

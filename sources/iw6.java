// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class iw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ iw6(sy6 sy6Var, boolean z, int i, byte b) {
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
                sy6Var.u0[z ? 1 : 0] = i;
                break;
            default:
                sy6Var.A0[z ? 1 : 0] = false;
                sy6Var.B0[z ? 1 : 0] = true;
                sy6Var.u0[z ? 1 : 0] = i;
                break;
        }
    }
}

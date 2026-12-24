// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ pf2(xf2 xf2Var, long j, byte b) {
        this.a = b;
        this.b = xf2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xf2 xf2Var = this.b;
        switch (b) {
            case 0:
                xf2Var.n = j;
                xf2Var.r = true;
                xf2Var.d0();
                break;
            default:
                xf2Var.i0(j);
                break;
        }
    }
}

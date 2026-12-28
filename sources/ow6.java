// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ow6 implements Runnable {
    public final /* synthetic */ sy6 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long h;
    public final /* synthetic */ int n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ow6(sy6 sy6Var, long j, boolean z, int i, int i2, int i3, long j2, int i4) {
        this.a = sy6Var;
        this.b = j;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.h = j2;
        this.n = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.b;
        boolean B = fj3.B(j);
        boolean z = this.c;
        int i = this.d;
        byte b = this.e;
        boolean z2 = z && (i == -1 || (i == 0 && b == 2)) && !B;
        sy6 sy6Var = this.a;
        long j2 = this.h;
        if (z2 || (this.f == 1 && !B)) {
            sy6Var.g0(b, this.n, j, j2, false);
        }
        if (z2) {
            return;
        }
        if (!z) {
            sy6Var.M1(b, i, j, j2);
        }
        sy6Var.getNotificationCenter().k(yv7.Y, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf((z && i == -1) ? 0 : i), Boolean.valueOf(z), Integer.valueOf(b));
    }
}

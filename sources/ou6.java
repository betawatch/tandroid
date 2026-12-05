// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ou6 implements Runnable {
    public final /* synthetic */ sw6 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long h;
    public final /* synthetic */ int n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ou6(sw6 sw6Var, long j, boolean z, int i, int i2, int i3, long j2, int i4) {
        this.a = sw6Var;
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
        boolean B = uh3.B(j);
        boolean z = this.c;
        int i = this.d;
        byte b = this.e;
        boolean z2 = z && (i == -1 || (i == 0 && b == 2)) && !B;
        sw6 sw6Var = this.a;
        long j2 = this.h;
        if (z2 || (this.f == 1 && !B)) {
            sw6Var.f0(b, this.n, j, j2, false);
        }
        if (z2) {
            return;
        }
        if (!z) {
            sw6Var.L1(b, i, j, j2);
        }
        sw6Var.getNotificationCenter().k(rt7.Y, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf((z && i == -1) ? 0 : i), Boolean.valueOf(z), Integer.valueOf(b));
    }
}

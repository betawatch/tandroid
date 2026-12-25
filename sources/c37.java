// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class c37 implements Runnable {
    public final /* synthetic */ i57 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long h;
    public final /* synthetic */ int n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c37(i57 i57Var, long j, boolean z, int i, int i2, int i3, long j2, int i4) {
        this.a = i57Var;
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
        boolean B = im3.B(j);
        boolean z = this.c;
        int i = this.d;
        byte b = this.e;
        boolean z2 = z && (i == -1 || (i == 0 && b == 2)) && !B;
        i57 i57Var = this.a;
        long j2 = this.h;
        if (z2 || (this.f == 1 && !B)) {
            i57Var.g0(b, this.n, j, j2, false);
        }
        if (z2) {
            return;
        }
        if (!z) {
            i57Var.M1(b, i, j, j2);
        }
        i57Var.getNotificationCenter().k(v28.Y, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf((z && i == -1) ? 0 : i), Boolean.valueOf(z), Integer.valueOf(b));
    }
}

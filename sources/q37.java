// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class q37 implements Runnable {
    public final /* synthetic */ x57 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long h;
    public final /* synthetic */ int n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q37(x57 x57Var, long j, boolean z, int i, int i2, int i3, long j2, int i4) {
        this.a = x57Var;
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
        boolean B = km3.B(j);
        boolean z = this.c;
        int i = this.d;
        byte b = this.e;
        boolean z2 = z && (i == -1 || (i == 0 && b == 2)) && !B;
        x57 x57Var = this.a;
        long j2 = this.h;
        if (z2 || (this.f == 1 && !B)) {
            x57Var.g0(b, this.n, j, j2, false);
        }
        if (z2) {
            return;
        }
        if (!z) {
            x57Var.M1(b, i, j, j2);
        }
        x57Var.getNotificationCenter().k(j38.Y, Long.valueOf(j), Long.valueOf(j2), Integer.valueOf((z && i == -1) ? 0 : i), Boolean.valueOf(z), Integer.valueOf(b));
    }
}

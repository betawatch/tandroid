// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class b49 {
    public final double[] a = new double[16];
    public final double[] b = new double[16];
    public final double[] c = new double[16];
    public final double[] d = new double[16];
    public final double[] e = new double[16];
    public final double[] f = new double[16];
    public final double[] g = new double[16];
    public final double[] h = new double[16];
    public final double[] i = new double[16];
    public final double[] j = new double[16];
    public final boolean[] k = new boolean[16];
    public final boolean[] l = new boolean[16];
    public final double[] m = new double[16];
    public final double[] n = new double[16];
    public boolean o;
    public double p;
    public double q;
    public double r;
    public double s;
    public double t;
    public double u;
    public double v;
    public long w;

    public b49(long j) {
        double a;
        double d;
        this.w = j;
        for (int i = 0; i < 16; i++) {
            double a2 = a() * 2.0d * 3.141592653589793d;
            double sqrt = (Math.sqrt(a()) * 0.62d) + 0.15d;
            boolean z = true;
            boolean z2 = a() < 0.3d;
            this.a[i] = Math.cos(a2) * sqrt;
            this.b[i] = Math.sin(a2) * sqrt;
            double[] dArr = this.e;
            if (z2) {
                a = a() * 0.03d;
                d = 0.085d;
            } else {
                a = a() * 0.025d;
                d = 0.055d;
            }
            dArr[i] = a + d;
            this.f[i] = a() * 2.0d * 3.141592653589793d;
            this.g[i] = (a() - 0.5d) * 0.9d;
            this.h[i] = (a() - 0.5d) * 0.5d;
            this.i[i] = (a() * 0.5d) + 0.5d;
            this.k[i] = i % 3 != 0;
            this.j[i] = z2 ? 1.3d : 0.9d;
            boolean[] zArr = this.l;
            if (i % 2 != 0) {
                z = false;
            }
            zArr[i] = z;
        }
    }

    public final double a() {
        this.w = (this.w * 6364136223846793005L) + 1442695040888963407L;
        return (r0 >>> 11) / 9.007199254740992E15d;
    }
}

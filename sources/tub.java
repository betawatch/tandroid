// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class tub {
    public rkc b;
    public re4 c;
    public g68 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final e68 a = new e68();
    public iga j = new iga((byte) 5, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(jd8 jd8Var) {
        byte[] bArr = jd8Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            jd8Var.O(4);
            jd8Var.I();
        }
        int b = k8f.b(i, jd8Var);
        jd8Var.N(0);
        return b;
    }

    public abstract boolean c(jd8 jd8Var, long j, iga igaVar);

    public void d(boolean z) {
        if (z) {
            this.j = new iga((byte) 5, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}

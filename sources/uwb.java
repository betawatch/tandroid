// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class uwb {
    public vmc b;
    public vf4 c;
    public v78 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final t78 a = new t78();
    public s8b j = new s8b((byte) 2, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(ye8 ye8Var) {
        byte[] bArr = ye8Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            ye8Var.O(4);
            ye8Var.I();
        }
        int b = xaf.b(i, ye8Var);
        ye8Var.N(0);
        return b;
    }

    public abstract boolean c(ye8 ye8Var, long j, s8b s8bVar);

    public void d(boolean z) {
        if (z) {
            this.j = new s8b((byte) 2, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}

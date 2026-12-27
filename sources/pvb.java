// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class pvb {
    public m4e b;
    public nf4 c;
    public t68 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final r68 a = new r68();
    public m7b j = new m7b((byte) 2, false);

    public void a(long j) {
        this.g = j;
    }

    public long b(td8 td8Var) {
        byte[] bArr = td8Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            td8Var.O(4);
            td8Var.I();
        }
        int b = usg.b(i, td8Var);
        td8Var.N(0);
        return b;
    }

    public abstract boolean c(td8 td8Var, long j, m7b m7bVar);

    public void d(boolean z) {
        if (z) {
            this.j = new m7b((byte) 2, false);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}

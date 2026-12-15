// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class pmb {
    public wbc b;
    public bb4 c;
    public qz7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final oz7 a = new oz7();
    public oq4 j = new oq4((byte) 28);

    public void a(long j) {
        this.g = j;
    }

    public long b(p68 p68Var) {
        byte[] bArr = p68Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            p68Var.O(4);
            p68Var.I();
        }
        int b = mwe.b(i, p68Var);
        p68Var.N(0);
        return b;
    }

    public abstract boolean c(p68 p68Var, long j, oq4 oq4Var);

    public void d(boolean z) {
        if (z) {
            this.j = new oq4((byte) 28);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}

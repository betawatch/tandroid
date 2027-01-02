// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class cab {
    public p8f b;
    public g84 c;
    public tu7 d;
    public long e;
    public long f;
    public long g;
    public byte h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final ru7 a = new ru7();
    public lq8 j = new lq8((byte) 14);

    public void a(long j) {
        this.g = j;
    }

    public long b(r18 r18Var) {
        byte[] bArr = r18Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            r18Var.O(4);
            r18Var.I();
        }
        int b = cxh.b(i, r18Var);
        r18Var.N(0);
        return b;
    }

    public abstract boolean c(r18 r18Var, long j, lq8 lq8Var);

    public void d(boolean z) {
        if (z) {
            this.j = new lq8((byte) 14);
            this.f = 0L;
            this.h = (byte) 0;
        } else {
            this.h = (byte) 1;
        }
        this.e = -1L;
        this.g = 0L;
    }
}

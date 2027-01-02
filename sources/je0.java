// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class je0 implements qy9 {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public je0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        sy9 sy9Var = j2 == 0 ? sy9.c : new sy9(0L, j2);
        this.c = new py9(sy9Var, sy9Var);
    }

    @Override // qy9
    public final boolean d() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // qy9
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override // qy9
    public final py9 f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                le0 le0Var = (le0) obj;
                py9 b2 = le0Var.i[0].b(j);
                while (true) {
                    hh2[] hh2VarArr = le0Var.i;
                    if (i >= hh2VarArr.length) {
                        return b2;
                    }
                    py9 b3 = hh2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                tk4 tk4Var = (tk4) obj;
                tk4Var.k.getClass();
                cu3 cu3Var = tk4Var.k;
                long[] jArr = (long[]) cu3Var.b;
                long[] jArr2 = (long[]) cu3Var.c;
                int f = ojf.f(jArr, ojf.k((tk4Var.e * j) / 1000000, 0L, tk4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = tk4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                sy9 sy9Var = new sy9(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new py9(sy9Var, sy9Var);
                }
                int i3 = f + 1;
                return new py9(sy9Var, new sy9((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (py9) obj;
        }
    }

    @Override // qy9
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((tk4) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public je0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ je0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}

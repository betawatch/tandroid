// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ke0 implements a3a {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public ke0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        c3a c3aVar = j2 == 0 ? c3a.c : new c3a(0L, j2);
        this.c = new z2a(c3aVar, c3aVar);
    }

    @Override // a3a
    public final boolean d() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // a3a
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override // a3a
    public final z2a f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                me0 me0Var = (me0) obj;
                z2a b2 = me0Var.i[0].b(j);
                while (true) {
                    di2[] di2VarArr = me0Var.i;
                    if (i >= di2VarArr.length) {
                        return b2;
                    }
                    z2a b3 = di2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                mm4 mm4Var = (mm4) obj;
                mm4Var.k.getClass();
                nw3 nw3Var = mm4Var.k;
                long[] jArr = (long[]) nw3Var.b;
                long[] jArr2 = (long[]) nw3Var.c;
                int f = pjf.f(jArr, pjf.k((mm4Var.e * j) / 1000000, 0L, mm4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = mm4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                c3a c3aVar = new c3a(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new z2a(c3aVar, c3aVar);
                }
                int i3 = f + 1;
                return new z2a(c3aVar, new c3a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (z2a) obj;
        }
    }

    @Override // a3a
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((mm4) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ke0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ ke0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}

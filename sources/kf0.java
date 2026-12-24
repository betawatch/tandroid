// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class kf0 implements iha {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public kf0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        kha khaVar = j2 == 0 ? kha.c : new kha(0L, j2);
        this.c = new hha(khaVar, khaVar);
    }

    @Override // iha
    public final boolean c() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // iha
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override // iha
    public final hha f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                mf0 mf0Var = (mf0) obj;
                hha b2 = mf0Var.i[0].b(j);
                while (true) {
                    km2[] km2VarArr = mf0Var.i;
                    if (i >= km2VarArr.length) {
                        return b2;
                    }
                    hha b3 = km2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                dt4 dt4Var = (dt4) obj;
                dt4Var.k.getClass();
                ct4 ct4Var = dt4Var.k;
                long[] jArr = (long[]) ct4Var.b;
                long[] jArr2 = (long[]) ct4Var.c;
                int f = ayc.f(jArr, ayc.k((dt4Var.e * j) / 1000000, 0L, dt4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = dt4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                kha khaVar = new kha(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new hha(khaVar, khaVar);
                }
                int i3 = f + 1;
                return new hha(khaVar, new kha((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (hha) obj;
        }
    }

    @Override // iha
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((dt4) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kf0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ kf0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}

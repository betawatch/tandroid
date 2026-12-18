// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class hs5 implements Comparable {
    public final String a;
    public final gs5 b;
    public final long c;
    public final int d;
    public final long e;
    public final vw3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public hs5(String str, gs5 gs5Var, long j, int i, long j2, vw3 vw3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = gs5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = vw3Var;
        this.h = str2;
        this.n = str3;
        this.r = j3;
        this.s = j4;
        this.w = z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long longValue = l.longValue();
        long j = this.e;
        if (j > longValue) {
            return 1;
        }
        return j < l.longValue() ? -1 : 0;
    }
}

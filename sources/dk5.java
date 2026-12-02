// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class dk5 implements Comparable {
    public final String a;
    public final ck5 b;
    public final long c;
    public final int d;
    public final long e;
    public final os3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public dk5(String str, ck5 ck5Var, long j, int i, long j2, os3 os3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = ck5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = os3Var;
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

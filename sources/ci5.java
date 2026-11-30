// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ci5 implements Comparable {
    public final String a;
    public final bi5 b;
    public final long c;
    public final int d;
    public final long e;
    public final rr3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public ci5(String str, bi5 bi5Var, long j, int i, long j2, rr3 rr3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = bi5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = rr3Var;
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

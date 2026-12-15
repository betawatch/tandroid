// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class mn5 implements Comparable {
    public final String a;
    public final ln5 b;
    public final long c;
    public final int d;
    public final long e;
    public final gu3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public mn5(String str, ln5 ln5Var, long j, int i, long j2, gu3 gu3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = ln5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = gu3Var;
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

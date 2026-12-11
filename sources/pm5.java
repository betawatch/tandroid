// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class pm5 implements Comparable {
    public final String a;
    public final om5 b;
    public final long c;
    public final int d;
    public final long e;
    public final qt3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public pm5(String str, om5 om5Var, long j, int i, long j2, qt3 qt3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = om5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = qt3Var;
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

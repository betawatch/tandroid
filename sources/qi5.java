// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class qi5 implements Comparable {
    public final String a;
    public final pi5 b;
    public final long c;
    public final int d;
    public final long e;
    public final xr3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public qi5(String str, pi5 pi5Var, long j, int i, long j2, xr3 xr3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = pi5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = xr3Var;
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

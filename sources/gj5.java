// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class gj5 implements Comparable {
    public final String a;
    public final fj5 b;
    public final long c;
    public final int d;
    public final long e;
    public final ur3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public gj5(String str, fj5 fj5Var, long j, int i, long j2, ur3 ur3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = fj5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = ur3Var;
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

// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class dt5 implements Comparable {
    public final String a;
    public final ct5 b;
    public final long c;
    public final int d;
    public final long e;
    public final wx3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public dt5(String str, ct5 ct5Var, long j, int i, long j2, wx3 wx3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = ct5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = wx3Var;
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

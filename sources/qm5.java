// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class qm5 implements Comparable {
    public final String a;
    public final pm5 b;
    public final long c;
    public final int d;
    public final long e;
    public final st3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public qm5(String str, pm5 pm5Var, long j, int i, long j2, st3 st3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = pm5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = st3Var;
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

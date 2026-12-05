// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class gl5 implements Comparable {
    public final String a;
    public final fl5 b;
    public final long c;
    public final int d;
    public final long e;
    public final kt3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public gl5(String str, fl5 fl5Var, long j, int i, long j2, kt3 kt3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = fl5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = kt3Var;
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

// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class p2c {
    public final String c;
    public int d;
    public final /* synthetic */ q2c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public p2c(q2c q2cVar, String str) {
        this.e = q2cVar;
        this.c = str;
        q2cVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : a37.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class myb {
    public final String c;
    public int d;
    public final /* synthetic */ nyb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public myb(nyb nybVar, String str) {
        this.e = nybVar;
        this.c = str;
        nybVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : my6.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

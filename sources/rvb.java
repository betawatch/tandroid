// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class rvb {
    public final String c;
    public int d;
    public final /* synthetic */ svb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public rvb(svb svbVar, String str) {
        this.e = svbVar;
        this.c = str;
        svbVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : ow6.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

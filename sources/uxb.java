// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class uxb {
    public final String c;
    public int d;
    public final /* synthetic */ vxb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public uxb(vxb vxbVar, String str) {
        this.e = vxbVar;
        this.c = str;
        vxbVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : rw6.q(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

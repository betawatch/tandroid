// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class fvb {
    public final String c;
    public int d;
    public final /* synthetic */ gvb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public fvb(gvb gvbVar, String str) {
        this.e = gvbVar;
        this.c = str;
        gvbVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : uv6.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

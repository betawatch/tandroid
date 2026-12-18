// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class kbc {
    public final String c;
    public int d;
    public final /* synthetic */ lbc e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public kbc(lbc lbcVar, String str) {
        this.e = lbcVar;
        this.c = str;
        lbcVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : ny6.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class pdc {
    public final String c;
    public int d;
    public final /* synthetic */ qdc e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public pdc(qdc qdcVar, String str) {
        this.e = qdcVar;
        this.c = str;
        qdcVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : yz6.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

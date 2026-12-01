// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class sxb {
    public final String c;
    public int d;
    public final /* synthetic */ txb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public sxb(txb txbVar, String str) {
        this.e = txbVar;
        this.c = str;
        txbVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : sw6.q(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

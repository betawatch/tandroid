// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class gvd {
    public final String c;
    public int d;
    public final /* synthetic */ hvd e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public gvd(hvd hvdVar, String str) {
        this.e = hvdVar;
        this.c = str;
        hvdVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : cz6.q(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

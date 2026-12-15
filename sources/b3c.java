// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class b3c {
    public final String c;
    public int d;
    public final /* synthetic */ c3c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public b3c(c3c c3cVar, String str) {
        this.e = c3cVar;
        this.c = str;
        c3cVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : g37.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class r5c {
    public final String c;
    public int d;
    public final /* synthetic */ s5c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public r5c(s5c s5cVar, String str) {
        this.e = s5cVar;
        this.c = str;
        s5cVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : j47.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

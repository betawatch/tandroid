// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class twd {
    public final String c;
    public int d;
    public final /* synthetic */ uwd e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public twd(uwd uwdVar, String str) {
        this.e = uwdVar;
        this.c = str;
        uwdVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : qz6.q(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

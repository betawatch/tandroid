// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class c0c {
    public final String c;
    public int d;
    public final /* synthetic */ d0c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public c0c(d0c d0cVar, String str) {
        this.e = d0cVar;
        this.c = str;
        d0cVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : wx6.q(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

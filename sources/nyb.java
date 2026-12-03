// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class nyb {
    public final String c;
    public int d;
    public final /* synthetic */ oyb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public nyb(oyb oybVar, String str) {
        this.e = oybVar;
        this.c = str;
        oybVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : ny6.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

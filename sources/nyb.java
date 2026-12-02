// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

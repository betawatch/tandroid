// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class fcc {
    public final String c;
    public int d;
    public final /* synthetic */ gcc e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public fcc(gcc gccVar, String str) {
        this.e = gccVar;
        this.c = str;
        gccVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : jz6.q(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

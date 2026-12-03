// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class myb {
    public final String c;
    public int d;
    public final /* synthetic */ nyb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public myb(nyb nybVar, String str) {
        this.e = nybVar;
        this.c = str;
        nybVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : x07.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class d1c {
    public final String c;
    public int d;
    public final /* synthetic */ e1c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public d1c(e1c e1cVar, String str) {
        this.e = e1cVar;
        this.c = str;
        e1cVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : j07.p(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

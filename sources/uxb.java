// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class uxb {
    public final String c;
    public int d;
    public final /* synthetic */ vxb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public uxb(vxb vxbVar, String str) {
        this.e = vxbVar;
        this.c = str;
        vxbVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : rw6.q(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

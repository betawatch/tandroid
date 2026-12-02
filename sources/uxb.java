// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

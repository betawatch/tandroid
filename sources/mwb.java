// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class mwb {
    public final String c;
    public int d;
    public final /* synthetic */ nwb e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public mwb(nwb nwbVar, String str) {
        this.e = nwbVar;
        this.c = str;
        nwbVar.a++;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        sb.append(this.b < 0 ? "not done" : uv6.q(new StringBuilder(), this.b - this.a, "ms"));
        return sb.toString();
    }
}

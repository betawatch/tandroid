// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class c01 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public c01(long j, int i, int i2) {
        this.c = j;
        this.b = i;
        this.d = i2;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("part{");
                sb.append(this.c);
                sb.append(", ch=");
                sb.append(this.b);
                sb.append(", q=");
                return nm9.k(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c01() {
    }
}

// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class o01 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public o01(long j, int i, int i2) {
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
                return cn9.l(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ o01() {
    }
}

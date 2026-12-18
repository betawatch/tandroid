// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class p11 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public p11(long j, int i, int i2) {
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
                return cyb.h(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ p11() {
    }
}

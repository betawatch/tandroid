// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

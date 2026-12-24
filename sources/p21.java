// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p21 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public p21(long j, int i, int i2) {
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
                return xyb.i(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ p21() {
    }
}

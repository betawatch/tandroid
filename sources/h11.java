// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h11 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public h11(long j, int i, int i2) {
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
                return emb.k(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h11() {
    }
}

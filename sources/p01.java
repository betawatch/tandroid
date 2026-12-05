// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p01 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public p01(long j, int i, int i2) {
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
                return io9.k(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ p01() {
    }
}

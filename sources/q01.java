// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q01 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public q01(long j, int i, int i2) {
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
                return mk9.l(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ q01() {
    }
}

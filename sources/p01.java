// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                return ep9.k(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ p01() {
    }
}

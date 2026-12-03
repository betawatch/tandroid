// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                return dn9.l(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ o01() {
    }
}

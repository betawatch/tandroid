// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n21 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public n21(long j, int i, int i2) {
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
                return bxb.j(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ n21() {
    }
}

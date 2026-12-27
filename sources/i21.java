// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i21 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public i21(long j, int i, int i2) {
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
                return uwb.j(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ i21() {
    }
}

// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rz0 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public rz0(long j, int i, int i2) {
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
                return ck9.l(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ rz0() {
    }
}

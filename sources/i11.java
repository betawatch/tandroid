// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i11 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public i11(long j, int i, int i2) {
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
                return mob.k(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ i11() {
    }
}

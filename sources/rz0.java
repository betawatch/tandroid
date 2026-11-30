// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                return jl9.k(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ rz0() {
    }
}

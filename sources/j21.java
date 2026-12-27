// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class j21 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public j21(long j, int i, int i2) {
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
                return ayb.j(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j21() {
    }
}

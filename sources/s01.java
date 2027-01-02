// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s01 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public long c;
    public int d;

    public s01(long j, int i, int i2) {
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
                return dja.k(sb, this.d, "}");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ s01() {
    }
}

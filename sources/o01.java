// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ps8 extends bua {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public ps8(long j, long j2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = j;
                this.c = j2;
                break;
            default:
                this.b = j2;
                this.c = j;
                break;
        }
    }

    public static long d(long j, n28 n28Var) {
        long A = n28Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | n28Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // bua
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return rw6.q(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return rw6.q(sb2, this.c, " }");
        }
    }
}

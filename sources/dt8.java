// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dt8 extends tua {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public dt8(long j, long j2, byte b) {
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

    public static long d(long j, c38 c38Var) {
        long A = c38Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | c38Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // tua
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return my6.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return my6.p(sb2, this.c, " }");
        }
    }
}

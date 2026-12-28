// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hw8 extends dxa {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public hw8(long j, long j2, byte b) {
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

    public static long d(long j, z68 z68Var) {
        long A = z68Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | z68Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // dxa
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return ss6.r(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return ss6.r(sb2, this.c, " }");
        }
    }
}

// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class os8 extends aua {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public os8(long j, long j2, byte b) {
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

    public static long d(long j, m28 m28Var) {
        long A = m28Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | m28Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // aua
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return sw6.q(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return sw6.q(sb2, this.c, " }");
        }
    }
}

// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rw8 extends rya {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public rw8(long j, long j2, byte b) {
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

    public static long d(long j, s68 s68Var) {
        long A = s68Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | s68Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // rya
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return d37.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return d37.p(sb2, this.c, " }");
        }
    }
}

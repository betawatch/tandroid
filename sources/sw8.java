// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class sw8 extends sya {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public sw8(long j, long j2, byte b) {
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

    public static long d(long j, t68 t68Var) {
        long A = t68Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | t68Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // sya
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return e37.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return e37.p(sb2, this.c, " }");
        }
    }
}

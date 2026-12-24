// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class a59 extends m8b {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public a59(long j, long j2, byte b) {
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

    public static long d(long j, ye8 ye8Var) {
        long A = ye8Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | ye8Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // m8b
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return yz6.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return yz6.p(sb2, this.c, " }");
        }
    }
}

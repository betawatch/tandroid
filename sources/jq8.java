// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jq8 extends xra {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public jq8(long j, long j2, byte b) {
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

    public static long d(long j, n08 n08Var) {
        long A = n08Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | n08Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // xra
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return ow6.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return ow6.p(sb2, this.c, " }");
        }
    }
}

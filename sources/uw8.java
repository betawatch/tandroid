// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class uw8 extends uya {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public uw8(long j, long j2, byte b) {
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

    public static long d(long j, v68 v68Var) {
        long A = v68Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | v68Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // uya
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return g37.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return g37.p(sb2, this.c, " }");
        }
    }
}

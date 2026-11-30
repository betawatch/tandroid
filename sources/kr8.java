// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kr8 extends wsa {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public kr8(long j, long j2, byte b) {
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

    public static long d(long j, i18 i18Var) {
        long A = i18Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | i18Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // wsa
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return uv6.q(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return uv6.q(sb2, this.c, " }");
        }
    }
}

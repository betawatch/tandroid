// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class et8 extends uua {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public et8(long j, long j2, byte b) {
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

    public static long d(long j, d38 d38Var) {
        long A = d38Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | d38Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // uua
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return ny6.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return ny6.p(sb2, this.c, " }");
        }
    }
}

// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pv8 extends fxa {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public pv8(long j, long j2, byte b) {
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

    public static long d(long j, o58 o58Var) {
        long A = o58Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | o58Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // fxa
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return xz6.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return xz6.p(sb2, this.c, " }");
        }
    }
}

// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class n39 extends q6b {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public n39(long j, long j2, byte b) {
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

    public static long d(long j, jd8 jd8Var) {
        long A = jd8Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | jd8Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // q6b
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

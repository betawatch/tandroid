// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ow8 extends oya {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public ow8(long j, long j2, byte b) {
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

    public static long d(long j, p68 p68Var) {
        long A = p68Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | p68Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // oya
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return a37.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return a37.p(sb2, this.c, " }");
        }
    }
}

// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tu8 extends pwa {
    public final /* synthetic */ byte a;
    public final long b;
    public final long c;

    public tu8(long j, long j2, byte b) {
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

    public static long d(long j, r48 r48Var) {
        long A = r48Var.A();
        if ((128 & A) != 0) {
            return ((((A & 1) << 32) | r48Var.C()) + j) & 8589934591L;
        }
        return -9223372036854775807L;
    }

    @Override // pwa
    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
                sb.append(this.b);
                sb.append(", identifier= ");
                return ez6.p(sb, this.c, " }");
            default:
                StringBuilder sb2 = new StringBuilder("SCTE-35 TimeSignalCommand { ptsTime=");
                sb2.append(this.b);
                sb2.append(", playbackPositionUs= ");
                return ez6.p(sb2, this.c, " }");
        }
    }
}

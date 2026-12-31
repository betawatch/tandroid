// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ena implements jmf {
    public final long[] a = new long[8];
    public final long[] b = new long[8];
    public int c;
    public int d;

    @Override // jmf
    public final void a(long j, long j2, qq4 qq4Var, MediaFormat mediaFormat) {
        if (j2 == -9223372036854775807L) {
            return;
        }
        synchronized (this) {
            long[] jArr = this.a;
            int i = this.c;
            jArr[i] = j2;
            this.b[i] = j;
            this.c = (i + 1) % 8;
            this.d = Math.min(this.d + 1, 8);
        }
    }
}

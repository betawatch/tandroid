// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dsa implements kaf {
    public final long[] a = new long[8];
    public final long[] b = new long[8];
    public int c;
    public int d;

    @Override // kaf
    public final void a(long j, long j2, dt4 dt4Var, MediaFormat mediaFormat) {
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

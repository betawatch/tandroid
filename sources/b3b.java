// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class b3b implements zje {
    public final long[] a = new long[8];
    public final long[] b = new long[8];
    public int c;
    public int d;

    @Override // zje
    public final void a(long j, long j2, cx4 cx4Var, MediaFormat mediaFormat) {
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

// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class c2b implements kie {
    public final long[] a = new long[8];
    public final long[] b = new long[8];
    public int c;
    public int d;

    @Override // kie
    public final void a(long j, long j2, bx4 bx4Var, MediaFormat mediaFormat) {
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

// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fm0 extends z10 {
    public final long b;
    public int c;

    public fm0(long j) {
        this.b = j;
    }

    @Override // z10
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        cq4.i("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // z10
    public final boolean c() {
        return this.c > 0;
    }

    @Override // z10
    public final void d() {
        this.c = 0;
    }

    @Override // z10
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

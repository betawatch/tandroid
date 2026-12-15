// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pl0 extends p10 {
    public final long b;
    public int c;

    public pl0(long j) {
        this.b = j;
    }

    @Override // p10
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        km4.j("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // p10
    public final boolean c() {
        return this.c > 0;
    }

    @Override // p10
    public final void d() {
        this.c = 0;
    }

    @Override // p10
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        lm4.j("Audio input has no remaining value.");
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

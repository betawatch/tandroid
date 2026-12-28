// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gm0 extends i20 {
    public final long b;
    public int c;

    public gm0(long j) {
        this.b = j;
    }

    @Override // i20
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        fn4.g("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // i20
    public final boolean c() {
        return this.c > 0;
    }

    @Override // i20
    public final void d() {
        this.c = 0;
    }

    @Override // i20
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

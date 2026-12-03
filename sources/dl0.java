// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class dl0 extends g10 {
    public final long b;
    public int c;

    public dl0(long j) {
        this.b = j;
    }

    @Override // g10
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        el4.i("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // g10
    public final boolean c() {
        return this.c > 0;
    }

    @Override // g10
    public final void d() {
        this.c = 0;
    }

    @Override // g10
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

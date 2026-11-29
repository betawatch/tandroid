// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class fl0 extends h10 {
    public final long b;
    public int c;

    public fl0(long j) {
        this.b = j;
    }

    @Override // h10
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        qj4.k("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // h10
    public final boolean c() {
        return this.c > 0;
    }

    @Override // h10
    public final void d() {
        this.c = 0;
    }

    @Override // h10
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

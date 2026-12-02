// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class cl0 extends f10 {
    public final long b;
    public int c;

    public cl0(long j) {
        this.b = j;
    }

    @Override // f10
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        el4.i("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // f10
    public final boolean c() {
        return this.c > 0;
    }

    @Override // f10
    public final void d() {
        this.c = 0;
    }

    @Override // f10
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        dl4.i("Audio input has no remaining value.");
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

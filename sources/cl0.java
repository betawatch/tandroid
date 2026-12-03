// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

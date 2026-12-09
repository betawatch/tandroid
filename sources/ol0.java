// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ol0 extends q10 {
    public final long b;
    public int c;

    public ol0(long j) {
        this.b = j;
    }

    @Override // q10
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        ul4.j("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // q10
    public final boolean c() {
        return this.c > 0;
    }

    @Override // q10
    public final void d() {
        this.c = 0;
    }

    @Override // q10
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

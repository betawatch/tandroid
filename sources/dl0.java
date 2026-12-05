// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        ol4.i("Audio input has no remaining value.");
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

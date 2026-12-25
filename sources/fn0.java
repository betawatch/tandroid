// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fn0 extends z20 {
    public final long b;
    public int c;

    public fn0(long j) {
        this.b = j;
    }

    @Override // z20
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        hr4.g("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // z20
    public final boolean c() {
        return this.c > 0;
    }

    @Override // z20
    public final void d() {
        this.c = 0;
    }

    @Override // z20
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

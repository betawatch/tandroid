// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class am0 extends d20 {
    public final long b;
    public int c;

    public am0(long j) {
        this.b = j;
    }

    @Override // d20
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        tk4.h("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // d20
    public final boolean c() {
        return this.c > 0;
    }

    @Override // d20
    public final void d() {
        this.c = 0;
    }

    @Override // d20
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

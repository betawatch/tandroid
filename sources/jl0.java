// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jl0 extends l10 {
    public final long b;
    public int c;

    public jl0(long j) {
        this.b = j;
    }

    @Override // l10
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        ql4.i("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // l10
    public final boolean c() {
        return this.c > 0;
    }

    @Override // l10
    public final void d() {
        this.c = 0;
    }

    @Override // l10
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

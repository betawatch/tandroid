// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ol0 extends p10 {
    public final long b;
    public int c;

    public ol0(long j) {
        this.b = j;
    }

    @Override // p10
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        nm4.j("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // p10
    public final boolean c() {
        return this.c > 0;
    }

    @Override // p10
    public final void d() {
        this.c = 0;
    }

    @Override // p10
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fk0 extends h00 {
    public final long b;
    public int c;

    public fk0(long j) {
        this.b = j;
    }

    @Override // h00
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        oj4.i("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // h00
    public final boolean c() {
        return this.c > 0;
    }

    @Override // h00
    public final void d() {
        this.c = 0;
    }

    @Override // h00
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gn0 extends z20 {
    public final long b;
    public int c;

    public gn0(long j) {
        this.b = j;
    }

    @Override // z20
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        jr4.h("Audio input has no remaining value.");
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

// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gm0 extends i20 {
    public final long b;
    public int c;

    public gm0(long j) {
        this.b = j;
    }

    @Override // i20
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        gn4.h("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // i20
    public final boolean c() {
        return this.c > 0;
    }

    @Override // i20
    public final void d() {
        this.c = 0;
    }

    @Override // i20
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

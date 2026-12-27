// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cn0 extends x20 {
    public final long b;
    public int c;

    public cn0(long j) {
        this.b = j;
    }

    @Override // x20
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        zq4.h("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // x20
    public final boolean c() {
        return this.c > 0;
    }

    @Override // x20
    public final void d() {
        this.c = 0;
    }

    @Override // x20
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

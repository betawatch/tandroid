// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        uj4.l("Audio input has no remaining value.");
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

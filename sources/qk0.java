// default package

import org.telegram.messenger.video.AudioConversions;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class qk0 extends s00 {
    public final long b;
    public int c;

    public qk0(long j) {
        this.b = j;
    }

    @Override // s00
    public final short a() {
        if (c()) {
            this.c--;
            return (short) 0;
        }
        kk4.i("Audio input has no remaining value.");
        return (short) 0;
    }

    @Override // s00
    public final boolean c() {
        return this.c > 0;
    }

    @Override // s00
    public final void d() {
        this.c = 0;
    }

    @Override // s00
    public final void e(int i, int i2) {
        this.c = AudioConversions.usToShorts(this.b, i, i2);
    }
}

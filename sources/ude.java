// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ude extends yde {
    public int d;

    @Override // yde
    public final int a(gee geeVar, aee aeeVar, tde tdeVar, int i, boolean z) {
        return Math.max(0, this.a - tdeVar.a(aeeVar, i));
    }

    @Override // yde
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // yde
    public final void c() {
        super.c();
        this.d = TLObject.FLAG_31;
    }

    @Override // yde
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}

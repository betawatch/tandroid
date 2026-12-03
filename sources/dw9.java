// default package

import android.view.Surface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dw9 implements ax9 {
    public final /* synthetic */ ow9 a;

    public dw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override // ax9
    public final void a(int i, int i2) {
        pl.e3(new vt(this, i / i2, (byte) 4));
    }

    @Override // ax9
    public final boolean b() {
        return true;
    }

    @Override // ax9
    public final Surface getSurface() {
        return this.a.r0;
    }
}

// default package

import android.view.Surface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cz9 implements vz9 {
    public final /* synthetic */ kz9 a;

    public cz9(kz9 kz9Var) {
        this.a = kz9Var;
    }

    @Override // vz9
    public final void a(int i, int i2) {
        nm.h3(new su(this, i / i2, (byte) 5));
    }

    @Override // vz9
    public final boolean b() {
        return true;
    }

    @Override // vz9
    public final Surface getSurface() {
        return this.a.u0;
    }
}

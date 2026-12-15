// default package

import android.view.Surface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class oz9 implements k0a {
    public final /* synthetic */ zz9 a;

    public oz9(zz9 zz9Var) {
        this.a = zz9Var;
    }

    @Override // k0a
    public final void a(int i, int i2) {
        bm.f3(new gu(this, i / i2, (byte) 4));
    }

    @Override // k0a
    public final boolean b() {
        return true;
    }

    @Override // k0a
    public final Surface getSurface() {
        return this.a.r0;
    }
}

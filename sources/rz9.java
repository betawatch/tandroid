// default package

import android.view.Surface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rz9 implements n0a {
    public final /* synthetic */ c0a a;

    public rz9(c0a c0aVar) {
        this.a = c0aVar;
    }

    @Override // n0a
    public final void a(int i, int i2) {
        bm.f3(new gu(this, i / i2, (byte) 4));
    }

    @Override // n0a
    public final boolean b() {
        return true;
    }

    @Override // n0a
    public final Surface getSurface() {
        return this.a.r0;
    }
}

// default package

import android.view.Surface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uz9 implements q0a {
    public final /* synthetic */ f0a a;

    public uz9(f0a f0aVar) {
        this.a = f0aVar;
    }

    @Override // q0a
    public final void a(int i, int i2) {
        bm.f3(new gu(this, i / i2, (byte) 4));
    }

    @Override // q0a
    public final boolean b() {
        return true;
    }

    @Override // q0a
    public final Surface getSurface() {
        return this.a.r0;
    }
}

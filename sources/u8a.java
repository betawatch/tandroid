// default package

import android.view.Surface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u8a implements r9a {
    public final /* synthetic */ f9a a;

    public u8a(f9a f9aVar) {
        this.a = f9aVar;
    }

    @Override // r9a
    public final void a(int i, int i2) {
        cn.g3(new iv(this, i / i2, (byte) 5));
    }

    @Override // r9a
    public final boolean b() {
        return true;
    }

    @Override // r9a
    public final Surface getSurface() {
        return this.a.u0;
    }
}

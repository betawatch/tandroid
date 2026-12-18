// default package

import android.view.Surface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g7a implements c8a {
    public final /* synthetic */ r7a a;

    public g7a(r7a r7aVar) {
        this.a = r7aVar;
    }

    @Override // c8a
    public final void a(int i, int i2) {
        cm.f3(new iu(this, i / i2, (byte) 5));
    }

    @Override // c8a
    public final boolean b() {
        return true;
    }

    @Override // c8a
    public final Surface getSurface() {
        return this.a.u0;
    }
}

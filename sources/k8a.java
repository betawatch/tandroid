// default package

import android.view.Surface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class k8a implements r9a {
    public final l8a a;
    public final r9a b;

    public k8a(l8a l8aVar, r9a r9aVar) {
        this.a = l8aVar;
        this.b = r9aVar;
    }

    @Override // r9a
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            cn.g3(new hy9(this, (byte) 14));
        }
        this.b.a(i, i2);
    }

    @Override // r9a
    public final boolean b() {
        return this.b.b();
    }

    @Override // r9a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

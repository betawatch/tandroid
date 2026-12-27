// default package

import android.view.Surface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class d8a implements k9a {
    public final e8a a;
    public final k9a b;

    public d8a(e8a e8aVar, k9a k9aVar) {
        this.a = e8aVar;
        this.b = k9aVar;
    }

    @Override // k9a
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            an.h3(new ay9(this, (byte) 14));
        }
        this.b.a(i, i2);
    }

    @Override // k9a
    public final boolean b() {
        return this.b.b();
    }

    @Override // k9a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

// default package

import android.view.Surface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class e7a implements l8a {
    public final f7a a;
    public final l8a b;

    public e7a(f7a f7aVar, l8a l8aVar) {
        this.a = f7aVar;
        this.b = l8aVar;
    }

    @Override // l8a
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            an.h3(new bx9(this, (byte) 14));
        }
        this.b.a(i, i2);
    }

    @Override // l8a
    public final boolean b() {
        return this.b.b();
    }

    @Override // l8a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

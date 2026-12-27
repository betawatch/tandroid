// default package

import android.view.Surface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o7a implements l8a {
    public final /* synthetic */ z7a a;

    public o7a(z7a z7aVar) {
        this.a = z7aVar;
    }

    @Override // l8a
    public final void a(int i, int i2) {
        an.h3(new gv(this, i / i2, (byte) 5));
    }

    @Override // l8a
    public final boolean b() {
        return true;
    }

    @Override // l8a
    public final Surface getSurface() {
        return this.a.u0;
    }
}

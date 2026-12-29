// default package

import android.view.Surface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v0a implements o1a {
    public final /* synthetic */ d1a a;

    public v0a(d1a d1aVar) {
        this.a = d1aVar;
    }

    @Override // o1a
    public final void a(int i, int i2) {
        nm.h3(new su(this, i / i2, (byte) 5));
    }

    @Override // o1a
    public final boolean b() {
        return true;
    }

    @Override // o1a
    public final Surface getSurface() {
        return this.a.u0;
    }
}

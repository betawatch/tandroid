// default package

import android.view.Surface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class l0a implements o1a {
    public final m0a a;
    public final o1a b;

    public l0a(m0a m0aVar, o1a o1aVar) {
        this.a = m0aVar;
        this.b = o1aVar;
    }

    @Override // o1a
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            nm.h3(new um9(this, (byte) 19));
        }
        this.b.a(i, i2);
    }

    @Override // o1a
    public final boolean b() {
        return this.b.b();
    }

    @Override // o1a
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

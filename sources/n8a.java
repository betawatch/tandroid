// default package

import android.view.Surface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n8a implements k9a {
    public final /* synthetic */ y8a a;

    public n8a(y8a y8aVar) {
        this.a = y8aVar;
    }

    @Override // k9a
    public final void a(int i, int i2) {
        an.h3(new gv(this, i / i2, (byte) 5));
    }

    @Override // k9a
    public final boolean b() {
        return true;
    }

    @Override // k9a
    public final Surface getSurface() {
        return this.a.u0;
    }
}

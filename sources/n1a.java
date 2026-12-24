// default package

import android.view.Surface;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class n1a implements j2a {
    public final /* synthetic */ y1a a;

    public n1a(y1a y1aVar) {
        this.a = y1aVar;
    }

    @Override // j2a
    public final void a(int i, int i2) {
        bm.g3(new gu(this, i / i2, (byte) 4));
    }

    @Override // j2a
    public final boolean b() {
        return true;
    }

    @Override // j2a
    public final Surface getSurface() {
        return this.a.r0;
    }
}

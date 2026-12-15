// default package

import android.view.Surface;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sz9 implements o0a {
    public final /* synthetic */ d0a a;

    public sz9(d0a d0aVar) {
        this.a = d0aVar;
    }

    @Override // o0a
    public final void a(int i, int i2) {
        bm.f3(new gu(this, i / i2, (byte) 4));
    }

    @Override // o0a
    public final boolean b() {
        return true;
    }

    @Override // o0a
    public final Surface getSurface() {
        return this.a.r0;
    }
}

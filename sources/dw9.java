// default package

import android.view.Surface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dw9 implements ax9 {
    public final /* synthetic */ ow9 a;

    public dw9(ow9 ow9Var) {
        this.a = ow9Var;
    }

    @Override // ax9
    public final void a(int i, int i2) {
        ol.d3(new ut(this, i / i2, (byte) 4));
    }

    @Override // ax9
    public final boolean b() {
        return true;
    }

    @Override // ax9
    public final Surface getSurface() {
        return this.a.r0;
    }
}

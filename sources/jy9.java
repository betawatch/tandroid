// default package

import android.view.Surface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jy9 implements fz9 {
    public final /* synthetic */ uy9 a;

    public jy9(uy9 uy9Var) {
        this.a = uy9Var;
    }

    @Override // fz9
    public final void a(int i, int i2) {
        am.f3(new fu(this, i / i2, (byte) 4));
    }

    @Override // fz9
    public final boolean b() {
        return true;
    }

    @Override // fz9
    public final Surface getSurface() {
        return this.a.r0;
    }
}

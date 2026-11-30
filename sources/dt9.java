// default package

import android.view.Surface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dt9 implements zt9 {
    public final /* synthetic */ ot9 a;

    public dt9(ot9 ot9Var) {
        this.a = ot9Var;
    }

    @Override // zt9
    public final void a(int i, int i2) {
        gl.d3(new ht(this, i / i2, (byte) 4));
    }

    @Override // zt9
    public final boolean b() {
        return true;
    }

    @Override // zt9
    public final Surface getSurface() {
        return this.a.r0;
    }
}

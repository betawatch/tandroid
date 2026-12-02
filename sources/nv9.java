// default package

import android.view.Surface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class nv9 implements lw9 {
    public final /* synthetic */ yv9 a;

    public nv9(yv9 yv9Var) {
        this.a = yv9Var;
    }

    @Override // lw9
    public final void a(int i, int i2) {
        gl.d3(new gt(this, i / i2, (byte) 4));
    }

    @Override // lw9
    public final boolean b() {
        return true;
    }

    @Override // lw9
    public final Surface getSurface() {
        return this.a.r0;
    }
}

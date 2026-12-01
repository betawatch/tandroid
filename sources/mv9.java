// default package

import android.view.Surface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mv9 implements kw9 {
    public final /* synthetic */ xv9 a;

    public mv9(xv9 xv9Var) {
        this.a = xv9Var;
    }

    @Override // kw9
    public final void a(int i, int i2) {
        gl.d3(new gt(this, i / i2, (byte) 4));
    }

    @Override // kw9
    public final boolean b() {
        return true;
    }

    @Override // kw9
    public final Surface getSurface() {
        return this.a.r0;
    }
}

// default package

import android.view.Surface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cw9 implements zw9 {
    public final /* synthetic */ nw9 a;

    public cw9(nw9 nw9Var) {
        this.a = nw9Var;
    }

    @Override // zw9
    public final void a(int i, int i2) {
        ol.d3(new ut(this, i / i2, (byte) 4));
    }

    @Override // zw9
    public final boolean b() {
        return true;
    }

    @Override // zw9
    public final Surface getSurface() {
        return this.a.r0;
    }
}

// default package

import android.view.Surface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class sv9 implements zw9 {
    public final tv9 a;
    public final zw9 b;

    public sv9(tv9 tv9Var, zw9 zw9Var) {
        this.a = tv9Var;
        this.b = zw9Var;
    }

    @Override // zw9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            ol.d3(new ta9(this, (byte) 25));
        }
        this.b.a(i, i2);
    }

    @Override // zw9
    public final boolean b() {
        return this.b.b();
    }

    @Override // zw9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

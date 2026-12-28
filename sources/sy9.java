// default package

import android.view.Surface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class sy9 implements vz9 {
    public final ty9 a;
    public final vz9 b;

    public sy9(ty9 ty9Var, vz9 vz9Var) {
        this.a = ty9Var;
        this.b = vz9Var;
    }

    @Override // vz9
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            nm.h3(new vm9(this, (byte) 17));
        }
        this.b.a(i, i2);
    }

    @Override // vz9
    public final boolean b() {
        return this.b.b();
    }

    @Override // vz9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

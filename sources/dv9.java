// default package

import android.view.Surface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class dv9 implements lw9 {
    public final ev9 a;
    public final lw9 b;

    public dv9(ev9 ev9Var, lw9 lw9Var) {
        this.a = ev9Var;
        this.b = lw9Var;
    }

    @Override // lw9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            gl.d3(new v89(this, (byte) 26));
        }
        this.b.a(i, i2);
    }

    @Override // lw9
    public final boolean b() {
        return this.b.b();
    }

    @Override // lw9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

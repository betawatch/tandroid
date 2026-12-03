// default package

import android.view.Surface;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class tv9 implements ax9 {
    public final uv9 a;
    public final ax9 b;

    public tv9(uv9 uv9Var, ax9 ax9Var) {
        this.a = uv9Var;
        this.b = ax9Var;
    }

    @Override // ax9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            pl.e3(new n99(this, (byte) 26));
        }
        this.b.a(i, i2);
    }

    @Override // ax9
    public final boolean b() {
        return this.b.b();
    }

    @Override // ax9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

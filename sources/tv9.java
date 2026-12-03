// default package

import android.view.Surface;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
            ol.d3(new ua9(this, (byte) 25));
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

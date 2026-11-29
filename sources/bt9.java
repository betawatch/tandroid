// default package

import android.view.Surface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class bt9 implements ju9 {
    public final ct9 a;
    public final ju9 b;

    public bt9(ct9 ct9Var, ju9 ju9Var) {
        this.a = ct9Var;
        this.b = ju9Var;
    }

    @Override // ju9
    public final void a(int i, int i2) {
        if (this.a.W != i || this.a.X != i2) {
            this.a.W = i;
            this.a.X = i2;
            hm.c3(new j89(this, (byte) 23));
        }
        this.b.a(i, i2);
    }

    @Override // ju9
    public final boolean b() {
        return this.b.b();
    }

    @Override // ju9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}

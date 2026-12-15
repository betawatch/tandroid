// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public abstract class kbd {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public kbd(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public abstract Canvas a();

    public abstract void b();

    public abstract void c(Canvas canvas, float f);

    public abstract void d();

    public boolean e() {
        return true;
    }

    public void f() {
    }
}

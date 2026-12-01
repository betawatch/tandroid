// default package

import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class dy3 {
    public byte a;
    public float b;
    public float c;
    public float d = 0.0f;
    public int e = 0;
    public final RectF f = new RectF();
    public final h51 g;
    public final lm h;

    public dy3(hy3 hy3Var) {
        this.g = new h51(hy3Var);
        this.h = new lm(350L, hy3Var, q53.h);
    }

    public abstract void a(Canvas canvas, float f, float f2);

    public void b(boolean z) {
    }
}

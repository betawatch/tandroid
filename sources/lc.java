// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class lc extends hc {
    public final yla n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new yla(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // s6d
    public final void H(Canvas canvas, g6d g6dVar) {
        d(g6dVar);
        c("shaderGradient", this.n, g6dVar.h, g6dVar.c, b(g6dVar));
        int alpha = Color.alpha(g6dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, g6dVar);
    }
}

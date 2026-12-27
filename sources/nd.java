// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nd extends jd {
    public final gua n;
    public int r;

    public nd(String str) {
        super(str);
        this.n = new gua(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        d(x0fVar);
        c("shaderGradient", this.n, x0fVar.h, x0fVar.c, b(x0fVar));
        int alpha = Color.alpha(x0fVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, x0fVar);
    }
}

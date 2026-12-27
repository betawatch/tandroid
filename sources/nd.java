// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class nd extends jd {
    public final gva n;
    public int r;

    public nd(String str) {
        super(str);
        this.n = new gva(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // y2f
    public final void j0(Canvas canvas, m2f m2fVar) {
        d(m2fVar);
        c("shaderGradient", this.n, m2fVar.h, m2fVar.c, b(m2fVar));
        int alpha = Color.alpha(m2fVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, m2fVar);
    }
}

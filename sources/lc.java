// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class lc extends hc {
    public final xla n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new xla(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // q6d
    public final void H(Canvas canvas, e6d e6dVar) {
        d(e6dVar);
        c("shaderGradient", this.n, e6dVar.h, e6dVar.c, b(e6dVar));
        int alpha = Color.alpha(e6dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, e6dVar);
    }
}

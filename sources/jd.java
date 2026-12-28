// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class jd extends fd {
    public final wka n;
    public int r;

    public jd(String str) {
        super(str);
        this.n = new wka(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // jtf
    public final void a0(Canvas canvas, xsf xsfVar) {
        d(xsfVar);
        c("shaderGradient", this.n, xsfVar.h, xsfVar.c, b(xsfVar));
        int alpha = Color.alpha(xsfVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, xsfVar);
    }
}

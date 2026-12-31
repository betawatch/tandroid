// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ld extends hd {
    public final gga n;
    public int r;

    public ld(String str) {
        super(str);
        this.n = new gga(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // x4g
    public final void o0(Canvas canvas, l4g l4gVar) {
        d(l4gVar);
        c("shaderGradient", this.n, l4gVar.h, l4gVar.c, b(l4gVar));
        int alpha = Color.alpha(l4gVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, l4gVar);
    }
}

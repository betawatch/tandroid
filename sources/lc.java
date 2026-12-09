// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class lc extends hc {
    public final qka n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new qka(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // x4d
    public final void G(Canvas canvas, l4d l4dVar) {
        d(l4dVar);
        c("shaderGradient", this.n, l4dVar.h, l4dVar.c, b(l4dVar));
        int alpha = Color.alpha(l4dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, l4dVar);
    }
}

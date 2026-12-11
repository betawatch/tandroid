// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class kc extends gc {
    public final kka n;
    public int r;

    public kc(String str) {
        super(str);
        this.n = new kka(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // n4d
    public final void E(Canvas canvas, b4d b4dVar) {
        d(b4dVar);
        c("shaderGradient", this.n, b4dVar.h, b4dVar.c, b(b4dVar));
        int alpha = Color.alpha(b4dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, b4dVar);
    }
}

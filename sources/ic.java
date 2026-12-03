// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class ic extends ec {
    public final dia n;
    public int r;

    public ic(String str) {
        super(str);
        this.n = new dia(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // f2d
    public final void F(Canvas canvas, t1d t1dVar) {
        d(t1dVar);
        c("shaderGradient", this.n, t1dVar.h, t1dVar.c, b(t1dVar));
        int alpha = Color.alpha(t1dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, t1dVar);
    }
}

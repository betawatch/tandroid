// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ld extends hd {
    public final sba n;
    public int r;

    public ld(String str) {
        super(str);
        this.n = new sba(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        d(i4gVar);
        c("shaderGradient", this.n, i4gVar.h, i4gVar.c, b(i4gVar));
        int alpha = Color.alpha(i4gVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, i4gVar);
    }
}

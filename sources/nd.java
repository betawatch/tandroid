// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class nd extends jd {
    public final ova n;
    public int r;

    public nd(String str) {
        super(str);
        this.n = new ova(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // rjd
    public final void u0(Canvas canvas, fjd fjdVar) {
        d(fjdVar);
        c("shaderGradient", this.n, fjdVar.h, fjdVar.c, b(fjdVar));
        int alpha = Color.alpha(fjdVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, fjdVar);
    }
}

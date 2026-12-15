// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class lc extends hc {
    public final ama n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new ama(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // u6d
    public final void H(Canvas canvas, i6d i6dVar) {
        d(i6dVar);
        c("shaderGradient", this.n, i6dVar.h, i6dVar.c, b(i6dVar));
        int alpha = Color.alpha(i6dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, i6dVar);
    }
}

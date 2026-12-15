// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class lc extends hc {
    public final ula n;
    public int r;

    public lc(String str) {
        super(str);
        this.n = new ula(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // g6d
    public final void H(Canvas canvas, u5d u5dVar) {
        d(u5dVar);
        c("shaderGradient", this.n, u5dVar.h, u5dVar.c, b(u5dVar));
        int alpha = Color.alpha(u5dVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, u5dVar);
    }
}

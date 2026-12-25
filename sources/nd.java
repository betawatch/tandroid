// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class nd extends jd {
    public final oua n;
    public int r;

    public nd(String str) {
        super(str);
        this.n = new oua(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // iid
    public final void t0(Canvas canvas, vhd vhdVar) {
        d(vhdVar);
        c("shaderGradient", this.n, vhdVar.h, vhdVar.c, b(vhdVar));
        int alpha = Color.alpha(vhdVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, vhdVar);
    }
}

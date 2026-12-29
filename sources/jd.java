// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Shader;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class jd extends fd {
    public final rma n;
    public int r;

    public jd(String str) {
        super(str);
        this.n = new rma(Shader.TileMode.CLAMP);
        this.r = -1;
    }

    @Override // exf
    public final void Z(Canvas canvas, rwf rwfVar) {
        d(rwfVar);
        c("shaderGradient", this.n, rwfVar.h, rwfVar.c, b(rwfVar));
        int alpha = Color.alpha(rwfVar.l);
        if (alpha != this.r) {
            this.r = alpha;
            this.b.setFloatUniform("strength", alpha / 255.0f);
        }
        a(canvas, rwfVar);
    }
}

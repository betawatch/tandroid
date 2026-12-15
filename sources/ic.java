// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ic extends hc {
    public final ula n;

    public ic() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new ula(Shader.TileMode.CLAMP);
    }

    @Override // g6d
    public final void H(Canvas canvas, u5d u5dVar) {
        d(u5dVar);
        c("shaderGradient", this.n, u5dVar.a(), u5dVar.c, b(u5dVar));
        a(canvas, u5dVar);
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Shader;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class kd extends jd {
    public final oua n;

    public kd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nhalf4 main(float2 p) {\n    return half4(shaderGradient.eval(p).rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
        this.n = new oua(Shader.TileMode.CLAMP);
    }

    @Override // iid
    public final void t0(Canvas canvas, vhd vhdVar) {
        d(vhdVar);
        c("shaderGradient", this.n, vhdVar.a(), vhdVar.c, b(vhdVar));
        a(canvas, vhdVar);
    }
}

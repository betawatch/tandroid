// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class md extends jd {
    public final gua n;
    public final gua r;

    public md() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new gua(tileMode);
        this.r = new gua(tileMode);
    }

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        d(x0fVar);
        boolean b = b(x0fVar);
        Bitmap bitmap = x0fVar.h;
        Matrix matrix = x0fVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, x0fVar.d(), matrix, b);
        a(canvas, x0fVar);
    }
}

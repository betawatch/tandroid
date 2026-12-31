// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class kd extends hd {
    public final gga n;
    public final gga r;

    public kd() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new gga(tileMode);
        this.r = new gga(tileMode);
    }

    @Override // x4g
    public final void o0(Canvas canvas, l4g l4gVar) {
        d(l4gVar);
        boolean b = b(l4gVar);
        Bitmap bitmap = l4gVar.h;
        Matrix matrix = l4gVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, l4gVar.d(), matrix, b);
        a(canvas, l4gVar);
    }
}

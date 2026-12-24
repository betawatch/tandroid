// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class kc extends hc {
    public final yna n;
    public final yna r;

    public kc() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new yna(tileMode);
        this.r = new yna(tileMode);
    }

    @Override // bad
    public final void D0(Canvas canvas, p9d p9dVar) {
        d(p9dVar);
        boolean b = b(p9dVar);
        Bitmap bitmap = p9dVar.h;
        Matrix matrix = p9dVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, p9dVar.d(), matrix, b);
        a(canvas, p9dVar);
    }
}

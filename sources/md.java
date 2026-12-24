// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Shader;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class md extends jd {
    public final ova n;
    public final ova r;

    public md() {
        super("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform shader shaderGradientSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    half4 gradient = shaderGradient.eval(p);\n    half4 gradientSoftLight = shaderGradientSoftLight.eval(p);\n    return half4(mix(gradient.rgb, gradientSoftLight.rgb, a), 1.0);\n}\n");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.n = new ova(tileMode);
        this.r = new ova(tileMode);
    }

    @Override // rjd
    public final void u0(Canvas canvas, fjd fjdVar) {
        d(fjdVar);
        boolean b = b(fjdVar);
        Bitmap bitmap = fjdVar.h;
        Matrix matrix = fjdVar.c;
        c("shaderGradient", this.n, bitmap, matrix, b);
        c("shaderGradientSoftLight", this.r, fjdVar.d(), matrix, b);
        a(canvas, fjdVar);
    }
}

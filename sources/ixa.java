// default package

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ixa extends gxa {
    public final Paint c;
    public final Matrix d;
    public final RadialGradient e;
    public final int f;
    public final int g;
    public final int h;

    public ixa(twc twcVar) {
        this.a = twcVar.name;
        this.b = xbi.a(twcVar);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Matrix();
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.M(200.0f), new int[]{twcVar.center_color | (-16777216), twcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.e = radialGradient;
        paint.setShader(radialGradient);
        this.g = twcVar.text_color | (-16777216);
        int i = twcVar.pattern_color;
        this.h = i | (-16777216);
        this.f = en2.f(0.25f, twcVar.edge_color | (-16777216), i | (-16777216));
    }
}

// default package

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ri7 {
    public final Paint a;
    public final si7 b;
    public final si7 c;
    public final si7 d;
    public final qi7 e;
    public final qi7 f;
    public final float[] g;
    public byte h;
    public float i;

    public ri7() {
        Paint paint = new Paint();
        this.a = paint;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b = new si7(tileMode);
        this.c = new si7(tileMode);
        this.d = new si7(Shader.TileMode.REPEAT);
        this.e = new qi7(R.raw.wallpaper_pos_intensity);
        this.f = new qi7(R.raw.wallpaper_neg_intensity);
        this.g = new float[4];
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public final Paint a(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, int i, int i2) {
        si7 si7Var = this.b;
        boolean b = si7Var.b(bitmap);
        si7 si7Var2 = this.d;
        boolean b2 = b | si7Var2.b(bitmap2);
        Paint paint = this.a;
        if (i2 >= 0) {
            si7 si7Var3 = this.c;
            if ((b2 | si7Var3.b(bitmap3)) || this.h != 1) {
                this.h = (byte) 1;
                qi7 qi7Var = this.e;
                qi7Var.a.setInputBuffer("shaderPattern", si7Var2.d);
                qi7Var.a.setInputBuffer("shaderGradient", si7Var.d);
                qi7Var.a.setInputBuffer("shaderGradientSoftLight", si7Var3.d);
                qi7Var.a.setFloatUniform("transformGradient", qi7Var.b);
                qi7Var.a.setFloatUniform("transformPattern", qi7Var.c);
                paint.setShader(qi7Var.a);
                return paint;
            }
        } else {
            float a = bwe.a((i * (-i2)) / 25500.0f, 0.0f, 1.0f);
            if (b2 || this.i != a || this.h != 2) {
                this.h = (byte) 2;
                this.i = a;
                qi7 qi7Var2 = this.f;
                qi7Var2.a.setInputBuffer("shaderPattern", si7Var2.d);
                qi7Var2.a.setInputBuffer("shaderGradient", si7Var.d);
                qi7Var2.a.setFloatUniform("intensity", a);
                qi7Var2.a.setFloatUniform("transformGradient", qi7Var2.b);
                qi7Var2.a.setFloatUniform("transformPattern", qi7Var2.c);
                paint.setShader(qi7Var2.a);
                return paint;
            }
        }
        return paint;
    }
}

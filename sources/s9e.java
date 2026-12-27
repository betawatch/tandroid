// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class s9e extends jv2 {
    public final gua d;
    public final Matrix e;
    public final Matrix f;

    public s9e() {
        super((byte) 3);
        this.d = new gua(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        Bitmap bitmap = x0fVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(x0fVar.a);
        canvas.save();
        Matrix matrix = x0fVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = x0fVar.d();
        gua guaVar = this.d;
        guaVar.c(d);
        Matrix matrix2 = x0fVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = guaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = x0fVar.k;
        paint2.setAlpha(x0fVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}

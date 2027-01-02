// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class udf extends kq2 {
    public final sba d;
    public final Matrix e;
    public final Matrix f;

    public udf() {
        super((byte) 3);
        this.d = new sba(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override // v4g
    public final void L(Canvas canvas, i4g i4gVar) {
        Bitmap bitmap = i4gVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(i4gVar.a);
        canvas.save();
        Matrix matrix = i4gVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = i4gVar.d();
        sba sbaVar = this.d;
        sbaVar.c(d);
        Matrix matrix2 = i4gVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = sbaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = i4gVar.k;
        paint2.setAlpha(i4gVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}

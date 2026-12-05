// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hec extends qs2 {
    public final kja d;
    public final Matrix e;
    public final Matrix f;

    public hec() {
        super((byte) 2);
        this.d = new kja(Shader.TileMode.CLAMP);
        this.e = new Matrix();
        this.f = new Matrix();
    }

    @Override // v3d
    public final void D(Canvas canvas, j3d j3dVar) {
        Bitmap bitmap = j3dVar.h;
        Paint paint = (Paint) this.a;
        paint.setAlpha(j3dVar.a);
        canvas.save();
        Matrix matrix = j3dVar.c;
        canvas.concat(matrix);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        Bitmap d = j3dVar.d();
        kja kjaVar = this.d;
        kjaVar.c(d);
        Matrix matrix2 = j3dVar.d;
        Matrix matrix3 = this.f;
        matrix2.invert(matrix3);
        Matrix matrix4 = this.e;
        matrix4.set(matrix);
        matrix4.postConcat(matrix3);
        BitmapShader bitmapShader = kjaVar.d;
        bitmapShader.setLocalMatrix(matrix4);
        Paint paint2 = (Paint) this.c;
        paint2.setShader(bitmapShader);
        Bitmap bitmap2 = j3dVar.k;
        paint2.setAlpha(j3dVar.a);
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
        canvas.restore();
    }
}

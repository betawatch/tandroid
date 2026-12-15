// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ga7 extends yd2 {
    public final gn0 je;
    public final float[] ke;
    private final Path le;
    public final Paint me;
    public final Rect ne;
    public final RectF oe;
    public final /* synthetic */ ha7 pe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga7(ha7 ha7Var, Context context, int i, ja7 ja7Var) {
        super(context, i, false, null, ja7Var);
        this.pe = ha7Var;
        this.je = new gn0(ha7Var.d, this, 10, false);
        this.ke = new float[8];
        this.le = new Path();
        Paint paint = new Paint();
        this.me = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.ne = new Rect();
        this.oe = new RectF();
    }

    @Override // yd2
    public final Paint Z1(float f, int i) {
        if (i == 1) {
            this.pe.h.x0 = true;
            Paint c = this.je.c(f);
            if (c != null) {
                return c;
            }
        }
        return this.N.b(f, i);
    }

    @Override // yd2
    public final boolean k1(Canvas canvas) {
        v10 v10Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        ha7 ha7Var = this.pe;
        j58 j58Var = ha7Var.h;
        if (!ha7Var.f || photoImage == null || (((v10Var = ha7Var.e) == null || !v10Var.g || !v10Var.d || !j58Var.z0) && !j58Var.w0 && (j58Var.y0 == null || !j58Var.O0.j0))) {
            return super.k1(canvas);
        }
        int i = 0;
        while (true) {
            int[] iArr = photoImage.X0;
            int length = iArr.length;
            fArr = this.ke;
            if (i >= length) {
                break;
            }
            int i2 = i << 1;
            float f = iArr[i];
            fArr[i2] = f;
            fArr[i2 + 1] = f;
            i++;
        }
        RectF rectF = bm.P;
        rectF.set(photoImage.L0, photoImage.M0, photoImage.w(), photoImage.x());
        this.le.rewind();
        this.le.addRoundRect(rectF, fArr, Path.Direction.CW);
        TextureView textureView = j58Var.y0;
        if (textureView == null || !j58Var.O0.j0) {
            canvas.drawPath(this.le, this.me);
            return true;
        }
        Bitmap bitmap = textureView.getBitmap();
        if (bitmap == null) {
            return super.k1(canvas);
        }
        canvas.save();
        canvas.clipPath(this.le);
        canvas.translate(-getX(), -getY());
        float max = Math.max(photoImage.N0 / j58Var.A0, photoImage.O0 / j58Var.B0);
        canvas.translate(photoImage.r() - ((j58Var.A0 * max) / 2.0f), photoImage.s() - ((j58Var.B0 * max) / 2.0f));
        canvas.scale((j58Var.A0 / j58Var.y0.getWidth()) * max, (j58Var.B0 / j58Var.y0.getHeight()) * max);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Rect rect = this.ne;
        rect.set(0, 0, width, height);
        float width2 = j58Var.y0.getWidth();
        float height2 = j58Var.y0.getHeight();
        RectF rectF2 = this.oe;
        rectF2.set(0.0f, 0.0f, width2, height2);
        canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
        canvas.restore();
        return true;
    }

    @Override // yd2, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        ha7 ha7Var = this.pe;
        v10 v10Var = ha7Var.e;
        if ((v10Var != null && v10Var.g && v10Var.d) || ha7Var.h.w0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), sv7.d4, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        c1(canvas2);
        canvas2.restore();
    }

    @Override // yd2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}

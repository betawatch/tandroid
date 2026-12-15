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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ca7 extends yd2 {
    public final gn0 je;
    public final float[] ke;
    private final Path le;
    public final Paint me;
    public final Rect ne;
    public final RectF oe;
    public final /* synthetic */ da7 pe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca7(da7 da7Var, Context context, int i, fa7 fa7Var) {
        super(context, i, false, null, fa7Var);
        this.pe = da7Var;
        this.je = new gn0(da7Var.d, this, 10, false);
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
        da7 da7Var = this.pe;
        f58 f58Var = da7Var.h;
        if (!da7Var.f || photoImage == null || (((v10Var = da7Var.e) == null || !v10Var.g || !v10Var.d || !f58Var.z0) && !f58Var.w0 && (f58Var.y0 == null || !f58Var.O0.j0))) {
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
        TextureView textureView = f58Var.y0;
        if (textureView == null || !f58Var.O0.j0) {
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
        float max = Math.max(photoImage.N0 / f58Var.A0, photoImage.O0 / f58Var.B0);
        canvas.translate(photoImage.r() - ((f58Var.A0 * max) / 2.0f), photoImage.s() - ((f58Var.B0 * max) / 2.0f));
        canvas.scale((f58Var.A0 / f58Var.y0.getWidth()) * max, (f58Var.B0 / f58Var.y0.getHeight()) * max);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Rect rect = this.ne;
        rect.set(0, 0, width, height);
        float width2 = f58Var.y0.getWidth();
        float height2 = f58Var.y0.getHeight();
        RectF rectF2 = this.oe;
        rectF2.set(0.0f, 0.0f, width2, height2);
        canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
        canvas.restore();
        return true;
    }

    @Override // yd2, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        da7 da7Var = this.pe;
        v10 v10Var = da7Var.e;
        if ((v10Var != null && v10Var.g && v10Var.d) || da7Var.h.w0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ov7.d4, 31);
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

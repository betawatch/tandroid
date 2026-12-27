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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mg7 extends vf2 {
    public final to0 Ke;
    public final float[] Le;
    private final Path Me;
    public final Paint Ne;
    public final Rect Oe;
    public final RectF Pe;
    public final /* synthetic */ ng7 Qe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mg7(ng7 ng7Var, Context context, int i, pg7 pg7Var) {
        super(context, i, false, null, pg7Var);
        this.Qe = ng7Var;
        this.Ke = new to0(ng7Var.d, this, 10, false);
        this.Le = new float[8];
        this.Me = new Path();
        Paint paint = new Paint();
        this.Ne = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.Oe = new Rect();
        this.Pe = new RectF();
    }

    @Override // vf2
    public final Paint e2(float f, int i) {
        if (i == 1) {
            this.Qe.h.A0 = true;
            Paint c = this.Ke.c(f);
            if (c != null) {
                return c;
            }
        }
        return this.Q.b(f, i);
    }

    @Override // vf2
    public final boolean n1(Canvas canvas) {
        e30 e30Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        ng7 ng7Var = this.Qe;
        kc8 kc8Var = ng7Var.h;
        if (!ng7Var.f || photoImage == null || (((e30Var = ng7Var.e) == null || !e30Var.g || !e30Var.d || !kc8Var.C0) && !kc8Var.z0 && (kc8Var.B0 == null || !kc8Var.R0.m0))) {
            return super.n1(canvas);
        }
        int i = 0;
        while (true) {
            int[] iArr = photoImage.a1;
            int length = iArr.length;
            fArr = this.Le;
            if (i >= length) {
                break;
            }
            int i2 = i << 1;
            float f = iArr[i];
            fArr[i2] = f;
            fArr[i2 + 1] = f;
            i++;
        }
        RectF rectF = an.P;
        rectF.set(photoImage.O0, photoImage.P0, photoImage.v(), photoImage.w());
        this.Me.rewind();
        this.Me.addRoundRect(rectF, fArr, Path.Direction.CW);
        TextureView textureView = kc8Var.B0;
        if (textureView == null || !kc8Var.R0.m0) {
            canvas.drawPath(this.Me, this.Ne);
            return true;
        }
        Bitmap bitmap = textureView.getBitmap();
        if (bitmap == null) {
            return super.n1(canvas);
        }
        canvas.save();
        canvas.clipPath(this.Me);
        canvas.translate(-getX(), -getY());
        float max = Math.max(photoImage.Q0 / kc8Var.D0, photoImage.R0 / kc8Var.E0);
        canvas.translate(photoImage.q() - ((kc8Var.D0 * max) / 2.0f), photoImage.r() - ((kc8Var.E0 * max) / 2.0f));
        canvas.scale((kc8Var.D0 / kc8Var.B0.getWidth()) * max, (kc8Var.E0 / kc8Var.B0.getHeight()) * max);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Rect rect = this.Oe;
        rect.set(0, 0, width, height);
        float width2 = kc8Var.B0.getWidth();
        float height2 = kc8Var.B0.getHeight();
        RectF rectF2 = this.Pe;
        rectF2.set(0.0f, 0.0f, width2, height2);
        canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
        canvas.restore();
        return true;
    }

    @Override // vf2, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        ng7 ng7Var = this.Qe;
        e30 e30Var = ng7Var.e;
        if ((e30Var != null && e30Var.g && e30Var.d) || ng7Var.h.z0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        f1(canvas2);
        canvas2.restore();
    }

    @Override // vf2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}

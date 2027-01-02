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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v47 extends nb2 {
    public final on0 Ye;
    public final float[] Ze;
    private final Path af;
    public final Paint bf;
    public final Rect cf;
    public final RectF df;
    public final /* synthetic */ w47 ef;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v47(w47 w47Var, Context context, int i, x47 x47Var) {
        super(context, i, false, null, x47Var);
        this.ef = w47Var;
        this.Ye = new on0(w47Var.d, this, 10, false);
        this.Ze = new float[8];
        this.af = new Path();
        Paint paint = new Paint();
        this.bf = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.cf = new Rect();
        this.df = new RectF();
    }

    @Override // nb2
    public final Paint g2(float f, int i) {
        if (i == 1) {
            this.ef.h.A0 = true;
            Paint c = this.Ye.c(f);
            if (c != null) {
                return c;
            }
        }
        return this.Q.b(f, i);
    }

    @Override // nb2
    public final boolean n1(Canvas canvas) {
        j20 j20Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        w47 w47Var = this.ef;
        j08 j08Var = w47Var.h;
        if (!w47Var.f || photoImage == null || (((j20Var = w47Var.e) == null || !j20Var.g || !j20Var.d || !j08Var.C0) && !j08Var.z0 && (j08Var.B0 == null || !j08Var.R0.m0))) {
            return super.n1(canvas);
        }
        int i = 0;
        while (true) {
            int[] iArr = photoImage.a1;
            int length = iArr.length;
            fArr = this.Ze;
            if (i >= length) {
                break;
            }
            int i2 = i << 1;
            float f = iArr[i];
            fArr[i2] = f;
            fArr[i2 + 1] = f;
            i++;
        }
        RectF rectF = pm.P;
        rectF.set(photoImage.O0, photoImage.P0, photoImage.v(), photoImage.w());
        this.af.rewind();
        this.af.addRoundRect(rectF, fArr, Path.Direction.CW);
        TextureView textureView = j08Var.B0;
        if (textureView == null || !j08Var.R0.m0) {
            canvas.drawPath(this.af, this.bf);
            return true;
        }
        Bitmap bitmap = textureView.getBitmap();
        if (bitmap == null) {
            return super.n1(canvas);
        }
        canvas.save();
        canvas.clipPath(this.af);
        canvas.translate(-getX(), -getY());
        float max = Math.max(photoImage.Q0 / j08Var.D0, photoImage.R0 / j08Var.E0);
        canvas.translate(photoImage.q() - ((j08Var.D0 * max) / 2.0f), photoImage.r() - ((j08Var.E0 * max) / 2.0f));
        canvas.scale((j08Var.D0 / j08Var.B0.getWidth()) * max, (j08Var.E0 / j08Var.B0.getHeight()) * max);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Rect rect = this.cf;
        rect.set(0, 0, width, height);
        float width2 = j08Var.B0.getWidth();
        float height2 = j08Var.B0.getHeight();
        RectF rectF2 = this.df;
        rectF2.set(0.0f, 0.0f, width2, height2);
        canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
        canvas.restore();
        return true;
    }

    @Override // nb2, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        w47 w47Var = this.ef;
        j20 j20Var = w47Var.e;
        if ((j20Var != null && j20Var.g && j20Var.d) || w47Var.h.z0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        f1(canvas2);
        canvas2.restore();
    }

    @Override // nb2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}

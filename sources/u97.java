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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u97 extends vd2 {
    public final fn0 Nd;
    public final float[] Od;
    private final Path Pd;
    public final Paint Qd;
    public final Rect Rd;
    public final RectF Sd;
    public final /* synthetic */ v97 Td;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u97(v97 v97Var, Context context, int i, x97 x97Var) {
        super(context, i, false, null, x97Var);
        this.Td = v97Var;
        this.Nd = new fn0(v97Var.d, this, 10, false);
        this.Od = new float[8];
        this.Pd = new Path();
        Paint paint = new Paint();
        this.Qd = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.Rd = new Rect();
        this.Sd = new RectF();
    }

    @Override // vd2
    public final Paint b2(String str) {
        if ("paintChatActionBackground".equals(str)) {
            this.Td.h.x0 = true;
            Paint c = this.Nd.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.b2(str);
    }

    @Override // vd2
    public final boolean k1(Canvas canvas) {
        w10 w10Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        v97 v97Var = this.Td;
        o48 o48Var = v97Var.h;
        if (!v97Var.f || photoImage == null || (((w10Var = v97Var.e) == null || !w10Var.g || !w10Var.d || !o48Var.z0) && !o48Var.w0 && (o48Var.y0 == null || !o48Var.O0.i0))) {
            return super.k1(canvas);
        }
        int i = 0;
        while (true) {
            int[] iArr = photoImage.X0;
            int length = iArr.length;
            fArr = this.Od;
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
        this.Pd.rewind();
        this.Pd.addRoundRect(rectF, fArr, Path.Direction.CW);
        TextureView textureView = o48Var.y0;
        if (textureView == null || !o48Var.O0.i0) {
            canvas.drawPath(this.Pd, this.Qd);
            return true;
        }
        Bitmap bitmap = textureView.getBitmap();
        if (bitmap == null) {
            return super.k1(canvas);
        }
        canvas.save();
        canvas.clipPath(this.Pd);
        canvas.translate(-getX(), -getY());
        float max = Math.max(photoImage.N0 / o48Var.A0, photoImage.O0 / o48Var.B0);
        canvas.translate(photoImage.r() - ((o48Var.A0 * max) / 2.0f), photoImage.s() - ((o48Var.B0 * max) / 2.0f));
        canvas.scale((o48Var.A0 / o48Var.y0.getWidth()) * max, (o48Var.B0 / o48Var.y0.getHeight()) * max);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Rect rect = this.Rd;
        rect.set(0, 0, width, height);
        float width2 = o48Var.y0.getWidth();
        float height2 = o48Var.y0.getHeight();
        RectF rectF2 = this.Sd;
        rectF2.set(0.0f, 0.0f, width2, height2);
        canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
        canvas.restore();
        return true;
    }

    @Override // vd2, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        v97 v97Var = this.Td;
        w10 w10Var = v97Var.e;
        if ((w10Var != null && w10Var.g && w10Var.d) || v97Var.h.w0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), dv7.d4, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        c1(canvas2);
        canvas2.restore();
    }

    @Override // vd2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}

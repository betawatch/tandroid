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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p87 extends qd2 {
    public final an0 Nd;
    public final float[] Od;
    private final Path Pd;
    public final Paint Qd;
    public final Rect Rd;
    public final RectF Sd;
    public final /* synthetic */ q87 Td;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p87(q87 q87Var, Context context, int i, s87 s87Var) {
        super(context, i, false, null, s87Var);
        this.Td = q87Var;
        this.Nd = new an0(q87Var.d, this, 10, false);
        this.Od = new float[8];
        this.Pd = new Path();
        Paint paint = new Paint();
        this.Qd = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.Rd = new Rect();
        this.Sd = new RectF();
    }

    @Override // qd2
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

    @Override // qd2
    public final boolean k1(Canvas canvas) {
        r10 r10Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        q87 q87Var = this.Td;
        h38 h38Var = q87Var.h;
        if (!q87Var.f || photoImage == null || (((r10Var = q87Var.e) == null || !r10Var.g || !r10Var.d || !h38Var.z0) && !h38Var.w0 && (h38Var.y0 == null || !h38Var.O0.i0))) {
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
        RectF rectF = ul.P;
        rectF.set(photoImage.L0, photoImage.M0, photoImage.w(), photoImage.x());
        this.Pd.rewind();
        this.Pd.addRoundRect(rectF, fArr, Path.Direction.CW);
        TextureView textureView = h38Var.y0;
        if (textureView == null || !h38Var.O0.i0) {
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
        float max = Math.max(photoImage.N0 / h38Var.A0, photoImage.O0 / h38Var.B0);
        canvas.translate(photoImage.r() - ((h38Var.A0 * max) / 2.0f), photoImage.s() - ((h38Var.B0 * max) / 2.0f));
        canvas.scale((h38Var.A0 / h38Var.y0.getWidth()) * max, (h38Var.B0 / h38Var.y0.getHeight()) * max);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Rect rect = this.Rd;
        rect.set(0, 0, width, height);
        float width2 = h38Var.y0.getWidth();
        float height2 = h38Var.y0.getHeight();
        RectF rectF2 = this.Sd;
        rectF2.set(0.0f, 0.0f, width2, height2);
        canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
        canvas.restore();
        return true;
    }

    @Override // qd2, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        q87 q87Var = this.Td;
        r10 r10Var = q87Var.e;
        if ((r10Var != null && r10Var.g && r10Var.d) || q87Var.h.w0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), yt7.d4, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        c1(canvas2);
        canvas2.restore();
    }

    @Override // qd2, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}

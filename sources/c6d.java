// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class c6d extends View {
    public float E;
    public ObjectAnimator F;
    public final View G;
    public int[] H;
    public final c30 I;
    public final Paint J;
    public float K;
    public final yxb a;
    public final xha b;
    public final Paint c;
    public final Paint d;
    public final TextPaint e;
    public final Paint f;
    public String h;
    public int n;
    public int r;
    public final RectF s;
    public boolean w;
    public final Canvas x;
    public final Bitmap y;

    public c6d(Context context, boolean z, View view, yxb yxbVar) {
        super(context);
        this.H = new int[4];
        this.I = new c30(this);
        this.J = new Paint(1);
        this.a = yxbVar;
        this.b = new xha(yxbVar);
        this.s = new RectF();
        if (z) {
            Bitmap createBitmap = Bitmap.createBitmap(bm.M(18.0f), bm.M(18.0f), Bitmap.Config.ARGB_4444);
            this.y = createBitmap;
            this.x = new Canvas(createBitmap);
        }
        this.G = view;
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setTypeface(bm.o());
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setColor(0);
        paint.setStrokeCap(Paint.Cap.ROUND);
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        paint.setXfermode(new PorterDuffXfermode(mode));
        Paint paint2 = new Paint(1);
        this.c = paint2;
        paint2.setColor(0);
        paint2.setXfermode(new PorterDuffXfermode(mode));
        this.f = new Paint(1);
    }

    private void setProgress(float f) {
        if (this.E == f) {
            return;
        }
        this.E = f;
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z == this.w) {
            return;
        }
        this.w = z;
        if (z2) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, this.I, z ? 1.0f : 0.0f);
            this.F = ofFloat;
            ofFloat.setDuration(300L);
            this.F.start();
            return;
        }
        ObjectAnimator objectAnimator = this.F;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.E = z ? 1.0f : 0.0f;
        invalidate();
    }

    public final void b(int i, int i2) {
        int[] iArr = this.H;
        if (iArr == null) {
            iArr = new int[4];
            this.H = iArr;
        }
        iArr[i] = i2;
        invalidate();
    }

    public TextPaint getTextPaint() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        Canvas canvas2 = canvas;
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF = this.s;
        rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
        View view = this.G;
        xha xhaVar = this.b;
        cyb.G1(this, view, xhaVar);
        canvas2.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xhaVar.b(1.0f, 1));
        if (this.K > 0.0f) {
            canvas2.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, this.J);
        }
        int i = cyb.Tc;
        yxb yxbVar = this.a;
        int u0 = cyb.u0(i, yxbVar);
        TextPaint textPaint = this.e;
        textPaint.setColor(u0);
        int E = ct8.E(28.0f, getMeasuredWidth() - this.n, 2);
        canvas2.drawText(this.h, bm.M(28.0f) + E, bm.M(21.0f), textPaint);
        canvas2.save();
        canvas2.translate(E, bm.M(7.0f));
        Bitmap bitmap = this.y;
        int i2 = 0;
        Paint paint = this.f;
        if (bitmap != null) {
            float f3 = this.E;
            float f4 = f3 / 0.5f;
            if (f3 <= 0.5f) {
                f = f4;
                f2 = 1.0f;
            } else {
                f4 = 2.0f - f4;
                f = 1.0f;
                f2 = 1.0f;
            }
            float M = bm.M(f2) * f4;
            rectF.set(M, M, bm.M(18.0f) - M, bm.M(18.0f) - M);
            bitmap.eraseColor(0);
            paint.setColor(cyb.u0(i, yxbVar));
            float width = rectF.width() / 2.0f;
            float height = rectF.height() / 2.0f;
            Canvas canvas3 = this.x;
            canvas3.drawRoundRect(rectF, width, height, paint);
            if (f != f2) {
                float min = Math.min(bm.M(7.0f), (bm.M(7.0f) * f) + M);
                rectF.set(bm.M(2.0f) + min, bm.M(2.0f) + min, bm.M(16.0f) - min, bm.M(16.0f) - min);
                canvas3.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, this.c);
            }
            if (this.E > 0.5f) {
                float f5 = f2 - f4;
                Paint paint2 = this.d;
                canvas3.drawLine(bm.M(7.3f), bm.M(13.0f), (int) (bm.M(7.3f) - (bm.M(2.5f) * f5)), (int) (bm.M(13.0f) - (bm.M(2.5f) * f5)), paint2);
                canvas3.drawLine(bm.M(7.3f), bm.M(13.0f), (int) ((bm.M(6.0f) * f5) + bm.M(7.3f)), (int) (bm.M(13.0f) - (bm.M(6.0f) * f5)), paint2);
            }
            canvas2.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        } else {
            rectF.set(0.0f, 0.0f, bm.M(18.0f), bm.M(18.0f));
            int[] iArr = this.H;
            if (iArr[3] != 0) {
                while (i2 < 4) {
                    paint.setColor(this.H[i2]);
                    RectF rectF2 = rectF;
                    canvas2.drawArc(rectF2, (i2 * 90) - 90, 90.0f, true, paint);
                    i2++;
                    rectF = rectF2;
                    canvas2 = canvas;
                }
            } else {
                RectF rectF3 = rectF;
                if (iArr[2] != 0) {
                    while (i2 < 3) {
                        paint.setColor(this.H[i2]);
                        RectF rectF4 = rectF3;
                        canvas.drawArc(rectF4, (i2 * rv7.E1) - 90, 120.0f, true, paint);
                        rectF3 = rectF4;
                        i2++;
                    }
                } else if (iArr[1] != 0) {
                    while (i2 < 2) {
                        paint.setColor(this.H[i2]);
                        RectF rectF5 = rectF3;
                        canvas.drawArc(rectF5, (i2 * rv7.J2) - 90, 180.0f, true, paint);
                        i2++;
                        rectF3 = rectF5;
                    }
                } else {
                    canvas2 = canvas;
                    paint.setColor(iArr[0]);
                    canvas2.drawRoundRect(rectF3, rectF3.width() / 2.0f, rectF3.height() / 2.0f, paint);
                }
            }
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(56.0f) + this.r, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
    }

    public void setDimAmount(float f) {
        this.K = f;
        this.J.setColor(hp2.o(-16777216, (int) (f * 255.0f)));
        invalidate();
    }
}

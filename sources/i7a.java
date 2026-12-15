// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.TextureView;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i7a extends yd2 {
    public boolean je;
    public final RectF ke;
    public final RectF le;
    public final RectF me;
    public RadialGradient ne;
    public Paint oe;
    public Matrix pe;
    private Path qe;
    public Paint re;
    public final Paint se;
    public f3c te;
    public final gn ue;
    public final /* synthetic */ int ve;
    public final /* synthetic */ int we;
    public final /* synthetic */ j7a xe;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7a(j7a j7aVar, Context context, int i, cyb cybVar, int i2, int i3) {
        super(context, i, false, null, cybVar);
        this.xe = j7aVar;
        this.ve = i2;
        this.we = i3;
        this.je = false;
        this.ke = new RectF();
        this.le = new RectF();
        this.me = new RectF();
        this.qe = new Path();
        this.se = new Paint(1);
        this.ue = new gn(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override // yd2
    public final void M0(Canvas canvas) {
        Paint paint = this.oe;
        j7a j7aVar = this.xe;
        if (paint != null) {
            float f = j7aVar.s;
            RectF rectF = j7aVar.S;
            if (f > 0.0f) {
                if (j7aVar.R) {
                    if (this.bd) {
                        Bitmap bitmap = j7aVar.Q.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.qe.rewind();
                            this.qe.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.qe);
                            canvas.scale(rectF.width() / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
                            canvas.translate(rectF.left, rectF.top);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            bitmap.recycle();
                        }
                    } else {
                        float centerX = rectF.centerX();
                        float centerY = rectF.centerY();
                        float width = rectF.width() / 2.0f;
                        if (this.re == null) {
                            Paint paint2 = new Paint(1);
                            this.re = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.re);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.ue.d(j7aVar.R), 1.0f - j7aVar.s));
                    getPhotoImage().h(canvas, null);
                } else {
                    getPhotoImage().h(canvas, null);
                }
            }
            this.pe.reset();
            float width2 = (rectF.width() / 76.8f) * j7aVar.w;
            this.pe.postScale(width2, width2);
            this.pe.postTranslate(rectF.centerX(), rectF.centerY());
            this.ne.setLocalMatrix(this.pe);
            canvas.saveLayerAlpha(rectF, uv7.d4, 31);
            super.M0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.oe);
            canvas.restore();
            canvas.restore();
        } else {
            super.M0(canvas);
        }
        canvas.saveLayerAlpha(j7aVar.S, (int) (j7aVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.se;
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = bm.P;
        rectF2.set(j7aVar.S);
        rectF2.inset(bm.M(7.0f), bm.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - j7aVar.b0) * (-360.0f), false, paint3);
        if (this.te == null) {
            f3c f3cVar = new f3c(uv7.E1);
            this.te = f3cVar;
            f3cVar.b = true;
        }
        paint3.setStrokeWidth(bm.M(2.8f));
        this.te.a((1.0f - j7aVar.b0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override // yd2
    public final void N0(Canvas canvas) {
        float f = this.xe.w;
        Typeface typeface = bm.a;
        super.N0(canvas);
    }

    @Override // yd2, rg0
    public final int getBoundsLeft() {
        return 0;
    }

    @Override // yd2, rg0
    public final int getBoundsRight() {
        return getWidth();
    }

    @Override // yd2, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        j7a j7aVar = this.xe;
        boolean z = j7aVar.T;
        RectF rectF = j7aVar.S;
        if (z) {
            boolean z2 = this.je;
            RectF rectF2 = this.le;
            RectF rectF3 = this.ke;
            if (!z2) {
                rectF3.set(getPhotoImage().L0, getPhotoImage().M0, getPhotoImage().w(), getPhotoImage().x());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.je = true;
                this.ne = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.oe = paint;
                paint.setShader(this.ne);
                this.oe.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.pe = new Matrix();
            }
            bm.Y1(j7aVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.me;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                j7aVar.c.invalidate();
            }
            z3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().q0((int) rectF.width());
            if (j7aVar.s <= 0.0f || !j7aVar.R) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), uv7.d4, 31);
            }
            this.Qd = 1.0f - j7aVar.s;
        } else {
            canvas2 = canvas;
        }
        c1(canvas2);
        if (j7aVar.T && j7aVar.s > 0.0f && j7aVar.R) {
            canvas2.restore();
        }
    }

    @Override // yd2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.ve, this.we);
    }

    @Override // yd2
    public final void p1(Canvas canvas, float f, Integer num) {
        canvas.save();
        int i = -this.O.b;
        j7a j7aVar = this.xe;
        canvas.translate(bm.X1(j7aVar.s, 0, i), bm.X1(j7aVar.s, j7aVar.P.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), r0.n));
        super.p1(canvas, (1.0f - j7aVar.s) * f, num);
        canvas.restore();
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.xe.Q;
        if (textureView == null || i != 8) {
            return;
        }
        textureView.setVisibility(i);
    }

    @Override // yd2
    public final void y1(float f, Canvas canvas, boolean z) {
        canvas.save();
        j7a j7aVar = this.xe;
        if (j7aVar.T) {
            int i = this.S9;
            db7 db7Var = j7aVar.N;
            int i2 = 0;
            if (db7Var != null && db7Var.Q3()) {
                db7 db7Var2 = j7aVar.N;
                if (db7Var2 != null && db7Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.le.right - (bm.M(8 + i2) + i)) - this.U9) * j7aVar.s, 0.0f);
        }
        super.y1(f, canvas, z);
        canvas.restore();
    }

    @Override // yd2, android.view.View
    public final void setPressed(boolean z) {
    }
}

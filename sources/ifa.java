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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ifa extends vf2 {
    public boolean Ke;
    public final RectF Le;
    public final RectF Me;
    public final RectF Ne;
    public RadialGradient Oe;
    public Paint Pe;
    public Matrix Qe;
    private Path Re;
    public Paint Se;
    public final Paint Te;
    public kvd Ue;
    public final go Ve;
    public final /* synthetic */ int We;
    public final /* synthetic */ int Xe;
    public final /* synthetic */ jfa Ye;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ifa(jfa jfaVar, Context context, int i, bqd bqdVar, int i2, int i3) {
        super(context, i, false, null, bqdVar);
        this.Ye = jfaVar;
        this.We = i2;
        this.Xe = i3;
        this.Ke = false;
        this.Le = new RectF();
        this.Me = new RectF();
        this.Ne = new RectF();
        this.Re = new Path();
        this.Te = new Paint(1);
        this.Ve = new go(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override // vf2
    public final void C1(float f, Canvas canvas, boolean z) {
        canvas.save();
        jfa jfaVar = this.Ye;
        if (jfaVar.W) {
            int i = this.V9;
            hh7 hh7Var = jfaVar.Q;
            int i2 = 0;
            if (hh7Var != null && hh7Var.a4()) {
                hh7 hh7Var2 = jfaVar.Q;
                if (hh7Var2 != null && hh7Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.Me.right - (an.M(8 + i2) + i)) - this.X9) * jfaVar.s, 0.0f);
        }
        super.C1(f, canvas, z);
        canvas.restore();
    }

    @Override // vf2
    public final void O0(Canvas canvas) {
        Paint paint = this.Pe;
        jfa jfaVar = this.Ye;
        if (paint != null) {
            float f = jfaVar.s;
            RectF rectF = jfaVar.V;
            if (f > 0.0f) {
                if (jfaVar.U) {
                    if (this.rd) {
                        Bitmap bitmap = jfaVar.T.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.Re.rewind();
                            this.Re.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.Re);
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
                        if (this.Se == null) {
                            Paint paint2 = new Paint(1);
                            this.Se = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.Se);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.Ve.e(jfaVar.U), 1.0f - jfaVar.s));
                    getPhotoImage().g(canvas);
                } else {
                    getPhotoImage().g(canvas);
                }
            }
            this.Qe.reset();
            float width2 = (rectF.width() / 76.8f) * jfaVar.w;
            this.Qe.postScale(width2, width2);
            this.Qe.postTranslate(rectF.centerX(), rectF.centerY());
            this.Oe.setLocalMatrix(this.Qe);
            canvas.saveLayerAlpha(rectF, q28.d4, 31);
            super.O0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.Pe);
            canvas.restore();
            canvas.restore();
        } else {
            super.O0(canvas);
        }
        canvas.saveLayerAlpha(jfaVar.V, (int) (jfaVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.Te;
        paint3.setStyle(style);
        paint3.setStrokeWidth(an.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = an.P;
        rectF2.set(jfaVar.V);
        rectF2.inset(an.M(7.0f), an.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - jfaVar.f0) * (-360.0f), false, paint3);
        if (this.Ue == null) {
            kvd kvdVar = new kvd(q28.E1);
            this.Ue = kvdVar;
            kvdVar.b = true;
        }
        paint3.setStrokeWidth(an.M(2.8f));
        this.Ue.a((1.0f - jfaVar.f0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override // vf2
    public final void P0(Canvas canvas) {
        float f = this.Ye.w;
        Typeface typeface = an.a;
        super.P0(canvas);
    }

    @Override // vf2, ai0
    public final int getBoundsLeft() {
        return 0;
    }

    @Override // vf2, ai0
    public final int getBoundsRight() {
        return getWidth();
    }

    @Override // vf2, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        jfa jfaVar = this.Ye;
        boolean z = jfaVar.W;
        RectF rectF = jfaVar.V;
        if (z) {
            boolean z2 = this.Ke;
            RectF rectF2 = this.Me;
            RectF rectF3 = this.Le;
            if (!z2) {
                rectF3.set(getPhotoImage().O0, getPhotoImage().P0, getPhotoImage().v(), getPhotoImage().w());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.Ke = true;
                this.Oe = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.Pe = paint;
                paint.setShader(this.Oe);
                this.Pe.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.Qe = new Matrix();
            }
            an.Z1(jfaVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.Ne;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                jfaVar.c.invalidate();
            }
            K3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().p0((int) rectF.width());
            if (jfaVar.s <= 0.0f || !jfaVar.U) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
            }
            this.he = 1.0f - jfaVar.s;
        } else {
            canvas2 = canvas;
        }
        f1(canvas2);
        if (jfaVar.W && jfaVar.s > 0.0f && jfaVar.U) {
            canvas2.restore();
        }
    }

    @Override // vf2, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.We, this.Xe);
    }

    @Override // vf2
    public final void s1(Canvas canvas, float f, Integer num) {
        canvas.save();
        int i = -this.R.b;
        jfa jfaVar = this.Ye;
        canvas.translate(an.Y1(jfaVar.s, 0, i), an.Y1(jfaVar.s, jfaVar.S.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), r0.n));
        super.s1(canvas, (1.0f - jfaVar.s) * f, num);
        canvas.restore();
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.Ye.T;
        if (textureView == null || i != 8) {
            return;
        }
        textureView.setVisibility(i);
    }

    @Override // vf2, android.view.View
    public final void setPressed(boolean z) {
    }
}

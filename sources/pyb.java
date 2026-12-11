// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pyb extends lf0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final /* synthetic */ zyb L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pyb(zyb zybVar, Activity activity) {
        super(activity);
        this.L = zybVar;
        this.I = true;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.H;
    }

    @Override // lf0, android.view.View
    public final void onDraw(Canvas canvas) {
        this.J = 0.0f;
        this.K = 0.0f;
        boolean z = this.I;
        zyb zybVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof xm7)) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.H.draw(canvas);
            } else if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / am.p;
                    canvas.scale(f, f);
                    this.H.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    this.H.draw(canvas);
                    canvas.restore();
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.H.getIntrinsicWidth(), measuredHeight / this.H.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * zybVar.A1);
                    int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * zybVar.A1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.K = i;
                    this.H.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.H.draw(canvas);
                }
            }
        }
        if (zybVar.c2) {
            if (!zybVar.c.isFinished() && zybVar.c.computeScrollOffset()) {
                if (zybVar.c.getStartX() < zybVar.Y1 && zybVar.c.getStartX() > 0) {
                    zybVar.Z1 = zybVar.c.getCurrX();
                }
                zybVar.Y0();
                invalidate();
            }
            canvas.save();
            float f2 = -zybVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (zybVar.O1) {
            float f3 = zybVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(vo2.o(-16777216, (int) (f3 * 255.0f * zybVar.q1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        zyb zybVar = this.L;
        m4d m4dVar = zybVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        m4dVar.getClass();
        float a = m4d.a(measuredWidth, measuredHeight);
        zybVar.A1 = a;
        if (zybVar.G1) {
            setScaleX(a);
            setScaleY(zybVar.A1);
        }
        if (zybVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (zybVar.d2 != measuredWidth2) {
            zybVar.c2 = false;
            if (zybVar.E1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / zybVar.E1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    zybVar.c2 = true;
                    zybVar.b2 = (int) ((zybVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    zybVar.Z1 = measuredWidth3;
                    zybVar.a2 = measuredWidth3;
                    zybVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    zybVar.Y0();
                }
            }
            if (!zybVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        zybVar.d2 = measuredWidth2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.H = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // lf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.H == drawable || super.verifyDrawable(drawable);
    }
}

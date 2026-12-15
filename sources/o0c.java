// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class o0c extends mf0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final /* synthetic */ y0c L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0c(y0c y0cVar, Activity activity) {
        super(activity);
        this.L = y0cVar;
        this.I = true;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.H;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        this.J = 0.0f;
        this.K = 0.0f;
        boolean z = this.I;
        y0c y0cVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof yn7)) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.H.draw(canvas);
            } else if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / bm.p;
                    canvas.scale(f, f);
                    this.H.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    this.H.draw(canvas);
                    canvas.restore();
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.H.getIntrinsicWidth(), measuredHeight / this.H.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * y0cVar.A1);
                    int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * y0cVar.A1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.K = i;
                    this.H.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.H.draw(canvas);
                }
            }
        }
        if (y0cVar.c2) {
            if (!y0cVar.c.isFinished() && y0cVar.c.computeScrollOffset()) {
                if (y0cVar.c.getStartX() < y0cVar.Y1 && y0cVar.c.getStartX() > 0) {
                    y0cVar.Z1 = y0cVar.c.getCurrX();
                }
                y0cVar.Y0();
                invalidate();
            }
            canvas.save();
            float f2 = -y0cVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (y0cVar.O1) {
            float f3 = y0cVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(hp2.o(-16777216, (int) (f3 * 255.0f * y0cVar.q1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        y0c y0cVar = this.L;
        r6d r6dVar = y0cVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        r6dVar.getClass();
        float a = r6d.a(measuredWidth, measuredHeight);
        y0cVar.A1 = a;
        if (y0cVar.G1) {
            setScaleX(a);
            setScaleY(y0cVar.A1);
        }
        if (y0cVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (y0cVar.d2 != measuredWidth2) {
            y0cVar.c2 = false;
            if (y0cVar.E1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / y0cVar.E1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    y0cVar.c2 = true;
                    y0cVar.b2 = (int) ((y0cVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    y0cVar.Z1 = measuredWidth3;
                    y0cVar.a2 = measuredWidth3;
                    y0cVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    y0cVar.Y0();
                }
            }
            if (!y0cVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        y0cVar.d2 = measuredWidth2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.H = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // mf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.H == drawable || super.verifyDrawable(drawable);
    }
}

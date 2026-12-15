// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q0c extends mf0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final /* synthetic */ a1c L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0c(a1c a1cVar, Activity activity) {
        super(activity);
        this.L = a1cVar;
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
        a1c a1cVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof ao7)) {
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
                    int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * a1cVar.A1);
                    int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * a1cVar.A1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.K = i;
                    this.H.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.H.draw(canvas);
                }
            }
        }
        if (a1cVar.c2) {
            if (!a1cVar.c.isFinished() && a1cVar.c.computeScrollOffset()) {
                if (a1cVar.c.getStartX() < a1cVar.Y1 && a1cVar.c.getStartX() > 0) {
                    a1cVar.Z1 = a1cVar.c.getCurrX();
                }
                a1cVar.Y0();
                invalidate();
            }
            canvas.save();
            float f2 = -a1cVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (a1cVar.O1) {
            float f3 = a1cVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(hp2.o(-16777216, (int) (f3 * 255.0f * a1cVar.q1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        a1c a1cVar = this.L;
        t6d t6dVar = a1cVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        t6dVar.getClass();
        float a = t6d.a(measuredWidth, measuredHeight);
        a1cVar.A1 = a;
        if (a1cVar.G1) {
            setScaleX(a);
            setScaleY(a1cVar.A1);
        }
        if (a1cVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (a1cVar.d2 != measuredWidth2) {
            a1cVar.c2 = false;
            if (a1cVar.E1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / a1cVar.E1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    a1cVar.c2 = true;
                    a1cVar.b2 = (int) ((a1cVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    a1cVar.Z1 = measuredWidth3;
                    a1cVar.a2 = measuredWidth3;
                    a1cVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    a1cVar.Y0();
                }
            }
            if (!a1cVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        a1cVar.d2 = measuredWidth2;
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

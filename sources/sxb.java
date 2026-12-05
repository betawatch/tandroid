// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sxb extends bf0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final /* synthetic */ cyb L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sxb(cyb cybVar, Activity activity) {
        super(activity);
        this.L = cybVar;
        this.I = true;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.H;
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        this.J = 0.0f;
        this.K = 0.0f;
        boolean z = this.I;
        cyb cybVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof yl7)) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.H.draw(canvas);
            } else if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / pl.p;
                    canvas.scale(f, f);
                    this.H.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    this.H.draw(canvas);
                    canvas.restore();
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.H.getIntrinsicWidth(), measuredHeight / this.H.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * cybVar.A1);
                    int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * cybVar.A1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.K = i;
                    this.H.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.H.draw(canvas);
                }
            }
        }
        if (cybVar.c2) {
            if (!cybVar.c.isFinished() && cybVar.c.computeScrollOffset()) {
                if (cybVar.c.getStartX() < cybVar.Y1 && cybVar.c.getStartX() > 0) {
                    cybVar.Z1 = cybVar.c.getCurrX();
                }
                cybVar.X0();
                invalidate();
            }
            canvas.save();
            float f2 = -cybVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (cybVar.O1) {
            float f3 = cybVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(mo2.o(-16777216, (int) (f3 * 255.0f * cybVar.q1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        cyb cybVar = this.L;
        u3d u3dVar = cybVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        u3dVar.getClass();
        float a = u3d.a(measuredWidth, measuredHeight);
        cybVar.A1 = a;
        if (cybVar.G1) {
            setScaleX(a);
            setScaleY(cybVar.A1);
        }
        if (cybVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (cybVar.d2 != measuredWidth2) {
            cybVar.c2 = false;
            if (cybVar.E1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / cybVar.E1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    cybVar.c2 = true;
                    cybVar.b2 = (int) ((cybVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    cybVar.Z1 = measuredWidth3;
                    cybVar.a2 = measuredWidth3;
                    cybVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    cybVar.X0();
                }
            }
            if (!cybVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        cybVar.d2 = measuredWidth2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.H = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // bf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.H == drawable || super.verifyDrawable(drawable);
    }
}

// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qsd extends vg0 {
    public Drawable K;
    public final boolean L;
    public float M;
    public float N;
    public final /* synthetic */ atd O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsd(atd atdVar, Activity activity) {
        super(activity);
        this.O = atdVar;
        this.L = true;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.K;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        this.M = 0.0f;
        this.N = 0.0f;
        boolean z = this.L;
        atd atdVar = this.O;
        if (z) {
            Drawable drawable = this.K;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof lu7)) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.K.draw(canvas);
            } else if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / an.p;
                    canvas.scale(f, f);
                    this.K.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    this.K.draw(canvas);
                    canvas.restore();
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.K.getIntrinsicWidth(), measuredHeight / this.K.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.K.getIntrinsicWidth() * max * atdVar.D1);
                    int ceil2 = (int) Math.ceil(this.K.getIntrinsicHeight() * max * atdVar.D1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.N = i;
                    this.K.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.K.draw(canvas);
                }
            }
        }
        if (atdVar.f2) {
            if (!atdVar.c.isFinished() && atdVar.c.computeScrollOffset()) {
                if (atdVar.c.getStartX() < atdVar.b2 && atdVar.c.getStartX() > 0) {
                    atdVar.c2 = atdVar.c.getCurrX();
                }
                atdVar.f1();
                invalidate();
            }
            canvas.save();
            float f2 = -atdVar.c2;
            this.M = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (atdVar.R1) {
            float f3 = atdVar.s1;
            if (f3 > 0.0f) {
                canvas.drawColor(fr2.p(-16777216, (int) (f3 * 255.0f * atdVar.t1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        atd atdVar = this.O;
        i1f i1fVar = atdVar.A1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        i1fVar.getClass();
        float a = i1f.a(measuredWidth, measuredHeight);
        atdVar.D1 = a;
        if (atdVar.J1) {
            setScaleX(a);
            setScaleY(atdVar.D1);
        }
        if (atdVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (atdVar.g2 != measuredWidth2) {
            atdVar.f2 = false;
            if (atdVar.H1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / atdVar.H1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    atdVar.f2 = true;
                    atdVar.e2 = (int) ((atdVar.H1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    atdVar.c2 = measuredWidth3;
                    atdVar.d2 = measuredWidth3;
                    atdVar.b2 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    atdVar.f1();
                }
            }
            if (!atdVar.f2) {
                u(-1, -1);
                this.w = false;
            }
        }
        atdVar.g2 = measuredWidth2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.K = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // vg0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.K == drawable || super.verifyDrawable(drawable);
    }
}

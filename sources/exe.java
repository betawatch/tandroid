// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class exe extends wf0 {
    public Drawable K;
    public final boolean L;
    public float M;
    public float N;
    public final /* synthetic */ kxe O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exe(kxe kxeVar, Activity activity) {
        super(activity);
        this.O = kxeVar;
        this.L = true;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.K;
    }

    @Override // wf0, android.view.View
    public final void onDraw(Canvas canvas) {
        this.M = 0.0f;
        this.N = 0.0f;
        boolean z = this.L;
        kxe kxeVar = this.O;
        if (z) {
            Drawable drawable = this.K;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof vk7)) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.K.draw(canvas);
            } else if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / pm.p;
                    canvas.scale(f, f);
                    this.K.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    this.K.draw(canvas);
                    canvas.restore();
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.K.getIntrinsicWidth(), measuredHeight / this.K.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.K.getIntrinsicWidth() * max * kxeVar.D1);
                    int ceil2 = (int) Math.ceil(this.K.getIntrinsicHeight() * max * kxeVar.D1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.N = i;
                    this.K.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.K.draw(canvas);
                }
            }
        }
        if (kxeVar.f2) {
            if (!kxeVar.c.isFinished() && kxeVar.c.computeScrollOffset()) {
                if (kxeVar.c.getStartX() < kxeVar.b2 && kxeVar.c.getStartX() > 0) {
                    kxeVar.c2 = kxeVar.c.getCurrX();
                }
                kxeVar.f1();
                invalidate();
            }
            canvas.save();
            float f2 = -kxeVar.c2;
            this.M = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (kxeVar.R1) {
            float f3 = kxeVar.s1;
            if (f3 > 0.0f) {
                canvas.drawColor(en2.p(-16777216, (int) (f3 * 255.0f * kxeVar.t1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        kxe kxeVar = this.O;
        w4g w4gVar = kxeVar.A1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        w4gVar.getClass();
        float a = w4g.a(measuredWidth, measuredHeight);
        kxeVar.D1 = a;
        if (kxeVar.J1) {
            setScaleX(a);
            setScaleY(kxeVar.D1);
        }
        if (kxeVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (kxeVar.g2 != measuredWidth2) {
            kxeVar.f2 = false;
            if (kxeVar.H1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / kxeVar.H1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    kxeVar.f2 = true;
                    kxeVar.e2 = (int) ((kxeVar.H1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    kxeVar.c2 = measuredWidth3;
                    kxeVar.d2 = measuredWidth3;
                    kxeVar.b2 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    kxeVar.f1();
                }
            }
            if (!kxeVar.f2) {
                u(-1, -1);
                this.w = false;
            }
        }
        kxeVar.g2 = measuredWidth2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.K = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // wf0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.K == drawable || super.verifyDrawable(drawable);
    }
}

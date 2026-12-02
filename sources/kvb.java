// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kvb extends ne0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final /* synthetic */ uvb L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kvb(uvb uvbVar, Activity activity) {
        super(activity);
        this.L = uvbVar;
        this.I = true;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.H;
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        this.J = 0.0f;
        this.K = 0.0f;
        boolean z = this.I;
        uvb uvbVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof tk7)) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.H.draw(canvas);
            } else if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / gl.p;
                    canvas.scale(f, f);
                    this.H.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    this.H.draw(canvas);
                    canvas.restore();
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.H.getIntrinsicWidth(), measuredHeight / this.H.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * uvbVar.A1);
                    int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * uvbVar.A1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.K = i;
                    this.H.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.H.draw(canvas);
                }
            }
        }
        if (uvbVar.c2) {
            if (!uvbVar.c.isFinished() && uvbVar.c.computeScrollOffset()) {
                if (uvbVar.c.getStartX() < uvbVar.Y1 && uvbVar.c.getStartX() > 0) {
                    uvbVar.Z1 = uvbVar.c.getCurrX();
                }
                uvbVar.X0();
                invalidate();
            }
            canvas.save();
            float f2 = -uvbVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (uvbVar.O1) {
            float f3 = uvbVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(yn2.o(-16777216, (int) (f3 * 255.0f * uvbVar.q1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        uvb uvbVar = this.L;
        g1d g1dVar = uvbVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        g1dVar.getClass();
        float a = g1d.a(measuredWidth, measuredHeight);
        uvbVar.A1 = a;
        if (uvbVar.G1) {
            setScaleX(a);
            setScaleY(uvbVar.A1);
        }
        if (uvbVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (uvbVar.d2 != measuredWidth2) {
            uvbVar.c2 = false;
            if (uvbVar.E1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / uvbVar.E1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    uvbVar.c2 = true;
                    uvbVar.b2 = (int) ((uvbVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    uvbVar.Z1 = measuredWidth3;
                    uvbVar.a2 = measuredWidth3;
                    uvbVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    uvbVar.X0();
                }
            }
            if (!uvbVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        uvbVar.d2 = measuredWidth2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.H = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // ne0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.H == drawable || super.verifyDrawable(drawable);
    }
}

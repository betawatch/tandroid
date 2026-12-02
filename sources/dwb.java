// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dwb extends af0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final /* synthetic */ nwb L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwb(nwb nwbVar, Activity activity) {
        super(activity);
        this.L = nwbVar;
        this.I = true;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        return this.H;
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        this.J = 0.0f;
        this.K = 0.0f;
        boolean z = this.I;
        nwb nwbVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if ((drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof nl7)) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.H.draw(canvas);
            } else if (drawable instanceof BitmapDrawable) {
                if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                    canvas.save();
                    float f = 2.0f / ol.p;
                    canvas.scale(f, f);
                    this.H.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                    this.H.draw(canvas);
                    canvas.restore();
                } else {
                    int measuredHeight = getMeasuredHeight();
                    float max = Math.max(getMeasuredWidth() / this.H.getIntrinsicWidth(), measuredHeight / this.H.getIntrinsicHeight());
                    int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * nwbVar.A1);
                    int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * nwbVar.A1);
                    int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                    int i = (measuredHeight - ceil2) / 2;
                    this.K = i;
                    this.H.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                    this.H.draw(canvas);
                }
            }
        }
        if (nwbVar.c2) {
            if (!nwbVar.c.isFinished() && nwbVar.c.computeScrollOffset()) {
                if (nwbVar.c.getStartX() < nwbVar.Y1 && nwbVar.c.getStartX() > 0) {
                    nwbVar.Z1 = nwbVar.c.getCurrX();
                }
                nwbVar.X0();
                invalidate();
            }
            canvas.save();
            float f2 = -nwbVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (nwbVar.O1) {
            float f3 = nwbVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(lo2.o(-16777216, (int) (f3 * 255.0f * nwbVar.q1)));
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        nwb nwbVar = this.L;
        e2d e2dVar = nwbVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        e2dVar.getClass();
        float a = e2d.a(measuredWidth, measuredHeight);
        nwbVar.A1 = a;
        if (nwbVar.G1) {
            setScaleX(a);
            setScaleY(nwbVar.A1);
        }
        if (nwbVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (nwbVar.d2 != measuredWidth2) {
            nwbVar.c2 = false;
            if (nwbVar.E1 != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / nwbVar.E1.getHeight()) * r1.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    nwbVar.c2 = true;
                    nwbVar.b2 = (int) ((nwbVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    nwbVar.Z1 = measuredWidth3;
                    nwbVar.a2 = measuredWidth3;
                    nwbVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    nwbVar.X0();
                }
            }
            if (!nwbVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        nwbVar.d2 = measuredWidth2;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.H = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // af0, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.H == drawable || super.verifyDrawable(drawable);
    }
}

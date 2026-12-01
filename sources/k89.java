// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class k89 extends o54 {
    public boolean A0;
    public float B0;
    public qra s0;
    public cfb t0;
    public cfb u0;
    public h89 v0;
    public h89 w0;
    public o99 x0;
    public lm y0;
    public lm z0;

    @Override // o54, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qra qraVar = this.s0;
        int padding = getPadding();
        float e = this.z0.e(false, 1.0f);
        if (e == 1.0f) {
            this.u0 = null;
        }
        canvas.save();
        float f = this.B0;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        cfb cfbVar = this.u0;
        if (cfbVar != null) {
            cfbVar.e = (int) ((1.0f - e) * 255.0f);
            cfbVar.setBounds(padding, padding, ((int) qraVar.a) - padding, ((int) qraVar.b) - padding);
            this.u0.draw(canvas);
        }
        cfb cfbVar2 = this.t0;
        cfbVar2.e = (int) (e * 255.0f);
        cfbVar2.setBounds(padding, padding, ((int) qraVar.a) - padding, ((int) qraVar.b) - padding);
        this.t0.draw(canvas);
        Rect rect = gl.Q;
        float width = (this.t0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.t0.getBounds().centerX() - width), (int) (this.t0.getBounds().centerY() - width), (int) (this.t0.getBounds().centerX() + width), (int) (this.t0.getBounds().centerY() + width));
        float e2 = this.y0.e(false, 1.0f);
        this.v0.c(rect);
        this.w0.c(rect);
        this.v0.d(this.t0.a == 1 ? -1 : -16777216);
        if (e2 == 1.0f) {
            this.v0.a(canvas);
        } else {
            canvas.save();
            float f2 = 1.0f - e2;
            canvas.scale(f2, f2, rect.centerX(), rect.top);
            h89 h89Var = this.w0;
            h89Var.h = f2;
            h89Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(e2, e2, rect.centerX(), rect.bottom);
            h89 h89Var2 = this.v0;
            h89Var2.h = e2;
            h89Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public o99 getCurrentReaction() {
        return this.x0;
    }

    @Override // o54
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // o54
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.s0.b - gl.M(84.0f)) / 2.0f);
    }

    @Override // o54
    public ra9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ra9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new ra9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // o54
    public final void k() {
        qra qraVar = this.s0;
        float f = qraVar.a / 2.0f;
        float f2 = qraVar.b / 2.0f;
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.v0.b(true);
        this.w0.b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.v0.b(false);
        this.w0.b(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qra qraVar = this.s0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) qraVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) qraVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        cfb cfbVar = this.t0;
        if (z) {
            this.u0 = cfbVar;
            cfb cfbVar2 = new cfb(this);
            this.t0 = cfbVar2;
            if (this.u0.a != 1) {
                cfbVar2.a();
            }
            this.t0.b(this.A0, false);
            this.t0.c(getScaleX());
            this.z0.e(true, 0.0f);
        } else {
            cfbVar.a();
        }
        invalidate();
    }

    public final void r(boolean z) {
        boolean z2 = !this.A0;
        this.A0 = z2;
        if (!z) {
            this.t0.b(z2, z);
            return;
        }
        boolean[] zArr = {false};
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new kk(this, zArr, (byte) 24));
        ofFloat.addListener(new ki8((Object) this, (Object) zArr, (byte) 5));
        ofFloat.setInterpolator(q53.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(o99 o99Var, boolean z) {
        if (Objects.equals(this.x0, o99Var)) {
            return;
        }
        if (!z) {
            this.x0 = o99Var;
            this.v0.e(o99Var);
            invalidate();
            return;
        }
        this.x0 = o99Var;
        this.w0.e(o99Var);
        h89 h89Var = this.v0;
        this.v0 = this.w0;
        this.w0 = h89Var;
        this.y0.e(true, 0.0f);
        invalidate();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            super.setScaleX(f);
            this.t0.c(f);
            invalidate();
        }
    }
}

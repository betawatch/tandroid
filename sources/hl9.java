// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hl9 extends db4 {
    public jm9 A0;
    public go B0;
    public go C0;
    public boolean D0;
    public float E0;
    public v5b v0;
    public stb w0;
    public stb x0;
    public el9 y0;
    public el9 z0;

    @Override // db4, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v5b v5bVar = this.v0;
        int padding = getPadding();
        float f = this.C0.f(false, 1.0f);
        if (f == 1.0f) {
            this.x0 = null;
        }
        canvas.save();
        float f2 = this.E0;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        stb stbVar = this.x0;
        if (stbVar != null) {
            stbVar.e = (int) ((1.0f - f) * 255.0f);
            stbVar.setBounds(padding, padding, ((int) v5bVar.a) - padding, ((int) v5bVar.b) - padding);
            this.x0.draw(canvas);
        }
        stb stbVar2 = this.w0;
        stbVar2.e = (int) (f * 255.0f);
        stbVar2.setBounds(padding, padding, ((int) v5bVar.a) - padding, ((int) v5bVar.b) - padding);
        this.w0.draw(canvas);
        Rect rect = an.Q;
        float width = (this.w0.getBounds().width() * 0.61f) / 2.0f;
        rect.set((int) (this.w0.getBounds().centerX() - width), (int) (this.w0.getBounds().centerY() - width), (int) (this.w0.getBounds().centerX() + width), (int) (this.w0.getBounds().centerY() + width));
        float f3 = this.B0.f(false, 1.0f);
        this.y0.c(rect);
        this.z0.c(rect);
        this.y0.d(this.w0.a == 1 ? -1 : -16777216);
        if (f3 == 1.0f) {
            this.y0.a(canvas);
        } else {
            canvas.save();
            float f4 = 1.0f - f3;
            canvas.scale(f4, f4, rect.centerX(), rect.top);
            el9 el9Var = this.z0;
            el9Var.h = f4;
            el9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f3, f3, rect.centerX(), rect.bottom);
            el9 el9Var2 = this.y0;
            el9Var2.h = f3;
            el9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public jm9 getCurrentReaction() {
        return this.A0;
    }

    @Override // db4
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // db4
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.v0.b - an.M(84.0f)) / 2.0f);
    }

    @Override // db4
    public mn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new mn9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new mn9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // db4
    public final void k() {
        v5b v5bVar = this.v0;
        float f = v5bVar.a / 2.0f;
        float f2 = v5bVar.b / 2.0f;
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y0.b(true);
        this.z0.b(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y0.b(false);
        this.z0.b(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        v5b v5bVar = this.v0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) v5bVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) v5bVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        stb stbVar = this.w0;
        if (z) {
            this.x0 = stbVar;
            stb stbVar2 = new stb(this);
            this.w0 = stbVar2;
            if (this.x0.a != 1) {
                stbVar2.a();
            }
            this.w0.b(this.D0, false);
            this.w0.c(getScaleX());
            this.C0.f(true, 0.0f);
        } else {
            stbVar.a();
        }
        invalidate();
    }

    public final void r(boolean z) {
        boolean z2 = !this.D0;
        this.D0 = z2;
        if (!z) {
            this.w0.b(z2, z);
            return;
        }
        boolean[] zArr = {false};
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new em(this, zArr, (byte) 26));
        ofFloat.addListener(new ah8((Object) this, (Object) zArr, (byte) 7));
        ofFloat.setInterpolator(d93.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(jm9 jm9Var, boolean z) {
        if (Objects.equals(this.A0, jm9Var)) {
            return;
        }
        if (!z) {
            this.A0 = jm9Var;
            this.y0.e(jm9Var);
            invalidate();
            return;
        }
        this.A0 = jm9Var;
        this.z0.e(jm9Var);
        el9 el9Var = this.y0;
        this.y0 = this.z0;
        this.z0 = el9Var;
        this.B0.f(true, 0.0f);
        invalidate();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            super.setScaleX(f);
            this.w0.c(f);
            invalidate();
        }
    }
}

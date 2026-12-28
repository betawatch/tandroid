// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class hc9 extends n74 {
    public id9 A0;
    public sn B0;
    public sn C0;
    public boolean D0;
    public float E0;
    public uua v0;
    public eib w0;
    public eib x0;
    public ec9 y0;
    public ec9 z0;

    @Override // n74, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        uua uuaVar = this.v0;
        int padding = getPadding();
        float f = this.C0.f(false, 1.0f);
        if (f == 1.0f) {
            this.x0 = null;
        }
        canvas.save();
        float f2 = this.E0;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        eib eibVar = this.x0;
        if (eibVar != null) {
            eibVar.e = (int) ((1.0f - f) * 255.0f);
            eibVar.setBounds(padding, padding, ((int) uuaVar.a) - padding, ((int) uuaVar.b) - padding);
            this.x0.draw(canvas);
        }
        eib eibVar2 = this.w0;
        eibVar2.e = (int) (f * 255.0f);
        eibVar2.setBounds(padding, padding, ((int) uuaVar.a) - padding, ((int) uuaVar.b) - padding);
        this.w0.draw(canvas);
        Rect rect = nm.Q;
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
            ec9 ec9Var = this.z0;
            ec9Var.h = f4;
            ec9Var.a(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(f3, f3, rect.centerX(), rect.bottom);
            ec9 ec9Var2 = this.y0;
            ec9Var2.h = f3;
            ec9Var2.a(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public id9 getCurrentReaction() {
        return this.A0;
    }

    @Override // n74
    public float getMaxScale() {
        return 1.8f;
    }

    @Override // n74
    public float getMinScale() {
        return 0.5f;
    }

    public int getPadding() {
        return (int) ((this.v0.b - nm.M(84.0f)) / 2.0f);
    }

    @Override // n74
    public ie9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new ie9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.4f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new ie9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    @Override // n74
    public final void k() {
        uua uuaVar = this.v0;
        float f = uuaVar.a / 2.0f;
        float f2 = uuaVar.b / 2.0f;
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
        uua uuaVar = this.v0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) uuaVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) uuaVar.b, TLObject.FLAG_30));
    }

    public final void q(boolean z) {
        eib eibVar = this.w0;
        if (z) {
            this.x0 = eibVar;
            eib eibVar2 = new eib(this);
            this.w0 = eibVar2;
            if (this.x0.a != 1) {
                eibVar2.a();
            }
            this.w0.b(this.D0, false);
            this.w0.c(getScaleX());
            this.C0.f(true, 0.0f);
        } else {
            eibVar.a();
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
        ofFloat.addUpdateListener(new rl(this, zArr, (byte) 26));
        ofFloat.addListener(new e98((Object) this, (Object) zArr, (byte) 7));
        ofFloat.setInterpolator(h63.g);
        ofFloat.setDuration(350L);
        ofFloat.start();
    }

    public final void s(id9 id9Var, boolean z) {
        if (Objects.equals(this.A0, id9Var)) {
            return;
        }
        if (!z) {
            this.A0 = id9Var;
            this.y0.e(id9Var);
            invalidate();
            return;
        }
        this.A0 = id9Var;
        this.z0.e(id9Var);
        ec9 ec9Var = this.y0;
        this.y0 = this.z0;
        this.z0 = ec9Var;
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

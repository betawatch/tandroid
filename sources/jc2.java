// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class jc2 extends fo1 {
    public q8 B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public final RectF G0;

    public jc2(h8c h8cVar, Context context, boolean z) {
        super(h8cVar, context, z);
        this.G0 = new RectF();
    }

    @Override // fo1
    public void E(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        j0();
        canvas.save();
        canvas.translate(this.C0, this.D0);
        this.B0.b(canvas);
        if (getDelegate() == null || getDelegate().f()) {
            this.B0.e(canvas);
        }
        canvas.restore();
    }

    @Override // fo1
    public final void F(Canvas canvas, Paint paint, boolean z) {
        if (this.B0 == null) {
            return;
        }
        j0();
        q8 q8Var = this.B0;
        RectF rectF = this.G0;
        q8Var.d(rectF);
        rectF.offset(this.C0, this.D0);
        Paint paint2 = this.r0;
        int alpha = paint2.getAlpha();
        if (this.q0 > 0.0f && z) {
            paint2.setAlpha((int) (getAlpha() * alpha));
        }
        this.B0.k(canvas, rectF, paint, this.q0 > 0.0f ? paint2 : null);
        paint2.setAlpha(alpha);
    }

    @Override // fo1
    public final void H(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        j0();
        canvas.save();
        canvas.translate(this.C0, this.D0);
        this.B0.e(canvas);
        canvas.restore();
    }

    @Override // fo1
    public int W() {
        q8 q8Var = this.B0;
        if (q8Var == null) {
            return -1;
        }
        return this.B0.j() + ((int) (this.B0.getHeight() + q8Var.f(getTextBottom())));
    }

    @Override // fo1
    public boolean X(MotionEvent motionEvent, boolean z) {
        q8 q8Var;
        if (z || (q8Var = this.B0) == null) {
            return false;
        }
        if (!q8Var.g((this.M / 2.0f) + this.C0, this.D0 + getPaddingTop(), motionEvent)) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            this.E0 = motionEvent.getX();
            this.F0 = motionEvent.getY();
            q();
            return true;
        }
        if (motionEvent.getAction() != 2) {
            k();
            return true;
        }
        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (Math.abs(motionEvent.getX() - this.E0) <= scaledTouchSlop && Math.abs(motionEvent.getY() - this.F0) <= scaledTouchSlop) {
            return true;
        }
        k();
        return true;
    }

    @Override // fo1, f38
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        fi7 messageObject;
        if (i == j38.P3) {
            invalidate();
            return;
        }
        if (i == j38.Z2 || i == j38.L3 || i == j38.a3) {
            fi7 messageObject2 = getMessageObject();
            if (messageObject2 != null) {
                c0(messageObject2, true);
                return;
            }
            return;
        }
        if (i != j38.A0) {
            super.didReceivedNotification(i, i2, objArr);
        } else {
            if (!Objects.equals(objArr[0], hwc.h(getCurrentAccount()).f0) || (messageObject = getMessageObject()) == null) {
                return;
            }
            c0(messageObject, true);
        }
    }

    @Override // fo1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // fo1, di0
    public int getBoundsLeft() {
        fi7 fi7Var;
        if (this.B0 == null) {
            return super.getBoundsLeft();
        }
        j0();
        q8 q8Var = this.B0;
        RectF rectF = this.G0;
        q8Var.d(rectF);
        int i = (int) (this.C0 + rectF.left);
        int i2 = this.M / 2;
        if (this.x.b != null && ((fi7Var = this.g0) == null || !fi7Var.k2)) {
            i = Math.min(getPillLeft(), i);
        }
        return i2 + i;
    }

    @Override // fo1, di0
    public int getBoundsRight() {
        fi7 fi7Var;
        if (this.B0 == null) {
            return super.getBoundsRight();
        }
        j0();
        this.B0.d(this.G0);
        int ceil = (int) Math.ceil(this.C0 + r1.right);
        int i = this.M / 2;
        if (this.x.b != null && ((fi7Var = this.g0) == null || !fi7Var.k2)) {
            ceil = Math.max(getPillRight(), ceil);
        }
        return i + ceil;
    }

    @Override // fo1, ax5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // fo1
    public xh7 getCurrentPosition() {
        return null;
    }

    @Override // fo1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // fo1, ax5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public abstract q8 i0(fi7 fi7Var, boolean z);

    public void j0() {
        if (this.B0 != null) {
            this.C0 = (getWidth() - this.B0.getWidth()) / 2.0f;
            this.D0 = this.B0.f(getTextBottom());
        }
    }

    @Override // fo1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int currentAccount = getCurrentAccount();
        j38.f(currentAccount).b(this, j38.Z2);
        j38.f(currentAccount).b(this, j38.a3);
        j38.f(currentAccount).b(this, j38.L3);
        j38.f(currentAccount).b(this, j38.A0);
        j38.e().b(this, j38.P3);
        q8 q8Var = this.B0;
        if (q8Var != null) {
            q8Var.h();
        }
    }

    @Override // fo1, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int currentAccount = getCurrentAccount();
        j38.f(currentAccount).n(this, j38.Z2);
        j38.f(currentAccount).n(this, j38.a3);
        j38.f(currentAccount).n(this, j38.L3);
        j38.f(currentAccount).n(this, j38.A0);
        j38.e().n(this, j38.P3);
        q8 q8Var = this.B0;
        if (q8Var != null) {
            q8Var.c();
        }
    }

    public final void setCard(q8 q8Var) {
        q8 q8Var2 = this.B0;
        if (q8Var2 != q8Var) {
            if (q8Var2 != null && this.s0) {
                q8Var2.c();
            }
            this.B0 = q8Var;
            if (q8Var == null || !this.s0) {
                return;
            }
            q8Var.h();
        }
    }

    @Override // fo1
    public void t(fi7 fi7Var, boolean z, boolean z2) {
        setCard(z ? i0(fi7Var, z2) : null);
    }

    @Override // fo1
    public final boolean x() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var.i();
    }
}

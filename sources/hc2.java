// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class hc2 extends do1 {
    public q8 B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public final RectF G0;

    public hc2(z6c z6cVar, Context context, boolean z) {
        super(z6cVar, context, z);
        this.G0 = new RectF();
    }

    @Override // do1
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

    @Override // do1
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

    @Override // do1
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

    @Override // do1
    public int W() {
        q8 q8Var = this.B0;
        if (q8Var == null) {
            return -1;
        }
        return this.B0.j() + ((int) (this.B0.getHeight() + q8Var.f(getTextBottom())));
    }

    @Override // do1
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

    @Override // do1, r28
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        qh7 messageObject;
        if (i == v28.P3) {
            invalidate();
            return;
        }
        if (i == v28.Z2 || i == v28.L3 || i == v28.a3) {
            qh7 messageObject2 = getMessageObject();
            if (messageObject2 != null) {
                c0(messageObject2, true);
                return;
            }
            return;
        }
        if (i != v28.A0) {
            super.didReceivedNotification(i, i2, objArr);
        } else {
            if (!Objects.equals(objArr[0], yuc.h(getCurrentAccount()).f0) || (messageObject = getMessageObject()) == null) {
                return;
            }
            c0(messageObject, true);
        }
    }

    @Override // do1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // do1, di0
    public int getBoundsLeft() {
        qh7 qh7Var;
        if (this.B0 == null) {
            return super.getBoundsLeft();
        }
        j0();
        q8 q8Var = this.B0;
        RectF rectF = this.G0;
        q8Var.d(rectF);
        int i = (int) (this.C0 + rectF.left);
        int i2 = this.M / 2;
        if (this.x.b != null && ((qh7Var = this.g0) == null || !qh7Var.k2)) {
            i = Math.min(getPillLeft(), i);
        }
        return i2 + i;
    }

    @Override // do1, di0
    public int getBoundsRight() {
        qh7 qh7Var;
        if (this.B0 == null) {
            return super.getBoundsRight();
        }
        j0();
        this.B0.d(this.G0);
        int ceil = (int) Math.ceil(this.C0 + r1.right);
        int i = this.M / 2;
        if (this.x.b != null && ((qh7Var = this.g0) == null || !qh7Var.k2)) {
            ceil = Math.max(getPillRight(), ceil);
        }
        return i + ceil;
    }

    @Override // do1, ww5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // do1
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override // do1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // do1, ww5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public abstract q8 i0(qh7 qh7Var, boolean z);

    public void j0() {
        if (this.B0 != null) {
            this.C0 = (getWidth() - this.B0.getWidth()) / 2.0f;
            this.D0 = this.B0.f(getTextBottom());
        }
    }

    @Override // do1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int currentAccount = getCurrentAccount();
        v28.f(currentAccount).b(this, v28.Z2);
        v28.f(currentAccount).b(this, v28.a3);
        v28.f(currentAccount).b(this, v28.L3);
        v28.f(currentAccount).b(this, v28.A0);
        v28.e().b(this, v28.P3);
        q8 q8Var = this.B0;
        if (q8Var != null) {
            q8Var.h();
        }
    }

    @Override // do1, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int currentAccount = getCurrentAccount();
        v28.f(currentAccount).n(this, v28.Z2);
        v28.f(currentAccount).n(this, v28.a3);
        v28.f(currentAccount).n(this, v28.L3);
        v28.f(currentAccount).n(this, v28.A0);
        v28.e().n(this, v28.P3);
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

    @Override // do1
    public void t(qh7 qh7Var, boolean z, boolean z2) {
        setCard(z ? i0(qh7Var, z2) : null);
    }

    @Override // do1
    public final boolean x() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var.i();
    }
}

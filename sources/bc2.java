// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class bc2 extends zn1 {
    public q8 B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public final RectF G0;

    public bc2(krd krdVar, Context context, boolean z) {
        super(krdVar, context, z);
        this.G0 = new RectF();
    }

    @Override // zn1
    public void C(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        k0();
        canvas.save();
        canvas.translate(this.C0, this.D0);
        this.B0.b(canvas);
        if (getDelegate() == null || getDelegate().i()) {
            this.B0.e(canvas);
        }
        canvas.restore();
    }

    @Override // zn1
    public final void D(Canvas canvas, Paint paint, boolean z) {
        if (this.B0 == null) {
            return;
        }
        k0();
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

    @Override // zn1
    public final void E(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        k0();
        canvas.save();
        canvas.translate(this.C0, this.D0);
        this.B0.e(canvas);
        canvas.restore();
    }

    @Override // zn1
    public int W() {
        q8 q8Var = this.B0;
        if (q8Var == null) {
            return -1;
        }
        return this.B0.j() + ((int) (this.B0.getHeight() + q8Var.f(getTextBottom())));
    }

    @Override // zn1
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

    @Override // zn1, a38
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        vh7 messageObject;
        if (i == e38.P3) {
            invalidate();
            return;
        }
        if (i == e38.Z2 || i == e38.L3 || i == e38.a3) {
            vh7 messageObject2 = getMessageObject();
            if (messageObject2 != null) {
                c0(messageObject2, true);
                return;
            }
            return;
        }
        if (i != e38.A0) {
            super.didReceivedNotification(i, i2, objArr);
        } else {
            if (!Objects.equals(objArr[0], mfe.h(getCurrentAccount()).f0) || (messageObject = getMessageObject()) == null) {
                return;
            }
            c0(messageObject, true);
        }
    }

    @Override // zn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // zn1, ai0
    public int getBoundsLeft() {
        vh7 vh7Var;
        if (this.B0 == null) {
            return super.getBoundsLeft();
        }
        k0();
        q8 q8Var = this.B0;
        RectF rectF = this.G0;
        q8Var.d(rectF);
        int i = (int) (this.C0 + rectF.left);
        int i2 = this.M / 2;
        if (this.x.b != null && ((vh7Var = this.g0) == null || !vh7Var.k2)) {
            i = Math.min(getPillLeft(), i);
        }
        return i2 + i;
    }

    @Override // zn1, ai0
    public int getBoundsRight() {
        vh7 vh7Var;
        if (this.B0 == null) {
            return super.getBoundsRight();
        }
        k0();
        this.B0.d(this.G0);
        int ceil = (int) Math.ceil(this.C0 + r1.right);
        int i = this.M / 2;
        if (this.x.b != null && ((vh7Var = this.g0) == null || !vh7Var.k2)) {
            ceil = Math.max(getPillRight(), ceil);
        }
        return i + ceil;
    }

    @Override // zn1, rw5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // zn1
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override // zn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // zn1, rw5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public abstract q8 j0(vh7 vh7Var, boolean z);

    public void k0() {
        if (this.B0 != null) {
            this.C0 = (getWidth() - this.B0.getWidth()) / 2.0f;
            this.D0 = this.B0.f(getTextBottom());
        }
    }

    @Override // zn1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int currentAccount = getCurrentAccount();
        e38.f(currentAccount).b(this, e38.Z2);
        e38.f(currentAccount).b(this, e38.a3);
        e38.f(currentAccount).b(this, e38.L3);
        e38.f(currentAccount).b(this, e38.A0);
        e38.e().b(this, e38.P3);
        q8 q8Var = this.B0;
        if (q8Var != null) {
            q8Var.h();
        }
    }

    @Override // zn1, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int currentAccount = getCurrentAccount();
        e38.f(currentAccount).n(this, e38.Z2);
        e38.f(currentAccount).n(this, e38.a3);
        e38.f(currentAccount).n(this, e38.L3);
        e38.f(currentAccount).n(this, e38.A0);
        e38.e().n(this, e38.P3);
        q8 q8Var = this.B0;
        if (q8Var != null) {
            q8Var.c();
        }
    }

    @Override // zn1
    public void r(vh7 vh7Var, boolean z, boolean z2) {
        setCard(z ? j0(vh7Var, z2) : null);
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

    @Override // zn1
    public final boolean u() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var.i();
    }
}

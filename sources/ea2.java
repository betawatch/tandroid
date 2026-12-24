// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class ea2 extends im1 {
    public float A0;
    public float B0;
    public float C0;
    public final RectF D0;
    public q8 y0;
    public float z0;

    public ea2(k0c k0cVar, Context context, boolean z) {
        super(k0cVar, context, z);
        this.D0 = new RectF();
    }

    @Override // im1
    public void H(Canvas canvas) {
        if (this.y0 == null) {
            return;
        }
        k0();
        canvas.save();
        canvas.translate(this.z0, this.A0);
        this.y0.b(canvas);
        if (getDelegate() == null || getDelegate().i()) {
            this.y0.e(canvas);
        }
        canvas.restore();
    }

    @Override // im1
    public final void I(Canvas canvas, Paint paint, boolean z) {
        if (this.y0 == null) {
            return;
        }
        k0();
        q8 q8Var = this.y0;
        RectF rectF = this.D0;
        q8Var.d(rectF);
        rectF.offset(this.z0, this.A0);
        Paint paint2 = this.o0;
        int alpha = paint2.getAlpha();
        if (this.n0 > 0.0f && z) {
            paint2.setAlpha((int) (getAlpha() * alpha));
        }
        this.y0.k(canvas, rectF, paint, this.n0 > 0.0f ? paint2 : null);
        paint2.setAlpha(alpha);
    }

    @Override // im1
    public final void J(Canvas canvas) {
        if (this.y0 == null) {
            return;
        }
        k0();
        canvas.save();
        canvas.translate(this.z0, this.A0);
        this.y0.e(canvas);
        canvas.restore();
    }

    @Override // im1
    public int Y() {
        q8 q8Var = this.y0;
        if (q8Var == null) {
            return -1;
        }
        return this.y0.j() + ((int) (this.y0.getHeight() + q8Var.f(getTextBottom())));
    }

    @Override // im1
    public boolean Z(MotionEvent motionEvent, boolean z) {
        q8 q8Var;
        if (z || (q8Var = this.y0) == null) {
            return false;
        }
        if (!q8Var.g((this.J / 2.0f) + this.z0, this.A0 + getPaddingTop(), motionEvent)) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            this.B0 = motionEvent.getX();
            this.C0 = motionEvent.getY();
            t();
            return true;
        }
        if (motionEvent.getAction() != 2) {
            n();
            return true;
        }
        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (Math.abs(motionEvent.getX() - this.B0) <= scaledTouchSlop && Math.abs(motionEvent.getY() - this.C0) <= scaledTouchSlop) {
            return true;
        }
        n();
        return true;
    }

    @Override // im1, tw7
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        fc7 messageObject;
        if (i == xw7.P3) {
            invalidate();
            return;
        }
        if (i == xw7.Z2 || i == xw7.L3 || i == xw7.a3) {
            fc7 messageObject2 = getMessageObject();
            if (messageObject2 != null) {
                d0(messageObject2, true);
                return;
            }
            return;
        }
        if (i != xw7.A0) {
            super.didReceivedNotification(i, i2, objArr);
        } else {
            if (!Objects.equals(objArr[0], znc.h(getCurrentAccount()).c0) || (messageObject = getMessageObject()) == null) {
                return;
            }
            d0(messageObject, true);
        }
    }

    @Override // im1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // im1, rg0
    public int getBoundsLeft() {
        fc7 fc7Var;
        if (this.y0 == null) {
            return super.getBoundsLeft();
        }
        k0();
        q8 q8Var = this.y0;
        RectF rectF = this.D0;
        q8Var.d(rectF);
        int i = (int) (this.z0 + rectF.left);
        int i2 = this.J / 2;
        if (this.x.b != null && ((fc7Var = this.d0) == null || !fc7Var.k2)) {
            i = Math.min(getPillLeft(), i);
        }
        return i2 + i;
    }

    @Override // im1, rg0
    public int getBoundsRight() {
        fc7 fc7Var;
        if (this.y0 == null) {
            return super.getBoundsRight();
        }
        k0();
        this.y0.d(this.D0);
        int ceil = (int) Math.ceil(this.z0 + r1.right);
        int i = this.J / 2;
        if (this.x.b != null && ((fc7Var = this.d0) == null || !fc7Var.k2)) {
            ceil = Math.max(getPillRight(), ceil);
        }
        return i + ceil;
    }

    @Override // im1, mr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // im1
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override // im1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // im1, mr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public abstract q8 j0(fc7 fc7Var, boolean z);

    public void k0() {
        if (this.y0 != null) {
            this.z0 = (getWidth() - this.y0.getWidth()) / 2.0f;
            this.A0 = this.y0.f(getTextBottom());
        }
    }

    @Override // im1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int currentAccount = getCurrentAccount();
        xw7.f(currentAccount).b(this, xw7.Z2);
        xw7.f(currentAccount).b(this, xw7.a3);
        xw7.f(currentAccount).b(this, xw7.L3);
        xw7.f(currentAccount).b(this, xw7.A0);
        xw7.e().b(this, xw7.P3);
        q8 q8Var = this.y0;
        if (q8Var != null) {
            q8Var.h();
        }
    }

    @Override // im1, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int currentAccount = getCurrentAccount();
        xw7.f(currentAccount).n(this, xw7.Z2);
        xw7.f(currentAccount).n(this, xw7.a3);
        xw7.f(currentAccount).n(this, xw7.L3);
        xw7.f(currentAccount).n(this, xw7.A0);
        xw7.e().n(this, xw7.P3);
        q8 q8Var = this.y0;
        if (q8Var != null) {
            q8Var.c();
        }
    }

    public final void setCard(q8 q8Var) {
        q8 q8Var2 = this.y0;
        if (q8Var2 != q8Var) {
            if (q8Var2 != null && this.p0) {
                q8Var2.c();
            }
            this.y0 = q8Var;
            if (q8Var == null || !this.p0) {
                return;
            }
            q8Var.h();
        }
    }

    @Override // im1
    public void u(fc7 fc7Var, boolean z, boolean z2) {
        setCard(z ? j0(fc7Var, z2) : null);
    }

    @Override // im1
    public final boolean z() {
        q8 q8Var = this.y0;
        return q8Var != null && q8Var.i();
    }
}

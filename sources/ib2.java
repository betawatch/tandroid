// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class ib2 extends hn1 {
    public q8 B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public final RectF G0;

    public ib2(f6c f6cVar, Context context, boolean z) {
        super(f6cVar, context, z);
        this.G0 = new RectF();
    }

    @Override // hn1
    public void G(Canvas canvas) {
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

    @Override // hn1
    public final void H(Canvas canvas, Paint paint, boolean z) {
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

    @Override // hn1
    public final void I(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        k0();
        canvas.save();
        canvas.translate(this.C0, this.D0);
        this.B0.e(canvas);
        canvas.restore();
    }

    @Override // hn1
    public int Y() {
        q8 q8Var = this.B0;
        if (q8Var == null) {
            return -1;
        }
        return this.B0.j() + ((int) (this.B0.getHeight() + q8Var.f(getTextBottom())));
    }

    @Override // hn1
    public boolean Z(MotionEvent motionEvent, boolean z) {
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
            t();
            return true;
        }
        if (motionEvent.getAction() != 2) {
            o();
            return true;
        }
        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (Math.abs(motionEvent.getX() - this.E0) <= scaledTouchSlop && Math.abs(motionEvent.getY() - this.F0) <= scaledTouchSlop) {
            return true;
        }
        o();
        return true;
    }

    @Override // hn1, r18
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        ug7 messageObject;
        if (i == v18.M3) {
            invalidate();
            return;
        }
        if (i == v18.Z2 || i == v18.I3 || i == v18.a3) {
            ug7 messageObject2 = getMessageObject();
            if (messageObject2 != null) {
                d0(messageObject2, true);
                return;
            }
            return;
        }
        if (i != v18.A0) {
            super.didReceivedNotification(i, i2, objArr);
        } else {
            if (!Objects.equals(objArr[0], ztc.h(getCurrentAccount()).f0) || (messageObject = getMessageObject()) == null) {
                return;
            }
            d0(messageObject, true);
        }
    }

    @Override // hn1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // hn1, ch0
    public int getBoundsLeft() {
        ug7 ug7Var;
        if (this.B0 == null) {
            return super.getBoundsLeft();
        }
        k0();
        q8 q8Var = this.B0;
        RectF rectF = this.G0;
        q8Var.d(rectF);
        int i = (int) (this.C0 + rectF.left);
        int i2 = this.M / 2;
        if (this.x.b != null && ((ug7Var = this.g0) == null || !ug7Var.j2)) {
            i = Math.min(getPillLeft(), i);
        }
        return i2 + i;
    }

    @Override // hn1, ch0
    public int getBoundsRight() {
        ug7 ug7Var;
        if (this.B0 == null) {
            return super.getBoundsRight();
        }
        k0();
        this.B0.d(this.G0);
        int ceil = (int) Math.ceil(this.C0 + r1.right);
        int i = this.M / 2;
        if (this.x.b != null && ((ug7Var = this.g0) == null || !ug7Var.j2)) {
            ceil = Math.max(getPillRight(), ceil);
        }
        return i + ceil;
    }

    @Override // hn1, tv5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // hn1
    public mg7 getCurrentPosition() {
        return null;
    }

    @Override // hn1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // hn1, tv5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public abstract q8 j0(ug7 ug7Var, boolean z);

    public void k0() {
        if (this.B0 != null) {
            this.C0 = (getWidth() - this.B0.getWidth()) / 2.0f;
            this.D0 = this.B0.f(getTextBottom());
        }
    }

    @Override // hn1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int currentAccount = getCurrentAccount();
        v18.f(currentAccount).b(this, v18.Z2);
        v18.f(currentAccount).b(this, v18.a3);
        v18.f(currentAccount).b(this, v18.I3);
        v18.f(currentAccount).b(this, v18.A0);
        v18.e().b(this, v18.M3);
        q8 q8Var = this.B0;
        if (q8Var != null) {
            q8Var.h();
        }
    }

    @Override // hn1, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int currentAccount = getCurrentAccount();
        v18.f(currentAccount).n(this, v18.Z2);
        v18.f(currentAccount).n(this, v18.a3);
        v18.f(currentAccount).n(this, v18.I3);
        v18.f(currentAccount).n(this, v18.A0);
        v18.e().n(this, v18.M3);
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

    @Override // hn1
    public void v(ug7 ug7Var, boolean z, boolean z2) {
        setCard(z ? j0(ug7Var, z2) : null);
    }

    @Override // hn1
    public final boolean y() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var.i();
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class t82 extends wl1 {
    public q8 B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public final RectF G0;

    public t82(wue wueVar, Context context, boolean z) {
        super(wueVar, context, z);
        this.G0 = new RectF();
    }

    @Override // wl1
    public void C(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        j0();
        canvas.save();
        canvas.translate(this.C0, this.D0);
        this.B0.b(canvas);
        if (getDelegate() == null || getDelegate().i()) {
            this.B0.e(canvas);
        }
        canvas.restore();
    }

    @Override // wl1
    public final void D(Canvas canvas, Paint paint, boolean z) {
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

    @Override // wl1
    public final void E(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        j0();
        canvas.save();
        canvas.translate(this.C0, this.D0);
        this.B0.e(canvas);
        canvas.restore();
    }

    @Override // wl1
    public int X() {
        q8 q8Var = this.B0;
        if (q8Var == null) {
            return -1;
        }
        return this.B0.j() + ((int) (this.B0.getHeight() + q8Var.f(getTextBottom())));
    }

    @Override // wl1
    public boolean Y(MotionEvent motionEvent, boolean z) {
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
            s();
            return true;
        }
        if (motionEvent.getAction() != 2) {
            n();
            return true;
        }
        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (Math.abs(motionEvent.getX() - this.E0) <= scaledTouchSlop && Math.abs(motionEvent.getY() - this.F0) <= scaledTouchSlop) {
            return true;
        }
        n();
        return true;
    }

    @Override // wl1, ss7
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        z77 messageObject;
        if (i == ws7.P3) {
            invalidate();
            return;
        }
        if (i == ws7.Z2 || i == ws7.L3 || i == ws7.a3) {
            z77 messageObject2 = getMessageObject();
            if (messageObject2 != null) {
                c0(messageObject2, true);
                return;
            }
            return;
        }
        if (i != ws7.A0) {
            super.didReceivedNotification(i, i2, objArr);
        } else {
            if (!Objects.equals(objArr[0], zhf.h(getCurrentAccount()).f0) || (messageObject = getMessageObject()) == null) {
                return;
            }
            c0(messageObject, true);
        }
    }

    @Override // wl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // wl1, bh0
    public int getBoundsLeft() {
        z77 z77Var;
        if (this.B0 == null) {
            return super.getBoundsLeft();
        }
        j0();
        q8 q8Var = this.B0;
        RectF rectF = this.G0;
        q8Var.d(rectF);
        int i = (int) (this.C0 + rectF.left);
        int i2 = this.M / 2;
        if (this.x.b != null && ((z77Var = this.g0) == null || !z77Var.k2)) {
            i = Math.min(getPillLeft(), i);
        }
        return i2 + i;
    }

    @Override // wl1, bh0
    public int getBoundsRight() {
        z77 z77Var;
        if (this.B0 == null) {
            return super.getBoundsRight();
        }
        j0();
        this.B0.d(this.G0);
        int ceil = (int) Math.ceil(this.C0 + r1.right);
        int i = this.M / 2;
        if (this.x.b != null && ((z77Var = this.g0) == null || !z77Var.k2)) {
            ceil = Math.max(getPillRight(), ceil);
        }
        return i + ceil;
    }

    @Override // wl1, yn5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // wl1
    public r77 getCurrentPosition() {
        return null;
    }

    @Override // wl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // wl1, yn5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public abstract q8 i0(z77 z77Var, boolean z);

    public void j0() {
        if (this.B0 != null) {
            this.C0 = (getWidth() - this.B0.getWidth()) / 2.0f;
            this.D0 = this.B0.f(getTextBottom());
        }
    }

    @Override // wl1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int currentAccount = getCurrentAccount();
        ws7.f(currentAccount).b(this, ws7.Z2);
        ws7.f(currentAccount).b(this, ws7.a3);
        ws7.f(currentAccount).b(this, ws7.L3);
        ws7.f(currentAccount).b(this, ws7.A0);
        ws7.e().b(this, ws7.P3);
        q8 q8Var = this.B0;
        if (q8Var != null) {
            q8Var.h();
        }
    }

    @Override // wl1, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int currentAccount = getCurrentAccount();
        ws7.f(currentAccount).n(this, ws7.Z2);
        ws7.f(currentAccount).n(this, ws7.a3);
        ws7.f(currentAccount).n(this, ws7.L3);
        ws7.f(currentAccount).n(this, ws7.A0);
        ws7.e().n(this, ws7.P3);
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

    @Override // wl1
    public void t(z77 z77Var, boolean z, boolean z2) {
        setCard(z ? i0(z77Var, z2) : null);
    }

    @Override // wl1
    public final boolean w() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var.i();
    }
}

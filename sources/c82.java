// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class c82 extends pl1 {
    public q8 B0;
    public float C0;
    public float D0;
    public float E0;
    public float F0;
    public final RectF G0;

    public c82(ave aveVar, Context context, boolean z) {
        super(aveVar, context, z);
        this.G0 = new RectF();
    }

    @Override // pl1
    public void C(Canvas canvas) {
        if (this.B0 == null) {
            return;
        }
        j0();
        canvas.save();
        canvas.translate(this.C0, this.D0);
        this.B0.b(canvas);
        if (getDelegate() == null || getDelegate().l()) {
            this.B0.e(canvas);
        }
        canvas.restore();
    }

    @Override // pl1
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

    @Override // pl1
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

    @Override // pl1
    public int V() {
        q8 q8Var = this.B0;
        if (q8Var == null) {
            return -1;
        }
        return this.B0.j() + ((int) (this.B0.getHeight() + q8Var.f(getTextBottom())));
    }

    @Override // pl1
    public boolean W(MotionEvent motionEvent, boolean z) {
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
            m();
            return true;
        }
        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (Math.abs(motionEvent.getX() - this.E0) <= scaledTouchSlop && Math.abs(motionEvent.getY() - this.F0) <= scaledTouchSlop) {
            return true;
        }
        m();
        return true;
    }

    @Override // pl1, fq7
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        n57 messageObject;
        if (i == jq7.P3) {
            invalidate();
            return;
        }
        if (i == jq7.Z2 || i == jq7.L3 || i == jq7.a3) {
            n57 messageObject2 = getMessageObject();
            if (messageObject2 != null) {
                a0(messageObject2, true);
                return;
            }
            return;
        }
        if (i != jq7.A0) {
            super.didReceivedNotification(i, i2, objArr);
        } else {
            if (!Objects.equals(objArr[0], yhf.h(getCurrentAccount()).f0) || (messageObject = getMessageObject()) == null) {
                return;
            }
            a0(messageObject, true);
        }
    }

    @Override // pl1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // pl1, ah0
    public int getBoundsLeft() {
        n57 n57Var;
        if (this.B0 == null) {
            return super.getBoundsLeft();
        }
        j0();
        q8 q8Var = this.B0;
        RectF rectF = this.G0;
        q8Var.d(rectF);
        int i = (int) (this.C0 + rectF.left);
        int i2 = this.M / 2;
        if (this.x.b != null && ((n57Var = this.g0) == null || !n57Var.k2)) {
            i = Math.min(getPillLeft(), i);
        }
        return i2 + i;
    }

    @Override // pl1, ah0
    public int getBoundsRight() {
        n57 n57Var;
        if (this.B0 == null) {
            return super.getBoundsRight();
        }
        j0();
        this.B0.d(this.G0);
        int ceil = (int) Math.ceil(this.C0 + r1.right);
        int i = this.M / 2;
        if (this.x.b != null && ((n57Var = this.g0) == null || !n57Var.k2)) {
            ceil = Math.max(getPillRight(), ceil);
        }
        return i + ceil;
    }

    @Override // pl1, am5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // pl1
    public f57 getCurrentPosition() {
        return null;
    }

    @Override // pl1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // pl1, am5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public abstract q8 i0(n57 n57Var, boolean z);

    public void j0() {
        if (this.B0 != null) {
            this.C0 = (getWidth() - this.B0.getWidth()) / 2.0f;
            this.D0 = this.B0.f(getTextBottom());
        }
    }

    @Override // pl1, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        int currentAccount = getCurrentAccount();
        jq7.f(currentAccount).b(this, jq7.Z2);
        jq7.f(currentAccount).b(this, jq7.a3);
        jq7.f(currentAccount).b(this, jq7.L3);
        jq7.f(currentAccount).b(this, jq7.A0);
        jq7.e().b(this, jq7.P3);
        q8 q8Var = this.B0;
        if (q8Var != null) {
            q8Var.h();
        }
    }

    @Override // pl1, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int currentAccount = getCurrentAccount();
        jq7.f(currentAccount).n(this, jq7.Z2);
        jq7.f(currentAccount).n(this, jq7.a3);
        jq7.f(currentAccount).n(this, jq7.L3);
        jq7.f(currentAccount).n(this, jq7.A0);
        jq7.e().n(this, jq7.P3);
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

    @Override // pl1
    public void t(n57 n57Var, boolean z, boolean z2) {
        setCard(z ? i0(n57Var, z2) : null);
    }

    @Override // pl1
    public final boolean w() {
        q8 q8Var = this.B0;
        return q8Var != null && q8Var.i();
    }
}

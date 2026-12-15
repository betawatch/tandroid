// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cha extends View implements vxb {
    public static final sva x;
    public ImageReceiver a;
    public ad0 b;
    public wv9 c;
    public Paint d;
    public Paint e;
    public mza f;
    public ValueAnimator h;
    public float n;
    public boolean r;
    public boolean s;
    public int w;

    static {
        sva svaVar = new sva(new gy9((byte) 26), new gy9((byte) 27));
        svaVar.c = 100.0f;
        x = svaVar;
    }

    public final void a(boolean z, boolean z2, float f) {
        if (!z) {
            this.n = f;
            invalidate();
            return;
        }
        mza mzaVar = this.f;
        if (mzaVar != null) {
            mzaVar.d();
        }
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.s = false;
        this.r = false;
        float f2 = this.n;
        if (!z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(200L);
            this.h = duration;
            duration.setInterpolator(f73.f);
            this.h.addUpdateListener(new daa(this, (byte) 4));
            this.h.addListener(new z09((Object) this, (byte) 19));
            this.h.start();
            return;
        }
        final float f3 = f2 * 100.0f;
        mza mzaVar2 = new mza(this, x);
        mzaVar2.b = f3;
        mzaVar2.c = true;
        this.f = mzaVar2;
        final boolean z3 = f < this.n;
        final float f4 = f * 100.0f;
        this.s = z3;
        this.r = !z3;
        nza nzaVar = new nza(f4);
        nzaVar.i = f4;
        nzaVar.b(450.0f);
        nzaVar.a(1.0f);
        mzaVar2.m = nzaVar;
        this.f.b(new qv3() { // from class: bha
            @Override // qv3
            public final void a(mza mzaVar3, float f5, float f6) {
                cha chaVar = cha.this;
                boolean z4 = z3;
                if (z4) {
                    if (f5 > f3 / 2.0f || !chaVar.s) {
                        return;
                    }
                } else if (f5 < f4 / 2.0f || !chaVar.r) {
                    return;
                }
                chaVar.s = !z4;
                chaVar.r = z4;
            }
        });
        this.f.a(new qx0(this, (byte) 10));
        this.f.h();
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.c.setState(getDrawableState());
    }

    public float getProgress() {
        return this.n;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.c.jumpToCurrentState();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.d;
        Paint paint2 = this.e;
        canvas.save();
        float f = 1.0f;
        if (this.r) {
            f = 1.0f - this.n;
        } else if (this.s) {
            f = this.n;
        }
        canvas.scale(f, f, getWidth() / 2.0f, getHeight() / 2.0f);
        super.onDraw(canvas);
        this.a.h(canvas, null);
        int i = (int) (this.n * 255.0f);
        paint.setAlpha(i);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, Math.min(getWidth(), getHeight()) / 2.0f, paint);
        canvas.save();
        paint2.setAlpha(i);
        float strokeWidth = paint2.getStrokeWidth() + bm.M(10.0f);
        canvas.drawLine(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth, paint2);
        canvas.drawLine(strokeWidth, getHeight() - strokeWidth, getWidth() - strokeWidth, strokeWidth, paint2);
        canvas.restore();
        this.c.setBounds(0, 0, getWidth(), getHeight());
        this.c.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getLayoutParams().width, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getLayoutParams().height, TLObject.FLAG_30));
        this.a.i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    public void setAvatar(TLObject tLObject) {
        ad0 ad0Var = this.b;
        setContentDescription(hi6.a0("AccDescrSendAsPeer", null, 2131754770, tLObject instanceof TLRPC.User ? rlc.k((TLRPC.User) tLObject, true) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : tLObject instanceof TLRPC.ChatInvite ? ((TLRPC.ChatInvite) tLObject).title : ""));
        ad0Var.k(tLObject);
        this.a.U(tLObject, ad0Var, null);
    }

    public void setProgress(float f) {
        a(true, f != 0.0f, f);
    }

    @Override // vxb
    public final void updateColors() {
        this.d.setColor(cyb.v0(null, cyb.Of, false));
        this.e.setColor(cyb.v0(null, cyb.Nf, false));
        if (this.c != null) {
            int p1 = cyb.p1(0.2f, cyb.v0(null, cyb.X5, false));
            if (p1 != this.w) {
                this.w = p1;
                cyb.F1(this.c, p1, true);
            }
            invalidate();
            return;
        }
        this.w = cyb.p1(0.2f, cyb.v0(null, cyb.X5, false));
        int M = bm.M(18.0f);
        int i = this.w;
        wv9 g0 = cyb.g0(M, M, M, M, 0, i, i);
        this.c = g0;
        g0.setCallback(this);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || this.c == drawable;
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

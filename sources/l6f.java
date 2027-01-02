// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class l6f extends fg3 {
    public boolean e5;
    public int f5;
    public xvb g5;
    public en h5;
    public Drawable i5;
    public boolean j5;
    public boolean k5;
    public boolean l5;
    public Boolean m5;
    public float n5;
    public ValueAnimator o5;
    public final /* synthetic */ n6f p5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6f(n6f n6fVar, Context context, boolean z) {
        super(context, z);
        this.p5 = n6fVar;
        this.f5 = -1;
        this.x = false;
        this.L = n6fVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.a0 = 24.0f;
        this.M = (byte) 64;
        this.N = (byte) 76;
        this.q1 = true;
    }

    @Override // fg3
    public final boolean G() {
        return this.l5;
    }

    public final void m0() {
        Drawable drawable = this.i5;
        boolean z = drawable instanceof cp4;
        n6f n6fVar = this.p5;
        if (z) {
            ((cp4) drawable).a(im2.f(this.n5, n6fVar.getThemedColor(eve.L9), n6fVar.getThemedColor(eve.F7)));
        }
        Drawable[] drawableArr = this.k0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof cp4) {
                ((cp4) drawable2).a(im2.f(this.n5, n6fVar.getThemedColor(eve.L9), n6fVar.getThemedColor(eve.F7)));
            }
        }
        invalidate();
    }

    public final void n0(boolean z) {
        boolean z2 = this.m5 != null;
        ValueAnimator valueAnimator = this.o5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o5 = null;
        }
        this.m5 = Boolean.valueOf(z);
        if (!z2) {
            this.n5 = z ? 1.0f : 0.0f;
            m0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n5, z ? 1.0f : 0.0f);
        this.o5 = ofFloat;
        ofFloat.addUpdateListener(new w5b(this, (byte) 14));
        this.o5.setInterpolator(q33.g);
        this.o5.start();
    }

    @Override // fg3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j5 = true;
        en enVar = this.h5;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override // fg3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j5 = false;
        en enVar = this.h5;
        if (enVar != null) {
            enVar.o(this);
        }
    }

    @Override // fg3, android.view.View
    public final void onDraw(Canvas canvas) {
        vz8 vz8Var;
        cb cbVar;
        n6f n6fVar = this.p5;
        if (n6fVar.getMessagesController().F2(-n6fVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.J3 = (!this.n0 || (cbVar = this.u2) == null) ? 0.0f : cbVar.getProgress() * pm.M(30.0f);
        canvas.save();
        float f = this.J3;
        int i = -pm.M(4.0f);
        this.I3 = i;
        canvas.translate(f, i);
        canvas.drawColor(n6fVar.getThemedColor(eve.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.z1, 0.0f);
        if (this.e5) {
            int M = this.x2 ? 0 : pm.M(this.L);
            boolean z = md6.a0;
            float f2 = this.z1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, eve.h0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, eve.h0);
            }
        }
        if ((!this.k5 || (vz8Var = this.i2) == null || vz8Var.C != 0.0f) && (this.h5 != null || this.i5 != null)) {
            int M2 = pm.M(10.0f);
            int M3 = pm.M(10.0f);
            int M4 = pm.M(28.0f);
            en enVar = this.h5;
            boolean z2 = md6.a0;
            if (enVar != null) {
                if (z2) {
                    enVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    enVar.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.h5.draw(canvas);
            } else {
                Drawable drawable = this.i5;
                if (z2) {
                    drawable.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    drawable.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.i5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void setAnimatedEmojiDrawable(en enVar) {
        en enVar2 = this.h5;
        if (enVar2 != enVar) {
            if (enVar2 != null && this.j5) {
                enVar2.o(this);
            }
            if (enVar != null) {
                enVar.setColorFilter(eve.p3);
            }
            this.h5 = enVar;
            if (enVar == null || !this.j5) {
                return;
            }
            enVar.b(this);
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.i5 = drawable;
    }

    public void setTopicIcon(xvb xvbVar) {
        int i;
        this.g5 = xvbVar;
        boolean z = false;
        this.l5 = xvbVar != null && xvbVar.closed;
        if (this.n0) {
            n0(xvbVar != null && xvbVar.hidden);
        }
        this.k5 = xvbVar != null && xvbVar.id == 1;
        n6f n6fVar = this.p5;
        if (xvbVar != null && this != n6fVar.g1) {
            if (xvbVar.hidden) {
                this.O1 = true;
                this.P1 = eve.X8;
                this.Q1 = eve.W8;
                this.R1 = "Unhide";
                this.S1 = 2131743235;
                this.T1 = eve.w1;
            } else {
                this.O1 = true;
                this.P1 = eve.W8;
                this.Q1 = eve.X8;
                this.R1 = "Hide";
                this.S1 = 2131748967;
                this.T1 = eve.v1;
            }
            invalidate();
        }
        if (this.n0) {
            return;
        }
        if (xvbVar != null) {
            if (xvbVar.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(dp4.c(getContext(), 1.0f, n6fVar.getThemedColor(eve.ld), false));
            } else if (xvbVar.icon_emoji_id != 0) {
                setForumIcon(null);
                en enVar = this.h5;
                if (enVar == null || enVar.h() != xvbVar.icon_emoji_id) {
                    int i2 = n6fVar.y0 ? 13 : 10;
                    i = ((e) n6fVar).currentAccount;
                    setAnimatedEmojiDrawable(new en(i2, i, xvbVar.icon_emoji_id));
                }
            }
            if (xvbVar != null && xvbVar.hidden) {
                z = true;
            }
            n0(z);
            v();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(dp4.e(xvbVar));
        if (xvbVar != null) {
            z = true;
        }
        n0(z);
        v();
    }

    @Override // fg3, xue
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.m5 != null) {
                m0();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // fg3
    public final void v() {
        super.v();
        m0();
    }
}

// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j6f extends hh3 {
    public boolean e5;
    public int f5;
    public fyb g5;
    public en h5;
    public Drawable i5;
    public boolean j5;
    public boolean k5;
    public boolean l5;
    public Boolean m5;
    public float n5;
    public ValueAnimator o5;
    public final /* synthetic */ l6f p5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6f(l6f l6fVar, Context context, boolean z) {
        super(context, z);
        this.p5 = l6fVar;
        this.f5 = -1;
        this.x = false;
        this.L = l6fVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.a0 = 24.0f;
        this.M = (byte) 64;
        this.N = (byte) 76;
        this.q1 = true;
    }

    @Override // hh3
    public final boolean F() {
        return this.l5;
    }

    public final void m0() {
        Drawable drawable = this.i5;
        boolean z = drawable instanceof wq4;
        l6f l6fVar = this.p5;
        if (z) {
            ((wq4) drawable).a(en2.f(this.n5, l6fVar.getThemedColor(ave.L9), l6fVar.getThemedColor(ave.F7)));
        }
        Drawable[] drawableArr = this.k0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof wq4) {
                ((wq4) drawable2).a(en2.f(this.n5, l6fVar.getThemedColor(ave.L9), l6fVar.getThemedColor(ave.F7)));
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
        ofFloat.addUpdateListener(new fbb(this, (byte) 14));
        this.o5.setInterpolator(t43.g);
        this.o5.start();
    }

    @Override // hh3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j5 = true;
        en enVar = this.h5;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override // hh3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j5 = false;
        en enVar = this.h5;
        if (enVar != null) {
            enVar.o(this);
        }
    }

    @Override // hh3, android.view.View
    public final void onDraw(Canvas canvas) {
        e39 e39Var;
        cb cbVar;
        l6f l6fVar = this.p5;
        if (l6fVar.getMessagesController().F2(-l6fVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.J3 = (!this.n0 || (cbVar = this.u2) == null) ? 0.0f : cbVar.getProgress() * pm.M(30.0f);
        canvas.save();
        float f = this.J3;
        int i = -pm.M(4.0f);
        this.I3 = i;
        canvas.translate(f, i);
        canvas.drawColor(l6fVar.getThemedColor(ave.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.z1, 0.0f);
        if (this.e5) {
            int M = this.x2 ? 0 : pm.M(this.L);
            boolean z = rf6.a0;
            float f2 = this.z1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, ave.h0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ave.h0);
            }
        }
        if ((!this.k5 || (e39Var = this.i2) == null || e39Var.C != 0.0f) && (this.h5 != null || this.i5 != null)) {
            int M2 = pm.M(10.0f);
            int M3 = pm.M(10.0f);
            int M4 = pm.M(28.0f);
            en enVar = this.h5;
            boolean z2 = rf6.a0;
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
                enVar.setColorFilter(ave.p3);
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

    public void setTopicIcon(fyb fybVar) {
        int i;
        this.g5 = fybVar;
        boolean z = false;
        this.l5 = fybVar != null && fybVar.closed;
        if (this.n0) {
            n0(fybVar != null && fybVar.hidden);
        }
        this.k5 = fybVar != null && fybVar.id == 1;
        l6f l6fVar = this.p5;
        if (fybVar != null && this != l6fVar.g1) {
            if (fybVar.hidden) {
                this.O1 = true;
                this.P1 = ave.X8;
                this.Q1 = ave.W8;
                this.R1 = "Unhide";
                this.S1 = 2131743297;
                this.T1 = ave.w1;
            } else {
                this.O1 = true;
                this.P1 = ave.W8;
                this.Q1 = ave.X8;
                this.R1 = "Hide";
                this.S1 = 2131748967;
                this.T1 = ave.v1;
            }
            invalidate();
        }
        if (this.n0) {
            return;
        }
        if (fybVar != null) {
            if (fybVar.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(xq4.c(getContext(), 1.0f, l6fVar.getThemedColor(ave.ld), false));
            } else if (fybVar.icon_emoji_id != 0) {
                setForumIcon(null);
                en enVar = this.h5;
                if (enVar == null || enVar.h() != fybVar.icon_emoji_id) {
                    int i2 = l6fVar.y0 ? 13 : 10;
                    i = ((e) l6fVar).currentAccount;
                    setAnimatedEmojiDrawable(new en(i2, i, fybVar.icon_emoji_id));
                }
            }
            if (fybVar != null && fybVar.hidden) {
                z = true;
            }
            n0(z);
            v();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(xq4.e(fybVar));
        if (fybVar != null) {
            z = true;
        }
        n0(z);
        v();
    }

    @Override // hh3, tue
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.m5 != null) {
                m0();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // hh3
    public final void v() {
        super.v();
        m0();
    }
}

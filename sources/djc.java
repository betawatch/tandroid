// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class djc extends am3 {
    public boolean d5;
    public int e5;
    public TLRPC.TL_forumTopic f5;
    public rn g5;
    public Drawable h5;
    public boolean i5;
    public boolean j5;
    public boolean k5;
    public Boolean l5;
    public float m5;
    public ValueAnimator n5;
    public final /* synthetic */ gjc o5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djc(gjc gjcVar, Context context, boolean z) {
        super(context, z);
        this.o5 = gjcVar;
        this.e5 = -1;
        this.x = false;
        this.L = gjcVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.a0 = 24.0f;
        this.M = (byte) 64;
        this.N = (byte) 76;
        this.q1 = true;
    }

    @Override // am3
    public final boolean I() {
        return this.k5;
    }

    public final void l0() {
        Drawable drawable = this.h5;
        boolean z = drawable instanceof mx4;
        gjc gjcVar = this.o5;
        if (z) {
            ((mx4) drawable).a(mr2.f(this.m5, gjcVar.getThemedColor(d7c.L9), gjcVar.getThemedColor(d7c.F7)));
        }
        Drawable[] drawableArr = this.k0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof mx4) {
                ((mx4) drawable2).a(mr2.f(this.m5, gjcVar.getThemedColor(d7c.L9), gjcVar.getThemedColor(d7c.F7)));
            }
        }
        invalidate();
    }

    public final void m0(boolean z) {
        boolean z2 = this.l5 != null;
        ValueAnimator valueAnimator = this.n5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n5 = null;
        }
        this.l5 = Boolean.valueOf(z);
        if (!z2) {
            this.m5 = z ? 1.0f : 0.0f;
            l0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.m5, z ? 1.0f : 0.0f);
        this.n5 = ofFloat;
        ofFloat.addUpdateListener(new grb(this, (byte) 14));
        this.n5.setInterpolator(k93.g);
        this.n5.start();
    }

    @Override // am3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i5 = true;
        rn rnVar = this.g5;
        if (rnVar != null) {
            rnVar.b(this);
        }
    }

    @Override // am3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i5 = false;
        rn rnVar = this.g5;
        if (rnVar != null) {
            rnVar.o(this);
        }
    }

    @Override // am3, android.view.View
    public final void onDraw(Canvas canvas) {
        ye9 ye9Var;
        cb cbVar;
        gjc gjcVar = this.o5;
        if (gjcVar.getMessagesController().F2(-gjcVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.I3 = (!this.n0 || (cbVar = this.t2) == null) ? 0.0f : cbVar.getProgress() * cn.M(30.0f);
        canvas.save();
        float f = this.I3;
        int i = -cn.M(4.0f);
        this.H3 = i;
        canvas.translate(f, i);
        canvas.drawColor(gjcVar.getThemedColor(d7c.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.z1, 0.0f);
        if (this.d5) {
            int M = this.w2 ? 0 : cn.M(this.L);
            boolean z = uo6.a0;
            float f2 = this.z1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, d7c.h0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, d7c.h0);
            }
        }
        if ((!this.j5 || (ye9Var = this.h2) == null || ye9Var.C != 0.0f) && (this.g5 != null || this.h5 != null)) {
            int M2 = cn.M(10.0f);
            int M3 = cn.M(10.0f);
            int M4 = cn.M(28.0f);
            rn rnVar = this.g5;
            boolean z2 = uo6.a0;
            if (rnVar != null) {
                if (z2) {
                    rnVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    rnVar.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.g5.draw(canvas);
            } else {
                Drawable drawable = this.h5;
                if (z2) {
                    drawable.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    drawable.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.h5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void setAnimatedEmojiDrawable(rn rnVar) {
        rn rnVar2 = this.g5;
        if (rnVar2 != rnVar) {
            if (rnVar2 != null && this.i5) {
                rnVar2.o(this);
            }
            if (rnVar != null) {
                rnVar.setColorFilter(d7c.p3);
            }
            this.g5 = rnVar;
            if (rnVar == null || !this.i5) {
                return;
            }
            rnVar.b(this);
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.h5 = drawable;
    }

    public void setTopicIcon(TLRPC.TL_forumTopic tL_forumTopic) {
        int i;
        this.f5 = tL_forumTopic;
        boolean z = false;
        this.k5 = tL_forumTopic != null && tL_forumTopic.closed;
        if (this.n0) {
            m0(tL_forumTopic != null && tL_forumTopic.hidden);
        }
        this.j5 = tL_forumTopic != null && tL_forumTopic.id == 1;
        gjc gjcVar = this.o5;
        if (tL_forumTopic != null && this != gjcVar.g1) {
            if (tL_forumTopic.hidden) {
                this.O1 = true;
                this.P1 = d7c.X8;
                this.Q1 = d7c.W8;
                this.R1 = "Unhide";
                this.S1 = 2131743333;
                this.T1 = d7c.w1;
            } else {
                this.O1 = true;
                this.P1 = d7c.W8;
                this.Q1 = d7c.X8;
                this.R1 = "Hide";
                this.S1 = 2131748967;
                this.T1 = d7c.v1;
            }
            invalidate();
        }
        if (this.n0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(nx4.c(getContext(), 1.0f, gjcVar.getThemedColor(d7c.ld), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                rn rnVar = this.g5;
                if (rnVar == null || rnVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = gjcVar.y0 ? 13 : 10;
                    i = ((e) gjcVar).currentAccount;
                    setAnimatedEmojiDrawable(new rn(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            m0(z);
            v();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(nx4.e(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        m0(z);
        v();
    }

    @Override // am3, w6c
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.l5 != null) {
                l0();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // am3
    public final void v() {
        super.v();
        l0();
    }
}

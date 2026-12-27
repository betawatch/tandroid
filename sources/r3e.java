// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r3e extends vl3 {
    public boolean e5;
    public int f5;
    public TLRPC.TL_forumTopic g5;
    public pn h5;
    public Drawable i5;
    public boolean j5;
    public boolean k5;
    public boolean l5;
    public Boolean m5;
    public float n5;
    public ValueAnimator o5;
    public final /* synthetic */ u3e p5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3e(u3e u3eVar, Context context, boolean z) {
        super(context, z);
        this.p5 = u3eVar;
        this.f5 = -1;
        this.x = false;
        this.L = u3eVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.a0 = 24.0f;
        this.M = (byte) 64;
        this.N = (byte) 76;
        this.q1 = true;
    }

    @Override // vl3
    public final boolean G() {
        return this.l5;
    }

    public final void n0() {
        Drawable drawable = this.i5;
        boolean z = drawable instanceof ix4;
        u3e u3eVar = this.p5;
        if (z) {
            ((ix4) drawable).a(gr2.f(this.n5, u3eVar.getThemedColor(ord.L9), u3eVar.getThemedColor(ord.F7)));
        }
        Drawable[] drawableArr = this.k0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof ix4) {
                ((ix4) drawable2).a(gr2.f(this.n5, u3eVar.getThemedColor(ord.L9), u3eVar.getThemedColor(ord.F7)));
            }
        }
        invalidate();
    }

    public final void o0(boolean z) {
        boolean z2 = this.m5 != null;
        ValueAnimator valueAnimator = this.o5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o5 = null;
        }
        this.m5 = Boolean.valueOf(z);
        if (!z2) {
            this.n5 = z ? 1.0f : 0.0f;
            n0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n5, z ? 1.0f : 0.0f);
        this.o5 = ofFloat;
        ofFloat.addUpdateListener(new yrb(this, (byte) 14));
        this.o5.setInterpolator(d93.g);
        this.o5.start();
    }

    @Override // vl3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j5 = true;
        pn pnVar = this.h5;
        if (pnVar != null) {
            pnVar.b(this);
        }
    }

    @Override // vl3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j5 = false;
        pn pnVar = this.h5;
        if (pnVar != null) {
            pnVar.o(this);
        }
    }

    @Override // vl3, android.view.View
    public final void onDraw(Canvas canvas) {
        uf9 uf9Var;
        cb cbVar;
        u3e u3eVar = this.p5;
        if (u3eVar.getMessagesController().F2(-u3eVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.J3 = (!this.n0 || (cbVar = this.u2) == null) ? 0.0f : cbVar.getProgress() * an.M(30.0f);
        canvas.save();
        float f = this.J3;
        int i = -an.M(4.0f);
        this.I3 = i;
        canvas.translate(f, i);
        canvas.drawColor(u3eVar.getThemedColor(ord.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.z1, 0.0f);
        if (this.e5) {
            int M = this.x2 ? 0 : an.M(this.L);
            boolean z = qo6.a0;
            float f2 = this.z1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, ord.h0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ord.h0);
            }
        }
        if ((!this.k5 || (uf9Var = this.i2) == null || uf9Var.C != 0.0f) && (this.h5 != null || this.i5 != null)) {
            int M2 = an.M(10.0f);
            int M3 = an.M(10.0f);
            int M4 = an.M(28.0f);
            pn pnVar = this.h5;
            boolean z2 = qo6.a0;
            if (pnVar != null) {
                if (z2) {
                    pnVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    pnVar.setBounds(M2, M3, M2 + M4, M4 + M3);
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

    public void setAnimatedEmojiDrawable(pn pnVar) {
        pn pnVar2 = this.h5;
        if (pnVar2 != pnVar) {
            if (pnVar2 != null && this.j5) {
                pnVar2.o(this);
            }
            if (pnVar != null) {
                pnVar.setColorFilter(ord.p3);
            }
            this.h5 = pnVar;
            if (pnVar == null || !this.j5) {
                return;
            }
            pnVar.b(this);
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.i5 = drawable;
    }

    public void setTopicIcon(TLRPC.TL_forumTopic tL_forumTopic) {
        int i;
        this.g5 = tL_forumTopic;
        boolean z = false;
        this.l5 = tL_forumTopic != null && tL_forumTopic.closed;
        if (this.n0) {
            o0(tL_forumTopic != null && tL_forumTopic.hidden);
        }
        this.k5 = tL_forumTopic != null && tL_forumTopic.id == 1;
        u3e u3eVar = this.p5;
        if (tL_forumTopic != null && this != u3eVar.g1) {
            if (tL_forumTopic.hidden) {
                this.O1 = true;
                this.P1 = ord.X8;
                this.Q1 = ord.W8;
                this.R1 = "Unhide";
                this.S1 = 2131743333;
                this.T1 = ord.w1;
            } else {
                this.O1 = true;
                this.P1 = ord.W8;
                this.Q1 = ord.X8;
                this.R1 = "Hide";
                this.S1 = 2131748967;
                this.T1 = ord.v1;
            }
            invalidate();
        }
        if (this.n0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(jx4.c(getContext(), 1.0f, u3eVar.getThemedColor(ord.ld), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                pn pnVar = this.h5;
                if (pnVar == null || pnVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = u3eVar.y0 ? 13 : 10;
                    i = ((e) u3eVar).currentAccount;
                    setAnimatedEmojiDrawable(new pn(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            o0(z);
            t();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(jx4.e(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        o0(z);
        t();
    }

    @Override // vl3
    public final void t() {
        super.t();
        n0();
    }

    @Override // vl3, hrd
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.m5 != null) {
                n0();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}

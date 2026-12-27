// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e2e extends ul3 {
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
    public final /* synthetic */ h2e p5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2e(h2e h2eVar, Context context, boolean z) {
        super(context, z);
        this.p5 = h2eVar;
        this.f5 = -1;
        this.x = false;
        this.L = h2eVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.a0 = 24.0f;
        this.M = (byte) 64;
        this.N = (byte) 76;
        this.q1 = true;
    }

    @Override // ul3
    public final boolean G() {
        return this.l5;
    }

    public final void n0() {
        Drawable drawable = this.i5;
        boolean z = drawable instanceof hx4;
        h2e h2eVar = this.p5;
        if (z) {
            ((hx4) drawable).a(fr2.f(this.n5, h2eVar.getThemedColor(fqd.L9), h2eVar.getThemedColor(fqd.F7)));
        }
        Drawable[] drawableArr = this.k0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof hx4) {
                ((hx4) drawable2).a(fr2.f(this.n5, h2eVar.getThemedColor(fqd.L9), h2eVar.getThemedColor(fqd.F7)));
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
        ofFloat.addUpdateListener(new zqb(this, (byte) 14));
        this.o5.setInterpolator(c93.g);
        this.o5.start();
    }

    @Override // ul3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j5 = true;
        pn pnVar = this.h5;
        if (pnVar != null) {
            pnVar.b(this);
        }
    }

    @Override // ul3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j5 = false;
        pn pnVar = this.h5;
        if (pnVar != null) {
            pnVar.o(this);
        }
    }

    @Override // ul3, android.view.View
    public final void onDraw(Canvas canvas) {
        ue9 ue9Var;
        cb cbVar;
        h2e h2eVar = this.p5;
        if (h2eVar.getMessagesController().F2(-h2eVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.J3 = (!this.n0 || (cbVar = this.u2) == null) ? 0.0f : cbVar.getProgress() * an.M(30.0f);
        canvas.save();
        float f = this.J3;
        int i = -an.M(4.0f);
        this.I3 = i;
        canvas.translate(f, i);
        canvas.drawColor(h2eVar.getThemedColor(fqd.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.z1, 0.0f);
        if (this.e5) {
            int M = this.x2 ? 0 : an.M(this.L);
            boolean z = oo6.a0;
            float f2 = this.z1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, fqd.h0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, fqd.h0);
            }
        }
        if ((!this.k5 || (ue9Var = this.i2) == null || ue9Var.C != 0.0f) && (this.h5 != null || this.i5 != null)) {
            int M2 = an.M(10.0f);
            int M3 = an.M(10.0f);
            int M4 = an.M(28.0f);
            pn pnVar = this.h5;
            boolean z2 = oo6.a0;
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
                pnVar.setColorFilter(fqd.p3);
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
        h2e h2eVar = this.p5;
        if (tL_forumTopic != null && this != h2eVar.g1) {
            if (tL_forumTopic.hidden) {
                this.O1 = true;
                this.P1 = fqd.X8;
                this.Q1 = fqd.W8;
                this.R1 = "Unhide";
                this.S1 = 2131743333;
                this.T1 = fqd.w1;
            } else {
                this.O1 = true;
                this.P1 = fqd.W8;
                this.Q1 = fqd.X8;
                this.R1 = "Hide";
                this.S1 = 2131748967;
                this.T1 = fqd.v1;
            }
            invalidate();
        }
        if (this.n0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(ix4.c(getContext(), 1.0f, h2eVar.getThemedColor(fqd.ld), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                pn pnVar = this.h5;
                if (pnVar == null || pnVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = h2eVar.y0 ? 13 : 10;
                    i = ((e) h2eVar).currentAccount;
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
        setForumIcon(ix4.e(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        o0(z);
        t();
    }

    @Override // ul3
    public final void t() {
        super.t();
        n0();
    }

    @Override // ul3, ypd
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.m5 != null) {
                n0();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}

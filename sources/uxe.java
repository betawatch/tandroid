// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uxe extends yi3 {
    public boolean e5;
    public int f5;
    public TLRPC.TL_forumTopic g5;
    public cn h5;
    public Drawable i5;
    public boolean j5;
    public boolean k5;
    public boolean l5;
    public Boolean m5;
    public float n5;
    public ValueAnimator o5;
    public final /* synthetic */ xxe p5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uxe(xxe xxeVar, Context context, boolean z) {
        super(context, z);
        this.p5 = xxeVar;
        this.f5 = -1;
        this.x = false;
        this.L = xxeVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.a0 = 24.0f;
        this.M = (byte) 64;
        this.N = (byte) 76;
        this.q1 = true;
    }

    @Override // yi3
    public final boolean K() {
        return this.l5;
    }

    public final void o0() {
        Drawable drawable = this.i5;
        boolean z = drawable instanceof kt4;
        xxe xxeVar = this.p5;
        if (z) {
            ((kt4) drawable).a(so2.f(this.n5, xxeVar.getThemedColor(yle.L9), xxeVar.getThemedColor(yle.F7)));
        }
        Drawable[] drawableArr = this.k0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof kt4) {
                ((kt4) drawable2).a(so2.f(this.n5, xxeVar.getThemedColor(yle.L9), xxeVar.getThemedColor(yle.F7)));
            }
        }
        invalidate();
    }

    @Override // yi3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j5 = true;
        cn cnVar = this.h5;
        if (cnVar != null) {
            cnVar.b(this);
        }
    }

    @Override // yi3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j5 = false;
        cn cnVar = this.h5;
        if (cnVar != null) {
            cnVar.o(this);
        }
    }

    @Override // yi3, android.view.View
    public final void onDraw(Canvas canvas) {
        n89 n89Var;
        ab abVar;
        xxe xxeVar = this.p5;
        if (xxeVar.getMessagesController().F2(-xxeVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.J3 = (!this.n0 || (abVar = this.u2) == null) ? 0.0f : abVar.getProgress() * nm.M(30.0f);
        canvas.save();
        float f = this.J3;
        int i = -nm.M(4.0f);
        this.I3 = i;
        canvas.translate(f, i);
        canvas.drawColor(xxeVar.getThemedColor(yle.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.z1, 0.0f);
        if (this.e5) {
            int M = this.x2 ? 0 : nm.M(this.L);
            boolean z = fj6.a0;
            float f2 = this.z1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, yle.h0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, yle.h0);
            }
        }
        if ((!this.k5 || (n89Var = this.i2) == null || n89Var.C != 0.0f) && (this.h5 != null || this.i5 != null)) {
            int M2 = nm.M(10.0f);
            int M3 = nm.M(10.0f);
            int M4 = nm.M(28.0f);
            cn cnVar = this.h5;
            boolean z2 = fj6.a0;
            if (cnVar != null) {
                if (z2) {
                    cnVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    cnVar.setBounds(M2, M3, M2 + M4, M4 + M3);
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

    public final void p0(boolean z) {
        boolean z2 = this.m5 != null;
        ValueAnimator valueAnimator = this.o5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o5 = null;
        }
        this.m5 = Boolean.valueOf(z);
        if (!z2) {
            this.n5 = z ? 1.0f : 0.0f;
            o0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n5, z ? 1.0f : 0.0f);
        this.o5 = ofFloat;
        ofFloat.addUpdateListener(new jib(this, (byte) 14));
        this.o5.setInterpolator(i63.g);
        this.o5.start();
    }

    public void setAnimatedEmojiDrawable(cn cnVar) {
        cn cnVar2 = this.h5;
        if (cnVar2 != cnVar) {
            if (cnVar2 != null && this.j5) {
                cnVar2.o(this);
            }
            if (cnVar != null) {
                cnVar.setColorFilter(yle.p3);
            }
            this.h5 = cnVar;
            if (cnVar == null || !this.j5) {
                return;
            }
            cnVar.b(this);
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
            p0(tL_forumTopic != null && tL_forumTopic.hidden);
        }
        this.k5 = tL_forumTopic != null && tL_forumTopic.id == 1;
        xxe xxeVar = this.p5;
        if (tL_forumTopic != null && this != xxeVar.g1) {
            if (tL_forumTopic.hidden) {
                this.O1 = true;
                this.P1 = yle.X8;
                this.Q1 = yle.W8;
                this.R1 = "Unhide";
                this.S1 = 2131743299;
                this.T1 = yle.w1;
            } else {
                this.O1 = true;
                this.P1 = yle.W8;
                this.Q1 = yle.X8;
                this.R1 = "Hide";
                this.S1 = 2131748967;
                this.T1 = yle.v1;
            }
            invalidate();
        }
        if (this.n0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(lt4.c(getContext(), 1.0f, xxeVar.getThemedColor(yle.ld), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                cn cnVar = this.h5;
                if (cnVar == null || cnVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = xxeVar.y0 ? 13 : 10;
                    i = ((e) xxeVar).currentAccount;
                    setAnimatedEmojiDrawable(new cn(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            p0(z);
            w();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(lt4.e(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        p0(z);
        w();
    }

    @Override // yi3, rle
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.m5 != null) {
                o0();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // yi3
    public final void w() {
        super.w();
        o0();
    }
}

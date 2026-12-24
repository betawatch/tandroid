// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pcc extends ii3 {
    public boolean a5;
    public int b5;
    public TLRPC.TL_forumTopic c5;
    public qm d5;
    public Drawable e5;
    public boolean f5;
    public boolean g5;
    public boolean h5;
    public Boolean i5;
    public float j5;
    public ValueAnimator k5;
    public final /* synthetic */ scc l5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pcc(scc sccVar, Context context, boolean z) {
        super(context, z);
        this.l5 = sccVar;
        this.b5 = -1;
        this.x = false;
        this.I = sccVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.U = 24.0f;
        this.J = (byte) 64;
        this.K = (byte) 76;
        this.n1 = true;
    }

    @Override // ii3
    public final boolean K() {
        return this.h5;
    }

    public final void m0() {
        Drawable drawable = this.e5;
        boolean z = drawable instanceof os4;
        scc sccVar = this.l5;
        if (z) {
            ((os4) drawable).a(fp2.f(this.j5, sccVar.getThemedColor(p0c.L9), sccVar.getThemedColor(p0c.F7)));
        }
        Drawable[] drawableArr = this.h0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof os4) {
                ((os4) drawable2).a(fp2.f(this.j5, sccVar.getThemedColor(p0c.L9), sccVar.getThemedColor(p0c.F7)));
            }
        }
        invalidate();
    }

    public final void n0(boolean z) {
        boolean z2 = this.i5 != null;
        ValueAnimator valueAnimator = this.k5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.k5 = null;
        }
        this.i5 = Boolean.valueOf(z);
        if (!z2) {
            this.j5 = z ? 1.0f : 0.0f;
            m0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.j5, z ? 1.0f : 0.0f);
        this.k5 = ofFloat;
        ofFloat.addUpdateListener(new wlb(this, (byte) 11));
        this.k5.setInterpolator(a73.g);
        this.k5.start();
    }

    @Override // ii3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5 = true;
        qm qmVar = this.d5;
        if (qmVar != null) {
            qmVar.b(this);
        }
    }

    @Override // ii3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5 = false;
        qm qmVar = this.d5;
        if (qmVar != null) {
            qmVar.o(this);
        }
    }

    @Override // ii3, android.view.View
    public final void onDraw(Canvas canvas) {
        h99 h99Var;
        cb cbVar;
        scc sccVar = this.l5;
        if (sccVar.getMessagesController().C2(-sccVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.F3 = (!this.k0 || (cbVar = this.q2) == null) ? 0.0f : cbVar.getProgress() * bm.M(30.0f);
        canvas.save();
        float f = this.F3;
        int i = -bm.M(4.0f);
        this.E3 = i;
        canvas.translate(f, i);
        canvas.drawColor(sccVar.getThemedColor(p0c.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.w1, 0.0f);
        if (this.a5) {
            int M = this.t2 ? 0 : bm.M(this.I);
            boolean z = wi6.a0;
            float f2 = this.w1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, p0c.h0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, p0c.h0);
            }
        }
        if ((!this.g5 || (h99Var = this.e2) == null || h99Var.C != 0.0f) && (this.d5 != null || this.e5 != null)) {
            int M2 = bm.M(10.0f);
            int M3 = bm.M(10.0f);
            int M4 = bm.M(28.0f);
            qm qmVar = this.d5;
            boolean z2 = wi6.a0;
            if (qmVar != null) {
                if (z2) {
                    qmVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    qmVar.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.d5.draw(canvas);
            } else {
                Drawable drawable = this.e5;
                if (z2) {
                    drawable.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    drawable.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.e5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void setAnimatedEmojiDrawable(qm qmVar) {
        qm qmVar2 = this.d5;
        if (qmVar2 != qmVar) {
            if (qmVar2 != null && this.f5) {
                qmVar2.o(this);
            }
            if (qmVar != null) {
                qmVar.setColorFilter(p0c.p3);
            }
            this.d5 = qmVar;
            if (qmVar == null || !this.f5) {
                return;
            }
            qmVar.b(this);
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.e5 = drawable;
    }

    public void setTopicIcon(TLRPC.TL_forumTopic tL_forumTopic) {
        int i;
        this.c5 = tL_forumTopic;
        boolean z = false;
        this.h5 = tL_forumTopic != null && tL_forumTopic.closed;
        if (this.k0) {
            n0(tL_forumTopic != null && tL_forumTopic.hidden);
        }
        this.g5 = tL_forumTopic != null && tL_forumTopic.id == 1;
        scc sccVar = this.l5;
        if (tL_forumTopic != null && this != sccVar.d1) {
            if (tL_forumTopic.hidden) {
                this.L1 = true;
                this.M1 = p0c.X8;
                this.N1 = p0c.W8;
                this.O1 = "Unhide";
                this.P1 = 2131743361;
                this.Q1 = p0c.w1;
            } else {
                this.L1 = true;
                this.M1 = p0c.W8;
                this.N1 = p0c.X8;
                this.O1 = "Hide";
                this.P1 = 2131748997;
                this.Q1 = p0c.v1;
            }
            invalidate();
        }
        if (this.k0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(ps4.c(getContext(), 1.0f, sccVar.getThemedColor(p0c.ld), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                qm qmVar = this.d5;
                if (qmVar == null || qmVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = sccVar.v0 ? 13 : 10;
                    i = ((e) sccVar).currentAccount;
                    setAnimatedEmojiDrawable(new qm(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            n0(z);
            x();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(ps4.e(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        n0(z);
        x();
    }

    @Override // ii3, h0c
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.i5 != null) {
                m0();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // ii3
    public final void x() {
        super.x();
        m0();
    }
}

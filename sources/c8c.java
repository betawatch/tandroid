// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c8c extends yh3 {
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
    public final /* synthetic */ f8c l5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8c(f8c f8cVar, Context context, boolean z) {
        super(context, z);
        this.l5 = f8cVar;
        this.b5 = -1;
        this.x = false;
        this.I = f8cVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.U = 24.0f;
        this.J = (byte) 64;
        this.K = (byte) 76;
        this.n1 = true;
    }

    @Override // yh3
    public final boolean J() {
        return this.h5;
    }

    public final void m0() {
        Drawable drawable = this.e5;
        boolean z = drawable instanceof as4;
        f8c f8cVar = this.l5;
        if (z) {
            ((as4) drawable).a(vo2.f(this.j5, f8cVar.getThemedColor(nwb.R9), f8cVar.getThemedColor(nwb.L7)));
        }
        Drawable[] drawableArr = this.h0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof as4) {
                ((as4) drawable2).a(vo2.f(this.j5, f8cVar.getThemedColor(nwb.R9), f8cVar.getThemedColor(nwb.L7)));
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
        ofFloat.addUpdateListener(new whb(this, (byte) 11));
        this.k5.setInterpolator(t63.g);
        this.k5.start();
    }

    @Override // yh3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5 = true;
        qm qmVar = this.d5;
        if (qmVar != null) {
            qmVar.b(this);
        }
    }

    @Override // yh3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5 = false;
        qm qmVar = this.d5;
        if (qmVar != null) {
            qmVar.o(this);
        }
    }

    @Override // yh3, android.view.View
    public final void onDraw(Canvas canvas) {
        q69 q69Var;
        cb cbVar;
        f8c f8cVar = this.l5;
        if (f8cVar.getMessagesController().B2(-f8cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.F3 = (!this.k0 || (cbVar = this.q2) == null) ? 0.0f : cbVar.getProgress() * bm.M(30.0f);
        canvas.save();
        float f = this.F3;
        int i = -bm.M(4.0f);
        this.E3 = i;
        canvas.translate(f, i);
        canvas.drawColor(f8cVar.getThemedColor(nwb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.w1, 0.0f);
        if (this.a5) {
            int M = this.t2 ? 0 : bm.M(this.I);
            boolean z = kh6.a0;
            float f2 = this.w1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, nwb.j0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, nwb.j0);
            }
        }
        if ((!this.g5 || (q69Var = this.e2) == null || q69Var.C != 0.0f) && (this.d5 != null || this.e5 != null)) {
            int M2 = bm.M(10.0f);
            int M3 = bm.M(10.0f);
            int M4 = bm.M(28.0f);
            qm qmVar = this.d5;
            boolean z2 = kh6.a0;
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
                qmVar.setColorFilter(nwb.v3);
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
        f8c f8cVar = this.l5;
        if (tL_forumTopic != null && this != f8cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.L1 = true;
                this.M1 = nwb.d9;
                this.N1 = nwb.c9;
                this.O1 = "Unhide";
                this.P1 = 2131743472;
                this.Q1 = nwb.y1;
            } else {
                this.L1 = true;
                this.M1 = nwb.c9;
                this.N1 = nwb.d9;
                this.O1 = "Hide";
                this.P1 = 2131749063;
                this.Q1 = nwb.x1;
            }
            invalidate();
        }
        if (this.k0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(bs4.d(getContext(), 1.0f, f8cVar.getThemedColor(nwb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                qm qmVar = this.d5;
                if (qmVar == null || qmVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = f8cVar.v0 ? 13 : 10;
                    i = ((e) f8cVar).currentAccount;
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
        setForumIcon(bs4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        n0(z);
        x();
    }

    @Override // yh3, fwb
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.i5 != null) {
                m0();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // yh3
    public final void x() {
        super.x();
        m0();
    }
}

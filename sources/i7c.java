// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i7c extends sh3 {
    public boolean a5;
    public int b5;
    public TLRPC.TL_forumTopic c5;
    public jm d5;
    public Drawable e5;
    public boolean f5;
    public boolean g5;
    public boolean h5;
    public Boolean i5;
    public float j5;
    public ValueAnimator k5;
    public final /* synthetic */ l7c l5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7c(l7c l7cVar, Context context, boolean z) {
        super(context, z);
        this.l5 = l7cVar;
        this.b5 = -1;
        this.x = false;
        this.I = l7cVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.U = 24.0f;
        this.J = (byte) 64;
        this.K = (byte) 76;
        this.n1 = true;
    }

    @Override // sh3
    public final boolean M() {
        return this.h5;
    }

    public final void n0() {
        Drawable drawable = this.e5;
        boolean z = drawable instanceof ur4;
        l7c l7cVar = this.l5;
        if (z) {
            ((ur4) drawable).a(qo2.f(this.j5, l7cVar.getThemedColor(svb.R9), l7cVar.getThemedColor(svb.L7)));
        }
        Drawable[] drawableArr = this.h0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof ur4) {
                ((ur4) drawable2).a(qo2.f(this.j5, l7cVar.getThemedColor(svb.R9), l7cVar.getThemedColor(svb.L7)));
            }
        }
        invalidate();
    }

    public final void o0(boolean z) {
        boolean z2 = this.i5 != null;
        ValueAnimator valueAnimator = this.k5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.k5 = null;
        }
        this.i5 = Boolean.valueOf(z);
        if (!z2) {
            this.j5 = z ? 1.0f : 0.0f;
            n0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.j5, z ? 1.0f : 0.0f);
        this.k5 = ofFloat;
        ofFloat.addUpdateListener(new dxb(this, (byte) 7));
        this.k5.setInterpolator(n63.g);
        this.k5.start();
    }

    @Override // sh3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5 = true;
        jm jmVar = this.d5;
        if (jmVar != null) {
            jmVar.b(this);
        }
    }

    @Override // sh3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5 = false;
        jm jmVar = this.d5;
        if (jmVar != null) {
            jmVar.o(this);
        }
    }

    @Override // sh3, android.view.View
    public final void onDraw(Canvas canvas) {
        i59 i59Var;
        bb bbVar;
        l7c l7cVar = this.l5;
        if (l7cVar.getMessagesController().B2(-l7cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.F3 = (!this.k0 || (bbVar = this.q2) == null) ? 0.0f : bbVar.getProgress() * ul.M(30.0f);
        canvas.save();
        float f = this.F3;
        int i = -ul.M(4.0f);
        this.E3 = i;
        canvas.translate(f, i);
        canvas.drawColor(l7cVar.getThemedColor(svb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.w1, 0.0f);
        if (this.a5) {
            int M = this.t2 ? 0 : ul.M(this.I);
            boolean z = fg6.a0;
            float f2 = this.w1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, svb.j0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, svb.j0);
            }
        }
        if ((!this.g5 || (i59Var = this.e2) == null || i59Var.C != 0.0f) && (this.d5 != null || this.e5 != null)) {
            int M2 = ul.M(10.0f);
            int M3 = ul.M(10.0f);
            int M4 = ul.M(28.0f);
            jm jmVar = this.d5;
            boolean z2 = fg6.a0;
            if (jmVar != null) {
                if (z2) {
                    jmVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    jmVar.setBounds(M2, M3, M2 + M4, M4 + M3);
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

    public void setAnimatedEmojiDrawable(jm jmVar) {
        jm jmVar2 = this.d5;
        if (jmVar2 != jmVar) {
            if (jmVar2 != null && this.f5) {
                jmVar2.o(this);
            }
            if (jmVar != null) {
                jmVar.setColorFilter(svb.v3);
            }
            this.d5 = jmVar;
            if (jmVar == null || !this.f5) {
                return;
            }
            jmVar.b(this);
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
            o0(tL_forumTopic != null && tL_forumTopic.hidden);
        }
        this.g5 = tL_forumTopic != null && tL_forumTopic.id == 1;
        l7c l7cVar = this.l5;
        if (tL_forumTopic != null && this != l7cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.L1 = true;
                this.M1 = svb.d9;
                this.N1 = svb.c9;
                this.O1 = "Unhide";
                this.P1 = 2131743481;
                this.Q1 = svb.y1;
            } else {
                this.L1 = true;
                this.M1 = svb.c9;
                this.N1 = svb.d9;
                this.O1 = "Hide";
                this.P1 = 2131749072;
                this.Q1 = svb.x1;
            }
            invalidate();
        }
        if (this.k0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(vr4.d(getContext(), 1.0f, l7cVar.getThemedColor(svb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                jm jmVar = this.d5;
                if (jmVar == null || jmVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = l7cVar.v0 ? 13 : 10;
                    i = ((e) l7cVar).currentAccount;
                    setAnimatedEmojiDrawable(new jm(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            o0(z);
            z();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(vr4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        o0(z);
        z();
    }

    @Override // sh3, kvb
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.i5 != null) {
                n0();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // sh3
    public final void z() {
        super.z();
        n0();
    }
}

// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n5c extends mh3 {
    public boolean b5;
    public int c5;
    public TLRPC.TL_forumTopic d5;
    public dm e5;
    public Drawable f5;
    public boolean g5;
    public boolean h5;
    public boolean i5;
    public Boolean j5;
    public float k5;
    public ValueAnimator l5;
    public final /* synthetic */ q5c m5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5c(q5c q5cVar, Context context, boolean z) {
        super(context, z);
        this.m5 = q5cVar;
        this.c5 = -1;
        this.y = false;
        this.J = q5cVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.V = 24.0f;
        this.K = (byte) 64;
        this.L = (byte) 76;
        this.o1 = true;
    }

    @Override // mh3
    public final boolean N() {
        return this.i5;
    }

    public final void o0() {
        Drawable drawable = this.f5;
        boolean z = drawable instanceof ir4;
        q5c q5cVar = this.m5;
        if (z) {
            ((ir4) drawable).a(lo2.f(this.k5, q5cVar.getThemedColor(wtb.R9), q5cVar.getThemedColor(wtb.L7)));
        }
        Drawable[] drawableArr = this.i0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof ir4) {
                ((ir4) drawable2).a(lo2.f(this.k5, q5cVar.getThemedColor(wtb.R9), q5cVar.getThemedColor(wtb.L7)));
            }
        }
        invalidate();
    }

    @Override // mh3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g5 = true;
        dm dmVar = this.e5;
        if (dmVar != null) {
            dmVar.b(this);
        }
    }

    @Override // mh3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g5 = false;
        dm dmVar = this.e5;
        if (dmVar != null) {
            dmVar.o(this);
        }
    }

    @Override // mh3, android.view.View
    public final void onDraw(Canvas canvas) {
        p39 p39Var;
        za zaVar;
        q5c q5cVar = this.m5;
        if (q5cVar.getMessagesController().A2(-q5cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.G3 = (!this.l0 || (zaVar = this.r2) == null) ? 0.0f : zaVar.getProgress() * ol.M(30.0f);
        canvas.save();
        float f = this.G3;
        int i = -ol.M(4.0f);
        this.F3 = i;
        canvas.translate(f, i);
        canvas.drawColor(q5cVar.getThemedColor(wtb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.x1, 0.0f);
        if (this.b5) {
            int M = this.u2 ? 0 : ol.M(this.J);
            boolean z = of6.a0;
            float f2 = this.x1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, wtb.j0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, wtb.j0);
            }
        }
        if ((!this.h5 || (p39Var = this.f2) == null || p39Var.C != 0.0f) && (this.e5 != null || this.f5 != null)) {
            int M2 = ol.M(10.0f);
            int M3 = ol.M(10.0f);
            int M4 = ol.M(28.0f);
            dm dmVar = this.e5;
            boolean z2 = of6.a0;
            if (dmVar != null) {
                if (z2) {
                    dmVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    dmVar.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.e5.draw(canvas);
            } else {
                Drawable drawable = this.f5;
                if (z2) {
                    drawable.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    drawable.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.f5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public final void p0(boolean z) {
        boolean z2 = this.j5 != null;
        ValueAnimator valueAnimator = this.l5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.l5 = null;
        }
        this.j5 = Boolean.valueOf(z);
        if (!z2) {
            this.k5 = z ? 1.0f : 0.0f;
            o0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.k5, z ? 1.0f : 0.0f);
        this.l5 = ofFloat;
        ofFloat.addUpdateListener(new s2c(this, (byte) 3));
        this.l5.setInterpolator(j63.g);
        this.l5.start();
    }

    public void setAnimatedEmojiDrawable(dm dmVar) {
        dm dmVar2 = this.e5;
        if (dmVar2 != dmVar) {
            if (dmVar2 != null && this.g5) {
                dmVar2.o(this);
            }
            if (dmVar != null) {
                dmVar.setColorFilter(wtb.v3);
            }
            this.e5 = dmVar;
            if (dmVar == null || !this.g5) {
                return;
            }
            dmVar.b(this);
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.f5 = drawable;
    }

    public void setTopicIcon(TLRPC.TL_forumTopic tL_forumTopic) {
        int i;
        this.d5 = tL_forumTopic;
        boolean z = false;
        this.i5 = tL_forumTopic != null && tL_forumTopic.closed;
        if (this.l0) {
            p0(tL_forumTopic != null && tL_forumTopic.hidden);
        }
        this.h5 = tL_forumTopic != null && tL_forumTopic.id == 1;
        q5c q5cVar = this.m5;
        if (tL_forumTopic != null && this != q5cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.M1 = true;
                this.N1 = wtb.d9;
                this.O1 = wtb.c9;
                this.P1 = "Unhide";
                this.Q1 = 2131743525;
                this.R1 = wtb.y1;
            } else {
                this.M1 = true;
                this.N1 = wtb.c9;
                this.O1 = wtb.d9;
                this.P1 = "Hide";
                this.Q1 = 2131749071;
                this.R1 = wtb.x1;
            }
            invalidate();
        }
        if (this.l0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(jr4.d(getContext(), 1.0f, q5cVar.getThemedColor(wtb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                dm dmVar = this.e5;
                if (dmVar == null || dmVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = q5cVar.v0 ? 13 : 10;
                    i = ((e) q5cVar).currentAccount;
                    setAnimatedEmojiDrawable(new dm(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            p0(z);
            y();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(jr4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        p0(z);
        y();
    }

    @Override // mh3, otb
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.j5 != null) {
                o0();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // mh3
    public final void y() {
        super.y();
        o0();
    }
}

// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c7c extends mh3 {
    public boolean b5;
    public int c5;
    public TLRPC.TL_forumTopic d5;
    public em e5;
    public Drawable f5;
    public boolean g5;
    public boolean h5;
    public boolean i5;
    public Boolean j5;
    public float k5;
    public ValueAnimator l5;
    public final /* synthetic */ f7c m5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7c(f7c f7cVar, Context context, boolean z) {
        super(context, z);
        this.m5 = f7cVar;
        this.c5 = -1;
        this.y = false;
        this.J = f7cVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.V = 24.0f;
        this.K = (byte) 64;
        this.L = (byte) 76;
        this.o1 = true;
    }

    @Override // mh3
    public final boolean K() {
        return this.i5;
    }

    public final void n0() {
        Drawable drawable = this.f5;
        boolean z = drawable instanceof sr4;
        f7c f7cVar = this.m5;
        if (z) {
            ((sr4) drawable).a(mo2.f(this.k5, f7cVar.getThemedColor(lvb.R9), f7cVar.getThemedColor(lvb.L7)));
        }
        Drawable[] drawableArr = this.i0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof sr4) {
                ((sr4) drawable2).a(mo2.f(this.k5, f7cVar.getThemedColor(lvb.R9), f7cVar.getThemedColor(lvb.L7)));
            }
        }
        invalidate();
    }

    public final void o0(boolean z) {
        boolean z2 = this.j5 != null;
        ValueAnimator valueAnimator = this.l5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.l5 = null;
        }
        this.j5 = Boolean.valueOf(z);
        if (!z2) {
            this.k5 = z ? 1.0f : 0.0f;
            n0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.k5, z ? 1.0f : 0.0f);
        this.l5 = ofFloat;
        ofFloat.addUpdateListener(new wwb(this, (byte) 7));
        this.l5.setInterpolator(j63.g);
        this.l5.start();
    }

    @Override // mh3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g5 = true;
        em emVar = this.e5;
        if (emVar != null) {
            emVar.b(this);
        }
    }

    @Override // mh3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g5 = false;
        em emVar = this.e5;
        if (emVar != null) {
            emVar.o(this);
        }
    }

    @Override // mh3, android.view.View
    public final void onDraw(Canvas canvas) {
        z49 z49Var;
        za zaVar;
        f7c f7cVar = this.m5;
        if (f7cVar.getMessagesController().B2(-f7cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.G3 = (!this.l0 || (zaVar = this.r2) == null) ? 0.0f : zaVar.getProgress() * pl.M(30.0f);
        canvas.save();
        float f = this.G3;
        int i = -pl.M(4.0f);
        this.F3 = i;
        canvas.translate(f, i);
        canvas.drawColor(f7cVar.getThemedColor(lvb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.x1, 0.0f);
        if (this.b5) {
            int M = this.u2 ? 0 : pl.M(this.J);
            boolean z = ag6.a0;
            float f2 = this.x1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, lvb.j0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, lvb.j0);
            }
        }
        if ((!this.h5 || (z49Var = this.f2) == null || z49Var.C != 0.0f) && (this.e5 != null || this.f5 != null)) {
            int M2 = pl.M(10.0f);
            int M3 = pl.M(10.0f);
            int M4 = pl.M(28.0f);
            em emVar = this.e5;
            boolean z2 = ag6.a0;
            if (emVar != null) {
                if (z2) {
                    emVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    emVar.setBounds(M2, M3, M2 + M4, M4 + M3);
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

    public void setAnimatedEmojiDrawable(em emVar) {
        em emVar2 = this.e5;
        if (emVar2 != emVar) {
            if (emVar2 != null && this.g5) {
                emVar2.o(this);
            }
            if (emVar != null) {
                emVar.setColorFilter(lvb.v3);
            }
            this.e5 = emVar;
            if (emVar == null || !this.g5) {
                return;
            }
            emVar.b(this);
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
            o0(tL_forumTopic != null && tL_forumTopic.hidden);
        }
        this.h5 = tL_forumTopic != null && tL_forumTopic.id == 1;
        f7c f7cVar = this.m5;
        if (tL_forumTopic != null && this != f7cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.M1 = true;
                this.N1 = lvb.d9;
                this.O1 = lvb.c9;
                this.P1 = "Unhide";
                this.Q1 = 2131743480;
                this.R1 = lvb.y1;
            } else {
                this.M1 = true;
                this.N1 = lvb.c9;
                this.O1 = lvb.d9;
                this.P1 = "Hide";
                this.Q1 = 2131749071;
                this.R1 = lvb.x1;
            }
            invalidate();
        }
        if (this.l0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(tr4.d(getContext(), 1.0f, f7cVar.getThemedColor(lvb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                em emVar = this.e5;
                if (emVar == null || emVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = f7cVar.v0 ? 13 : 10;
                    i = ((e) f7cVar).currentAccount;
                    setAnimatedEmojiDrawable(new em(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            o0(z);
            x();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(tr4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        o0(z);
        x();
    }

    @Override // mh3, evb
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.j5 != null) {
                n0();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // mh3
    public final void x() {
        super.x();
        n0();
    }
}

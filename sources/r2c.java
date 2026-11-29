// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r2c extends xg3 {
    public boolean b5;
    public int c5;
    public TLRPC.TL_forumTopic d5;
    public wm e5;
    public Drawable f5;
    public boolean g5;
    public boolean h5;
    public boolean i5;
    public Boolean j5;
    public float k5;
    public ValueAnimator l5;
    public final /* synthetic */ u2c m5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2c(u2c u2cVar, Context context, boolean z) {
        super(context, z);
        this.m5 = u2cVar;
        this.c5 = -1;
        this.y = false;
        this.J = u2cVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.V = 24.0f;
        this.K = (byte) 64;
        this.L = (byte) 76;
        this.o1 = true;
    }

    @Override // xg3
    public final boolean M() {
        return this.i5;
    }

    public final void o0() {
        Drawable drawable = this.f5;
        boolean z = drawable instanceof tp4;
        u2c u2cVar = this.m5;
        if (z) {
            ((tp4) drawable).a(co2.f(this.k5, u2cVar.getThemedColor(brb.R9), u2cVar.getThemedColor(brb.L7)));
        }
        Drawable[] drawableArr = this.i0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof tp4) {
                ((tp4) drawable2).a(co2.f(this.k5, u2cVar.getThemedColor(brb.R9), u2cVar.getThemedColor(brb.L7)));
            }
        }
        invalidate();
    }

    @Override // xg3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g5 = true;
        wm wmVar = this.e5;
        if (wmVar != null) {
            wmVar.b(this);
        }
    }

    @Override // xg3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g5 = false;
        wm wmVar = this.e5;
        if (wmVar != null) {
            wmVar.o(this);
        }
    }

    @Override // xg3, android.view.View
    public final void onDraw(Canvas canvas) {
        u09 u09Var;
        za zaVar;
        u2c u2cVar = this.m5;
        if (u2cVar.getMessagesController().C2(-u2cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.G3 = (!this.l0 || (zaVar = this.r2) == null) ? 0.0f : zaVar.getProgress() * hm.L(30.0f);
        canvas.save();
        float f = this.G3;
        int i = -hm.L(4.0f);
        this.F3 = i;
        canvas.translate(f, i);
        canvas.drawColor(u2cVar.getThemedColor(brb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.x1, 0.0f);
        if (this.b5) {
            int L = this.u2 ? 0 : hm.L(this.J);
            boolean z = nd6.a0;
            float f2 = this.x1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - L, getMeasuredHeight() - 1, brb.j0);
            } else {
                canvas.drawLine(L - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, brb.j0);
            }
        }
        if ((!this.h5 || (u09Var = this.f2) == null || u09Var.C != 0.0f) && (this.e5 != null || this.f5 != null)) {
            int L2 = hm.L(10.0f);
            int L3 = hm.L(10.0f);
            int L4 = hm.L(28.0f);
            wm wmVar = this.e5;
            boolean z2 = nd6.a0;
            if (wmVar != null) {
                if (z2) {
                    wmVar.setBounds((getWidth() - L2) - L4, L3, getWidth() - L2, L4 + L3);
                } else {
                    wmVar.setBounds(L2, L3, L2 + L4, L4 + L3);
                }
                this.e5.draw(canvas);
            } else {
                Drawable drawable = this.f5;
                if (z2) {
                    drawable.setBounds((getWidth() - L2) - L4, L3, getWidth() - L2, L4 + L3);
                } else {
                    drawable.setBounds(L2, L3, L2 + L4, L4 + L3);
                }
                this.f5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public final void p0(boolean z) {
        byte b = 1;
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
        ofFloat.addUpdateListener(new w1c(this, b));
        this.l5.setInterpolator(r53.g);
        this.l5.start();
    }

    public void setAnimatedEmojiDrawable(wm wmVar) {
        wm wmVar2 = this.e5;
        if (wmVar2 != wmVar) {
            if (wmVar2 != null && this.g5) {
                wmVar2.o(this);
            }
            if (wmVar != null) {
                wmVar.setColorFilter(brb.v3);
            }
            this.e5 = wmVar;
            if (wmVar == null || !this.g5) {
                return;
            }
            wmVar.b(this);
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
        u2c u2cVar = this.m5;
        if (tL_forumTopic != null && this != u2cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.M1 = true;
                this.N1 = brb.d9;
                this.O1 = brb.c9;
                this.P1 = "Unhide";
                this.Q1 = 2131743507;
                this.R1 = brb.y1;
            } else {
                this.M1 = true;
                this.N1 = brb.c9;
                this.O1 = brb.d9;
                this.P1 = "Hide";
                this.Q1 = 2131749047;
                this.R1 = brb.x1;
            }
            invalidate();
        }
        if (this.l0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(up4.d(getContext(), 1.0f, u2cVar.getThemedColor(brb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                wm wmVar = this.e5;
                if (wmVar == null || wmVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = u2cVar.v0 ? 13 : 10;
                    i = ((e) u2cVar).currentAccount;
                    setAnimatedEmojiDrawable(new wm(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            p0(z);
            z();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(up4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        p0(z);
        z();
    }

    @Override // xg3, tqb
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.j5 != null) {
                o0();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // xg3
    public final void z() {
        super.z();
        o0();
    }
}

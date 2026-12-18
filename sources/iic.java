// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iic extends yk3 {
    public boolean d5;
    public int e5;
    public TLRPC.TL_forumTopic f5;
    public rm g5;
    public Drawable h5;
    public boolean i5;
    public boolean j5;
    public boolean k5;
    public Boolean l5;
    public float m5;
    public ValueAnimator n5;
    public final /* synthetic */ lic o5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iic(lic licVar, Context context, boolean z) {
        super(context, z);
        this.o5 = licVar;
        this.e5 = -1;
        this.x = false;
        this.L = licVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.a0 = 24.0f;
        this.M = (byte) 64;
        this.N = (byte) 76;
        this.q1 = true;
    }

    @Override // yk3
    public final boolean J() {
        return this.k5;
    }

    public final void m0() {
        Drawable drawable = this.h5;
        boolean z = drawable instanceof kw4;
        lic licVar = this.o5;
        if (z) {
            ((kw4) drawable).a(lq2.f(this.m5, licVar.getThemedColor(j6c.L9), licVar.getThemedColor(j6c.F7)));
        }
        Drawable[] drawableArr = this.k0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof kw4) {
                ((kw4) drawable2).a(lq2.f(this.m5, licVar.getThemedColor(j6c.L9), licVar.getThemedColor(j6c.F7)));
            }
        }
        invalidate();
    }

    public final void n0(boolean z) {
        boolean z2 = this.l5 != null;
        ValueAnimator valueAnimator = this.n5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n5 = null;
        }
        this.l5 = Boolean.valueOf(z);
        if (!z2) {
            this.m5 = z ? 1.0f : 0.0f;
            m0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.m5, z ? 1.0f : 0.0f);
        this.n5 = ofFloat;
        ofFloat.addUpdateListener(new grb(this, (byte) 12));
        this.n5.setInterpolator(i83.g);
        this.n5.start();
    }

    @Override // yk3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i5 = true;
        rm rmVar = this.g5;
        if (rmVar != null) {
            rmVar.b(this);
        }
    }

    @Override // yk3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.i5 = false;
        rm rmVar = this.g5;
        if (rmVar != null) {
            rmVar.o(this);
        }
    }

    @Override // yk3, android.view.View
    public final void onDraw(Canvas canvas) {
        fe9 fe9Var;
        cb cbVar;
        lic licVar = this.o5;
        if (licVar.getMessagesController().B2(-licVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.I3 = (!this.n0 || (cbVar = this.t2) == null) ? 0.0f : cbVar.getProgress() * cm.M(30.0f);
        canvas.save();
        float f = this.I3;
        int i = -cm.M(4.0f);
        this.H3 = i;
        canvas.translate(f, i);
        canvas.drawColor(licVar.getThemedColor(j6c.X5));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.z1, 0.0f);
        if (this.d5) {
            int M = this.w2 ? 0 : cm.M(this.L);
            boolean z = on6.a0;
            float f2 = this.z1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, j6c.h0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, j6c.h0);
            }
        }
        if ((!this.j5 || (fe9Var = this.h2) == null || fe9Var.C != 0.0f) && (this.g5 != null || this.h5 != null)) {
            int M2 = cm.M(10.0f);
            int M3 = cm.M(10.0f);
            int M4 = cm.M(28.0f);
            rm rmVar = this.g5;
            boolean z2 = on6.a0;
            if (rmVar != null) {
                if (z2) {
                    rmVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    rmVar.setBounds(M2, M3, M2 + M4, M4 + M3);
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

    public void setAnimatedEmojiDrawable(rm rmVar) {
        rm rmVar2 = this.g5;
        if (rmVar2 != rmVar) {
            if (rmVar2 != null && this.i5) {
                rmVar2.o(this);
            }
            if (rmVar != null) {
                rmVar.setColorFilter(j6c.p3);
            }
            this.g5 = rmVar;
            if (rmVar == null || !this.i5) {
                return;
            }
            rmVar.b(this);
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
            n0(tL_forumTopic != null && tL_forumTopic.hidden);
        }
        this.j5 = tL_forumTopic != null && tL_forumTopic.id == 1;
        lic licVar = this.o5;
        if (tL_forumTopic != null && this != licVar.g1) {
            if (tL_forumTopic.hidden) {
                this.O1 = true;
                this.P1 = j6c.X8;
                this.Q1 = j6c.W8;
                this.R1 = "Unhide";
                this.S1 = 2131743406;
                this.T1 = j6c.w1;
            } else {
                this.O1 = true;
                this.P1 = j6c.W8;
                this.Q1 = j6c.X8;
                this.R1 = "Hide";
                this.S1 = 2131749010;
                this.T1 = j6c.v1;
            }
            invalidate();
        }
        if (this.n0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(lw4.c(getContext(), 1.0f, licVar.getThemedColor(j6c.ld), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                rm rmVar = this.g5;
                if (rmVar == null || rmVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = licVar.y0 ? 13 : 10;
                    i = ((e) licVar).currentAccount;
                    setAnimatedEmojiDrawable(new rm(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            n0(z);
            x();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(lw4.e(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        n0(z);
        x();
    }

    @Override // yk3, c6c
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.l5 != null) {
                m0();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // yk3
    public final void x() {
        super.x();
        m0();
    }
}

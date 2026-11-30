// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n3c extends ag3 {
    public boolean b5;
    public int c5;
    public TLRPC.TL_forumTopic d5;
    public wl e5;
    public Drawable f5;
    public boolean g5;
    public boolean h5;
    public boolean i5;
    public Boolean j5;
    public float k5;
    public ValueAnimator l5;
    public final /* synthetic */ r3c m5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3c(r3c r3cVar, Context context, boolean z) {
        super(context, z);
        this.m5 = r3cVar;
        this.c5 = -1;
        this.y = false;
        this.J = r3cVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.V = 24.0f;
        this.K = (byte) 64;
        this.L = (byte) 76;
        this.o1 = true;
    }

    @Override // ag3
    public final boolean N() {
        return this.i5;
    }

    public final void o0() {
        Drawable drawable = this.f5;
        boolean z = drawable instanceof tp4;
        r3c r3cVar = this.m5;
        if (z) {
            ((tp4) drawable).a(fn2.f(this.k5, r3cVar.getThemedColor(xrb.R9), r3cVar.getThemedColor(xrb.L7)));
        }
        Drawable[] drawableArr = this.i0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof tp4) {
                ((tp4) drawable2).a(fn2.f(this.k5, r3cVar.getThemedColor(xrb.R9), r3cVar.getThemedColor(xrb.L7)));
            }
        }
        invalidate();
    }

    @Override // ag3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g5 = true;
        wl wlVar = this.e5;
        if (wlVar != null) {
            wlVar.b(this);
        }
    }

    @Override // ag3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g5 = false;
        wl wlVar = this.e5;
        if (wlVar != null) {
            wlVar.o(this);
        }
    }

    @Override // ag3, android.view.View
    public final void onDraw(Canvas canvas) {
        v19 v19Var;
        za zaVar;
        r3c r3cVar = this.m5;
        if (r3cVar.getMessagesController().B2(-r3cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.G3 = (!this.l0 || (zaVar = this.r2) == null) ? 0.0f : zaVar.getProgress() * hl.M(30.0f);
        canvas.save();
        float f = this.G3;
        int i = -hl.M(4.0f);
        this.F3 = i;
        canvas.translate(f, i);
        canvas.drawColor(r3cVar.getThemedColor(xrb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.x1, 0.0f);
        if (this.b5) {
            int M = this.u2 ? 0 : hl.M(this.J);
            boolean z = xd6.a0;
            float f2 = this.x1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, xrb.j0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, xrb.j0);
            }
        }
        if ((!this.h5 || (v19Var = this.f2) == null || v19Var.C != 0.0f) && (this.e5 != null || this.f5 != null)) {
            int M2 = hl.M(10.0f);
            int M3 = hl.M(10.0f);
            int M4 = hl.M(28.0f);
            wl wlVar = this.e5;
            boolean z2 = xd6.a0;
            if (wlVar != null) {
                if (z2) {
                    wlVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    wlVar.setBounds(M2, M3, M2 + M4, M4 + M3);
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
        ofFloat.addUpdateListener(new opa(this, (byte) 29));
        this.l5.setInterpolator(v43.g);
        this.l5.start();
    }

    public void setAnimatedEmojiDrawable(wl wlVar) {
        wl wlVar2 = this.e5;
        if (wlVar2 != wlVar) {
            if (wlVar2 != null && this.g5) {
                wlVar2.o(this);
            }
            if (wlVar != null) {
                wlVar.setColorFilter(xrb.v3);
            }
            this.e5 = wlVar;
            if (wlVar == null || !this.g5) {
                return;
            }
            wlVar.b(this);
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
        r3c r3cVar = this.m5;
        if (tL_forumTopic != null && this != r3cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.M1 = true;
                this.N1 = xrb.d9;
                this.O1 = xrb.c9;
                this.P1 = "Unhide";
                this.Q1 = 2131743531;
                this.R1 = xrb.y1;
            } else {
                this.M1 = true;
                this.N1 = xrb.c9;
                this.O1 = xrb.d9;
                this.P1 = "Hide";
                this.Q1 = 2131749071;
                this.R1 = xrb.x1;
            }
            invalidate();
        }
        if (this.l0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(up4.d(getContext(), 1.0f, r3cVar.getThemedColor(xrb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                wl wlVar = this.e5;
                if (wlVar == null || wlVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = r3cVar.v0 ? 13 : 10;
                    i = ((e) r3cVar).currentAccount;
                    setAnimatedEmojiDrawable(new wl(i2, i, tL_forumTopic.icon_emoji_id));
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

    @Override // ag3, qrb
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.j5 != null) {
                o0();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // ag3
    public final void z() {
        super.z();
        o0();
    }
}

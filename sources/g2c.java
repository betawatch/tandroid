// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class g2c extends xf3 {
    public boolean b5;
    public int c5;
    public TLRPC.TL_forumTopic d5;
    public vl e5;
    public Drawable f5;
    public boolean g5;
    public boolean h5;
    public boolean i5;
    public Boolean j5;
    public float k5;
    public ValueAnimator l5;
    public final /* synthetic */ k2c m5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2c(k2c k2cVar, Context context, boolean z) {
        super(context, z);
        this.m5 = k2cVar;
        this.c5 = -1;
        this.y = false;
        this.J = k2cVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.V = 24.0f;
        this.K = (byte) 64;
        this.L = (byte) 76;
        this.o1 = true;
    }

    @Override // xf3
    public final void C() {
        super.C();
        n0();
    }

    @Override // xf3
    public final boolean N() {
        return this.i5;
    }

    public final void n0() {
        Drawable drawable = this.f5;
        boolean z = drawable instanceof op4;
        k2c k2cVar = this.m5;
        if (z) {
            ((op4) drawable).a(en2.f(this.k5, k2cVar.getThemedColor(pqb.R9), k2cVar.getThemedColor(pqb.L7)));
        }
        Drawable[] drawableArr = this.i0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof op4) {
                ((op4) drawable2).a(en2.f(this.k5, k2cVar.getThemedColor(pqb.R9), k2cVar.getThemedColor(pqb.L7)));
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
        ofFloat.addUpdateListener(new hoa(this, (byte) 29));
        this.l5.setInterpolator(t43.g);
        this.l5.start();
    }

    @Override // xf3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g5 = true;
        vl vlVar = this.e5;
        if (vlVar != null) {
            vlVar.b(this);
        }
    }

    @Override // xf3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g5 = false;
        vl vlVar = this.e5;
        if (vlVar != null) {
            vlVar.o(this);
        }
    }

    @Override // xf3, android.view.View
    public final void onDraw(Canvas canvas) {
        m09 m09Var;
        ya yaVar;
        k2c k2cVar = this.m5;
        if (k2cVar.getMessagesController().B2(-k2cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.G3 = (!this.l0 || (yaVar = this.r2) == null) ? 0.0f : yaVar.getProgress() * gl.M(30.0f);
        canvas.save();
        float f = this.G3;
        int i = -gl.M(4.0f);
        this.F3 = i;
        canvas.translate(f, i);
        canvas.drawColor(k2cVar.getThemedColor(pqb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.x1, 0.0f);
        if (this.b5) {
            int M = this.u2 ? 0 : gl.M(this.J);
            boolean z = sc6.a0;
            float f2 = this.x1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, pqb.j0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, pqb.j0);
            }
        }
        if ((!this.h5 || (m09Var = this.f2) == null || m09Var.C != 0.0f) && (this.e5 != null || this.f5 != null)) {
            int M2 = gl.M(10.0f);
            int M3 = gl.M(10.0f);
            int M4 = gl.M(28.0f);
            vl vlVar = this.e5;
            boolean z2 = sc6.a0;
            if (vlVar != null) {
                if (z2) {
                    vlVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    vlVar.setBounds(M2, M3, M2 + M4, M4 + M3);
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

    public void setAnimatedEmojiDrawable(vl vlVar) {
        vl vlVar2 = this.e5;
        if (vlVar2 != vlVar) {
            if (vlVar2 != null && this.g5) {
                vlVar2.o(this);
            }
            if (vlVar != null) {
                vlVar.setColorFilter(pqb.v3);
            }
            this.e5 = vlVar;
            if (vlVar == null || !this.g5) {
                return;
            }
            vlVar.b(this);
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
        k2c k2cVar = this.m5;
        if (tL_forumTopic != null && this != k2cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.M1 = true;
                this.N1 = pqb.d9;
                this.O1 = pqb.c9;
                this.P1 = "Unhide";
                this.Q1 = 2131743531;
                this.R1 = pqb.y1;
            } else {
                this.M1 = true;
                this.N1 = pqb.c9;
                this.O1 = pqb.d9;
                this.P1 = "Hide";
                this.Q1 = 2131749071;
                this.R1 = pqb.x1;
            }
            invalidate();
        }
        if (this.l0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(pp4.d(getContext(), 1.0f, k2cVar.getThemedColor(pqb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                vl vlVar = this.e5;
                if (vlVar == null || vlVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = k2cVar.v0 ? 13 : 10;
                    i = ((e) k2cVar).currentAccount;
                    setAnimatedEmojiDrawable(new vl(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            o0(z);
            C();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(pp4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        o0(z);
        C();
    }

    @Override // xf3, hqb
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.j5 != null) {
                n0();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}

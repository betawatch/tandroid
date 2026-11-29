// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ib5 extends FrameLayout implements tqb, kd5 {
    public int E;
    public final TextPaint F;
    public final dj1 G;
    public float H;
    public boolean I;
    public ld5 J;
    public final sd5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final /* synthetic */ jb5 Q;
    public final rc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final df0 d;
    public long e;
    public ce2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public ec5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib5(jb5 jb5Var, Context context) {
        super(context);
        this.Q = jb5Var;
        rc0 rc0Var = new rc0((wqb) null);
        this.a = rc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new sd5(hm.L(26.0f), hm.L(29.0f));
        rc0Var.s((int) (hm.L(18.0f) / 1.15f));
        df0 df0Var = new df0(context);
        this.d = df0Var;
        df0Var.setRoundRadius(hm.L(20.0f));
        addView(df0Var, dve.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(brb.w0(null, brb.kh, false));
        paint2.setColor(brb.w0(null, brb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(hm.L(2.0f));
        textPaint.setColor(-1);
        dj1 dj1Var = new dj1((byte) 2, context, this);
        this.G = dj1Var;
        dj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(dj1Var, dve.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.H != f) {
            this.H = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // kd5
    public final void a() {
        this.K.e(this, this.J.e);
        f(true);
    }

    public final void b(boolean z) {
        jb5 jb5Var = this.Q;
        db5 db5Var = jb5Var.r;
        if (db5Var.J) {
            return;
        }
        ec5 ec5Var = this.w;
        if (z) {
            if (ec5Var == null) {
                this.w = ec5.c(jb5Var.h, jb5Var.n, null, this, null, this.f, jb5Var.c, db5Var);
            }
        } else {
            if (ec5Var != null) {
                ec5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = um8.D(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, hm.L(22.0f) + D, hm.L(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(D, hm.L(53.0f));
            dj1 dj1Var = this.G;
            if (dj1Var.getDrawable() != null) {
                dj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                dj1Var.draw(canvas);
                dj1Var.getDrawable().setAlpha(op7.d4);
            }
            canvas.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas) {
        boolean z = this.I;
        if (z) {
            float f = this.H;
            if (f != 1.0f) {
                float f2 = f + 0.10666667f;
                if (f2 > 1.0f) {
                    f2 = 1.0f;
                } else {
                    invalidate();
                }
                setSelectedProgress(f2);
                if (this.H <= 0.0f) {
                    float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
                    RectF rectF = hm.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), paint);
                    return;
                }
                return;
            }
        }
        if (!z) {
            float f3 = this.H;
            if (f3 != 0.0f) {
                float f4 = f3 - 0.10666667f;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                } else {
                    invalidate();
                }
                setSelectedProgress(f4);
            }
        }
        if (this.H <= 0.0f) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ec5 ec5Var = this.w;
        if (ec5Var != null && !ec5Var.b && !ec5Var.r && ec5Var.w && ec5Var.a.d.c.P && ec5Var.getAlpha() == 1.0f && !this.Q.r.v4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = hm.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), this.n);
            d(canvas);
        }
        df0 df0Var = this.d;
        float x = df0Var.getX() + (df0Var.getMeasuredWidth() / 2);
        float y = df0Var.getY() + (df0Var.getMeasuredHeight() / 2);
        sd5 sd5Var = this.K;
        sd5Var.f();
        sd5Var.a(canvas, x, y, this);
        float f = this.s;
        float L = (f * 1.0f) + ((1.0f - f) * (hm.L(46.0f) / hm.L(40.0f)));
        df0Var.setScaleX(sd5Var.b() * L);
        df0Var.setScaleY(sd5Var.b() * L);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(ce2 ce2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        this.f = ce2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long B1 = s67.B1(groupCallParticipant.peer);
        this.e = B1;
        jb5 jb5Var = this.Q;
        int i = jb5Var.d;
        df0 df0Var = this.d;
        rc0 rc0Var = this.a;
        if (B1 > 0) {
            TLRPC.User Y1 = ye7.t1(k5.a(i).a).Y1(Long.valueOf(this.e));
            this.b = Y1;
            this.c = null;
            rc0Var.q(Y1);
            this.y = nec.k(this.b, true);
            df0Var.getImageReceiver().d = i;
            df0Var.n(ep5.l(aec.t0, 1, this.b), "50_50", rc0Var, this.b);
        } else {
            TLRPC.Chat N0 = ye7.t1(k5.a(i).a).N0(Long.valueOf(-this.e));
            this.c = N0;
            this.b = null;
            rc0Var.p(N0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                df0Var.getImageReceiver().d = i;
                df0Var.n(ep5.a(1, this.c), "50_50", rc0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        y85 y85Var = jb5Var.n;
        if (ce2Var == null) {
            boolean z3 = y85Var.d == s67.B1(groupCallParticipant.peer);
            this.I = z3;
            z = z3;
        } else {
            ce2 ce2Var2 = y85Var.e;
            if (ce2Var2 != null) {
                z = ce2Var2.equals(ce2Var);
                this.I = z;
            } else {
                this.I = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        ld5 ld5Var = this.J;
        if (ld5Var != null) {
            ld5Var.h = groupCallParticipant;
            ld5Var.c(z2);
            f(z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(boolean z) {
        int w0;
        int w02;
        int w03;
        ld5 ld5Var = this.J;
        if (ld5Var == null) {
            return;
        }
        ld5Var.c(z);
        ld5 ld5Var2 = this.J;
        if (ld5Var2.k) {
            w03 = brb.w0(null, brb.jh, false);
        } else {
            if (!ld5Var2.e) {
                w0 = brb.w0(null, brb.eh, false);
                w02 = brb.w0(null, brb.gh, false);
                if (!z) {
                    int i = this.M;
                    int i2 = this.N;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.O = ofFloat;
                    ofFloat.addUpdateListener(new hb5(this, i, w0, i2, w02, (byte) 0));
                    this.O.addListener(new lx0(this, w0, w02, (byte) 1));
                    this.O.start();
                    return;
                }
                ValueAnimator valueAnimator = this.O;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.O.cancel();
                }
                this.M = w0;
                this.N = w02;
                this.G.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                this.F.setColor(this.M);
                this.r.setColor(w02);
                this.K.d(co2.p(w02, 38));
                invalidate();
                return;
            }
            w03 = brb.w0(null, brb.hh, false);
        }
        w0 = w03;
        w02 = w0;
        if (!z) {
        }
    }

    public df0 getAvatarImageView() {
        return this.d;
    }

    public TLRPC.GroupCallParticipant getParticipant() {
        return this.h;
    }

    public long getPeerId() {
        return this.e;
    }

    public float getProgressToFullscreen() {
        return this.s;
    }

    public ec5 getRenderer() {
        return this.w;
    }

    public ce2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        ec5 ec5Var = this.w;
        if (ec5Var != null) {
            ec5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ld5 ld5Var;
        super.onAttachedToWindow();
        jb5 jb5Var = this.Q;
        db5 db5Var = jb5Var.r;
        if (jb5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (db5Var.l4.size() > 0) {
            ld5Var = (ld5) te4.l(1, db5Var.l4);
            this.J = ld5Var;
        } else {
            ld5Var = new ld5();
            this.J = ld5Var;
        }
        ld5Var.g = this;
        ld5Var.c = this.G;
        ld5Var.c(false);
        ld5 ld5Var2 = this.J;
        ld5Var2.h = this.h;
        ld5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        sd5 sd5Var = this.K;
        sd5Var.e(this, z);
        if (this.J.e) {
            return;
        }
        sd5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        ld5 ld5Var = this.J;
        if (ld5Var != null) {
            this.Q.r.l4.add(ld5Var);
            ld5 ld5Var2 = this.J;
            ld5Var2.c = null;
            ld5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float L = hm.L(12.0f);
        TextPaint textPaint = this.F;
        textPaint.setTextSize(L);
        if (this.y != null) {
            int min = (int) Math.min(hm.L(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        ld5 ld5Var = this.J;
        if (ld5Var != null) {
            ld5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            df0 df0Var = this.d;
            if (f == 1.0f) {
                df0Var.setTranslationY(0.0f);
                df0Var.setScaleX(1.0f);
                df0Var.setScaleY(1.0f);
                paint.setAlpha(op7.d4);
                invalidate();
                ec5 ec5Var = this.w;
                if (ec5Var != null) {
                    ec5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float L = (1.0f * f) + ((hm.L(46.0f) / hm.L(40.0f)) * f2);
            df0Var.setTranslationY((-(((df0Var.getMeasuredHeight() / 2.0f) + df0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            df0Var.setScaleX(L);
            df0Var.setScaleY(L);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            ec5 ec5Var2 = this.w;
            if (ec5Var2 != null) {
                ec5Var2.invalidate();
            }
        }
    }

    public void setRenderer(ec5 ec5Var) {
        this.w = ec5Var;
    }

    @Override // tqb
    public final void updateColors() {
        try {
            this.n.setColor(brb.w0(null, brb.kh, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

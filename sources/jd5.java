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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jd5 extends FrameLayout implements ptb, lf5 {
    public int E;
    public final TextPaint F;
    public final ej1 G;
    public float H;
    public boolean I;
    public mf5 J;
    public final tf5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final /* synthetic */ kd5 Q;
    public final oc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final af0 d;
    public long e;
    public me2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public fe5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd5(kd5 kd5Var, Context context) {
        super(context);
        this.Q = kd5Var;
        oc0 oc0Var = new oc0((stb) null);
        this.a = oc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new tf5(ol.M(26.0f), ol.M(29.0f));
        oc0Var.s((int) (ol.M(18.0f) / 1.15f));
        af0 af0Var = new af0(context);
        this.d = af0Var;
        af0Var.setRoundRadius(ol.M(20.0f));
        addView(af0Var, tye.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(xtb.w0(null, xtb.kh, false));
        paint2.setColor(xtb.w0(null, xtb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(ol.M(2.0f));
        textPaint.setColor(-1);
        ej1 ej1Var = new ej1((byte) 2, context, this);
        this.G = ej1Var;
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ej1Var, tye.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.H != f) {
            this.H = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // lf5
    public final void a() {
        this.K.e(this, this.J.e);
        f(true);
    }

    public final void b(boolean z) {
        kd5 kd5Var = this.Q;
        ed5 ed5Var = kd5Var.r;
        if (ed5Var.I) {
            return;
        }
        fe5 fe5Var = this.w;
        if (z) {
            if (fe5Var == null) {
                this.w = fe5.c(kd5Var.h, kd5Var.n, null, this, null, this.f, kd5Var.c, ed5Var);
            }
        } else {
            if (fe5Var != null) {
                fe5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = op8.D(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, ol.M(22.0f) + D, ol.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(D, ol.M(53.0f));
            ej1 ej1Var = this.G;
            if (ej1Var.getDrawable() != null) {
                ej1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                ej1Var.draw(canvas);
                ej1Var.getDrawable().setAlpha(es7.d4);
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
                    RectF rectF = ol.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), paint);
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
        fe5 fe5Var = this.w;
        if (fe5Var != null && !fe5Var.b && !fe5Var.r && fe5Var.w && fe5Var.a.d.c.P && fe5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = ol.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), this.n);
            d(canvas);
        }
        af0 af0Var = this.d;
        float x = af0Var.getX() + (af0Var.getMeasuredWidth() / 2);
        float y = af0Var.getY() + (af0Var.getMeasuredHeight() / 2);
        tf5 tf5Var = this.K;
        tf5Var.f();
        tf5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (ol.M(46.0f) / ol.M(40.0f)));
        af0Var.setScaleX(tf5Var.b() * M);
        af0Var.setScaleY(tf5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(me2 me2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        this.f = me2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long B1 = t87.B1(groupCallParticipant.peer);
        this.e = B1;
        kd5 kd5Var = this.Q;
        int i = kd5Var.d;
        af0 af0Var = this.d;
        oc0 oc0Var = this.a;
        if (B1 > 0) {
            TLRPC.User X1 = zg7.s1(k5.a(i).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            oc0Var.q(X1);
            this.y = mhc.k(this.b, true);
            af0Var.getImageReceiver().d = i;
            af0Var.n(dr5.l(ygc.t0, 1, this.b), "50_50", oc0Var, this.b);
        } else {
            TLRPC.Chat M0 = zg7.s1(k5.a(i).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            oc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                af0Var.getImageReceiver().d = i;
                af0Var.n(dr5.a(1, this.c), "50_50", oc0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        za5 za5Var = kd5Var.n;
        if (me2Var == null) {
            boolean z3 = za5Var.d == t87.B1(groupCallParticipant.peer);
            this.I = z3;
            z = z3;
        } else {
            me2 me2Var2 = za5Var.e;
            if (me2Var2 != null) {
                z = me2Var2.equals(me2Var);
                this.I = z;
            } else {
                this.I = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        mf5 mf5Var = this.J;
        if (mf5Var != null) {
            mf5Var.h = groupCallParticipant;
            mf5Var.c(z2);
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
        mf5 mf5Var = this.J;
        if (mf5Var == null) {
            return;
        }
        mf5Var.c(z);
        mf5 mf5Var2 = this.J;
        if (mf5Var2.k) {
            w03 = xtb.w0(null, xtb.jh, false);
        } else {
            if (!mf5Var2.e) {
                w0 = xtb.w0(null, xtb.eh, false);
                w02 = xtb.w0(null, xtb.gh, false);
                if (!z) {
                    int i = this.M;
                    int i2 = this.N;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.O = ofFloat;
                    ofFloat.addUpdateListener(new id5(this, i, w0, i2, w02, (byte) 0));
                    this.O.addListener(new jx0(this, w0, w02, (byte) 1));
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
                this.K.d(lo2.o(w02, 38));
                invalidate();
                return;
            }
            w03 = xtb.w0(null, xtb.hh, false);
        }
        w0 = w03;
        w02 = w0;
        if (!z) {
        }
    }

    public af0 getAvatarImageView() {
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

    public fe5 getRenderer() {
        return this.w;
    }

    public me2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        fe5 fe5Var = this.w;
        if (fe5Var != null) {
            fe5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        mf5 mf5Var;
        super.onAttachedToWindow();
        kd5 kd5Var = this.Q;
        ed5 ed5Var = kd5Var.r;
        if (kd5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (ed5Var.h4.size() > 0) {
            mf5Var = (mf5) jg4.l(1, ed5Var.h4);
            this.J = mf5Var;
        } else {
            mf5Var = new mf5();
            this.J = mf5Var;
        }
        mf5Var.g = this;
        mf5Var.c = this.G;
        mf5Var.c(false);
        mf5 mf5Var2 = this.J;
        mf5Var2.h = this.h;
        mf5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        tf5 tf5Var = this.K;
        tf5Var.e(this, z);
        if (this.J.e) {
            return;
        }
        tf5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        mf5 mf5Var = this.J;
        if (mf5Var != null) {
            this.Q.r.h4.add(mf5Var);
            mf5 mf5Var2 = this.J;
            mf5Var2.c = null;
            mf5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = ol.M(12.0f);
        TextPaint textPaint = this.F;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(ol.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        mf5 mf5Var = this.J;
        if (mf5Var != null) {
            mf5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            af0 af0Var = this.d;
            if (f == 1.0f) {
                af0Var.setTranslationY(0.0f);
                af0Var.setScaleX(1.0f);
                af0Var.setScaleY(1.0f);
                paint.setAlpha(es7.d4);
                invalidate();
                fe5 fe5Var = this.w;
                if (fe5Var != null) {
                    fe5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((ol.M(46.0f) / ol.M(40.0f)) * f2);
            af0Var.setTranslationY((-(((af0Var.getMeasuredHeight() / 2.0f) + af0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            af0Var.setScaleX(M);
            af0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            fe5 fe5Var2 = this.w;
            if (fe5Var2 != null) {
                fe5Var2.invalidate();
            }
        }
    }

    public void setRenderer(fe5 fe5Var) {
        this.w = fe5Var;
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.n.setColor(xtb.w0(null, xtb.kh, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}

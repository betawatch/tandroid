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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class og5 extends FrameLayout implements h0c, oi5 {
    public int E;
    public final TextPaint F;
    public final lj1 G;
    public float H;
    public boolean I;
    public pi5 J;
    public final wi5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final /* synthetic */ pg5 Q;
    public final ad0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final mf0 d;
    public long e;
    public af2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public jh5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og5(pg5 pg5Var, Context context) {
        super(context);
        this.Q = pg5Var;
        ad0 ad0Var = new ad0((k0c) null);
        this.a = ad0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new wi5(bm.M(26.0f), bm.M(29.0f));
        ad0Var.s((int) (bm.M(18.0f) / 1.15f));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setRoundRadius(bm.M(20.0f));
        addView(mf0Var, n6f.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(p0c.v0(null, p0c.ch, false));
        paint2.setColor(p0c.v0(null, p0c.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.M(2.0f));
        textPaint.setColor(-1);
        lj1 lj1Var = new lj1((byte) 2, context, this);
        this.G = lj1Var;
        lj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(lj1Var, n6f.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.H != f) {
            this.H = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // oi5
    public final void a() {
        this.K.e(this, this.J.e);
        f(true);
    }

    public final void b(boolean z) {
        pg5 pg5Var = this.Q;
        jg5 jg5Var = pg5Var.r;
        if (jg5Var.I) {
            return;
        }
        jh5 jh5Var = this.w;
        if (z) {
            if (jh5Var == null) {
                this.w = jh5.c(pg5Var.h, pg5Var.n, null, this, null, this.f, pg5Var.c, jg5Var);
            }
        } else {
            if (jh5Var != null) {
                jh5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = vu8.E(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, bm.M(22.0f) + E, bm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, bm.M(53.0f));
            lj1 lj1Var = this.G;
            if (lj1Var.getDrawable() != null) {
                lj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                lj1Var.draw(canvas);
                lj1Var.getDrawable().setAlpha(xw7.d4);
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
                    RectF rectF = bm.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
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
        jh5 jh5Var = this.w;
        if (jh5Var != null && !jh5Var.b && !jh5Var.r && jh5Var.w && jh5Var.a.d.c.P && jh5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = bm.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), this.n);
            d(canvas);
        }
        mf0 mf0Var = this.d;
        float x = mf0Var.getX() + (mf0Var.getMeasuredWidth() / 2);
        float y = mf0Var.getY() + (mf0Var.getMeasuredHeight() / 2);
        wi5 wi5Var = this.K;
        wi5Var.f();
        wi5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (bm.M(46.0f) / bm.M(40.0f)));
        mf0Var.setScaleX(wi5Var.b() * M);
        mf0Var.setScaleY(wi5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(af2 af2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        this.f = af2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long F1 = fc7.F1(groupCallParticipant.peer);
        this.e = F1;
        pg5 pg5Var = this.Q;
        int i = pg5Var.d;
        mf0 mf0Var = this.d;
        ad0 ad0Var = this.a;
        if (F1 > 0) {
            TLRPC.User Z1 = pk7.u1(k5.a(i).a).Z1(Long.valueOf(this.e));
            this.b = Z1;
            this.c = null;
            ad0Var.q(Z1);
            this.y = moc.k(this.b, true);
            mf0Var.getImageReceiver().d = i;
            mf0Var.n(gu5.l(znc.t0, 1, this.b), "50_50", ad0Var, this.b);
        } else {
            TLRPC.Chat M0 = pk7.u1(k5.a(i).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            ad0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                mf0Var.getImageReceiver().d = i;
                mf0Var.n(gu5.a(1, this.c), "50_50", ad0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        de5 de5Var = pg5Var.n;
        if (af2Var == null) {
            boolean z3 = de5Var.d == fc7.F1(groupCallParticipant.peer);
            this.I = z3;
            z = z3;
        } else {
            af2 af2Var2 = de5Var.e;
            if (af2Var2 != null) {
                z = af2Var2.equals(af2Var);
                this.I = z;
            } else {
                this.I = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        pi5 pi5Var = this.J;
        if (pi5Var != null) {
            pi5Var.h = groupCallParticipant;
            pi5Var.c(z2);
            f(z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(boolean z) {
        int v0;
        int v02;
        int v03;
        pi5 pi5Var = this.J;
        if (pi5Var == null) {
            return;
        }
        pi5Var.c(z);
        pi5 pi5Var2 = this.J;
        if (pi5Var2.k) {
            v03 = p0c.v0(null, p0c.bh, false);
        } else {
            if (!pi5Var2.e) {
                v0 = p0c.v0(null, p0c.Wg, false);
                v02 = p0c.v0(null, p0c.Yg, false);
                if (!z) {
                    int i = this.M;
                    int i2 = this.N;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.O = ofFloat;
                    ofFloat.addUpdateListener(new ng5(this, i, v0, i2, v02, (byte) 0));
                    this.O.addListener(new qx0(this, v0, v02, (byte) 1));
                    this.O.start();
                    return;
                }
                ValueAnimator valueAnimator = this.O;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.O.cancel();
                }
                this.M = v0;
                this.N = v02;
                this.G.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                this.F.setColor(this.M);
                this.r.setColor(v02);
                this.K.d(fp2.p(v02, 38));
                invalidate();
                return;
            }
            v03 = p0c.v0(null, p0c.Zg, false);
        }
        v0 = v03;
        v02 = v0;
        if (!z) {
        }
    }

    public mf0 getAvatarImageView() {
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

    public jh5 getRenderer() {
        return this.w;
    }

    public af2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        jh5 jh5Var = this.w;
        if (jh5Var != null) {
            jh5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        pi5 pi5Var;
        super.onAttachedToWindow();
        pg5 pg5Var = this.Q;
        jg5 jg5Var = pg5Var.r;
        if (pg5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (jg5Var.h4.size() > 0) {
            pi5Var = (pi5) ho4.l(1, jg5Var.h4);
            this.J = pi5Var;
        } else {
            pi5Var = new pi5();
            this.J = pi5Var;
        }
        pi5Var.g = this;
        pi5Var.c = this.G;
        pi5Var.c(false);
        pi5 pi5Var2 = this.J;
        pi5Var2.h = this.h;
        pi5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        wi5 wi5Var = this.K;
        wi5Var.e(this, z);
        if (this.J.e) {
            return;
        }
        wi5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        pi5 pi5Var = this.J;
        if (pi5Var != null) {
            this.Q.r.h4.add(pi5Var);
            pi5 pi5Var2 = this.J;
            pi5Var2.c = null;
            pi5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = bm.M(12.0f);
        TextPaint textPaint = this.F;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(bm.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        pi5 pi5Var = this.J;
        if (pi5Var != null) {
            pi5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            mf0 mf0Var = this.d;
            if (f == 1.0f) {
                mf0Var.setTranslationY(0.0f);
                mf0Var.setScaleX(1.0f);
                mf0Var.setScaleY(1.0f);
                paint.setAlpha(xw7.d4);
                invalidate();
                jh5 jh5Var = this.w;
                if (jh5Var != null) {
                    jh5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((bm.M(46.0f) / bm.M(40.0f)) * f2);
            mf0Var.setTranslationY((-(((mf0Var.getMeasuredHeight() / 2.0f) + mf0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            mf0Var.setScaleX(M);
            mf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            jh5 jh5Var2 = this.w;
            if (jh5Var2 != null) {
                jh5Var2.invalidate();
            }
        }
    }

    public void setRenderer(jh5 jh5Var) {
        this.w = jh5Var;
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.n.setColor(p0c.v0(null, p0c.ch, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}

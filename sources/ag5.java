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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ag5 extends FrameLayout implements xxb, bi5 {
    public int E;
    public final TextPaint F;
    public final oj1 G;
    public float H;
    public boolean I;
    public ci5 J;
    public final ji5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final /* synthetic */ bg5 Q;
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
    public wg5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag5(bg5 bg5Var, Context context) {
        super(context);
        this.Q = bg5Var;
        ad0 ad0Var = new ad0((ayb) null);
        this.a = ad0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new ji5(bm.M(26.0f), bm.M(29.0f));
        ad0Var.s((int) (bm.M(18.0f) / 1.15f));
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setRoundRadius(bm.M(20.0f));
        addView(mf0Var, j3f.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(eyb.v0(null, eyb.ch, false));
        paint2.setColor(eyb.v0(null, eyb.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.M(2.0f));
        textPaint.setColor(-1);
        oj1 oj1Var = new oj1((byte) 2, context, this);
        this.G = oj1Var;
        oj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(oj1Var, j3f.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.H != f) {
            this.H = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // bi5
    public final void a() {
        this.K.e(this, this.J.e);
        f(true);
    }

    public final void b(boolean z) {
        bg5 bg5Var = this.Q;
        vf5 vf5Var = bg5Var.r;
        if (vf5Var.I) {
            return;
        }
        wg5 wg5Var = this.w;
        if (z) {
            if (wg5Var == null) {
                this.w = wg5.c(bg5Var.h, bg5Var.n, null, this, null, this.f, bg5Var.c, vf5Var);
            }
        } else {
            if (wg5Var != null) {
                wg5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = dt8.E(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, bm.M(22.0f) + E, bm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, bm.M(53.0f));
            oj1 oj1Var = this.G;
            if (oj1Var.getDrawable() != null) {
                oj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                oj1Var.draw(canvas);
                oj1Var.getDrawable().setAlpha(sv7.d4);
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
        wg5 wg5Var = this.w;
        if (wg5Var != null && !wg5Var.b && !wg5Var.r && wg5Var.w && wg5Var.a.d.c.P && wg5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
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
        ji5 ji5Var = this.K;
        ji5Var.f();
        ji5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (bm.M(46.0f) / bm.M(40.0f)));
        mf0Var.setScaleX(ji5Var.b() * M);
        mf0Var.setScaleY(ji5Var.b() * M);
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
        long C1 = bb7.C1(groupCallParticipant.peer);
        this.e = C1;
        bg5 bg5Var = this.Q;
        int i = bg5Var.d;
        mf0 mf0Var = this.d;
        ad0 ad0Var = this.a;
        if (C1 > 0) {
            TLRPC.User X1 = mj7.s1(k5.a(i).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            ad0Var.q(X1);
            this.y = tlc.k(this.b, true);
            mf0Var.getImageReceiver().d = i;
            mf0Var.n(tt5.l(glc.t0, 1, this.b), "50_50", ad0Var, this.b);
        } else {
            TLRPC.Chat M0 = mj7.s1(k5.a(i).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            ad0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                mf0Var.getImageReceiver().d = i;
                mf0Var.n(tt5.a(1, this.c), "50_50", ad0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        rd5 rd5Var = bg5Var.n;
        if (af2Var == null) {
            boolean z3 = rd5Var.d == bb7.C1(groupCallParticipant.peer);
            this.I = z3;
            z = z3;
        } else {
            af2 af2Var2 = rd5Var.e;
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
        ci5 ci5Var = this.J;
        if (ci5Var != null) {
            ci5Var.h = groupCallParticipant;
            ci5Var.c(z2);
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
        ci5 ci5Var = this.J;
        if (ci5Var == null) {
            return;
        }
        ci5Var.c(z);
        ci5 ci5Var2 = this.J;
        if (ci5Var2.k) {
            v03 = eyb.v0(null, eyb.bh, false);
        } else {
            if (!ci5Var2.e) {
                v0 = eyb.v0(null, eyb.Wg, false);
                v02 = eyb.v0(null, eyb.Yg, false);
                if (!z) {
                    int i = this.M;
                    int i2 = this.N;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.O = ofFloat;
                    ofFloat.addUpdateListener(new zf5(this, i, v0, i2, v02, (byte) 0));
                    this.O.addListener(new ux0(this, v0, v02, (byte) 1));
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
                this.K.d(hp2.o(v02, 38));
                invalidate();
                return;
            }
            v03 = eyb.v0(null, eyb.Zg, false);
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

    public wg5 getRenderer() {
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
        wg5 wg5Var = this.w;
        if (wg5Var != null) {
            wg5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ci5 ci5Var;
        super.onAttachedToWindow();
        bg5 bg5Var = this.Q;
        vf5 vf5Var = bg5Var.r;
        if (bg5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (vf5Var.h4.size() > 0) {
            ci5Var = (ci5) jo4.l(1, vf5Var.h4);
            this.J = ci5Var;
        } else {
            ci5Var = new ci5();
            this.J = ci5Var;
        }
        ci5Var.g = this;
        ci5Var.c = this.G;
        ci5Var.c(false);
        ci5 ci5Var2 = this.J;
        ci5Var2.h = this.h;
        ci5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        ji5 ji5Var = this.K;
        ji5Var.e(this, z);
        if (this.J.e) {
            return;
        }
        ji5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        ci5 ci5Var = this.J;
        if (ci5Var != null) {
            this.Q.r.h4.add(ci5Var);
            ci5 ci5Var2 = this.J;
            ci5Var2.c = null;
            ci5Var2.c(false);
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
        ci5 ci5Var = this.J;
        if (ci5Var != null) {
            ci5Var.a(d);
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
                paint.setAlpha(sv7.d4);
                invalidate();
                wg5 wg5Var = this.w;
                if (wg5Var != null) {
                    wg5Var.invalidate();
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
            wg5 wg5Var2 = this.w;
            if (wg5Var2 != null) {
                wg5Var2.invalidate();
            }
        }
    }

    public void setRenderer(wg5 wg5Var) {
        this.w = wg5Var;
    }

    @Override // xxb
    public final void updateColors() {
        try {
            this.n.setColor(eyb.v0(null, eyb.ch, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

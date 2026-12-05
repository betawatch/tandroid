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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sd5 extends FrameLayout implements evb, tf5 {
    public int E;
    public final TextPaint F;
    public final ej1 G;
    public float H;
    public boolean I;
    public uf5 J;
    public final bg5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final /* synthetic */ td5 Q;
    public final pc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final bf0 d;
    public long e;
    public me2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public ne5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd5(td5 td5Var, Context context) {
        super(context);
        this.Q = td5Var;
        pc0 pc0Var = new pc0((hvb) null);
        this.a = pc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new bg5(pl.M(26.0f), pl.M(29.0f));
        pc0Var.s((int) (pl.M(18.0f) / 1.15f));
        bf0 bf0Var = new bf0(context);
        this.d = bf0Var;
        bf0Var.setRoundRadius(pl.M(20.0f));
        addView(bf0Var, j0f.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(lvb.w0(null, lvb.kh, false));
        paint2.setColor(lvb.w0(null, lvb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(pl.M(2.0f));
        textPaint.setColor(-1);
        ej1 ej1Var = new ej1((byte) 2, context, this);
        this.G = ej1Var;
        ej1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ej1Var, j0f.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.H != f) {
            this.H = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // tf5
    public final void a() {
        this.K.e(this, this.J.e);
        f(true);
    }

    public final void b(boolean z) {
        td5 td5Var = this.Q;
        nd5 nd5Var = td5Var.r;
        if (nd5Var.I) {
            return;
        }
        ne5 ne5Var = this.w;
        if (z) {
            if (ne5Var == null) {
                this.w = ne5.c(td5Var.h, td5Var.n, null, this, null, this.f, td5Var.c, nd5Var);
            }
        } else {
            if (ne5Var != null) {
                ne5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = xq8.D(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, pl.M(22.0f) + D, pl.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(D, pl.M(53.0f));
            ej1 ej1Var = this.G;
            if (ej1Var.getDrawable() != null) {
                ej1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                ej1Var.draw(canvas);
                ej1Var.getDrawable().setAlpha(rt7.d4);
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
                    RectF rectF = pl.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), paint);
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
        ne5 ne5Var = this.w;
        if (ne5Var != null && !ne5Var.b && !ne5Var.r && ne5Var.w && ne5Var.a.d.c.P && ne5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = pl.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), this.n);
            d(canvas);
        }
        bf0 bf0Var = this.d;
        float x = bf0Var.getX() + (bf0Var.getMeasuredWidth() / 2);
        float y = bf0Var.getY() + (bf0Var.getMeasuredHeight() / 2);
        bg5 bg5Var = this.K;
        bg5Var.f();
        bg5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (pl.M(46.0f) / pl.M(40.0f)));
        bf0Var.setScaleX(bg5Var.b() * M);
        bf0Var.setScaleY(bg5Var.b() * M);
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
        long C1 = e97.C1(groupCallParticipant.peer);
        this.e = C1;
        td5 td5Var = this.Q;
        int i = td5Var.d;
        bf0 bf0Var = this.d;
        pc0 pc0Var = this.a;
        if (C1 > 0) {
            TLRPC.User X1 = kh7.s1(k5.a(i).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            pc0Var.q(X1);
            this.y = bjc.k(this.b, true);
            bf0Var.getImageReceiver().d = i;
            bf0Var.n(lr5.l(nic.t0, 1, this.b), "50_50", pc0Var, this.b);
        } else {
            TLRPC.Chat M0 = kh7.s1(k5.a(i).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            pc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                bf0Var.getImageReceiver().d = i;
                bf0Var.n(lr5.a(1, this.c), "50_50", pc0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        ib5 ib5Var = td5Var.n;
        if (me2Var == null) {
            boolean z3 = ib5Var.d == e97.C1(groupCallParticipant.peer);
            this.I = z3;
            z = z3;
        } else {
            me2 me2Var2 = ib5Var.e;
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
        uf5 uf5Var = this.J;
        if (uf5Var != null) {
            uf5Var.h = groupCallParticipant;
            uf5Var.c(z2);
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
        uf5 uf5Var = this.J;
        if (uf5Var == null) {
            return;
        }
        uf5Var.c(z);
        uf5 uf5Var2 = this.J;
        if (uf5Var2.k) {
            w03 = lvb.w0(null, lvb.jh, false);
        } else {
            if (!uf5Var2.e) {
                w0 = lvb.w0(null, lvb.eh, false);
                w02 = lvb.w0(null, lvb.gh, false);
                if (!z) {
                    int i = this.M;
                    int i2 = this.N;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.O = ofFloat;
                    ofFloat.addUpdateListener(new rd5(this, i, w0, i2, w02, (byte) 0));
                    this.O.addListener(new kx0(this, w0, w02, (byte) 1));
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
                this.K.d(mo2.o(w02, 38));
                invalidate();
                return;
            }
            w03 = lvb.w0(null, lvb.hh, false);
        }
        w0 = w03;
        w02 = w0;
        if (!z) {
        }
    }

    public bf0 getAvatarImageView() {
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

    public ne5 getRenderer() {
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
        ne5 ne5Var = this.w;
        if (ne5Var != null) {
            ne5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        uf5 uf5Var;
        super.onAttachedToWindow();
        td5 td5Var = this.Q;
        nd5 nd5Var = td5Var.r;
        if (td5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (nd5Var.h4.size() > 0) {
            uf5Var = (uf5) tg4.m(1, nd5Var.h4);
            this.J = uf5Var;
        } else {
            uf5Var = new uf5();
            this.J = uf5Var;
        }
        uf5Var.g = this;
        uf5Var.c = this.G;
        uf5Var.c(false);
        uf5 uf5Var2 = this.J;
        uf5Var2.h = this.h;
        uf5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        bg5 bg5Var = this.K;
        bg5Var.e(this, z);
        if (this.J.e) {
            return;
        }
        bg5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        uf5 uf5Var = this.J;
        if (uf5Var != null) {
            this.Q.r.h4.add(uf5Var);
            uf5 uf5Var2 = this.J;
            uf5Var2.c = null;
            uf5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = pl.M(12.0f);
        TextPaint textPaint = this.F;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(pl.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        uf5 uf5Var = this.J;
        if (uf5Var != null) {
            uf5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            bf0 bf0Var = this.d;
            if (f == 1.0f) {
                bf0Var.setTranslationY(0.0f);
                bf0Var.setScaleX(1.0f);
                bf0Var.setScaleY(1.0f);
                paint.setAlpha(rt7.d4);
                invalidate();
                ne5 ne5Var = this.w;
                if (ne5Var != null) {
                    ne5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((pl.M(46.0f) / pl.M(40.0f)) * f2);
            bf0Var.setTranslationY((-(((bf0Var.getMeasuredHeight() / 2.0f) + bf0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            bf0Var.setScaleX(M);
            bf0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            ne5 ne5Var2 = this.w;
            if (ne5Var2 != null) {
                ne5Var2.invalidate();
            }
        }
    }

    public void setRenderer(ne5 ne5Var) {
        this.w = ne5Var;
    }

    @Override // evb
    public final void updateColors() {
        try {
            this.n.setColor(lvb.w0(null, lvb.kh, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}

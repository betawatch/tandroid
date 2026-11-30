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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qb5 extends FrameLayout implements qrb, sd5 {
    public int E;
    public final TextPaint F;
    public final fi1 G;
    public float H;
    public boolean I;
    public td5 J;
    public final ae5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final /* synthetic */ rb5 Q;
    public final rb0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final de0 d;
    public long e;
    public fd2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public mc5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb5(rb5 rb5Var, Context context) {
        super(context);
        this.Q = rb5Var;
        rb0 rb0Var = new rb0((trb) null);
        this.a = rb0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new ae5(hl.M(26.0f), hl.M(29.0f));
        rb0Var.s((int) (hl.M(18.0f) / 1.15f));
        de0 de0Var = new de0(context);
        this.d = de0Var;
        de0Var.setRoundRadius(hl.M(20.0f));
        addView(de0Var, rwe.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(xrb.w0(null, xrb.kh, false));
        paint2.setColor(xrb.w0(null, xrb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(hl.M(2.0f));
        textPaint.setColor(-1);
        fi1 fi1Var = new fi1((byte) 2, context, this);
        this.G = fi1Var;
        fi1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(fi1Var, rwe.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.H != f) {
            this.H = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // sd5
    public final void a() {
        this.K.e(this, this.J.e);
        f(true);
    }

    public final void b(boolean z) {
        rb5 rb5Var = this.Q;
        lb5 lb5Var = rb5Var.r;
        if (lb5Var.J) {
            return;
        }
        mc5 mc5Var = this.w;
        if (z) {
            if (mc5Var == null) {
                this.w = mc5.c(rb5Var.h, rb5Var.n, null, this, null, this.f, rb5Var.c, lb5Var);
            }
        } else {
            if (mc5Var != null) {
                mc5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = tn8.D(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, hl.M(22.0f) + D, hl.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(D, hl.M(53.0f));
            fi1 fi1Var = this.G;
            if (fi1Var.getDrawable() != null) {
                fi1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                fi1Var.draw(canvas);
                fi1Var.getDrawable().setAlpha(lq7.d4);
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
                    RectF rectF = hl.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), paint);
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
        mc5 mc5Var = this.w;
        if (mc5Var != null && !mc5Var.b && !mc5Var.r && mc5Var.w && mc5Var.a.d.c.P && mc5Var.getAlpha() == 1.0f && !this.Q.r.v4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = hl.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, hl.M(13.0f), hl.M(13.0f), this.n);
            d(canvas);
        }
        de0 de0Var = this.d;
        float x = de0Var.getX() + (de0Var.getMeasuredWidth() / 2);
        float y = de0Var.getY() + (de0Var.getMeasuredHeight() / 2);
        ae5 ae5Var = this.K;
        ae5Var.f();
        ae5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (hl.M(46.0f) / hl.M(40.0f)));
        de0Var.setScaleX(ae5Var.b() * M);
        de0Var.setScaleY(ae5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(fd2 fd2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        this.f = fd2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long B1 = a77.B1(groupCallParticipant.peer);
        this.e = B1;
        rb5 rb5Var = this.Q;
        int i = rb5Var.d;
        de0 de0Var = this.d;
        rb0 rb0Var = this.a;
        if (B1 > 0) {
            TLRPC.User X1 = ef7.s1(k5.a(i).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            rb0Var.q(X1);
            this.y = jfc.k(this.b, true);
            de0Var.getImageReceiver().d = i;
            de0Var.n(mp5.l(wec.t0, 1, this.b), "50_50", rb0Var, this.b);
        } else {
            TLRPC.Chat M0 = ef7.s1(k5.a(i).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            rb0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                de0Var.getImageReceiver().d = i;
                de0Var.n(mp5.a(1, this.c), "50_50", rb0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        h95 h95Var = rb5Var.n;
        if (fd2Var == null) {
            boolean z3 = h95Var.d == a77.B1(groupCallParticipant.peer);
            this.I = z3;
            z = z3;
        } else {
            fd2 fd2Var2 = h95Var.e;
            if (fd2Var2 != null) {
                z = fd2Var2.equals(fd2Var);
                this.I = z;
            } else {
                this.I = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        td5 td5Var = this.J;
        if (td5Var != null) {
            td5Var.h = groupCallParticipant;
            td5Var.c(z2);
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
        td5 td5Var = this.J;
        if (td5Var == null) {
            return;
        }
        td5Var.c(z);
        td5 td5Var2 = this.J;
        if (td5Var2.k) {
            w03 = xrb.w0(null, xrb.jh, false);
        } else {
            if (!td5Var2.e) {
                w0 = xrb.w0(null, xrb.eh, false);
                w02 = xrb.w0(null, xrb.gh, false);
                if (!z) {
                    int i = this.M;
                    int i2 = this.N;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.O = ofFloat;
                    ofFloat.addUpdateListener(new pb5(this, i, w0, i2, w02, (byte) 0));
                    this.O.addListener(new mw0(this, w0, w02, (byte) 1));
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
                this.K.d(fn2.o(w02, 38));
                invalidate();
                return;
            }
            w03 = xrb.w0(null, xrb.hh, false);
        }
        w0 = w03;
        w02 = w0;
        if (!z) {
        }
    }

    public de0 getAvatarImageView() {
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

    public mc5 getRenderer() {
        return this.w;
    }

    public fd2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        mc5 mc5Var = this.w;
        if (mc5Var != null) {
            mc5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        td5 td5Var;
        super.onAttachedToWindow();
        rb5 rb5Var = this.Q;
        lb5 lb5Var = rb5Var.r;
        if (rb5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (lb5Var.l4.size() > 0) {
            td5Var = (td5) se4.m(1, lb5Var.l4);
            this.J = td5Var;
        } else {
            td5Var = new td5();
            this.J = td5Var;
        }
        td5Var.g = this;
        td5Var.c = this.G;
        td5Var.c(false);
        td5 td5Var2 = this.J;
        td5Var2.h = this.h;
        td5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        ae5 ae5Var = this.K;
        ae5Var.e(this, z);
        if (this.J.e) {
            return;
        }
        ae5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        td5 td5Var = this.J;
        if (td5Var != null) {
            this.Q.r.l4.add(td5Var);
            td5 td5Var2 = this.J;
            td5Var2.c = null;
            td5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = hl.M(12.0f);
        TextPaint textPaint = this.F;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(hl.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        td5 td5Var = this.J;
        if (td5Var != null) {
            td5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            de0 de0Var = this.d;
            if (f == 1.0f) {
                de0Var.setTranslationY(0.0f);
                de0Var.setScaleX(1.0f);
                de0Var.setScaleY(1.0f);
                paint.setAlpha(lq7.d4);
                invalidate();
                mc5 mc5Var = this.w;
                if (mc5Var != null) {
                    mc5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((hl.M(46.0f) / hl.M(40.0f)) * f2);
            de0Var.setTranslationY((-(((de0Var.getMeasuredHeight() / 2.0f) + de0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            de0Var.setScaleX(M);
            de0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            mc5 mc5Var2 = this.w;
            if (mc5Var2 != null) {
                mc5Var2.invalidate();
            }
        }
    }

    public void setRenderer(mc5 mc5Var) {
        this.w = mc5Var;
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.n.setColor(xrb.w0(null, xrb.kh, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}

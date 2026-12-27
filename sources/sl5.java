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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sl5 extends FrameLayout implements ypd, sn5 {
    public int H;
    public final TextPaint I;
    public final al1 J;
    public float K;
    public boolean L;
    public tn5 M;
    public final ao5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final /* synthetic */ tl5 T;
    public final je0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final vg0 d;
    public long e;
    public wg2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public nm5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl5(tl5 tl5Var, Context context) {
        super(context);
        this.T = tl5Var;
        je0 je0Var = new je0((bqd) null);
        this.a = je0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new ao5(an.M(26.0f), an.M(29.0f));
        je0Var.s((int) (an.M(18.0f) / 1.15f));
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var, hyg.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(fqd.v0(null, fqd.ch, false));
        paint2.setColor(fqd.v0(null, fqd.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(an.M(2.0f));
        textPaint.setColor(-1);
        al1 al1Var = new al1((byte) 2, context, this);
        this.J = al1Var;
        al1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(al1Var, hyg.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.K != f) {
            this.K = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // sn5
    public final void a() {
        this.N.e(this, this.M.e);
        f(true);
    }

    public final void b(boolean z) {
        tl5 tl5Var = this.T;
        nl5 nl5Var = tl5Var.r;
        if (nl5Var.L) {
            return;
        }
        nm5 nm5Var = this.w;
        if (z) {
            if (nm5Var == null) {
                this.w = nm5.c(tl5Var.h, tl5Var.n, null, this, null, this.f, tl5Var.c, nl5Var);
            }
        } else {
            if (nm5Var != null) {
                nm5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = g09.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, an.M(22.0f) + E, an.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, an.M(53.0f));
            al1 al1Var = this.J;
            if (al1Var.getDrawable() != null) {
                al1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                al1Var.draw(canvas);
                al1Var.getDrawable().setAlpha(q28.d4);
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
        boolean z = this.L;
        if (z) {
            float f = this.K;
            if (f != 1.0f) {
                float f2 = f + 0.10666667f;
                if (f2 > 1.0f) {
                    f2 = 1.0f;
                } else {
                    invalidate();
                }
                setSelectedProgress(f2);
                if (this.K <= 0.0f) {
                    float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
                    RectF rectF = an.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
                    return;
                }
                return;
            }
        }
        if (!z) {
            float f3 = this.K;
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
        if (this.K <= 0.0f) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        nm5 nm5Var = this.w;
        if (nm5Var != null && !nm5Var.b && !nm5Var.r && nm5Var.w && nm5Var.a.d.c.S && nm5Var.getAlpha() == 1.0f && !this.T.r.u4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = an.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, an.M(13.0f), an.M(13.0f), this.n);
            d(canvas);
        }
        vg0 vg0Var = this.d;
        float x = vg0Var.getX() + (vg0Var.getMeasuredWidth() / 2);
        float y = vg0Var.getY() + (vg0Var.getMeasuredHeight() / 2);
        ao5 ao5Var = this.N;
        ao5Var.f();
        ao5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (an.M(46.0f) / an.M(40.0f)));
        vg0Var.setScaleX(ao5Var.b() * M);
        vg0Var.setScaleY(ao5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(wg2 wg2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        this.f = wg2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long F1 = hh7.F1(groupCallParticipant.peer);
        this.e = F1;
        tl5 tl5Var = this.T;
        int i = tl5Var.d;
        vg0 vg0Var = this.d;
        je0 je0Var = this.a;
        if (F1 > 0) {
            TLRPC.User b2 = wp7.w1(k5.a(i).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            je0Var.q(b2);
            this.y = nee.k(this.b, true);
            vg0Var.getImageReceiver().d = i;
            vg0Var.m(mz5.l(aee.w0, 1, this.b), "50_50", je0Var, this.b);
        } else {
            TLRPC.Chat O0 = wp7.w1(k5.a(i).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            je0Var.p(O0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                vg0Var.getImageReceiver().d = i;
                vg0Var.m(mz5.a(1, this.c), "50_50", je0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        ij5 ij5Var = tl5Var.n;
        if (wg2Var == null) {
            boolean z3 = ij5Var.d == hh7.F1(groupCallParticipant.peer);
            this.L = z3;
            z = z3;
        } else {
            wg2 wg2Var2 = ij5Var.e;
            if (wg2Var2 != null) {
                z = wg2Var2.equals(wg2Var);
                this.L = z;
            } else {
                this.L = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        tn5 tn5Var = this.M;
        if (tn5Var != null) {
            tn5Var.h = groupCallParticipant;
            tn5Var.c(z2);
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
        tn5 tn5Var = this.M;
        if (tn5Var == null) {
            return;
        }
        tn5Var.c(z);
        tn5 tn5Var2 = this.M;
        if (tn5Var2.k) {
            v03 = fqd.v0(null, fqd.bh, false);
        } else {
            if (!tn5Var2.e) {
                v0 = fqd.v0(null, fqd.Wg, false);
                v02 = fqd.v0(null, fqd.Yg, false);
                if (!z) {
                    int i = this.P;
                    int i2 = this.Q;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.R = ofFloat;
                    ofFloat.addUpdateListener(new rl5(this, i, v0, i2, v02, (byte) 0));
                    this.R.addListener(new cz0(this, v0, v02, (byte) 1));
                    this.R.start();
                    return;
                }
                ValueAnimator valueAnimator = this.R;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.R.cancel();
                }
                this.P = v0;
                this.Q = v02;
                this.J.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                this.I.setColor(this.P);
                this.r.setColor(v02);
                this.N.d(fr2.p(v02, 38));
                invalidate();
                return;
            }
            v03 = fqd.v0(null, fqd.Zg, false);
        }
        v0 = v03;
        v02 = v0;
        if (!z) {
        }
    }

    public vg0 getAvatarImageView() {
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

    public nm5 getRenderer() {
        return this.w;
    }

    public wg2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        nm5 nm5Var = this.w;
        if (nm5Var != null) {
            nm5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        tn5 tn5Var;
        super.onAttachedToWindow();
        tl5 tl5Var = this.T;
        nl5 nl5Var = tl5Var.r;
        if (tl5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (nl5Var.k4.size() > 0) {
            tn5Var = (tn5) jl4.n(1, nl5Var.k4);
            this.M = tn5Var;
        } else {
            tn5Var = new tn5();
            this.M = tn5Var;
        }
        tn5Var.g = this;
        tn5Var.c = this.J;
        tn5Var.c(false);
        tn5 tn5Var2 = this.M;
        tn5Var2.h = this.h;
        tn5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        ao5 ao5Var = this.N;
        ao5Var.e(this, z);
        if (this.M.e) {
            return;
        }
        ao5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        tn5 tn5Var = this.M;
        if (tn5Var != null) {
            this.T.r.k4.add(tn5Var);
            tn5 tn5Var2 = this.M;
            tn5Var2.c = null;
            tn5Var2.c(false);
            this.M.b();
        }
        this.M = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = an.M(12.0f);
        TextPaint textPaint = this.I;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(an.M(46.0f), textPaint.measureText(this.y));
            this.H = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        tn5 tn5Var = this.M;
        if (tn5Var != null) {
            tn5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            vg0 vg0Var = this.d;
            if (f == 1.0f) {
                vg0Var.setTranslationY(0.0f);
                vg0Var.setScaleX(1.0f);
                vg0Var.setScaleY(1.0f);
                paint.setAlpha(q28.d4);
                invalidate();
                nm5 nm5Var = this.w;
                if (nm5Var != null) {
                    nm5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((an.M(46.0f) / an.M(40.0f)) * f2);
            vg0Var.setTranslationY((-(((vg0Var.getMeasuredHeight() / 2.0f) + vg0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            vg0Var.setScaleX(M);
            vg0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            nm5 nm5Var2 = this.w;
            if (nm5Var2 != null) {
                nm5Var2.invalidate();
            }
        }
    }

    public void setRenderer(nm5 nm5Var) {
        this.w = nm5Var;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.n.setColor(fqd.v0(null, fqd.ch, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

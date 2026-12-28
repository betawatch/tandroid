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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qg5 extends FrameLayout implements tie, ji5 {
    public int H;
    public final TextPaint I;
    public final qj1 J;
    public float K;
    public boolean L;
    public ki5 M;
    public final ri5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final /* synthetic */ rg5 T;
    public final sd0 a;
    public qzc b;
    public tub c;
    public final cg0 d;
    public long e;
    public oe2 f;
    public d1c h;
    public final Paint n;
    public final Paint r;
    public float s;
    public lh5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg5(rg5 rg5Var, Context context) {
        super(context);
        this.T = rg5Var;
        sd0 sd0Var = new sd0((wie) null);
        this.a = sd0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new ri5(nm.M(26.0f), nm.M(29.0f));
        sd0Var.s((int) (nm.M(18.0f) / 1.15f));
        cg0 cg0Var = new cg0(context);
        this.d = cg0Var;
        cg0Var.setRoundRadius(nm.M(20.0f));
        addView(cg0Var, nqh.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(aje.v0(null, aje.ch, false));
        paint2.setColor(aje.v0(null, aje.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(nm.M(2.0f));
        textPaint.setColor(-1);
        qj1 qj1Var = new qj1((byte) 3, context, this);
        this.J = qj1Var;
        qj1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(qj1Var, nqh.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.K != f) {
            this.K = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // ji5
    public final void a() {
        this.N.e(this, this.M.e);
        f(true);
    }

    public final void b(boolean z) {
        rg5 rg5Var = this.T;
        mg5 mg5Var = rg5Var.r;
        if (mg5Var.L) {
            return;
        }
        lh5 lh5Var = this.w;
        if (z) {
            if (lh5Var == null) {
                this.w = lh5.c(rg5Var.h, rg5Var.n, null, this, null, this.f, rg5Var.c, mg5Var);
            }
        } else {
            if (lh5Var != null) {
                lh5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = vs8.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, nm.M(22.0f) + E, nm.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, nm.M(53.0f));
            qj1 qj1Var = this.J;
            if (qj1Var.getDrawable() != null) {
                qj1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                qj1Var.draw(canvas);
                qj1Var.getDrawable().setAlpha(yv7.d4);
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
                    RectF rectF = nm.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), paint);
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
        lh5 lh5Var = this.w;
        if (lh5Var != null && !lh5Var.b && !lh5Var.r && lh5Var.w && lh5Var.a.d.c.S && lh5Var.getAlpha() == 1.0f && !this.T.r.u4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = nm.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), this.n);
            d(canvas);
        }
        cg0 cg0Var = this.d;
        float x = cg0Var.getX() + (cg0Var.getMeasuredWidth() / 2);
        float y = cg0Var.getY() + (cg0Var.getMeasuredHeight() / 2);
        ri5 ri5Var = this.N;
        ri5Var.f();
        ri5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (nm.M(46.0f) / nm.M(40.0f)));
        cg0Var.setScaleX(ri5Var.b() * M);
        cg0Var.setScaleY(ri5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(oe2 oe2Var, d1c d1cVar) {
        this.f = oe2Var;
        this.h = d1cVar;
        long j = this.e;
        long G1 = xa7.G1(d1cVar.peer);
        this.e = G1;
        rg5 rg5Var = this.T;
        int i = rg5Var.d;
        cg0 cg0Var = this.d;
        sd0 sd0Var = this.a;
        if (G1 > 0) {
            qzc b2 = gj7.w1(j5.a(i).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            sd0Var.p(b2);
            this.y = n6f.k(this.b, true);
            cg0Var.getImageReceiver().d = i;
            cg0Var.m(yt5.l(b6f.w0, 1, this.b), "50_50", sd0Var, this.b);
        } else {
            tub O0 = gj7.w1(j5.a(i).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            sd0Var.o(O0);
            tub tubVar = this.c;
            if (tubVar != null) {
                this.y = tubVar.title;
                cg0Var.getImageReceiver().d = i;
                cg0Var.m(yt5.a(1, this.c), "50_50", sd0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        we5 we5Var = rg5Var.n;
        if (oe2Var == null) {
            boolean z3 = we5Var.d == xa7.G1(d1cVar.peer);
            this.L = z3;
            z = z3;
        } else {
            oe2 oe2Var2 = we5Var.e;
            if (oe2Var2 != null) {
                z = oe2Var2.equals(oe2Var);
                this.L = z;
            } else {
                this.L = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        ki5 ki5Var = this.M;
        if (ki5Var != null) {
            ki5Var.h = d1cVar;
            ki5Var.c(z2);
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
        ki5 ki5Var = this.M;
        if (ki5Var == null) {
            return;
        }
        ki5Var.c(z);
        ki5 ki5Var2 = this.M;
        if (ki5Var2.k) {
            v03 = aje.v0(null, aje.bh, false);
        } else {
            if (!ki5Var2.e) {
                v0 = aje.v0(null, aje.Wg, false);
                v02 = aje.v0(null, aje.Yg, false);
                if (!z) {
                    int i = this.P;
                    int i2 = this.Q;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.R = ofFloat;
                    ofFloat.addUpdateListener(new pg5(this, i, v0, i2, v02, (byte) 0));
                    this.R.addListener(new cy0(this, v0, v02, (byte) 1));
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
                this.N.d(ro2.p(v02, 38));
                invalidate();
                return;
            }
            v03 = aje.v0(null, aje.Zg, false);
        }
        v0 = v03;
        v02 = v0;
        if (!z) {
        }
    }

    public cg0 getAvatarImageView() {
        return this.d;
    }

    public d1c getParticipant() {
        return this.h;
    }

    public long getPeerId() {
        return this.e;
    }

    public float getProgressToFullscreen() {
        return this.s;
    }

    public lh5 getRenderer() {
        return this.w;
    }

    public oe2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        lh5 lh5Var = this.w;
        if (lh5Var != null) {
            lh5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ki5 ki5Var;
        super.onAttachedToWindow();
        rg5 rg5Var = this.T;
        mg5 mg5Var = rg5Var.r;
        if (rg5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (mg5Var.k4.size() > 0) {
            ki5Var = (ki5) rh4.n(1, mg5Var.k4);
            this.M = ki5Var;
        } else {
            ki5Var = new ki5();
            this.M = ki5Var;
        }
        ki5Var.g = this;
        ki5Var.c = this.J;
        ki5Var.c(false);
        ki5 ki5Var2 = this.M;
        ki5Var2.h = this.h;
        ki5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        ri5 ri5Var = this.N;
        ri5Var.e(this, z);
        if (this.M.e) {
            return;
        }
        ri5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        ki5 ki5Var = this.M;
        if (ki5Var != null) {
            this.T.r.k4.add(ki5Var);
            ki5 ki5Var2 = this.M;
            ki5Var2.c = null;
            ki5Var2.c(false);
            this.M.b();
        }
        this.M = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = nm.M(12.0f);
        TextPaint textPaint = this.I;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(nm.M(46.0f), textPaint.measureText(this.y));
            this.H = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        ki5 ki5Var = this.M;
        if (ki5Var != null) {
            ki5Var.a(d);
        }
        this.N.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            cg0 cg0Var = this.d;
            if (f == 1.0f) {
                cg0Var.setTranslationY(0.0f);
                cg0Var.setScaleX(1.0f);
                cg0Var.setScaleY(1.0f);
                paint.setAlpha(yv7.d4);
                invalidate();
                lh5 lh5Var = this.w;
                if (lh5Var != null) {
                    lh5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((nm.M(46.0f) / nm.M(40.0f)) * f2);
            cg0Var.setTranslationY((-(((cg0Var.getMeasuredHeight() / 2.0f) + cg0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            cg0Var.setScaleX(M);
            cg0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            lh5 lh5Var2 = this.w;
            if (lh5Var2 != null) {
                lh5Var2.invalidate();
            }
        }
    }

    public void setRenderer(lh5 lh5Var) {
        this.w = lh5Var;
    }

    @Override // tie
    public final void updateColors() {
        try {
            this.n.setColor(aje.v0(null, aje.ch, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}

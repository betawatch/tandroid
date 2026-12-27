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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ul5 extends FrameLayout implements hrd, un5 {
    public int H;
    public final TextPaint I;
    public final bl1 J;
    public float K;
    public boolean L;
    public vn5 M;
    public final co5 N;
    public boolean O;
    public int P;
    public int Q;
    public ValueAnimator R;
    public boolean S;
    public final /* synthetic */ vl5 T;
    public final je0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final vg0 d;
    public long e;
    public xg2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public pm5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul5(vl5 vl5Var, Context context) {
        super(context);
        this.T = vl5Var;
        je0 je0Var = new je0((krd) null);
        this.a = je0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.N = new co5(an.M(26.0f), an.M(29.0f));
        je0Var.s((int) (an.M(18.0f) / 1.15f));
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var, tzg.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(ord.v0(null, ord.ch, false));
        paint2.setColor(ord.v0(null, ord.Zg, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(an.M(2.0f));
        textPaint.setColor(-1);
        bl1 bl1Var = new bl1((byte) 2, context, this);
        this.J = bl1Var;
        bl1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(bl1Var, tzg.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.K != f) {
            this.K = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // un5
    public final void a() {
        this.N.e(this, this.M.e);
        f(true);
    }

    public final void b(boolean z) {
        vl5 vl5Var = this.T;
        pl5 pl5Var = vl5Var.r;
        if (pl5Var.L) {
            return;
        }
        pm5 pm5Var = this.w;
        if (z) {
            if (pm5Var == null) {
                this.w = pm5.c(vl5Var.h, vl5Var.n, null, this, null, this.f, vl5Var.c, pl5Var);
            }
        } else {
            if (pm5Var != null) {
                pm5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int E = g19.E(24.0f, getMeasuredWidth() - this.H, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.I;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, an.M(22.0f) + E, an.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(E, an.M(53.0f));
            bl1 bl1Var = this.J;
            if (bl1Var.getDrawable() != null) {
                bl1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                bl1Var.draw(canvas);
                bl1Var.getDrawable().setAlpha(e38.d4);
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
        pm5 pm5Var = this.w;
        if (pm5Var != null && !pm5Var.b && !pm5Var.r && pm5Var.w && pm5Var.a.d.c.S && pm5Var.getAlpha() == 1.0f && !this.T.r.u4) {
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
        co5 co5Var = this.N;
        co5Var.f();
        co5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (an.M(46.0f) / an.M(40.0f)));
        vg0Var.setScaleX(co5Var.b() * M);
        vg0Var.setScaleY(co5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.J) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(xg2 xg2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        this.f = xg2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long F1 = vh7.F1(groupCallParticipant.peer);
        this.e = F1;
        vl5 vl5Var = this.T;
        int i = vl5Var.d;
        vg0 vg0Var = this.d;
        je0 je0Var = this.a;
        if (F1 > 0) {
            TLRPC.User b2 = kq7.w1(k5.a(i).a).b2(Long.valueOf(this.e));
            this.b = b2;
            this.c = null;
            je0Var.q(b2);
            this.y = zfe.k(this.b, true);
            vg0Var.getImageReceiver().d = i;
            vg0Var.m(oz5.l(mfe.w0, 1, this.b), "50_50", je0Var, this.b);
        } else {
            TLRPC.Chat O0 = kq7.w1(k5.a(i).a).O0(Long.valueOf(-this.e));
            this.c = O0;
            this.b = null;
            je0Var.p(O0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                vg0Var.getImageReceiver().d = i;
                vg0Var.m(oz5.a(1, this.c), "50_50", je0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        kj5 kj5Var = vl5Var.n;
        if (xg2Var == null) {
            boolean z3 = kj5Var.d == vh7.F1(groupCallParticipant.peer);
            this.L = z3;
            z = z3;
        } else {
            xg2 xg2Var2 = kj5Var.e;
            if (xg2Var2 != null) {
                z = xg2Var2.equals(xg2Var);
                this.L = z;
            } else {
                this.L = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        vn5 vn5Var = this.M;
        if (vn5Var != null) {
            vn5Var.h = groupCallParticipant;
            vn5Var.c(z2);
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
        vn5 vn5Var = this.M;
        if (vn5Var == null) {
            return;
        }
        vn5Var.c(z);
        vn5 vn5Var2 = this.M;
        if (vn5Var2.k) {
            v03 = ord.v0(null, ord.bh, false);
        } else {
            if (!vn5Var2.e) {
                v0 = ord.v0(null, ord.Wg, false);
                v02 = ord.v0(null, ord.Yg, false);
                if (!z) {
                    int i = this.P;
                    int i2 = this.Q;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.R = ofFloat;
                    ofFloat.addUpdateListener(new tl5(this, i, v0, i2, v02, (byte) 0));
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
                this.N.d(gr2.p(v02, 38));
                invalidate();
                return;
            }
            v03 = ord.v0(null, ord.Zg, false);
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

    public pm5 getRenderer() {
        return this.w;
    }

    public xg2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.S) {
            return;
        }
        this.S = true;
        super.invalidate();
        pm5 pm5Var = this.w;
        if (pm5Var != null) {
            pm5Var.invalidate();
        } else {
            this.T.n.invalidate();
        }
        this.S = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        vn5 vn5Var;
        super.onAttachedToWindow();
        vl5 vl5Var = this.T;
        pl5 pl5Var = vl5Var.r;
        if (vl5Var.s && this.f != null) {
            b(true);
        }
        this.O = true;
        if (pl5Var.k4.size() > 0) {
            vn5Var = (vn5) kl4.n(1, pl5Var.k4);
            this.M = vn5Var;
        } else {
            vn5Var = new vn5();
            this.M = vn5Var;
        }
        vn5Var.g = this;
        vn5Var.c = this.J;
        vn5Var.c(false);
        vn5 vn5Var2 = this.M;
        vn5Var2.h = this.h;
        vn5Var2.c(false);
        f(false);
        boolean z = this.M.e;
        co5 co5Var = this.N;
        co5Var.e(this, z);
        if (this.M.e) {
            return;
        }
        co5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.O = false;
        vn5 vn5Var = this.M;
        if (vn5Var != null) {
            this.T.r.k4.add(vn5Var);
            vn5 vn5Var2 = this.M;
            vn5Var2.c = null;
            vn5Var2.c(false);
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
        vn5 vn5Var = this.M;
        if (vn5Var != null) {
            vn5Var.a(d);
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
                paint.setAlpha(e38.d4);
                invalidate();
                pm5 pm5Var = this.w;
                if (pm5Var != null) {
                    pm5Var.invalidate();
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
            pm5 pm5Var2 = this.w;
            if (pm5Var2 != null) {
                pm5Var2.invalidate();
            }
        }
    }

    public void setRenderer(pm5 pm5Var) {
        this.w = pm5Var;
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.n.setColor(ord.v0(null, ord.ch, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}

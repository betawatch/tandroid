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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pc5 extends FrameLayout implements vsb, re5 {
    public int E;
    public final TextPaint F;
    public final ri1 G;
    public float H;
    public boolean I;
    public se5 J;
    public final ze5 K;
    public boolean L;
    public int M;
    public int N;
    public ValueAnimator O;
    public boolean P;
    public final /* synthetic */ qc5 Q;
    public final bc0 a;
    public TLRPC.User b;
    public TLRPC.Chat c;
    public final ne0 d;
    public long e;
    public zd2 f;
    public TLRPC.GroupCallParticipant h;
    public final Paint n;
    public final Paint r;
    public float s;
    public ld5 w;
    public String x;
    public String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc5(qc5 qc5Var, Context context) {
        super(context);
        this.Q = qc5Var;
        bc0 bc0Var = new bc0((ysb) null);
        this.a = bc0Var;
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        this.K = new ze5(gl.M(26.0f), gl.M(29.0f));
        bc0Var.s((int) (gl.M(18.0f) / 1.15f));
        ne0 ne0Var = new ne0(context);
        this.d = ne0Var;
        ne0Var.setRoundRadius(gl.M(20.0f));
        addView(ne0Var, uxe.d(40, 40.0f, 1, 0.0f, 9.0f, 0.0f, 9.0f));
        setWillNotDraw(false);
        paint.setColor(ctb.w0(null, ctb.kh, false));
        paint2.setColor(ctb.w0(null, ctb.hh, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(gl.M(2.0f));
        textPaint.setColor(-1);
        ri1 ri1Var = new ri1((byte) 2, context, this);
        this.G = ri1Var;
        ri1Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(ri1Var, uxe.c(24.0f, 24));
    }

    private void setSelectedProgress(float f) {
        if (this.H != f) {
            this.H = f;
            this.r.setAlpha((int) (f * 255.0f));
        }
    }

    @Override // re5
    public final void a() {
        this.K.e(this, this.J.e);
        f(true);
    }

    public final void b(boolean z) {
        qc5 qc5Var = this.Q;
        jc5 jc5Var = qc5Var.r;
        if (jc5Var.I) {
            return;
        }
        ld5 ld5Var = this.w;
        if (z) {
            if (ld5Var == null) {
                this.w = ld5.c(qc5Var.h, qc5Var.n, null, this, null, this.f, qc5Var.c, jc5Var);
            }
        } else {
            if (ld5Var != null) {
                ld5Var.setSecondaryView(null);
            }
            this.w = null;
        }
    }

    public final void c(Canvas canvas) {
        if (this.x != null) {
            canvas.save();
            int D = yo8.D(24.0f, getMeasuredWidth() - this.E, 2);
            int alpha = (int) (getAlpha() * this.s * 255.0f);
            TextPaint textPaint = this.F;
            textPaint.setAlpha(alpha);
            canvas.drawText(this.x, gl.M(22.0f) + D, gl.M(69.0f), textPaint);
            canvas.restore();
            canvas.save();
            canvas.translate(D, gl.M(53.0f));
            ri1 ri1Var = this.G;
            if (ri1Var.getDrawable() != null) {
                ri1Var.getDrawable().setAlpha((int) (getAlpha() * this.s * 255.0f));
                ri1Var.draw(canvas);
                ri1Var.getDrawable().setAlpha(nr7.d4);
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
                    RectF rectF = gl.P;
                    rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
                    Paint paint = this.r;
                    rectF.inset(paint.getStrokeWidth() / 2.0f, paint.getStrokeWidth() / 2.0f);
                    canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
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
        ld5 ld5Var = this.w;
        if (ld5Var != null && !ld5Var.b && !ld5Var.r && ld5Var.w && ld5Var.a.d.c.P && ld5Var.getAlpha() == 1.0f && !this.Q.r.r4) {
            d(canvas);
            return;
        }
        if (this.s > 0.0f) {
            float measuredWidth = (1.0f - this.s) * (getMeasuredWidth() / 2.0f);
            RectF rectF = gl.P;
            rectF.set(measuredWidth, measuredWidth, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredWidth);
            canvas.drawRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), this.n);
            d(canvas);
        }
        ne0 ne0Var = this.d;
        float x = ne0Var.getX() + (ne0Var.getMeasuredWidth() / 2);
        float y = ne0Var.getY() + (ne0Var.getMeasuredHeight() / 2);
        ze5 ze5Var = this.K;
        ze5Var.f();
        ze5Var.a(canvas, x, y, this);
        float f = this.s;
        float M = (f * 1.0f) + ((1.0f - f) * (gl.M(46.0f) / gl.M(40.0f)));
        ne0Var.setScaleX(ze5Var.b() * M);
        ne0Var.setScaleY(ze5Var.b() * M);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.G) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(zd2 zd2Var, TLRPC.GroupCallParticipant groupCallParticipant) {
        this.f = zd2Var;
        this.h = groupCallParticipant;
        long j = this.e;
        long B1 = a87.B1(groupCallParticipant.peer);
        this.e = B1;
        qc5 qc5Var = this.Q;
        int i = qc5Var.d;
        ne0 ne0Var = this.d;
        bc0 bc0Var = this.a;
        if (B1 > 0) {
            TLRPC.User X1 = fg7.s1(k5.a(i).a).X1(Long.valueOf(this.e));
            this.b = X1;
            this.c = null;
            bc0Var.q(X1);
            this.y = ogc.k(this.b, true);
            ne0Var.getImageReceiver().d = i;
            ne0Var.n(jq5.l(bgc.t0, 1, this.b), "50_50", bc0Var, this.b);
        } else {
            TLRPC.Chat M0 = fg7.s1(k5.a(i).a).M0(Long.valueOf(-this.e));
            this.c = M0;
            this.b = null;
            bc0Var.p(M0);
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.y = chat.title;
                ne0Var.getImageReceiver().d = i;
                ne0Var.n(jq5.a(1, this.c), "50_50", bc0Var, this.c);
            }
        }
        boolean z = false;
        boolean z2 = j == this.e;
        fa5 fa5Var = qc5Var.n;
        if (zd2Var == null) {
            boolean z3 = fa5Var.d == a87.B1(groupCallParticipant.peer);
            this.I = z3;
            z = z3;
        } else {
            zd2 zd2Var2 = fa5Var.e;
            if (zd2Var2 != null) {
                z = zd2Var2.equals(zd2Var);
                this.I = z;
            } else {
                this.I = false;
            }
        }
        if (!z2) {
            setSelectedProgress(z ? 1.0f : 0.0f);
        }
        se5 se5Var = this.J;
        if (se5Var != null) {
            se5Var.h = groupCallParticipant;
            se5Var.c(z2);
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
        se5 se5Var = this.J;
        if (se5Var == null) {
            return;
        }
        se5Var.c(z);
        se5 se5Var2 = this.J;
        if (se5Var2.k) {
            w03 = ctb.w0(null, ctb.jh, false);
        } else {
            if (!se5Var2.e) {
                w0 = ctb.w0(null, ctb.eh, false);
                w02 = ctb.w0(null, ctb.gh, false);
                if (!z) {
                    int i = this.M;
                    int i2 = this.N;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.O = ofFloat;
                    ofFloat.addUpdateListener(new oc5(this, i, w0, i2, w02, (byte) 0));
                    this.O.addListener(new xw0(this, w0, w02, (byte) 1));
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
                this.K.d(yn2.o(w02, 38));
                invalidate();
                return;
            }
            w03 = ctb.w0(null, ctb.hh, false);
        }
        w0 = w03;
        w02 = w0;
        if (!z) {
        }
    }

    public ne0 getAvatarImageView() {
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

    public ld5 getRenderer() {
        return this.w;
    }

    public zd2 getVideoParticipant() {
        return this.f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.P) {
            return;
        }
        this.P = true;
        super.invalidate();
        ld5 ld5Var = this.w;
        if (ld5Var != null) {
            ld5Var.invalidate();
        } else {
            this.Q.n.invalidate();
        }
        this.P = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        se5 se5Var;
        super.onAttachedToWindow();
        qc5 qc5Var = this.Q;
        jc5 jc5Var = qc5Var.r;
        if (qc5Var.s && this.f != null) {
            b(true);
        }
        this.L = true;
        if (jc5Var.h4.size() > 0) {
            se5Var = (se5) of4.m(1, jc5Var.h4);
            this.J = se5Var;
        } else {
            se5Var = new se5();
            this.J = se5Var;
        }
        se5Var.g = this;
        se5Var.c = this.G;
        se5Var.c(false);
        se5 se5Var2 = this.J;
        se5Var2.h = this.h;
        se5Var2.c(false);
        f(false);
        boolean z = this.J.e;
        ze5 ze5Var = this.K;
        ze5Var.e(this, z);
        if (this.J.e) {
            return;
        }
        ze5Var.c(0.0d);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b(false);
        this.L = false;
        se5 se5Var = this.J;
        if (se5Var != null) {
            this.Q.r.h4.add(se5Var);
            se5 se5Var2 = this.J;
            se5Var2.c = null;
            se5Var2.c(false);
            this.J.b();
        }
        this.J = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = gl.M(12.0f);
        TextPaint textPaint = this.F;
        textPaint.setTextSize(M);
        if (this.y != null) {
            int min = (int) Math.min(gl.M(46.0f), textPaint.measureText(this.y));
            this.E = min;
            this.x = TextUtils.ellipsize(this.y, textPaint, min, TextUtils.TruncateAt.END).toString();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
    }

    public void setAmplitude(double d) {
        se5 se5Var = this.J;
        if (se5Var != null) {
            se5Var.a(d);
        }
        this.K.c(d);
    }

    public void setProgressToFullscreen(float f) {
        if (this.s != f) {
            this.s = f;
            Paint paint = this.n;
            ne0 ne0Var = this.d;
            if (f == 1.0f) {
                ne0Var.setTranslationY(0.0f);
                ne0Var.setScaleX(1.0f);
                ne0Var.setScaleY(1.0f);
                paint.setAlpha(nr7.d4);
                invalidate();
                ld5 ld5Var = this.w;
                if (ld5Var != null) {
                    ld5Var.invalidate();
                    return;
                }
                return;
            }
            float f2 = 1.0f - f;
            float M = (1.0f * f) + ((gl.M(46.0f) / gl.M(40.0f)) * f2);
            ne0Var.setTranslationY((-(((ne0Var.getMeasuredHeight() / 2.0f) + ne0Var.getTop()) - (getMeasuredHeight() / 2.0f))) * f2);
            ne0Var.setScaleX(M);
            ne0Var.setScaleY(M);
            paint.setAlpha((int) (f * 255.0f));
            invalidate();
            ld5 ld5Var2 = this.w;
            if (ld5Var2 != null) {
                ld5Var2.invalidate();
            }
        }
    }

    public void setRenderer(ld5 ld5Var) {
        this.w = ld5Var;
    }

    @Override // vsb
    public final void updateColors() {
        try {
            this.n.setColor(ctb.w0(null, ctb.kh, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}

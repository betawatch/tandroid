// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.HashSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fe9 extends View implements bwb {
    public float E;
    public boolean F;
    public float G;
    public float H;
    public final TextPaint I;
    public String J;
    private Path K;
    private Path L;
    public final float[] M;
    public float N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public final int S;
    public int T;
    public int U;
    public boolean V;
    public float W;
    public boolean a;
    public final int[] a0;
    public final RectF b;
    public boolean b0;
    public final Paint c;
    public final float c0;
    public final Paint d;
    public final Drawable d0;
    public float e;
    public final Drawable e0;
    public float f;
    public rm0 f0;
    public rm0 g0;
    public float h;
    public final boolean h0;
    public int i0;
    public final ic7 j0;
    public int k0;
    public float l0;
    public boolean m0;
    public boolean n;
    public long n0;
    public float o0;
    public float p0;
    public final /* synthetic */ ye9 q0;
    public StaticLayout r;
    public StaticLayout s;
    public StaticLayout w;
    public StaticLayout x;
    public StaticLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe9(ye9 ye9Var, Context context, int i) {
        super(context);
        ewb ewbVar = ye9Var.o2;
        this.q0 = ye9Var;
        this.a = true;
        this.b = new RectF();
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.E = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        this.K = new Path();
        this.L = new Path();
        this.M = new float[8];
        this.a0 = new int[2];
        this.j0 = new ic7(this, (byte) 14);
        this.p0 = 1.0f;
        this.S = i;
        if (i == 0) {
            textPaint.setTextSize(am.M(45.0f));
            this.h0 = jh6.a0;
        } else {
            this.h0 = false;
            gp9.p(textPaint, am.M(13.0f));
            int i2 = jwb.d6;
            paint.setColor(jwb.w0(i2, ewbVar));
            Drawable mutate = context.getDrawable(R.drawable.calendar_date).mutate();
            this.e0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(vo2.f(0.1f, jwb.w0(i2, ewbVar), -1), PorterDuff.Mode.MULTIPLY));
        }
        for (int i3 = 0; i3 < 8; i3++) {
            this.M[i3] = am.M(44.0f);
        }
        int M = am.M(this.h0 ? 10.0f : (i == 0 ? ru7.P1 : ru7.O3) - 15);
        this.R = M;
        if (ye9Var.g1()) {
            this.R = am.M(this.h0 ? -4.0f : 6.0f) + M;
        }
        d();
        setFocusableInTouchMode(true);
        this.c0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.d0 = context.getDrawable(R.drawable.fast_scroll_shadow);
    }

    public final void a(tm0 tm0Var, xm0 xm0Var) {
        ye9 ye9Var = this.q0;
        rm0 c = tm0Var.c(ye9Var.e1, xm0Var, false);
        this.f0 = c;
        c.r(am.M(4.0f));
        this.f0.s(am.M(24.0f));
        rm0 c2 = tm0Var.c(ye9Var.e1, xm0Var, false);
        this.g0 = c2;
        c2.r(am.M(6.0f));
        this.g0.v(am.M(4.0f));
        this.g0.s(am.M(14.0f));
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.m7));
        hashSet.add(Integer.valueOf(jwb.l7));
        hashSet.add(Integer.valueOf(jwb.n7));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    public final void b(boolean z) {
        ye9 ye9Var = this.q0;
        kf9 layoutManager = ye9Var.getLayoutManager();
        if (layoutManager instanceof pa6) {
            pa6 pa6Var = (pa6) layoutManager;
            char c = 1;
            char c2 = 1;
            char c3 = 1;
            if (pa6Var.o) {
                df9 adapter = ye9Var.getAdapter();
                if (adapter instanceof ge9) {
                    ge9 ge9Var = (ge9) adapter;
                    float f = this.e;
                    int[] iArr = this.a0;
                    ge9Var.G(ye9Var, f, iArr);
                    if (z) {
                        pa6Var.g1(iArr[0], (-iArr[1]) + ye9Var.v1);
                    }
                    String F = ge9Var.F(iArr[0]);
                    if (F == null) {
                        StaticLayout staticLayout = this.r;
                        if (staticLayout != null) {
                            this.s = staticLayout;
                        }
                        this.r = null;
                        return;
                    }
                    if (F.equals(this.J)) {
                        return;
                    }
                    this.J = F;
                    int i = this.S;
                    TextPaint textPaint = this.I;
                    if (i == 0) {
                        this.r = new StaticLayout(F, textPaint, 1000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    } else {
                        this.w = this.r;
                        int measureText = ((int) textPaint.measureText(F)) + 1;
                        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                        this.r = new StaticLayout(F, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                        if (this.w != null) {
                            String[] split = F.split(" ");
                            String[] split2 = this.w.getText().toString().split(" ");
                            if (split != null && split2 != null && split.length == 2 && split2.length == 2 && split[1].equals(split2[1])) {
                                String charSequence = this.w.getText().toString();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
                                spannableStringBuilder.setSpan(new j03(c3 == true ? 1 : 0), split2[0].length(), charSequence.length(), 0);
                                this.w = new StaticLayout(spannableStringBuilder, textPaint, ((int) textPaint.measureText(charSequence)) + 1, alignment, 1.0f, 0.0f, false);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(F);
                                spannableStringBuilder2.setSpan(new j03(c2 == true ? 1 : 0), split[0].length(), F.length(), 0);
                                this.x = new StaticLayout(spannableStringBuilder2, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(F);
                                spannableStringBuilder3.setSpan(new j03(c == true ? 1 : 0), 0, split[0].length(), 0);
                                this.y = new StaticLayout(spannableStringBuilder3, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                            } else {
                                this.x = this.r;
                                this.y = null;
                            }
                            this.H = this.w.getWidth();
                            this.E = 0.0f;
                            this.F = getProgress() > this.G;
                        }
                        this.G = getProgress();
                    }
                    this.s = null;
                    if (this.r.getLineCount() > 0) {
                        this.r.getLineWidth(0);
                        this.r.getLineLeft(0);
                        if (this.h0) {
                            this.N = (((am.M(88.0f) - this.r.getLineWidth(0)) / 2.0f) + am.M(10.0f)) - this.r.getLineLeft(0);
                        } else {
                            this.N = ((am.M(88.0f) - this.r.getLineWidth(0)) / 2.0f) - this.r.getLineLeft(0);
                        }
                        this.O = (am.M(88.0f) - this.r.getHeight()) / 2;
                    }
                }
            }
        }
    }

    public final void c() {
        if (this.S != 1) {
            return;
        }
        if (!this.V) {
            this.V = true;
            invalidate();
        }
        ic7 ic7Var = this.j0;
        am.r(ic7Var);
        am.g3(ic7Var, 2000L);
    }

    public final void d() {
        ewb ewbVar = this.q0.o2;
        int i = this.S;
        this.T = i == 0 ? jwb.w0(jwb.m7, ewbVar) : vo2.o(-16777216, ru7.m1);
        this.U = jwb.w0(jwb.l7, ewbVar);
        this.c.setColor(this.T);
        TextPaint textPaint = this.I;
        if (i == 0) {
            textPaint.setColor(jwb.w0(jwb.n7, ewbVar));
        } else {
            textPaint.setColor(jwb.w0(jwb.G6, ewbVar));
        }
        invalidate();
    }

    @Override // android.view.View
    public float getAlpha() {
        return this.p0;
    }

    public float getProgress() {
        return this.e;
    }

    public int getScrollBarY() {
        return am.M(17.0f) + ((int) Math.ceil((getMeasuredHeight() - am.M(54.0f)) * this.e));
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return this.n;
    }

    @Override // android.view.View
    public final void layout(int i, int i2, int i3, int i4) {
        if (this.q0.I1) {
            super.layout(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        char c;
        float f2;
        float f3;
        int i;
        float f4;
        float f5;
        float M;
        float M2;
        float f6;
        float f7;
        int paddingTop = (this.a ? getPaddingTop() : 0) + ((int) Math.ceil(((getMeasuredHeight() - r2) - am.M(54.0f)) * this.e));
        int i2 = this.R;
        float f8 = i2;
        float M3 = am.M(12.0f) + paddingTop;
        float M4 = am.M(5.0f) + i2;
        float M5 = am.M(42.0f) + paddingTop;
        RectF rectF = this.b;
        rectF.set(f8, M3, M4, M5);
        int i3 = this.S;
        Paint paint = this.c;
        if (i3 == 0) {
            f = 8.0f;
            c = 2;
            paint.setColor(vo2.f(this.P, this.T, this.U));
            canvas.drawRoundRect(rectF, am.M(2.0f), am.M(2.0f), paint);
            f4 = 2.0f;
            f2 = 24.0f;
            f3 = 4.0f;
            i = 0;
        } else {
            f = 8.0f;
            c = 2;
            int i4 = jwb.d6;
            ye9 ye9Var = this.q0;
            f2 = 24.0f;
            paint.setColor(vo2.f(0.1f, jwb.w0(i4, ye9Var.o2), -1));
            float M6 = am.M(27.0f) + paddingTop;
            rm0 rm0Var = this.f0;
            if (rm0Var != null) {
                f3 = 4.0f;
                i = 0;
                rm0Var.setBounds(am.M(-20.0f) + i2, am.M(-1.0f) + paddingTop, am.M(36.0f) + i2, am.M(55.0f) + paddingTop);
                this.f0.draw(canvas);
                f4 = 2.0f;
            } else {
                f3 = 4.0f;
                i = 0;
                int measuredWidth = getMeasuredWidth();
                Drawable drawable = this.d0;
                f4 = 2.0f;
                drawable.setBounds(measuredWidth - drawable.getIntrinsicWidth(), (int) (M6 - (drawable.getIntrinsicHeight() / 2)), getMeasuredWidth(), (int) (M6 + (drawable.getIntrinsicHeight() / 2)));
                drawable.draw(canvas);
                canvas.drawCircle(am.M(8.0f) + i2, am.M(27.0f) + paddingTop, am.M(24.0f), paint);
            }
            paint.setColor(jwb.w0(jwb.G6, ye9Var.o2));
            canvas.save();
            canvas.translate(am.M(f3) + i2, (am.M(f4) * this.P) + am.M(34.0f) + paddingTop);
            canvas.drawPath(this.L, paint);
            canvas.restore();
            canvas.save();
            canvas.translate(am.M(f3) + i2, (am.M(24.0f) + paddingTop) - (am.M(f4) * this.P));
            canvas.rotate(180.0f, 0.0f, -am.M(f4));
            canvas.drawPath(this.L, paint);
            canvas.restore();
        }
        if (i3 == 0) {
            if (this.m0 || this.P != 0.0f) {
                paint.setAlpha((int) (this.P * 255.0f));
                int M7 = am.M(30.0f) + paddingTop;
                int M8 = paddingTop - am.M(46.0f);
                if (M8 <= am.M(12.0f)) {
                    f5 = am.M(12.0f) - M8;
                    M8 = am.M(12.0f);
                } else {
                    f5 = 0.0f;
                }
                canvas.translate(am.M(10.0f), M8);
                if (f5 <= am.M(29.0f)) {
                    M = am.M(44.0f);
                    M2 = ((f5 / am.M(29.0f)) * am.M(40.0f)) + am.M(f3);
                } else {
                    M = ((1.0f - ((f5 - am.M(29.0f)) / am.M(29.0f))) * am.M(40.0f)) + am.M(f3);
                    M2 = am.M(44.0f);
                }
                float[] fArr = this.M;
                boolean z = this.h0;
                if (!z ? fArr[c] != M || fArr[4] != M2 : fArr[i] != M || fArr[6] != M2) {
                    if (z) {
                        fArr[1] = M;
                        fArr[i] = M;
                        fArr[7] = M2;
                        fArr[6] = M2;
                    } else {
                        fArr[3] = M;
                        fArr[c] = M;
                        fArr[5] = M2;
                        fArr[4] = M2;
                    }
                    this.K.reset();
                    if (z) {
                        f7 = am.M(10.0f);
                        f6 = 98.0f;
                    } else {
                        f6 = 88.0f;
                        f7 = 0.0f;
                    }
                    rectF.set(f7, 0.0f, am.M(f6), am.M(88.0f));
                    this.K.addRoundRect(rectF, fArr, Path.Direction.CW);
                    this.K.close();
                }
                StaticLayout staticLayout = this.r;
                if (staticLayout == null) {
                    staticLayout = this.s;
                }
                if (staticLayout != null) {
                    canvas.save();
                    float f9 = this.P;
                    canvas.scale(f9, f9, f8, M7 - M8);
                    canvas.drawPath(this.K, paint);
                    canvas.translate(this.N, this.O);
                    staticLayout.draw(canvas);
                    canvas.restore();
                }
            }
        } else if (i3 == 1) {
            if (this.r == null || this.W == 0.0f) {
                rm0 rm0Var2 = this.g0;
                if (rm0Var2 != null) {
                    rm0Var2.setAlpha(i);
                }
            } else {
                canvas.save();
                float f10 = (this.W * 0.3f) + 0.7f;
                canvas.scale(f10, f10, rectF.right - am.M(12.0f), rectF.centerY());
                float centerY = rectF.centerY();
                float M9 = (rectF.left - (am.M(30.0f) * this.P)) - am.M(f);
                this.r.getHeight();
                rectF.set((M9 - (((1.0f - this.E) * this.H) + (this.E * this.r.getWidth()))) - am.M(36.0f), (centerY - (this.r.getHeight() / f4)) - am.M(f), M9 - am.M(12.0f), (this.r.getHeight() / f4) + centerY + am.M(f));
                Paint paint2 = this.d;
                int alpha = paint2.getAlpha();
                TextPaint textPaint = this.I;
                int alpha2 = textPaint.getAlpha();
                paint2.setAlpha((int) (alpha * this.W));
                if (this.g0 != null) {
                    Rect rect = am.Q;
                    rectF.round(rect);
                    rect.inset(-am.M(f3), -am.M(f3));
                    this.g0.setBounds(rect);
                    this.g0.setAlpha((int) (this.W * 255.0f));
                    this.g0.draw(canvas);
                } else {
                    int i5 = (int) rectF.left;
                    int i6 = (int) rectF.top;
                    int i7 = (int) rectF.right;
                    int i8 = (int) rectF.bottom;
                    Drawable drawable2 = this.e0;
                    drawable2.setBounds(i5, i6, i7, i8);
                    drawable2.setAlpha((int) (this.W * 255.0f));
                    drawable2.draw(canvas);
                }
                float f11 = this.E;
                if (f11 != 1.0f) {
                    float f12 = f11 + 0.10666667f;
                    this.E = f12;
                    if (f12 > 1.0f) {
                        this.E = 1.0f;
                    } else {
                        invalidate();
                    }
                }
                if (this.E != 1.0f) {
                    canvas.save();
                    rectF.inset(am.M(f3), am.M(f4));
                    canvas.clipRect(rectF);
                    if (this.w != null) {
                        textPaint.setAlpha((int) ((1.0f - this.E) * alpha2 * this.W));
                        canvas.save();
                        canvas.translate((M9 - this.w.getWidth()) - am.M(f2), (am.M(15.0f) * (this.F ? -1 : 1) * this.E) + (centerY - (this.w.getHeight() / f4)));
                        this.w.draw(canvas);
                        canvas.restore();
                    }
                    if (this.x != null) {
                        textPaint.setAlpha((int) (alpha2 * this.W * this.E));
                        canvas.save();
                        canvas.translate((M9 - this.x.getWidth()) - am.M(f2), ah4.A(1.0f, this.E, am.M(15.0f) * (this.F ? 1 : -1), centerY - (this.x.getHeight() / f4)));
                        this.x.draw(canvas);
                        canvas.restore();
                    }
                    if (this.y != null) {
                        textPaint.setAlpha((int) (alpha2 * this.W));
                        canvas.save();
                        gp9.n(this.y.getHeight(), f4, centerY, (M9 - this.y.getWidth()) - am.M(f2), canvas);
                        this.y.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                } else {
                    textPaint.setAlpha((int) (alpha2 * this.W));
                    canvas.save();
                    canvas.translate((M9 - this.r.getWidth()) - am.M(f2), ah4.A(1.0f, this.E, am.M(15.0f), centerY - (this.r.getHeight() / 2.0f)));
                    this.r.draw(canvas);
                    canvas.restore();
                }
                paint2.setAlpha(alpha);
                textPaint.setAlpha(alpha2);
                canvas.restore();
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.Q;
        if (j < 0 || j > 17) {
            j = 17;
        }
        boolean z2 = this.m0;
        if ((z2 && this.r != null && this.P < 1.0f) || ((!z2 || this.r == null) && this.P > 0.0f)) {
            this.Q = currentTimeMillis;
            invalidate();
            if (!this.m0 || this.r == null) {
                float f13 = this.P - (j / 120.0f);
                this.P = f13;
                if (f13 < 0.0f) {
                    this.P = 0.0f;
                }
            } else {
                float f14 = (j / 120.0f) + this.P;
                this.P = f14;
                if (f14 > 1.0f) {
                    this.P = 1.0f;
                }
            }
        }
        boolean z3 = this.V;
        float f15 = this.W;
        if (z3) {
            if (f15 != 1.0f) {
                float f16 = (j / 120.0f) + f15;
                this.W = f16;
                if (f16 > 1.0f) {
                    this.W = 1.0f;
                }
                invalidate();
                return;
            }
            return;
        }
        if (f15 != 0.0f) {
            float f17 = f15 - (j / 120.0f);
            this.W = f17;
            if (f17 < 0.0f) {
                this.W = 0.0f;
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(am.M(this.S == 0 ? 132.0f : 240.0f), View.MeasureSpec.getSize(i2));
        this.L.reset();
        this.L.setLastPoint(0.0f, 0.0f);
        this.L.lineTo(am.M(4.0f), -am.M(4.0f));
        this.L.lineTo(-am.M(4.0f), -am.M(4.0f));
        this.L.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x013f, code lost:
    
        r0 = r9.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0143, code lost:
    
        if (r0 < r10) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x014d, code lost:
    
        if (r0 > (am.M(30.0f) + r10)) goto L79;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.b0) {
            this.n = false;
            return false;
        }
        int action = motionEvent.getAction();
        ye9 ye9Var = this.q0;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f = y;
            this.l0 = y;
            float ceil = ((float) Math.ceil((getMeasuredHeight() - am.M(54.0f)) * this.e)) + am.M(12.0f);
            boolean z = this.h0;
            if (!z ? x >= am.M(107.0f) : x <= am.M(25.0f)) {
                float f = this.f;
                if (f >= ceil && f <= am.M(30.0f) + ceil) {
                    if (this.S == 1 && !this.V) {
                        if (z) {
                        }
                    }
                    this.h = this.f - ceil;
                    this.n0 = System.currentTimeMillis();
                    this.n = true;
                    this.m0 = false;
                    this.Q = System.currentTimeMillis();
                    invalidate();
                    df9 adapter = ye9Var.getAdapter();
                    c();
                    if (adapter instanceof ge9) {
                        ((ge9) adapter).K();
                    }
                }
            }
            return false;
        }
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    return this.n;
                }
            } else if (this.n) {
                if (Math.abs(motionEvent.getY() - this.l0) > this.c0) {
                    this.m0 = true;
                }
                if (this.m0) {
                    float y2 = motionEvent.getY();
                    float M = am.M(12.0f) + this.h;
                    float measuredHeight = (getMeasuredHeight() - am.M(42.0f)) + this.h;
                    if (y2 < M) {
                        y2 = M;
                    } else if (y2 > measuredHeight) {
                        y2 = measuredHeight;
                    }
                    float f2 = y2 - this.f;
                    this.f = y2;
                    float measuredHeight2 = (f2 / (getMeasuredHeight() - am.M(54.0f))) + this.e;
                    this.e = measuredHeight2;
                    if (measuredHeight2 < 0.0f) {
                        this.e = 0.0f;
                    } else if (measuredHeight2 > 1.0f) {
                        this.e = 1.0f;
                    }
                    b(true);
                    invalidate();
                    return true;
                }
            }
        }
        df9 adapter2 = ye9Var.getAdapter();
        if (this.n && !this.m0 && System.currentTimeMillis() - this.n0 < 150 && (adapter2 instanceof ge9)) {
            ((ge9) adapter2).I();
        }
        this.m0 = false;
        this.n = false;
        this.Q = System.currentTimeMillis();
        invalidate();
        if (adapter2 instanceof ge9) {
            ((ge9) adapter2).J(ye9Var);
        }
        c();
        return true;
        return true;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (this.p0 != f) {
            this.p0 = f;
            super.setAlpha(f * this.o0);
        }
    }

    public void setIsVisible(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            float f = z ? 1.0f : 0.0f;
            this.o0 = f;
            super.setAlpha(this.p0 * f);
        }
    }

    public void setProgress(float f) {
        this.e = f;
        invalidate();
    }

    public void setVisibilityAlpha(float f) {
        if (this.o0 != f) {
            this.o0 = f;
            super.setAlpha(this.p0 * f);
        }
    }

    @Override // bwb
    public final void updateColors() {
        int f;
        try {
            d();
            if (this.S != 0) {
                int w0 = jwb.w0(jwb.d6, this.q0.o2);
                this.d.setColor(w0);
                Drawable drawable = this.e0;
                if (drawable == null || (f = vo2.f(0.1f, w0, -1)) == this.k0) {
                    return;
                }
                this.k0 = f;
                drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}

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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tb9 extends View implements ptb {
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
    public gm0 f0;
    public gm0 g0;
    public float h;
    public final boolean h0;
    public int i0;
    public final z87 j0;
    public int k0;
    public float l0;
    public boolean m0;
    public boolean n;
    public long n0;
    public float o0;
    public float p0;
    public final /* synthetic */ mc9 q0;
    public StaticLayout r;
    public StaticLayout s;
    public StaticLayout w;
    public StaticLayout x;
    public StaticLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb9(mc9 mc9Var, Context context, int i) {
        super(context);
        stb stbVar = mc9Var.o2;
        this.q0 = mc9Var;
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
        this.j0 = new z87(this, (byte) 15);
        this.p0 = 1.0f;
        this.S = i;
        if (i == 0) {
            textPaint.setTextSize(ol.M(45.0f));
            this.h0 = pf6.a0;
        } else {
            this.h0 = false;
            dn9.p(textPaint, ol.M(13.0f));
            int i2 = xtb.d6;
            paint.setColor(xtb.v0(i2, stbVar));
            Drawable mutate = context.getDrawable(R.drawable.calendar_date).mutate();
            this.e0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(lo2.f(0.1f, xtb.v0(i2, stbVar), -1), PorterDuff.Mode.MULTIPLY));
        }
        for (int i3 = 0; i3 < 8; i3++) {
            this.M[i3] = ol.M(44.0f);
        }
        int M = ol.M(this.h0 ? 10.0f : (i == 0 ? es7.P1 : es7.O3) - 15);
        this.R = M;
        if (mc9Var.g1()) {
            this.R = ol.M(this.h0 ? -4.0f : 6.0f) + M;
        }
        d();
        setFocusableInTouchMode(true);
        this.c0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.d0 = context.getDrawable(R.drawable.fast_scroll_shadow);
    }

    public final void a(im0 im0Var, lm0 lm0Var) {
        mc9 mc9Var = this.q0;
        gm0 c = im0Var.c(mc9Var.e1, lm0Var, false);
        this.f0 = c;
        c.r(ol.M(4.0f));
        this.f0.s(ol.M(24.0f));
        gm0 c2 = im0Var.c(mc9Var.e1, lm0Var, false);
        this.g0 = c2;
        c2.r(ol.M(6.0f));
        this.g0.v(ol.M(4.0f));
        this.g0.s(ol.M(14.0f));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.m7));
        hashSet.add(Integer.valueOf(xtb.l7));
        hashSet.add(Integer.valueOf(xtb.n7));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    public final void b(boolean z) {
        mc9 mc9Var = this.q0;
        ad9 layoutManager = mc9Var.getLayoutManager();
        if (layoutManager instanceof v86) {
            v86 v86Var = (v86) layoutManager;
            char c = 1;
            char c2 = 1;
            char c3 = 1;
            if (v86Var.o) {
                sc9 adapter = mc9Var.getAdapter();
                if (adapter instanceof ub9) {
                    ub9 ub9Var = (ub9) adapter;
                    float f = this.e;
                    int[] iArr = this.a0;
                    ub9Var.G(mc9Var, f, iArr);
                    if (z) {
                        v86Var.g1(iArr[0], (-iArr[1]) + mc9Var.v1);
                    }
                    String F = ub9Var.F(iArr[0]);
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
                                spannableStringBuilder.setSpan(new c03(c3 == true ? 1 : 0), split2[0].length(), charSequence.length(), 0);
                                this.w = new StaticLayout(spannableStringBuilder, textPaint, ((int) textPaint.measureText(charSequence)) + 1, alignment, 1.0f, 0.0f, false);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(F);
                                spannableStringBuilder2.setSpan(new c03(c2 == true ? 1 : 0), split[0].length(), F.length(), 0);
                                this.x = new StaticLayout(spannableStringBuilder2, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(F);
                                spannableStringBuilder3.setSpan(new c03(c == true ? 1 : 0), 0, split[0].length(), 0);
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
                            this.N = (((ol.M(88.0f) - this.r.getLineWidth(0)) / 2.0f) + ol.M(10.0f)) - this.r.getLineLeft(0);
                        } else {
                            this.N = ((ol.M(88.0f) - this.r.getLineWidth(0)) / 2.0f) - this.r.getLineLeft(0);
                        }
                        this.O = (ol.M(88.0f) - this.r.getHeight()) / 2;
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
        z87 z87Var = this.j0;
        ol.r(z87Var);
        ol.e3(z87Var, 2000L);
    }

    public final void d() {
        stb stbVar = this.q0.o2;
        int i = this.S;
        this.T = i == 0 ? xtb.v0(xtb.m7, stbVar) : lo2.o(-16777216, es7.m1);
        this.U = xtb.v0(xtb.l7, stbVar);
        this.c.setColor(this.T);
        TextPaint textPaint = this.I;
        if (i == 0) {
            textPaint.setColor(xtb.v0(xtb.n7, stbVar));
        } else {
            textPaint.setColor(xtb.v0(xtb.G6, stbVar));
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
        return ol.M(17.0f) + ((int) Math.ceil((getMeasuredHeight() - ol.M(54.0f)) * this.e));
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
        int paddingTop = (this.a ? getPaddingTop() : 0) + ((int) Math.ceil(((getMeasuredHeight() - r2) - ol.M(54.0f)) * this.e));
        int i2 = this.R;
        float f8 = i2;
        float M3 = ol.M(12.0f) + paddingTop;
        float M4 = ol.M(5.0f) + i2;
        float M5 = ol.M(42.0f) + paddingTop;
        RectF rectF = this.b;
        rectF.set(f8, M3, M4, M5);
        int i3 = this.S;
        Paint paint = this.c;
        if (i3 == 0) {
            f = 8.0f;
            c = 2;
            paint.setColor(lo2.f(this.P, this.T, this.U));
            canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), paint);
            f4 = 2.0f;
            f2 = 24.0f;
            f3 = 4.0f;
            i = 0;
        } else {
            f = 8.0f;
            c = 2;
            int i4 = xtb.d6;
            mc9 mc9Var = this.q0;
            f2 = 24.0f;
            paint.setColor(lo2.f(0.1f, xtb.v0(i4, mc9Var.o2), -1));
            float M6 = ol.M(27.0f) + paddingTop;
            gm0 gm0Var = this.f0;
            if (gm0Var != null) {
                f3 = 4.0f;
                i = 0;
                gm0Var.setBounds(ol.M(-20.0f) + i2, ol.M(-1.0f) + paddingTop, ol.M(36.0f) + i2, ol.M(55.0f) + paddingTop);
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
                canvas.drawCircle(ol.M(8.0f) + i2, ol.M(27.0f) + paddingTop, ol.M(24.0f), paint);
            }
            paint.setColor(xtb.v0(xtb.G6, mc9Var.o2));
            canvas.save();
            canvas.translate(ol.M(f3) + i2, (ol.M(f4) * this.P) + ol.M(34.0f) + paddingTop);
            canvas.drawPath(this.L, paint);
            canvas.restore();
            canvas.save();
            canvas.translate(ol.M(f3) + i2, (ol.M(24.0f) + paddingTop) - (ol.M(f4) * this.P));
            canvas.rotate(180.0f, 0.0f, -ol.M(f4));
            canvas.drawPath(this.L, paint);
            canvas.restore();
        }
        if (i3 == 0) {
            if (this.m0 || this.P != 0.0f) {
                paint.setAlpha((int) (this.P * 255.0f));
                int M7 = ol.M(30.0f) + paddingTop;
                int M8 = paddingTop - ol.M(46.0f);
                if (M8 <= ol.M(12.0f)) {
                    f5 = ol.M(12.0f) - M8;
                    M8 = ol.M(12.0f);
                } else {
                    f5 = 0.0f;
                }
                canvas.translate(ol.M(10.0f), M8);
                if (f5 <= ol.M(29.0f)) {
                    M = ol.M(44.0f);
                    M2 = ((f5 / ol.M(29.0f)) * ol.M(40.0f)) + ol.M(f3);
                } else {
                    M = ((1.0f - ((f5 - ol.M(29.0f)) / ol.M(29.0f))) * ol.M(40.0f)) + ol.M(f3);
                    M2 = ol.M(44.0f);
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
                        f7 = ol.M(10.0f);
                        f6 = 98.0f;
                    } else {
                        f6 = 88.0f;
                        f7 = 0.0f;
                    }
                    rectF.set(f7, 0.0f, ol.M(f6), ol.M(88.0f));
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
                gm0 gm0Var2 = this.g0;
                if (gm0Var2 != null) {
                    gm0Var2.setAlpha(i);
                }
            } else {
                canvas.save();
                float f10 = (this.W * 0.3f) + 0.7f;
                canvas.scale(f10, f10, rectF.right - ol.M(12.0f), rectF.centerY());
                float centerY = rectF.centerY();
                float M9 = (rectF.left - (ol.M(30.0f) * this.P)) - ol.M(f);
                this.r.getHeight();
                rectF.set((M9 - (((1.0f - this.E) * this.H) + (this.E * this.r.getWidth()))) - ol.M(36.0f), (centerY - (this.r.getHeight() / f4)) - ol.M(f), M9 - ol.M(12.0f), (this.r.getHeight() / f4) + centerY + ol.M(f));
                Paint paint2 = this.d;
                int alpha = paint2.getAlpha();
                TextPaint textPaint = this.I;
                int alpha2 = textPaint.getAlpha();
                paint2.setAlpha((int) (alpha * this.W));
                if (this.g0 != null) {
                    Rect rect = ol.Q;
                    rectF.round(rect);
                    rect.inset(-ol.M(f3), -ol.M(f3));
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
                    rectF.inset(ol.M(f3), ol.M(f4));
                    canvas.clipRect(rectF);
                    if (this.w != null) {
                        textPaint.setAlpha((int) ((1.0f - this.E) * alpha2 * this.W));
                        canvas.save();
                        canvas.translate((M9 - this.w.getWidth()) - ol.M(f2), (ol.M(15.0f) * (this.F ? -1 : 1) * this.E) + (centerY - (this.w.getHeight() / f4)));
                        this.w.draw(canvas);
                        canvas.restore();
                    }
                    if (this.x != null) {
                        textPaint.setAlpha((int) (alpha2 * this.W * this.E));
                        canvas.save();
                        canvas.translate((M9 - this.x.getWidth()) - ol.M(f2), jg4.A(1.0f, this.E, ol.M(15.0f) * (this.F ? 1 : -1), centerY - (this.x.getHeight() / f4)));
                        this.x.draw(canvas);
                        canvas.restore();
                    }
                    if (this.y != null) {
                        textPaint.setAlpha((int) (alpha2 * this.W));
                        canvas.save();
                        dn9.n(this.y.getHeight(), f4, centerY, (M9 - this.y.getWidth()) - ol.M(f2), canvas);
                        this.y.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                } else {
                    textPaint.setAlpha((int) (alpha2 * this.W));
                    canvas.save();
                    canvas.translate((M9 - this.r.getWidth()) - ol.M(f2), jg4.A(1.0f, this.E, ol.M(15.0f), centerY - (this.r.getHeight() / 2.0f)));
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
        setMeasuredDimension(ol.M(this.S == 0 ? 132.0f : 240.0f), View.MeasureSpec.getSize(i2));
        this.L.reset();
        this.L.setLastPoint(0.0f, 0.0f);
        this.L.lineTo(ol.M(4.0f), -ol.M(4.0f));
        this.L.lineTo(-ol.M(4.0f), -ol.M(4.0f));
        this.L.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x013f, code lost:
    
        r0 = r9.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0143, code lost:
    
        if (r0 < r10) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x014d, code lost:
    
        if (r0 > (ol.M(30.0f) + r10)) goto L79;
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
        mc9 mc9Var = this.q0;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f = y;
            this.l0 = y;
            float ceil = ((float) Math.ceil((getMeasuredHeight() - ol.M(54.0f)) * this.e)) + ol.M(12.0f);
            boolean z = this.h0;
            if (!z ? x >= ol.M(107.0f) : x <= ol.M(25.0f)) {
                float f = this.f;
                if (f >= ceil && f <= ol.M(30.0f) + ceil) {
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
                    sc9 adapter = mc9Var.getAdapter();
                    c();
                    if (adapter instanceof ub9) {
                        ((ub9) adapter).K();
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
                    float M = ol.M(12.0f) + this.h;
                    float measuredHeight = (getMeasuredHeight() - ol.M(42.0f)) + this.h;
                    if (y2 < M) {
                        y2 = M;
                    } else if (y2 > measuredHeight) {
                        y2 = measuredHeight;
                    }
                    float f2 = y2 - this.f;
                    this.f = y2;
                    float measuredHeight2 = (f2 / (getMeasuredHeight() - ol.M(54.0f))) + this.e;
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
        sc9 adapter2 = mc9Var.getAdapter();
        if (this.n && !this.m0 && System.currentTimeMillis() - this.n0 < 150 && (adapter2 instanceof ub9)) {
            ((ub9) adapter2).I();
        }
        this.m0 = false;
        this.n = false;
        this.Q = System.currentTimeMillis();
        invalidate();
        if (adapter2 instanceof ub9) {
            ((ub9) adapter2).J(mc9Var);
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

    @Override // ptb
    public final void updateColors() {
        int f;
        try {
            d();
            if (this.S != 0) {
                int v0 = xtb.v0(xtb.d6, this.q0.o2);
                this.d.setColor(v0);
                Drawable drawable = this.e0;
                if (drawable == null || (f = lo2.f(0.1f, v0, -1)) == this.k0) {
                    return;
                }
                this.k0 = f;
                drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}

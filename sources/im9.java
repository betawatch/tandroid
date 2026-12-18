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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class im9 extends View implements c6c {
    public float H;
    public boolean I;
    public float J;
    public float K;
    public final TextPaint L;
    public String M;
    private Path N;
    private Path O;
    public final float[] P;
    public float Q;
    public float R;
    public float S;
    public long T;
    public final int U;
    public final int V;
    public int W;
    public boolean a;
    public int a0;
    public final RectF b;
    public boolean b0;
    public final Paint c;
    public float c0;
    public final Paint d;
    public final int[] d0;
    public float e;
    public boolean e0;
    public float f;
    public final float f0;
    public final Drawable g0;
    public float h;
    public final Drawable h0;
    public hn0 i0;
    public hn0 j0;
    public final boolean k0;
    public int l0;
    public final zi7 m0;
    public boolean n;
    public int n0;
    public float o0;
    public boolean p0;
    public long q0;
    public StaticLayout r;
    public float r0;
    public StaticLayout s;
    public float s0;
    public final /* synthetic */ bn9 t0;
    public StaticLayout w;
    public StaticLayout x;
    public StaticLayout y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im9(bn9 bn9Var, Context context, int i) {
        super(context);
        f6c f6cVar = bn9Var.r2;
        this.t0 = bn9Var;
        this.a = true;
        this.b = new RectF();
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.H = 1.0f;
        TextPaint textPaint = new TextPaint(1);
        this.L = textPaint;
        this.N = new Path();
        this.O = new Path();
        this.P = new float[8];
        this.d0 = new int[2];
        this.m0 = new zi7(this, (byte) 14);
        this.s0 = 1.0f;
        this.V = i;
        if (i == 0) {
            textPaint.setTextSize(cm.M(45.0f));
            this.k0 = on6.a0;
        } else {
            this.k0 = false;
            le9.p(textPaint, cm.M(13.0f));
            int i2 = j6c.X5;
            paint.setColor(j6c.u0(i2, f6cVar));
            Drawable mutate = context.getDrawable(R.drawable.calendar_date).mutate();
            this.h0 = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(lq2.f(0.1f, j6c.u0(i2, f6cVar), -1), PorterDuff.Mode.MULTIPLY));
        }
        for (int i3 = 0; i3 < 8; i3++) {
            this.P[i3] = cm.M(44.0f);
        }
        int M = cm.M(this.k0 ? 10.0f : (i == 0 ? v18.P1 : 240) - 15);
        this.U = M;
        if (bn9Var.g1()) {
            this.U = cm.M(this.k0 ? -4.0f : 6.0f) + M;
        }
        d();
        setFocusableInTouchMode(true);
        this.f0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.g0 = context.getDrawable(R.drawable.fast_scroll_shadow);
    }

    public final void a(jn0 jn0Var, nn0 nn0Var) {
        bn9 bn9Var = this.t0;
        hn0 c = jn0Var.c(bn9Var.h1, nn0Var, false);
        this.i0 = c;
        c.r(cm.M(4.0f));
        this.i0.s(cm.M(24.0f));
        hn0 c2 = jn0Var.c(bn9Var.h1, nn0Var, false);
        this.j0 = c2;
        c2.r(cm.M(6.0f));
        this.j0.v(cm.M(4.0f));
        this.j0.s(cm.M(14.0f));
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.g7));
        hashSet.add(Integer.valueOf(j6c.f7));
        hashSet.add(Integer.valueOf(j6c.h7));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    public final void b(boolean z) {
        bn9 bn9Var = this.t0;
        nn9 layoutManager = bn9Var.getLayoutManager();
        if (layoutManager instanceof ug6) {
            ug6 ug6Var = (ug6) layoutManager;
            char c = 1;
            char c2 = 1;
            char c3 = 1;
            if (ug6Var.o) {
                gn9 adapter = bn9Var.getAdapter();
                if (adapter instanceof jm9) {
                    jm9 jm9Var = (jm9) adapter;
                    float f = this.e;
                    int[] iArr = this.d0;
                    jm9Var.G(bn9Var, f, iArr);
                    if (z) {
                        ug6Var.g1(iArr[0], (-iArr[1]) + bn9Var.y1);
                    }
                    String F = jm9Var.F(iArr[0]);
                    if (F == null) {
                        StaticLayout staticLayout = this.r;
                        if (staticLayout != null) {
                            this.s = staticLayout;
                        }
                        this.r = null;
                        return;
                    }
                    if (F.equals(this.M)) {
                        return;
                    }
                    this.M = F;
                    int i = this.V;
                    TextPaint textPaint = this.L;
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
                                spannableStringBuilder.setSpan(new b23(c3 == true ? 1 : 0), split2[0].length(), charSequence.length(), 0);
                                this.w = new StaticLayout(spannableStringBuilder, textPaint, ((int) textPaint.measureText(charSequence)) + 1, alignment, 1.0f, 0.0f, false);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(F);
                                spannableStringBuilder2.setSpan(new b23(c2 == true ? 1 : 0), split[0].length(), F.length(), 0);
                                this.x = new StaticLayout(spannableStringBuilder2, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(F);
                                spannableStringBuilder3.setSpan(new b23(c == true ? 1 : 0), 0, split[0].length(), 0);
                                this.y = new StaticLayout(spannableStringBuilder3, textPaint, measureText, alignment, 1.0f, 0.0f, false);
                            } else {
                                this.x = this.r;
                                this.y = null;
                            }
                            this.K = this.w.getWidth();
                            this.H = 0.0f;
                            this.I = getProgress() > this.J;
                        }
                        this.J = getProgress();
                    }
                    this.s = null;
                    if (this.r.getLineCount() > 0) {
                        this.r.getLineWidth(0);
                        this.r.getLineLeft(0);
                        if (this.k0) {
                            this.Q = (((cm.M(88.0f) - this.r.getLineWidth(0)) / 2.0f) + cm.M(10.0f)) - this.r.getLineLeft(0);
                        } else {
                            this.Q = ((cm.M(88.0f) - this.r.getLineWidth(0)) / 2.0f) - this.r.getLineLeft(0);
                        }
                        this.R = (cm.M(88.0f) - this.r.getHeight()) / 2;
                    }
                }
            }
        }
    }

    public final void c() {
        if (this.V != 1) {
            return;
        }
        if (!this.b0) {
            this.b0 = true;
            invalidate();
        }
        zi7 zi7Var = this.m0;
        cm.r(zi7Var);
        cm.g3(zi7Var, 2000L);
    }

    public final void d() {
        f6c f6cVar = this.t0.r2;
        int i = this.V;
        this.W = i == 0 ? j6c.u0(j6c.g7, f6cVar) : lq2.o(-16777216, v18.m1);
        this.a0 = j6c.u0(j6c.f7, f6cVar);
        this.c.setColor(this.W);
        TextPaint textPaint = this.L;
        if (i == 0) {
            textPaint.setColor(j6c.u0(j6c.h7, f6cVar));
        } else {
            textPaint.setColor(j6c.u0(j6c.A6, f6cVar));
        }
        invalidate();
    }

    @Override // android.view.View
    public float getAlpha() {
        return this.s0;
    }

    public float getProgress() {
        return this.e;
    }

    public int getScrollBarY() {
        return cm.M(17.0f) + ((int) Math.ceil((getMeasuredHeight() - cm.M(54.0f)) * this.e));
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return this.n;
    }

    @Override // android.view.View
    public final void layout(int i, int i2, int i3, int i4) {
        if (this.t0.L1) {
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
        int paddingTop = (this.a ? getPaddingTop() : 0) + ((int) Math.ceil(((getMeasuredHeight() - r2) - cm.M(54.0f)) * this.e));
        int i2 = this.U;
        float f8 = i2;
        float M3 = cm.M(12.0f) + paddingTop;
        float M4 = cm.M(5.0f) + i2;
        float M5 = cm.M(42.0f) + paddingTop;
        RectF rectF = this.b;
        rectF.set(f8, M3, M4, M5);
        int i3 = this.V;
        Paint paint = this.c;
        if (i3 == 0) {
            f = 8.0f;
            c = 2;
            paint.setColor(lq2.f(this.S, this.W, this.a0));
            canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), paint);
            f4 = 2.0f;
            f2 = 24.0f;
            f3 = 4.0f;
            i = 0;
        } else {
            f = 8.0f;
            c = 2;
            int i4 = j6c.X5;
            bn9 bn9Var = this.t0;
            f2 = 24.0f;
            paint.setColor(lq2.f(0.1f, j6c.u0(i4, bn9Var.r2), -1));
            float M6 = cm.M(27.0f) + paddingTop;
            hn0 hn0Var = this.i0;
            if (hn0Var != null) {
                f3 = 4.0f;
                i = 0;
                hn0Var.setBounds(cm.M(-20.0f) + i2, cm.M(-1.0f) + paddingTop, cm.M(36.0f) + i2, cm.M(55.0f) + paddingTop);
                this.i0.draw(canvas);
                f4 = 2.0f;
            } else {
                f3 = 4.0f;
                i = 0;
                int measuredWidth = getMeasuredWidth();
                Drawable drawable = this.g0;
                f4 = 2.0f;
                drawable.setBounds(measuredWidth - drawable.getIntrinsicWidth(), (int) (M6 - (drawable.getIntrinsicHeight() / 2)), getMeasuredWidth(), (int) (M6 + (drawable.getIntrinsicHeight() / 2)));
                drawable.draw(canvas);
                canvas.drawCircle(cm.M(8.0f) + i2, cm.M(27.0f) + paddingTop, cm.M(24.0f), paint);
            }
            paint.setColor(j6c.u0(j6c.A6, bn9Var.r2));
            canvas.save();
            canvas.translate(cm.M(f3) + i2, (cm.M(f4) * this.S) + cm.M(34.0f) + paddingTop);
            canvas.drawPath(this.O, paint);
            canvas.restore();
            canvas.save();
            canvas.translate(cm.M(f3) + i2, (cm.M(24.0f) + paddingTop) - (cm.M(f4) * this.S));
            canvas.rotate(180.0f, 0.0f, -cm.M(f4));
            canvas.drawPath(this.O, paint);
            canvas.restore();
        }
        if (i3 == 0) {
            if (this.p0 || this.S != 0.0f) {
                paint.setAlpha((int) (this.S * 255.0f));
                int M7 = cm.M(30.0f) + paddingTop;
                int M8 = paddingTop - cm.M(46.0f);
                if (M8 <= cm.M(12.0f)) {
                    f5 = cm.M(12.0f) - M8;
                    M8 = cm.M(12.0f);
                } else {
                    f5 = 0.0f;
                }
                canvas.translate(cm.M(10.0f), M8);
                if (f5 <= cm.M(29.0f)) {
                    M = cm.M(44.0f);
                    M2 = ((f5 / cm.M(29.0f)) * cm.M(40.0f)) + cm.M(f3);
                } else {
                    M = ((1.0f - ((f5 - cm.M(29.0f)) / cm.M(29.0f))) * cm.M(40.0f)) + cm.M(f3);
                    M2 = cm.M(44.0f);
                }
                float[] fArr = this.P;
                boolean z = this.k0;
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
                    this.N.reset();
                    if (z) {
                        f7 = cm.M(10.0f);
                        f6 = 98.0f;
                    } else {
                        f6 = 88.0f;
                        f7 = 0.0f;
                    }
                    rectF.set(f7, 0.0f, cm.M(f6), cm.M(88.0f));
                    this.N.addRoundRect(rectF, fArr, Path.Direction.CW);
                    this.N.close();
                }
                StaticLayout staticLayout = this.r;
                if (staticLayout == null) {
                    staticLayout = this.s;
                }
                if (staticLayout != null) {
                    canvas.save();
                    float f9 = this.S;
                    canvas.scale(f9, f9, f8, M7 - M8);
                    canvas.drawPath(this.N, paint);
                    canvas.translate(this.Q, this.R);
                    staticLayout.draw(canvas);
                    canvas.restore();
                }
            }
        } else if (i3 == 1) {
            if (this.r == null || this.c0 == 0.0f) {
                hn0 hn0Var2 = this.j0;
                if (hn0Var2 != null) {
                    hn0Var2.setAlpha(i);
                }
            } else {
                canvas.save();
                float f10 = (this.c0 * 0.3f) + 0.7f;
                canvas.scale(f10, f10, rectF.right - cm.M(12.0f), rectF.centerY());
                float centerY = rectF.centerY();
                float M9 = (rectF.left - (cm.M(30.0f) * this.S)) - cm.M(f);
                this.r.getHeight();
                rectF.set((M9 - (((1.0f - this.H) * this.K) + (this.H * this.r.getWidth()))) - cm.M(36.0f), (centerY - (this.r.getHeight() / f4)) - cm.M(f), M9 - cm.M(12.0f), (this.r.getHeight() / f4) + centerY + cm.M(f));
                Paint paint2 = this.d;
                int alpha = paint2.getAlpha();
                TextPaint textPaint = this.L;
                int alpha2 = textPaint.getAlpha();
                paint2.setAlpha((int) (alpha * this.c0));
                if (this.j0 != null) {
                    Rect rect = cm.Q;
                    rectF.round(rect);
                    rect.inset(-cm.M(f3), -cm.M(f3));
                    this.j0.setBounds(rect);
                    this.j0.setAlpha((int) (this.c0 * 255.0f));
                    this.j0.draw(canvas);
                } else {
                    int i5 = (int) rectF.left;
                    int i6 = (int) rectF.top;
                    int i7 = (int) rectF.right;
                    int i8 = (int) rectF.bottom;
                    Drawable drawable2 = this.h0;
                    drawable2.setBounds(i5, i6, i7, i8);
                    drawable2.setAlpha((int) (this.c0 * 255.0f));
                    drawable2.draw(canvas);
                }
                float f11 = this.H;
                if (f11 != 1.0f) {
                    float f12 = f11 + 0.10666667f;
                    this.H = f12;
                    if (f12 > 1.0f) {
                        this.H = 1.0f;
                    } else {
                        invalidate();
                    }
                }
                if (this.H != 1.0f) {
                    canvas.save();
                    rectF.inset(cm.M(f3), cm.M(f4));
                    canvas.clipRect(rectF);
                    if (this.w != null) {
                        textPaint.setAlpha((int) ((1.0f - this.H) * alpha2 * this.c0));
                        canvas.save();
                        canvas.translate((M9 - this.w.getWidth()) - cm.M(f2), (cm.M(15.0f) * (this.I ? -1 : 1) * this.H) + (centerY - (this.w.getHeight() / f4)));
                        this.w.draw(canvas);
                        canvas.restore();
                    }
                    if (this.x != null) {
                        textPaint.setAlpha((int) (alpha2 * this.c0 * this.H));
                        canvas.save();
                        canvas.translate((M9 - this.x.getWidth()) - cm.M(f2), nk4.z(1.0f, this.H, cm.M(15.0f) * (this.I ? 1 : -1), centerY - (this.x.getHeight() / f4)));
                        this.x.draw(canvas);
                        canvas.restore();
                    }
                    if (this.y != null) {
                        textPaint.setAlpha((int) (alpha2 * this.c0));
                        canvas.save();
                        le9.n(this.y.getHeight(), f4, centerY, (M9 - this.y.getWidth()) - cm.M(f2), canvas);
                        this.y.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                } else {
                    textPaint.setAlpha((int) (alpha2 * this.c0));
                    canvas.save();
                    canvas.translate((M9 - this.r.getWidth()) - cm.M(f2), nk4.z(1.0f, this.H, cm.M(15.0f), centerY - (this.r.getHeight() / 2.0f)));
                    this.r.draw(canvas);
                    canvas.restore();
                }
                paint2.setAlpha(alpha);
                textPaint.setAlpha(alpha2);
                canvas.restore();
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.T;
        if (j < 0 || j > 17) {
            j = 17;
        }
        boolean z2 = this.p0;
        if ((z2 && this.r != null && this.S < 1.0f) || ((!z2 || this.r == null) && this.S > 0.0f)) {
            this.T = currentTimeMillis;
            invalidate();
            if (!this.p0 || this.r == null) {
                float f13 = this.S - (j / 120.0f);
                this.S = f13;
                if (f13 < 0.0f) {
                    this.S = 0.0f;
                }
            } else {
                float f14 = (j / 120.0f) + this.S;
                this.S = f14;
                if (f14 > 1.0f) {
                    this.S = 1.0f;
                }
            }
        }
        boolean z3 = this.b0;
        float f15 = this.c0;
        if (z3) {
            if (f15 != 1.0f) {
                float f16 = (j / 120.0f) + f15;
                this.c0 = f16;
                if (f16 > 1.0f) {
                    this.c0 = 1.0f;
                }
                invalidate();
                return;
            }
            return;
        }
        if (f15 != 0.0f) {
            float f17 = f15 - (j / 120.0f);
            this.c0 = f17;
            if (f17 < 0.0f) {
                this.c0 = 0.0f;
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cm.M(this.V == 0 ? 132.0f : 240.0f), View.MeasureSpec.getSize(i2));
        this.O.reset();
        this.O.setLastPoint(0.0f, 0.0f);
        this.O.lineTo(cm.M(4.0f), -cm.M(4.0f));
        this.O.lineTo(-cm.M(4.0f), -cm.M(4.0f));
        this.O.close();
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x013f, code lost:
    
        r0 = r9.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0143, code lost:
    
        if (r0 < r10) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x014d, code lost:
    
        if (r0 > (cm.M(30.0f) + r10)) goto L79;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e0) {
            this.n = false;
            return false;
        }
        int action = motionEvent.getAction();
        bn9 bn9Var = this.t0;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f = y;
            this.o0 = y;
            float ceil = ((float) Math.ceil((getMeasuredHeight() - cm.M(54.0f)) * this.e)) + cm.M(12.0f);
            boolean z = this.k0;
            if (!z ? x >= cm.M(107.0f) : x <= cm.M(25.0f)) {
                float f = this.f;
                if (f >= ceil && f <= cm.M(30.0f) + ceil) {
                    if (this.V == 1 && !this.b0) {
                        if (z) {
                        }
                    }
                    this.h = this.f - ceil;
                    this.q0 = System.currentTimeMillis();
                    this.n = true;
                    this.p0 = false;
                    this.T = System.currentTimeMillis();
                    invalidate();
                    gn9 adapter = bn9Var.getAdapter();
                    c();
                    if (adapter instanceof jm9) {
                        ((jm9) adapter).K();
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
                if (Math.abs(motionEvent.getY() - this.o0) > this.f0) {
                    this.p0 = true;
                }
                if (this.p0) {
                    float y2 = motionEvent.getY();
                    float M = cm.M(12.0f) + this.h;
                    float measuredHeight = (getMeasuredHeight() - cm.M(42.0f)) + this.h;
                    if (y2 < M) {
                        y2 = M;
                    } else if (y2 > measuredHeight) {
                        y2 = measuredHeight;
                    }
                    float f2 = y2 - this.f;
                    this.f = y2;
                    float measuredHeight2 = (f2 / (getMeasuredHeight() - cm.M(54.0f))) + this.e;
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
        gn9 adapter2 = bn9Var.getAdapter();
        if (this.n && !this.p0 && System.currentTimeMillis() - this.q0 < 150 && (adapter2 instanceof jm9)) {
            ((jm9) adapter2).I();
        }
        this.p0 = false;
        this.n = false;
        this.T = System.currentTimeMillis();
        invalidate();
        if (adapter2 instanceof jm9) {
            ((jm9) adapter2).J(bn9Var);
        }
        c();
        return true;
        return true;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (this.s0 != f) {
            this.s0 = f;
            super.setAlpha(f * this.r0);
        }
    }

    public void setIsVisible(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            float f = z ? 1.0f : 0.0f;
            this.r0 = f;
            super.setAlpha(this.s0 * f);
        }
    }

    public void setProgress(float f) {
        this.e = f;
        invalidate();
    }

    public void setVisibilityAlpha(float f) {
        if (this.r0 != f) {
            this.r0 = f;
            super.setAlpha(this.s0 * f);
        }
    }

    @Override // c6c
    public final void updateColors() {
        int f;
        try {
            d();
            if (this.V != 0) {
                int u0 = j6c.u0(j6c.X5, this.t0.r2);
                this.d.setColor(u0);
                Drawable drawable = this.h0;
                if (drawable == null || (f = lq2.f(0.1f, u0, -1)) == this.n0) {
                    return;
                }
                this.n0 = f;
                drawable.setColorFilter(new PorterDuffColorFilter(f, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}

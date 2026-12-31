// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class rre extends FrameLayout implements tue {
    public static final /* synthetic */ int d0 = 0;
    public boolean H;
    public boolean I;
    public final wue J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public cn P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final kpa a;
    public Paint a0;
    public final kpa b;
    public boolean b0;
    public final xo c;
    public int c0;
    public final kpa d;
    public final d79 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public rre(int i, wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.J = wueVar;
        this.n = i;
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        bwe.W(kpaVar, z ? ave.d5 : ave.A6, wueVar);
        kpaVar.setTextSize(16);
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        kpaVar.setImportantForAccessibility(2);
        addView(kpaVar, g2i.c(-1.0f, -2));
        kpa kpaVar2 = new kpa(context);
        this.b = kpaVar2;
        bwe.W(kpaVar2, z ? ave.j5 : ave.s6, wueVar);
        kpaVar2.setTextSize(13);
        kpaVar2.setGravity(rf6.a0 ? 5 : 3);
        kpaVar2.setImportantForAccessibility(2);
        addView(kpaVar2, g2i.c(-1.0f, -2));
        xo xoVar = new xo(context, false, true, true);
        this.c = xoVar;
        bwe.U(xoVar, z ? ave.h5 : ave.C6, wueVar);
        xoVar.setPadding(0, pm.M(18.0f), 0, pm.M(18.0f));
        xoVar.setTextSize(pm.M(16.0f));
        xoVar.setGravity(rf6.a0 ? 3 : 5);
        xoVar.setImportantForAccessibility(2);
        xoVar.setTranslationY(pm.M(-2.0f));
        addView(xoVar);
        kpa kpaVar3 = new kpa(context);
        this.d = kpaVar3;
        Boolean bool = Boolean.FALSE;
        if (!kpaVar3.T) {
            kpaVar3.s0 = true;
            kpaVar3.u0 = bool;
            kpaVar3.m();
            kpaVar3.b();
        }
        kpaVar3.v0 = 18;
        kpaVar3.m();
        bwe.W(kpaVar3, z ? ave.h5 : ave.C6, wueVar);
        kpaVar3.setGravity(rf6.a0 ? 3 : 5);
        kpaVar3.setTextSize(16);
        kpaVar3.setImportantForAccessibility(2);
        kpaVar3.setVisibility(8);
        addView(kpaVar3);
        d79 d79Var = new d79(context);
        this.e = d79Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        d79Var.setScaleType(scaleType);
        bwe.s(d79Var, z ? ave.D5 : ave.g6, wueVar, PorterDuff.Mode.SRC_IN);
        addView(d79Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, wueVar);
            this.f = r3;
            int i2 = ave.G6;
            int i3 = ave.H6;
            int i4 = ave.X5;
            r3.d(i2, i3, i4, i4);
            addView(this.f, g2i.d(37, 20.0f, (rf6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        wh4 wh4Var = new wh4();
        wh4Var.f = ave.v0(null, ave.uk, false);
        wh4Var.n = false;
        spannableStringBuilder.setSpan(wh4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        kpa kpaVar = this.a;
        int intValue = kpaVar.getTag() instanceof Integer ? ((Integer) kpaVar.getTag()).intValue() : ave.A6;
        wue wueVar = this.J;
        int u0 = ave.u0(intValue, wueVar);
        if (intValue != ave.d5 && intValue != ave.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            kpaVar.setTextColor(u0);
        }
        if (this.S) {
            d79 d79Var = this.e;
            if (d79Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) d79Var.getTag()).intValue();
                int u02 = ave.u0(intValue2, wueVar);
                if (intValue2 != ave.D5 && intValue2 != ave.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || d79Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    d79Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(ave.u0(ave.s6, wueVar)));
        int i = ave.C6;
        this.c.setTextColor(e(ave.u0(i, wueVar)));
        this.d.setTextColor(e(ave.u0(i, wueVar)));
    }

    public final int c(boolean z) {
        return this.W ? z ? 52 : 58 : z ? 65 : 71;
    }

    public final boolean d() {
        Switch r0 = this.f;
        return r0 != null && r0.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f;
        if (this.M || this.O != 0.0f) {
            if (this.a0 == null) {
                Paint paint = new Paint(1);
                this.a0 = paint;
                paint.setColor(ave.u0(ave.I5, this.J));
            }
            boolean z = this.b0;
            float f2 = this.N;
            if (z) {
                f = f2 + 0.016f;
                this.N = f;
                if (f > 1.0f) {
                    this.N = 1.0f;
                    this.b0 = false;
                    f = 1.0f;
                }
            } else {
                f = f2 - 0.016f;
                this.N = f;
                if (f < 0.0f) {
                    this.N = 0.0f;
                    this.b0 = true;
                    f = 0.0f;
                }
            }
            int i = this.c0;
            if (i > 0) {
                this.c0 = i - 15;
            } else {
                boolean z2 = this.M;
                float f3 = this.O;
                if (z2) {
                    if (f3 != 1.0f) {
                        float f4 = f3 + 0.10666667f;
                        this.O = f4;
                        if (f4 > 1.0f) {
                            this.O = 1.0f;
                        }
                    }
                } else if (f3 != 0.0f) {
                    float f5 = f3 - 0.10666667f;
                    this.O = f5;
                    if (f5 < 0.0f) {
                        this.O = 0.0f;
                    }
                }
            }
            this.a0.setAlpha((int) (((f * 0.4f) + 0.6f) * this.O * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = pm.P;
            rectF.set((getMeasuredWidth() - pm.M(21.0f)) - pm.M(this.L), measuredHeight - pm.M(3.0f), getMeasuredWidth() - pm.M(21.0f), pm.M(3.0f) + measuredHeight);
            if (rf6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), this.a0);
            invalidate();
        }
        float f6 = 1.0f - this.O;
        cn cnVar = this.P;
        this.c.setAlpha(f6 * (cnVar == null ? 1.0f : 1.0f - cnVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.O;
        cn cnVar2 = this.P;
        this.d.setAlpha(f7 * (cnVar2 == null ? 1.0f : 1.0f - cnVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        cn cnVar3 = this.P;
        if (cnVar3 != null) {
            cnVar3.setBounds((getWidth() - this.P.s) - pm.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - pm.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        d79 d79Var = this.e;
        d79Var.setVisibility(0);
        d79Var.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        d79Var.setTranslationX(pm.M(rf6.a0 ? 0.0f : -3.0f));
        d79Var.setImageResource(i3);
        this.S = false;
        d79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        wue wueVar = this.J;
        boolean a = wueVar != null ? wueVar.a() : ave.I.o();
        t87 t87Var = new t87((byte) 1);
        t87Var.b(i, i2);
        t87Var.b = a;
        d79Var.setBackground(t87Var);
    }

    public final void g(int i, int i2) {
        wue wueVar = this.J;
        int u0 = ave.u0(i2, wueVar);
        kpa kpaVar = this.a;
        kpaVar.setTextColor(u0);
        kpaVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(ave.u0(i, wueVar), PorterDuff.Mode.SRC_IN);
            d79 d79Var = this.e;
            d79Var.setColorFilter(porterDuffColorFilter);
            d79Var.setTag(Integer.valueOf(i));
            this.S = true;
        }
        a();
    }

    public Switch getCheckBox() {
        return this.f;
    }

    public int getDefaultImageLeft() {
        return this.W ? 16 : 21;
    }

    public d79 getImageView() {
        return this.e;
    }

    public kpa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public xo getValueTextView() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(int i, boolean z, boolean z2) {
        this.M = z;
        this.L = i;
        if (!z2) {
            this.O = z ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void i(boolean z, boolean z2) {
        super.setEnabled(z);
        Switch r5 = this.f;
        if (r5 != null) {
            r5.setEnabled(z);
        }
        this.a.animate().alpha(z ? 1.0f : 0.5f).start();
        this.b.animate().alpha(z ? 1.0f : 0.5f).start();
        this.c.animate().alpha(z ? 1.0f : 0.5f).start();
        this.d.animate().alpha(z ? 1.0f : 0.5f).start();
    }

    public final void j(int i) {
        kpa kpaVar = this.a;
        if (i <= 0) {
            kpaVar.i(null);
            return;
        }
        kpaVar.i(new sd(i, this.J, getContext(), false));
        kpaVar.setDrawablePadding(pm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        this.e.setVisibility(8);
        xoVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(str, false);
        kpaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i3 = ave.G6;
            int i4 = ave.H6;
            int i5 = ave.X5;
            r11.d(i3, i4, i5, i5);
            addView(this.f, g2i.d(37, 20.0f, (rf6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(str, false);
        kpaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        d79 d79Var = this.e;
        d79Var.setVisibility(0);
        d79Var.setPadding(0, pm.M(7.0f), 0, 0);
        d79Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        d79 d79Var = this.e;
        d79Var.setImageResource(i);
        d79Var.setVisibility(0);
        xoVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        d79Var.setPadding(0, pm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            wue wueVar = this.J;
            Paint c = wueVar != null ? wueVar.c("paintDivider") : null;
            if (c == null) {
                c = ave.h0;
            }
            Paint paint = c;
            int M = pm.M(this.e.getVisibility() == 0 ? this.H ? 72 : this.s : this.n);
            float f = rf6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!rf6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        kpa kpaVar = this.a;
        CharSequence text = kpaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        xo xoVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = xoVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(kpaVar.getText());
            if (!TextUtils.isEmpty(xoVar.getText())) {
                sb.append('\n');
                sb.append(xoVar.getText());
            }
            accessibilityNodeInfo.setContentDescription(sb);
        } else if (!TextUtils.isEmpty(text)) {
            accessibilityNodeInfo.setText(text);
        }
        accessibilityNodeInfo.addAction(16);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        kpa kpaVar = this.d;
        int textHeight = kpaVar.getTextHeight();
        xo xoVar = this.c;
        int max = ((i5 - Math.max(textHeight, xoVar.getTextHeight())) / 2) + 1;
        int M2 = rf6.a0 ? pm.M(this.n - 6) : (i6 - xoVar.getMeasuredWidth()) - pm.M(this.n - 6);
        if (this.I && !rf6.a0) {
            M2 = (i6 - xoVar.getMeasuredWidth()) - pm.M(this.n);
        }
        xoVar.layout(M2, max, xoVar.getMeasuredWidth() + M2, xoVar.getMeasuredHeight() + max);
        int M3 = rf6.a0 ? pm.M(this.n - 6) : (i6 - kpaVar.getMeasuredWidth()) - pm.M(this.n - 6);
        kpaVar.layout(M3, max, kpaVar.getMeasuredWidth() + M3, kpaVar.getMeasuredHeight() + max);
        boolean z2 = rf6.a0;
        d79 d79Var = this.e;
        kpa kpaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - kpaVar2.getMeasuredWidth()) - pm.M(d79Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = pm.M(d79Var.getVisibility() == 0 ? this.s : this.n);
        }
        kpa kpaVar3 = this.b;
        if (kpaVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = pm.M(1.0f) + qp8.E(f, (i5 - kpaVar2.getTextHeight()) - kpaVar3.getTextHeight(), 2);
            kpaVar2.layout(M, M4, kpaVar2.getMeasuredWidth() + M, kpaVar2.getMeasuredHeight() + M4);
            int M5 = pm.M(f) + kpaVar2.getTextHeight() + M4;
            kpaVar3.layout(M, M5, kpaVar3.getMeasuredWidth() + M, kpaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = pm.M(1.0f) + ((i5 - kpaVar2.getTextHeight()) / 2);
            kpaVar2.layout(M, M6, kpaVar2.getMeasuredWidth() + M, kpaVar2.getMeasuredHeight() + M6);
        }
        if (d79Var.getVisibility() == 0) {
            int M7 = pm.M(1.0f) + ((((i5 - d79Var.getMeasuredHeight()) / 2) + pm.M(this.x > 50 ? 0.0f : 2.0f)) - d79Var.getPaddingTop());
            int M8 = !rf6.a0 ? pm.M(this.y) : (i6 - d79Var.getMeasuredWidth()) - pm.M(this.y);
            d79Var.layout(M8, M7, d79Var.getMeasuredWidth() + M8, d79Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = pm.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = pm.M(this.w ? this.n - 6 : 23.0f);
            if (!rf6.a0) {
                M10 = (i6 - imageView.getMeasuredWidth()) - M10;
            }
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = rf6.a0 ? pm.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - pm.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = pm.M(this.x);
        int i3 = this.Q;
        xo xoVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.V) != null) {
            xoVar.c(TextUtils.ellipsize(charSequence, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        kpa kpaVar = this.b;
        kpa kpaVar2 = this.d;
        kpa kpaVar3 = this.a;
        if (z) {
            kpaVar3.measure(qp8.g(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            kpaVar.measure(qp8.g(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            xoVar.measure(View.MeasureSpec.makeMeasureSpec((size - pm.M(this.n + 103)) - kpaVar3.getTextWidth(), rf6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            kpaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - pm.M(this.n + 103)) - kpaVar3.getTextWidth(), rf6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        } else {
            xoVar.measure(View.MeasureSpec.makeMeasureSpec(size - pm.M(b), rf6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            kpaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - pm.M(this.n), rf6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(xoVar.getVisibility() == 0 ? xoVar.d() : 0, kpaVar2.getVisibility() == 0 ? kpaVar2.getTextWidth() : 0);
            kpaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - pm.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
            kpaVar.measure(View.MeasureSpec.makeMeasureSpec((size - pm.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        }
        d79 d79Var = this.e;
        if (d79Var.getVisibility() == 0) {
            d79Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(pm.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        d79 d79Var = this.e;
        d79Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof a79) {
            d79Var.setAnimation((a79) drawable);
        } else {
            d79Var.setImageDrawable(drawable);
        }
        d79Var.setVisibility(0);
        xoVar.setVisibility(8);
        this.h.setVisibility(8);
        d79Var.setPadding(0, pm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = charSequence2;
        xo xoVar = this.c;
        xoVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        xoVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(str, false);
        kpaVar.i(null);
        this.V = str2;
        xo xoVar = this.c;
        xoVar.c(TextUtils.ellipsize(str2, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        xoVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void s(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        u(charSequence, charSequence2, false, i, z);
    }

    public void setChecked(boolean z) {
        this.f.c(z, true);
    }

    public void setCompactLayout(boolean z) {
        this.W = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        i(z, true);
    }

    public void setImageLeft(int i) {
        this.y = i;
    }

    public void setNeedDivider(boolean z) {
        if (this.r != z) {
            this.r = z;
            setWillNotDraw(!z);
            invalidate();
        }
    }

    public void setOffsetFromImage(int i) {
        this.s = i;
    }

    public void setPrioritizeTitleOverValue(boolean z) {
        if (this.I != z) {
            this.I = z;
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        kpa kpaVar = this.b;
        if (isEmpty) {
            kpaVar.setVisibility(8);
        } else {
            kpaVar.setVisibility(0);
            kpaVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.R = false;
        this.a.setTextColor(i);
    }

    public void setValueImageAlignedToValue(boolean z) {
        if (this.w != z) {
            this.w = z;
            requestLayout();
        }
    }

    public void setValueSticker(String str) {
        if (this.P == null) {
            cn cnVar = new cn(pm.M(30.0f), this);
            this.P = cnVar;
            if (this.K) {
                cnVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new pm8(imageReceiver, (byte) 1));
        imageReceiver.c0(str, "30_30", null, null, 0L);
        this.P.g(new vj5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = charSequence2;
        xo xoVar = this.c;
        xoVar.c(charSequence2, false, true);
        d79 d79Var = this.e;
        d79Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof a79) {
            d79Var.setAnimation((a79) drawable);
        } else {
            d79Var.setImageDrawable(drawable);
        }
        d79Var.setVisibility(0);
        xoVar.setVisibility(0);
        this.h.setVisibility(8);
        d79Var.setPadding(0, pm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        d79 d79Var = this.e;
        d79Var.setVisibility(0);
        xo xoVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, pm.q.x - ((wj5.h(charSequence, kpaVar.getTextPaint()) + pm.M(this.s)) + pm.M(16.0f)));
            this.V = charSequence2;
            xoVar.c(TextUtils.ellipsize(charSequence2, xoVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            xoVar.c("", z, true);
        }
        xoVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        d79Var.setTranslationX(0.0f);
        d79Var.setTranslationY(0.0f);
        d79Var.setPadding(0, pm.M(7.0f), 0, 0);
        d79Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    @Override // tue
    public final void updateColors() {
        wue wueVar = this.J;
        if (this.R || this.S) {
            try {
                a();
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        try {
            int u0 = ave.u0(ave.s6, wueVar);
            int u02 = ave.u0(ave.C6, wueVar);
            int e2 = e(u0);
            int e3 = e(u02);
            if (e2 == u0 && e3 == u02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            qe4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kpa kpaVar = this.a;
        kpaVar.l(charSequence, false);
        kpaVar.i(null);
        this.V = null;
        xo xoVar = this.c;
        xoVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        xoVar.setVisibility(8);
        this.d.setVisibility(8);
        d79 d79Var = this.e;
        d79Var.setVisibility(8);
        d79Var.setPadding(0, pm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cn cnVar = this.P;
        if (cnVar != null) {
            cnVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        xo xoVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, xoVar.getPaint(), pm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        xoVar.c(ellipsize, z, true);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.P == null) {
            cn cnVar = new cn(pm.M(30.0f), this);
            this.P = cnVar;
            if (this.K) {
                cnVar.a();
            }
        }
        this.P.h(document, 1, true);
        invalidate();
    }

    public rre(Context context, wue wueVar) {
        this(20, wueVar, context, false, false);
    }

    public rre(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public rre(Context context) {
        this(20, null, context, false, false);
    }
}

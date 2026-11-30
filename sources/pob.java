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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class pob extends FrameLayout implements qrb {
    public static final /* synthetic */ int W = 0;
    public boolean E;
    public final trb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public ul L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public PorterDuffColorFilter Q;
    public CharSequence R;
    public boolean S;
    public Paint T;
    public boolean U;
    public int V;
    public final xpa a;
    public final xpa b;
    public final in c;
    public final xpa d;
    public final s59 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public pob(int i, trb trbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.w = (byte) 50;
        this.x = 21;
        this.F = trbVar;
        this.n = i;
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        vsb.W(xpaVar, z ? xrb.j5 : xrb.G6, trbVar);
        xpaVar.setTextSize(16);
        xpaVar.setGravity(xd6.a0 ? 5 : 3);
        xpaVar.setImportantForAccessibility(2);
        addView(xpaVar, rwe.c(-1.0f, -2));
        xpa xpaVar2 = new xpa(context);
        this.b = xpaVar2;
        vsb.W(xpaVar2, z ? xrb.p5 : xrb.y6, trbVar);
        xpaVar2.setTextSize(13);
        xpaVar2.setGravity(xd6.a0 ? 5 : 3);
        xpaVar2.setImportantForAccessibility(2);
        addView(xpaVar2, rwe.c(-1.0f, -2));
        in inVar = new in(context, false, true, true);
        this.c = inVar;
        vsb.U(inVar, z ? xrb.n5 : xrb.I6, trbVar);
        inVar.setPadding(0, hl.M(18.0f), 0, hl.M(18.0f));
        inVar.setTextSize(hl.M(16.0f));
        inVar.setGravity(xd6.a0 ? 3 : 5);
        inVar.setImportantForAccessibility(2);
        inVar.setTranslationY(hl.M(-2.0f));
        addView(inVar);
        xpa xpaVar3 = new xpa(context);
        this.d = xpaVar3;
        Boolean bool = Boolean.FALSE;
        if (!xpaVar3.Q) {
            xpaVar3.o0 = true;
            xpaVar3.q0 = bool;
            xpaVar3.m();
            xpaVar3.b();
        }
        xpaVar3.r0 = 18;
        xpaVar3.m();
        vsb.W(xpaVar3, z ? xrb.n5 : xrb.I6, trbVar);
        xpaVar3.setGravity(xd6.a0 ? 3 : 5);
        xpaVar3.setTextSize(16);
        xpaVar3.setImportantForAccessibility(2);
        xpaVar3.setVisibility(8);
        addView(xpaVar3);
        s59 s59Var = new s59(context);
        this.e = s59Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        s59Var.setScaleType(scaleType);
        vsb.s(s59Var, z ? xrb.J5 : xrb.m6, trbVar, PorterDuff.Mode.SRC_IN);
        addView(s59Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, trbVar);
            this.f = r3;
            int i2 = xrb.M6;
            int i3 = xrb.N6;
            int i4 = xrb.d6;
            r3.d(i2, i3, i4, i4);
            addView(this.f, rwe.d(37, 20.0f, (xd6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        og4 og4Var = new og4();
        og4Var.f = xrb.w0(null, xrb.Ck, false);
        og4Var.n = false;
        spannableStringBuilder.setSpan(og4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        xpa xpaVar = this.a;
        int intValue = xpaVar.getTag() instanceof Integer ? ((Integer) xpaVar.getTag()).intValue() : xrb.G6;
        trb trbVar = this.F;
        int v0 = xrb.v0(intValue, trbVar);
        if (intValue != xrb.j5 && intValue != xrb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            xpaVar.setTextColor(v0);
        }
        if (this.O) {
            s59 s59Var = this.e;
            if (s59Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) s59Var.getTag()).intValue();
                int v02 = xrb.v0(intValue2, trbVar);
                if (intValue2 != xrb.J5 && intValue2 != xrb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || s59Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    s59Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(xrb.v0(xrb.y6, trbVar)));
        int i = xrb.I6;
        this.c.setTextColor(e(xrb.v0(i, trbVar)));
        this.d.setTextColor(e(xrb.v0(i, trbVar)));
    }

    public final int c(boolean z) {
        return this.S ? z ? 52 : 58 : z ? 65 : 71;
    }

    public final boolean d() {
        Switch r0 = this.f;
        return r0 != null && r0.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f;
        if (this.I || this.K != 0.0f) {
            if (this.T == null) {
                Paint paint = new Paint(1);
                this.T = paint;
                paint.setColor(xrb.v0(xrb.O5, this.F));
            }
            boolean z = this.U;
            float f2 = this.J;
            if (z) {
                f = f2 + 0.016f;
                this.J = f;
                if (f > 1.0f) {
                    this.J = 1.0f;
                    this.U = false;
                    f = 1.0f;
                }
            } else {
                f = f2 - 0.016f;
                this.J = f;
                if (f < 0.0f) {
                    this.J = 0.0f;
                    this.U = true;
                    f = 0.0f;
                }
            }
            int i = this.V;
            if (i > 0) {
                this.V = i - 15;
            } else {
                boolean z2 = this.I;
                float f3 = this.K;
                if (z2) {
                    if (f3 != 1.0f) {
                        float f4 = f3 + 0.10666667f;
                        this.K = f4;
                        if (f4 > 1.0f) {
                            this.K = 1.0f;
                        }
                    }
                } else if (f3 != 0.0f) {
                    float f5 = f3 - 0.10666667f;
                    this.K = f5;
                    if (f5 < 0.0f) {
                        this.K = 0.0f;
                    }
                }
            }
            this.T.setAlpha((int) (((f * 0.4f) + 0.6f) * this.K * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = hl.P;
            rectF.set((getMeasuredWidth() - hl.M(21.0f)) - hl.M(this.H), measuredHeight - hl.M(3.0f), getMeasuredWidth() - hl.M(21.0f), hl.M(3.0f) + measuredHeight);
            if (xd6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, hl.M(3.0f), hl.M(3.0f), this.T);
            invalidate();
        }
        float f6 = 1.0f - this.K;
        ul ulVar = this.L;
        this.c.setAlpha(f6 * (ulVar == null ? 1.0f : 1.0f - ulVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.K;
        ul ulVar2 = this.L;
        this.d.setAlpha(f7 * (ulVar2 == null ? 1.0f : 1.0f - ulVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        ul ulVar3 = this.L;
        if (ulVar3 != null) {
            ulVar3.setBounds((getWidth() - this.L.s) - hl.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - hl.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        s59 s59Var = this.e;
        s59Var.setVisibility(0);
        s59Var.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(2.0f));
        s59Var.setTranslationX(hl.M(xd6.a0 ? 0.0f : -3.0f));
        s59Var.setImageResource(i3);
        this.O = false;
        s59Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        trb trbVar = this.F;
        boolean a = trbVar != null ? trbVar.a() : xrb.I.o();
        w77 w77Var = new w77((byte) 1);
        w77Var.b(i, i2);
        w77Var.b = a;
        s59Var.setBackground(w77Var);
    }

    public final void g(int i, int i2) {
        trb trbVar = this.F;
        int v0 = xrb.v0(i2, trbVar);
        xpa xpaVar = this.a;
        xpaVar.setTextColor(v0);
        xpaVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(xrb.v0(i, trbVar), PorterDuff.Mode.SRC_IN);
            s59 s59Var = this.e;
            s59Var.setColorFilter(porterDuffColorFilter);
            s59Var.setTag(Integer.valueOf(i));
            this.O = true;
        }
        a();
    }

    public Switch getCheckBox() {
        return this.f;
    }

    public int getDefaultImageLeft() {
        return this.S ? 16 : 21;
    }

    public s59 getImageView() {
        return this.e;
    }

    public xpa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public in getValueTextView() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(int i, boolean z, boolean z2) {
        this.I = z;
        this.H = i;
        if (!z2) {
            this.K = z ? 1.0f : 0.0f;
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
        xpa xpaVar = this.a;
        if (i <= 0) {
            xpaVar.i(null);
            return;
        }
        xpaVar.i(new hc(i, this.F, getContext(), false));
        xpaVar.setDrawablePadding(hl.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        xpa xpaVar = this.a;
        xpaVar.l(charSequence, false);
        xpaVar.i(null);
        this.R = null;
        in inVar = this.c;
        inVar.c(null, false, true);
        this.e.setVisibility(8);
        inVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        xpa xpaVar = this.a;
        xpaVar.l(charSequence, false);
        xpaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        xpa xpaVar = this.a;
        xpaVar.l(str, false);
        xpaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i3 = xrb.M6;
            int i4 = xrb.N6;
            int i5 = xrb.d6;
            r11.d(i3, i4, i5, i5);
            addView(this.f, rwe.d(37, 20.0f, (xd6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        xpa xpaVar = this.a;
        xpaVar.l(str, false);
        xpaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        s59 s59Var = this.e;
        s59Var.setVisibility(0);
        s59Var.setPadding(0, hl.M(7.0f), 0, 0);
        s59Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        xpa xpaVar = this.a;
        xpaVar.l(charSequence, false);
        xpaVar.i(null);
        this.R = null;
        in inVar = this.c;
        inVar.c(null, false, true);
        s59 s59Var = this.e;
        s59Var.setImageResource(i);
        s59Var.setVisibility(0);
        inVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        s59Var.setPadding(0, hl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            trb trbVar = this.F;
            Paint d = trbVar != null ? trbVar.d("paintDivider") : null;
            if (d == null) {
                d = xrb.j0;
            }
            Paint paint = d;
            int M = hl.M(this.e.getVisibility() == 0 ? this.y ? 72 : this.s : this.n);
            float f = xd6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!xd6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        xpa xpaVar = this.a;
        CharSequence text = xpaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        in inVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = inVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(xpaVar.getText());
            if (!TextUtils.isEmpty(inVar.getText())) {
                sb.append('\n');
                sb.append(inVar.getText());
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
        xpa xpaVar = this.d;
        int textHeight = xpaVar.getTextHeight();
        in inVar = this.c;
        int max = ((i5 - Math.max(textHeight, inVar.getTextHeight())) / 2) + 1;
        int M2 = xd6.a0 ? hl.M(this.n - 6) : (i6 - inVar.getMeasuredWidth()) - hl.M(this.n - 6);
        if (this.E && !xd6.a0) {
            M2 = (i6 - inVar.getMeasuredWidth()) - hl.M(this.n);
        }
        inVar.layout(M2, max, inVar.getMeasuredWidth() + M2, inVar.getMeasuredHeight() + max);
        int M3 = xd6.a0 ? hl.M(this.n - 6) : (i6 - xpaVar.getMeasuredWidth()) - hl.M(this.n - 6);
        xpaVar.layout(M3, max, xpaVar.getMeasuredWidth() + M3, xpaVar.getMeasuredHeight() + max);
        boolean z2 = xd6.a0;
        s59 s59Var = this.e;
        xpa xpaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - xpaVar2.getMeasuredWidth()) - hl.M(s59Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = hl.M(s59Var.getVisibility() == 0 ? this.s : this.n);
        }
        xpa xpaVar3 = this.b;
        if (xpaVar3.getVisibility() == 0) {
            float f = this.w > 50 ? 4 : 2;
            int M4 = hl.M(1.0f) + tn8.D(f, (i5 - xpaVar2.getTextHeight()) - xpaVar3.getTextHeight(), 2);
            xpaVar2.layout(M, M4, xpaVar2.getMeasuredWidth() + M, xpaVar2.getMeasuredHeight() + M4);
            int M5 = hl.M(f) + xpaVar2.getTextHeight() + M4;
            xpaVar3.layout(M, M5, xpaVar3.getMeasuredWidth() + M, xpaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = hl.M(1.0f) + ((i5 - xpaVar2.getTextHeight()) / 2);
            xpaVar2.layout(M, M6, xpaVar2.getMeasuredWidth() + M, xpaVar2.getMeasuredHeight() + M6);
        }
        if (s59Var.getVisibility() == 0) {
            int M7 = hl.M(1.0f) + ((((i5 - s59Var.getMeasuredHeight()) / 2) + hl.M(this.w > 50 ? 0.0f : 2.0f)) - s59Var.getPaddingTop());
            int M8 = !xd6.a0 ? hl.M(this.x) : (i6 - s59Var.getMeasuredWidth()) - hl.M(this.x);
            s59Var.layout(M8, M7, s59Var.getMeasuredWidth() + M8, s59Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = hl.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = xd6.a0 ? hl.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - hl.M(23.0f);
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = xd6.a0 ? hl.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - hl.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = hl.M(this.w);
        int i3 = this.M;
        in inVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.R) != null) {
            inVar.c(TextUtils.ellipsize(charSequence, inVar.getPaint(), hl.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        xpa xpaVar = this.b;
        xpa xpaVar2 = this.d;
        xpa xpaVar3 = this.a;
        if (z) {
            xpaVar3.measure(tn8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
            xpaVar.measure(tn8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
            inVar.measure(View.MeasureSpec.makeMeasureSpec((size - hl.M(this.n + 103)) - xpaVar3.getTextWidth(), xd6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
            xpaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - hl.M(this.n + 103)) - xpaVar3.getTextWidth(), xd6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        } else {
            inVar.measure(View.MeasureSpec.makeMeasureSpec(size - hl.M(b), xd6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
            xpaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - hl.M(this.n), xd6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(inVar.d(), xpaVar2.getTextWidth());
            xpaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - hl.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
            xpaVar.measure(View.MeasureSpec.makeMeasureSpec((size - hl.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        }
        s59 s59Var = this.e;
        if (s59Var.getVisibility() == 0) {
            s59Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(hl.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        xpa xpaVar = this.a;
        xpaVar.l(charSequence, false);
        xpaVar.i(null);
        this.R = null;
        in inVar = this.c;
        inVar.c(null, false, true);
        s59 s59Var = this.e;
        s59Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof p59) {
            s59Var.setAnimation((p59) drawable);
        } else {
            s59Var.setImageDrawable(drawable);
        }
        s59Var.setVisibility(0);
        inVar.setVisibility(8);
        this.h.setVisibility(8);
        s59Var.setPadding(0, hl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        xpa xpaVar = this.a;
        xpaVar.l(charSequence, false);
        xpaVar.i(null);
        this.R = charSequence2;
        in inVar = this.c;
        inVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, inVar.getPaint(), hl.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        inVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        xpa xpaVar = this.a;
        xpaVar.l(str, false);
        xpaVar.i(null);
        this.R = str2;
        in inVar = this.c;
        inVar.c(TextUtils.ellipsize(str2, inVar.getPaint(), hl.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        inVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    public final void s(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        u(charSequence, charSequence2, false, i, z);
    }

    public void setChecked(boolean z) {
        this.f.c(z, true);
    }

    public void setCompactLayout(boolean z) {
        this.S = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        i(z, true);
    }

    public void setImageLeft(int i) {
        this.x = i;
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
        if (this.E != z) {
            this.E = z;
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        xpa xpaVar = this.b;
        if (isEmpty) {
            xpaVar.setVisibility(8);
        } else {
            xpaVar.setVisibility(0);
            xpaVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            ul ulVar = new ul(hl.M(30.0f), this);
            this.L = ulVar;
            if (this.G) {
                ulVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new qk8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new mi5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        xpa xpaVar = this.a;
        xpaVar.l(charSequence, false);
        xpaVar.i(null);
        this.R = charSequence2;
        in inVar = this.c;
        inVar.c(charSequence2, false, true);
        s59 s59Var = this.e;
        s59Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof p59) {
            s59Var.setAnimation((p59) drawable);
        } else {
            s59Var.setImageDrawable(drawable);
        }
        s59Var.setVisibility(0);
        inVar.setVisibility(0);
        this.h.setVisibility(8);
        s59Var.setPadding(0, hl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        xpa xpaVar = this.a;
        xpaVar.l(charSequence, false);
        xpaVar.i(null);
        s59 s59Var = this.e;
        s59Var.setVisibility(0);
        in inVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, hl.q.x - ((ni5.h(charSequence, xpaVar.getTextPaint()) + hl.M(this.s)) + hl.M(16.0f)));
            this.R = charSequence2;
            inVar.c(TextUtils.ellipsize(charSequence2, inVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            inVar.c("", z, true);
        }
        inVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        s59Var.setTranslationX(0.0f);
        s59Var.setTranslationY(0.0f);
        s59Var.setPadding(0, hl.M(7.0f), 0, 0);
        s59Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    @Override // qrb
    public final void updateColors() {
        trb trbVar = this.F;
        if (this.N || this.O) {
            try {
                a();
                return;
            } catch (Exception e) {
                ed4.g(e, true);
                return;
            }
        }
        try {
            int v0 = xrb.v0(xrb.y6, trbVar);
            int v02 = xrb.v0(xrb.I6, trbVar);
            int e2 = e(v0);
            int e3 = e(v02);
            if (e2 == v0 && e3 == v02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            ed4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        xpa xpaVar = this.a;
        xpaVar.l(charSequence, false);
        xpaVar.i(null);
        this.R = null;
        in inVar = this.c;
        inVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        inVar.setVisibility(8);
        this.d.setVisibility(8);
        s59 s59Var = this.e;
        s59Var.setVisibility(8);
        s59Var.setPadding(0, hl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        ul ulVar = this.L;
        if (ulVar != null) {
            ulVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        in inVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, inVar.getPaint(), hl.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        inVar.c(ellipsize, z, true);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            ul ulVar = new ul(hl.M(30.0f), this);
            this.L = ulVar;
            if (this.G) {
                ulVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public pob(Context context, trb trbVar) {
        this(20, trbVar, context, false, false);
    }

    public pob(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public pob(Context context) {
        this(20, null, context, false, false);
    }
}

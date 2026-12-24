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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class c5c extends FrameLayout implements e8c {
    public static final /* synthetic */ int d0 = 0;
    public boolean H;
    public boolean I;
    public final h8c J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public pn P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final p5b a;
    public Paint a0;
    public final p5b b;
    public boolean b0;
    public final kp c;
    public int c0;
    public final p5b d;
    public final yj9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public c5c(int i, h8c h8cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.J = h8cVar;
        this.n = i;
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        n9c.W(p5bVar, z ? l8c.d5 : l8c.A6, h8cVar);
        p5bVar.setTextSize(16);
        p5bVar.setGravity(xo6.a0 ? 5 : 3);
        p5bVar.setImportantForAccessibility(2);
        addView(p5bVar, mgf.c(-1.0f, -2));
        p5b p5bVar2 = new p5b(context);
        this.b = p5bVar2;
        n9c.W(p5bVar2, z ? l8c.j5 : l8c.s6, h8cVar);
        p5bVar2.setTextSize(13);
        p5bVar2.setGravity(xo6.a0 ? 5 : 3);
        p5bVar2.setImportantForAccessibility(2);
        addView(p5bVar2, mgf.c(-1.0f, -2));
        kp kpVar = new kp(context, false, true, true);
        this.c = kpVar;
        n9c.U(kpVar, z ? l8c.h5 : l8c.C6, h8cVar);
        kpVar.setPadding(0, cn.M(18.0f), 0, cn.M(18.0f));
        kpVar.setTextSize(cn.M(16.0f));
        kpVar.setGravity(xo6.a0 ? 3 : 5);
        kpVar.setImportantForAccessibility(2);
        kpVar.setTranslationY(cn.M(-2.0f));
        addView(kpVar);
        p5b p5bVar3 = new p5b(context);
        this.d = p5bVar3;
        Boolean bool = Boolean.FALSE;
        if (!p5bVar3.T) {
            p5bVar3.s0 = true;
            p5bVar3.u0 = bool;
            p5bVar3.m();
            p5bVar3.b();
        }
        p5bVar3.v0 = 18;
        p5bVar3.m();
        n9c.W(p5bVar3, z ? l8c.h5 : l8c.C6, h8cVar);
        p5bVar3.setGravity(xo6.a0 ? 3 : 5);
        p5bVar3.setTextSize(16);
        p5bVar3.setImportantForAccessibility(2);
        p5bVar3.setVisibility(8);
        addView(p5bVar3);
        yj9 yj9Var = new yj9(context);
        this.e = yj9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        yj9Var.setScaleType(scaleType);
        n9c.s(yj9Var, z ? l8c.D5 : l8c.g6, h8cVar, PorterDuff.Mode.SRC_IN);
        addView(yj9Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, h8cVar);
            this.f = r3;
            int i2 = l8c.G6;
            int i3 = l8c.H6;
            int i4 = l8c.X5;
            r3.d(i2, i3, i4, i4);
            addView(this.f, mgf.d(37, 20.0f, (xo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        eo4 eo4Var = new eo4();
        eo4Var.f = l8c.v0(null, l8c.uk, false);
        eo4Var.n = false;
        spannableStringBuilder.setSpan(eo4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        p5b p5bVar = this.a;
        int intValue = p5bVar.getTag() instanceof Integer ? ((Integer) p5bVar.getTag()).intValue() : l8c.A6;
        h8c h8cVar = this.J;
        int u0 = l8c.u0(intValue, h8cVar);
        if (intValue != l8c.d5 && intValue != l8c.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            p5bVar.setTextColor(u0);
        }
        if (this.S) {
            yj9 yj9Var = this.e;
            if (yj9Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) yj9Var.getTag()).intValue();
                int u02 = l8c.u0(intValue2, h8cVar);
                if (intValue2 != l8c.D5 && intValue2 != l8c.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || yj9Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    yj9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(l8c.u0(l8c.s6, h8cVar)));
        int i = l8c.C6;
        this.c.setTextColor(e(l8c.u0(i, h8cVar)));
        this.d.setTextColor(e(l8c.u0(i, h8cVar)));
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
                paint.setColor(l8c.u0(l8c.I5, this.J));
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
            RectF rectF = cn.P;
            rectF.set((getMeasuredWidth() - cn.M(21.0f)) - cn.M(this.L), measuredHeight - cn.M(3.0f), getMeasuredWidth() - cn.M(21.0f), cn.M(3.0f) + measuredHeight);
            if (xo6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), this.a0);
            invalidate();
        }
        float f6 = 1.0f - this.O;
        pn pnVar = this.P;
        this.c.setAlpha(f6 * (pnVar == null ? 1.0f : 1.0f - pnVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.O;
        pn pnVar2 = this.P;
        this.d.setAlpha(f7 * (pnVar2 == null ? 1.0f : 1.0f - pnVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        pn pnVar3 = this.P;
        if (pnVar3 != null) {
            pnVar3.setBounds((getWidth() - this.P.s) - cn.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - cn.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        yj9 yj9Var = this.e;
        yj9Var.setVisibility(0);
        yj9Var.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        yj9Var.setTranslationX(cn.M(xo6.a0 ? 0.0f : -3.0f));
        yj9Var.setImageResource(i3);
        this.S = false;
        yj9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        h8c h8cVar = this.J;
        boolean a = h8cVar != null ? h8cVar.a() : l8c.I.o();
        bj7 bj7Var = new bj7((byte) 1);
        bj7Var.b(i, i2);
        bj7Var.b = a;
        yj9Var.setBackground(bj7Var);
    }

    public final void g(int i, int i2) {
        h8c h8cVar = this.J;
        int u0 = l8c.u0(i2, h8cVar);
        p5b p5bVar = this.a;
        p5bVar.setTextColor(u0);
        p5bVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(l8c.u0(i, h8cVar), PorterDuff.Mode.SRC_IN);
            yj9 yj9Var = this.e;
            yj9Var.setColorFilter(porterDuffColorFilter);
            yj9Var.setTag(Integer.valueOf(i));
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

    public yj9 getImageView() {
        return this.e;
    }

    public p5b getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public kp getValueTextView() {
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
        p5b p5bVar = this.a;
        if (i <= 0) {
            p5bVar.i(null);
            return;
        }
        p5bVar.i(new ud(i, this.J, getContext(), false));
        p5bVar.setDrawablePadding(cn.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        p5b p5bVar = this.a;
        p5bVar.l(charSequence, false);
        p5bVar.i(null);
        this.V = null;
        kp kpVar = this.c;
        kpVar.c(null, false, true);
        this.e.setVisibility(8);
        kpVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        p5b p5bVar = this.a;
        p5bVar.l(charSequence, false);
        p5bVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        p5b p5bVar = this.a;
        p5bVar.l(str, false);
        p5bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i3 = l8c.G6;
            int i4 = l8c.H6;
            int i5 = l8c.X5;
            r11.d(i3, i4, i5, i5);
            addView(this.f, mgf.d(37, 20.0f, (xo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        p5b p5bVar = this.a;
        p5bVar.l(str, false);
        p5bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        yj9 yj9Var = this.e;
        yj9Var.setVisibility(0);
        yj9Var.setPadding(0, cn.M(7.0f), 0, 0);
        yj9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        p5b p5bVar = this.a;
        p5bVar.l(charSequence, false);
        p5bVar.i(null);
        this.V = null;
        kp kpVar = this.c;
        kpVar.c(null, false, true);
        yj9 yj9Var = this.e;
        yj9Var.setImageResource(i);
        yj9Var.setVisibility(0);
        kpVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        yj9Var.setPadding(0, cn.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            h8c h8cVar = this.J;
            Paint c = h8cVar != null ? h8cVar.c("paintDivider") : null;
            if (c == null) {
                c = l8c.h0;
            }
            Paint paint = c;
            int M = cn.M(this.e.getVisibility() == 0 ? this.H ? 72 : this.s : this.n);
            float f = xo6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!xo6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        p5b p5bVar = this.a;
        CharSequence text = p5bVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        kp kpVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = kpVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(p5bVar.getText());
            if (!TextUtils.isEmpty(kpVar.getText())) {
                sb.append('\n');
                sb.append(kpVar.getText());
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
        p5b p5bVar = this.d;
        int textHeight = p5bVar.getTextHeight();
        kp kpVar = this.c;
        int max = ((i5 - Math.max(textHeight, kpVar.getTextHeight())) / 2) + 1;
        int M2 = xo6.a0 ? cn.M(this.n - 6) : (i6 - kpVar.getMeasuredWidth()) - cn.M(this.n - 6);
        if (this.I && !xo6.a0) {
            M2 = (i6 - kpVar.getMeasuredWidth()) - cn.M(this.n);
        }
        kpVar.layout(M2, max, kpVar.getMeasuredWidth() + M2, kpVar.getMeasuredHeight() + max);
        int M3 = xo6.a0 ? cn.M(this.n - 6) : (i6 - p5bVar.getMeasuredWidth()) - cn.M(this.n - 6);
        p5bVar.layout(M3, max, p5bVar.getMeasuredWidth() + M3, p5bVar.getMeasuredHeight() + max);
        boolean z2 = xo6.a0;
        yj9 yj9Var = this.e;
        p5b p5bVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - p5bVar2.getMeasuredWidth()) - cn.M(yj9Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = cn.M(yj9Var.getVisibility() == 0 ? this.s : this.n);
        }
        p5b p5bVar3 = this.b;
        if (p5bVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = cn.M(1.0f) + j19.E(f, (i5 - p5bVar2.getTextHeight()) - p5bVar3.getTextHeight(), 2);
            p5bVar2.layout(M, M4, p5bVar2.getMeasuredWidth() + M, p5bVar2.getMeasuredHeight() + M4);
            int M5 = cn.M(f) + p5bVar2.getTextHeight() + M4;
            p5bVar3.layout(M, M5, p5bVar3.getMeasuredWidth() + M, p5bVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = cn.M(1.0f) + ((i5 - p5bVar2.getTextHeight()) / 2);
            p5bVar2.layout(M, M6, p5bVar2.getMeasuredWidth() + M, p5bVar2.getMeasuredHeight() + M6);
        }
        if (yj9Var.getVisibility() == 0) {
            int M7 = cn.M(1.0f) + ((((i5 - yj9Var.getMeasuredHeight()) / 2) + cn.M(this.x > 50 ? 0.0f : 2.0f)) - yj9Var.getPaddingTop());
            int M8 = !xo6.a0 ? cn.M(this.y) : (i6 - yj9Var.getMeasuredWidth()) - cn.M(this.y);
            yj9Var.layout(M8, M7, yj9Var.getMeasuredWidth() + M8, yj9Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = cn.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = cn.M(this.w ? this.n - 6 : 23.0f);
            if (!xo6.a0) {
                M10 = (i6 - imageView.getMeasuredWidth()) - M10;
            }
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = xo6.a0 ? cn.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - cn.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = cn.M(this.x);
        int i3 = this.Q;
        kp kpVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.V) != null) {
            kpVar.c(TextUtils.ellipsize(charSequence, kpVar.getPaint(), cn.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        p5b p5bVar = this.b;
        p5b p5bVar2 = this.d;
        p5b p5bVar3 = this.a;
        if (z) {
            p5bVar3.measure(j19.g(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
            p5bVar.measure(j19.g(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
            kpVar.measure(View.MeasureSpec.makeMeasureSpec((size - cn.M(this.n + 103)) - p5bVar3.getTextWidth(), xo6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
            p5bVar2.measure(View.MeasureSpec.makeMeasureSpec((size - cn.M(this.n + 103)) - p5bVar3.getTextWidth(), xo6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        } else {
            kpVar.measure(View.MeasureSpec.makeMeasureSpec(size - cn.M(b), xo6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
            p5bVar2.measure(View.MeasureSpec.makeMeasureSpec(size - cn.M(this.n), xo6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(kpVar.getVisibility() == 0 ? kpVar.d() : 0, p5bVar2.getVisibility() == 0 ? p5bVar2.getTextWidth() : 0);
            p5bVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - cn.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
            p5bVar.measure(View.MeasureSpec.makeMeasureSpec((size - cn.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        }
        yj9 yj9Var = this.e;
        if (yj9Var.getVisibility() == 0) {
            yj9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(cn.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        p5b p5bVar = this.a;
        p5bVar.l(charSequence, false);
        p5bVar.i(null);
        this.V = null;
        kp kpVar = this.c;
        kpVar.c(null, false, true);
        yj9 yj9Var = this.e;
        yj9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof vj9) {
            yj9Var.setAnimation((vj9) drawable);
        } else {
            yj9Var.setImageDrawable(drawable);
        }
        yj9Var.setVisibility(0);
        kpVar.setVisibility(8);
        this.h.setVisibility(8);
        yj9Var.setPadding(0, cn.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        p5b p5bVar = this.a;
        p5bVar.l(charSequence, false);
        p5bVar.i(null);
        this.V = charSequence2;
        kp kpVar = this.c;
        kpVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, kpVar.getPaint(), cn.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        kpVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        p5b p5bVar = this.a;
        p5bVar.l(str, false);
        p5bVar.i(null);
        this.V = str2;
        kp kpVar = this.c;
        kpVar.c(TextUtils.ellipsize(str2, kpVar.getPaint(), cn.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        kpVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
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
        p5b p5bVar = this.b;
        if (isEmpty) {
            p5bVar.setVisibility(8);
        } else {
            p5bVar.setVisibility(0);
            p5bVar.l(charSequence, false);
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
            pn pnVar = new pn(cn.M(30.0f), this);
            this.P = pnVar;
            if (this.K) {
                pnVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new gy8(imageReceiver, (byte) 1));
        imageReceiver.d0(str, "30_30", null, null, 0L);
        this.P.g(new vs5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        p5b p5bVar = this.a;
        p5bVar.l(charSequence, false);
        p5bVar.i(null);
        this.V = charSequence2;
        kp kpVar = this.c;
        kpVar.c(charSequence2, false, true);
        yj9 yj9Var = this.e;
        yj9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof vj9) {
            yj9Var.setAnimation((vj9) drawable);
        } else {
            yj9Var.setImageDrawable(drawable);
        }
        yj9Var.setVisibility(0);
        kpVar.setVisibility(0);
        this.h.setVisibility(8);
        yj9Var.setPadding(0, cn.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        p5b p5bVar = this.a;
        p5bVar.l(charSequence, false);
        p5bVar.i(null);
        yj9 yj9Var = this.e;
        yj9Var.setVisibility(0);
        kp kpVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, cn.q.x - ((ws5.h(charSequence, p5bVar.getTextPaint()) + cn.M(this.s)) + cn.M(16.0f)));
            this.V = charSequence2;
            kpVar.c(TextUtils.ellipsize(charSequence2, kpVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            kpVar.c("", z, true);
        }
        kpVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        yj9Var.setTranslationX(0.0f);
        yj9Var.setTranslationY(0.0f);
        yj9Var.setPadding(0, cn.M(7.0f), 0, 0);
        yj9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    @Override // e8c
    public final void updateColors() {
        h8c h8cVar = this.J;
        if (this.R || this.S) {
            try {
                a();
                return;
            } catch (Exception e) {
                tk4.g(e, true);
                return;
            }
        }
        try {
            int u0 = l8c.u0(l8c.s6, h8cVar);
            int u02 = l8c.u0(l8c.C6, h8cVar);
            int e2 = e(u0);
            int e3 = e(u02);
            if (e2 == u0 && e3 == u02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            tk4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        p5b p5bVar = this.a;
        p5bVar.l(charSequence, false);
        p5bVar.i(null);
        this.V = null;
        kp kpVar = this.c;
        kpVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        kpVar.setVisibility(8);
        this.d.setVisibility(8);
        yj9 yj9Var = this.e;
        yj9Var.setVisibility(8);
        yj9Var.setPadding(0, cn.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pn pnVar = this.P;
        if (pnVar != null) {
            pnVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        kp kpVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, kpVar.getPaint(), cn.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        kpVar.c(ellipsize, z, true);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.P == null) {
            pn pnVar = new pn(cn.M(30.0f), this);
            this.P = pnVar;
            if (this.K) {
                pnVar.a();
            }
        }
        this.P.h(document, 1, true);
        invalidate();
    }

    public c5c(Context context, h8c h8cVar) {
        this(20, h8cVar, context, false, false);
    }

    public c5c(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public c5c(Context context) {
        this(20, null, context, false, false);
    }
}

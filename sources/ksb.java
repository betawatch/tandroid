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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ksb extends FrameLayout implements kvb {
    public static final /* synthetic */ int W = 0;
    public boolean E;
    public final nvb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public hm L;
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
    public final tta a;
    public final tta b;
    public final ao c;
    public final tta d;
    public final g99 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public ksb(int i, nvb nvbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.w = (byte) 50;
        this.x = 21;
        this.F = nvbVar;
        this.n = i;
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        qwb.W(ttaVar, z ? svb.j5 : svb.G6, nvbVar);
        ttaVar.setTextSize(16);
        ttaVar.setGravity(fg6.a0 ? 5 : 3);
        ttaVar.setImportantForAccessibility(2);
        addView(ttaVar, n0f.c(-1.0f, -2));
        tta ttaVar2 = new tta(context);
        this.b = ttaVar2;
        qwb.W(ttaVar2, z ? svb.p5 : svb.y6, nvbVar);
        ttaVar2.setTextSize(13);
        ttaVar2.setGravity(fg6.a0 ? 5 : 3);
        ttaVar2.setImportantForAccessibility(2);
        addView(ttaVar2, n0f.c(-1.0f, -2));
        ao aoVar = new ao(context, false, true, true);
        this.c = aoVar;
        qwb.U(aoVar, z ? svb.n5 : svb.I6, nvbVar);
        aoVar.setPadding(0, ul.M(18.0f), 0, ul.M(18.0f));
        aoVar.setTextSize(ul.M(16.0f));
        aoVar.setGravity(fg6.a0 ? 3 : 5);
        aoVar.setImportantForAccessibility(2);
        aoVar.setTranslationY(ul.M(-2.0f));
        addView(aoVar);
        tta ttaVar3 = new tta(context);
        this.d = ttaVar3;
        Boolean bool = Boolean.FALSE;
        if (!ttaVar3.Q) {
            ttaVar3.p0 = true;
            ttaVar3.r0 = bool;
            ttaVar3.m();
            ttaVar3.b();
        }
        ttaVar3.s0 = 18;
        ttaVar3.m();
        qwb.W(ttaVar3, z ? svb.n5 : svb.I6, nvbVar);
        ttaVar3.setGravity(fg6.a0 ? 3 : 5);
        ttaVar3.setTextSize(16);
        ttaVar3.setImportantForAccessibility(2);
        ttaVar3.setVisibility(8);
        addView(ttaVar3);
        g99 g99Var = new g99(context);
        this.e = g99Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        g99Var.setScaleType(scaleType);
        qwb.s(g99Var, z ? svb.J5 : svb.m6, nvbVar, PorterDuff.Mode.SRC_IN);
        addView(g99Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, nvbVar);
            this.f = r3;
            int i2 = svb.M6;
            int i3 = svb.N6;
            int i4 = svb.d6;
            r3.d(i2, i3, i4, i4);
            addView(this.f, n0f.d(37, 20.0f, (fg6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ti4 ti4Var = new ti4();
        ti4Var.f = svb.x0(null, svb.Ak, false);
        ti4Var.n = false;
        spannableStringBuilder.setSpan(ti4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        tta ttaVar = this.a;
        int intValue = ttaVar.getTag() instanceof Integer ? ((Integer) ttaVar.getTag()).intValue() : svb.G6;
        nvb nvbVar = this.F;
        int w0 = svb.w0(intValue, nvbVar);
        if (intValue != svb.j5 && intValue != svb.G6) {
            w0 = e(w0);
        }
        if (this.N) {
            ttaVar.setTextColor(w0);
        }
        if (this.O) {
            g99 g99Var = this.e;
            if (g99Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) g99Var.getTag()).intValue();
                int w02 = svb.w0(intValue2, nvbVar);
                if (intValue2 != svb.J5 && intValue2 != svb.m6) {
                    w02 = e(w02);
                }
                if (w02 != this.P || g99Var.getColorFilter() != this.Q) {
                    this.P = w02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    g99Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(svb.w0(svb.y6, nvbVar)));
        int i = svb.I6;
        this.c.setTextColor(e(svb.w0(i, nvbVar)));
        this.d.setTextColor(e(svb.w0(i, nvbVar)));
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
                paint.setColor(svb.w0(svb.O5, this.F));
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
            RectF rectF = ul.P;
            rectF.set((getMeasuredWidth() - ul.M(21.0f)) - ul.M(this.H), measuredHeight - ul.M(3.0f), getMeasuredWidth() - ul.M(21.0f), ul.M(3.0f) + measuredHeight);
            if (fg6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), this.T);
            invalidate();
        }
        float f6 = 1.0f - this.K;
        hm hmVar = this.L;
        this.c.setAlpha(f6 * (hmVar == null ? 1.0f : 1.0f - hmVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.K;
        hm hmVar2 = this.L;
        this.d.setAlpha(f7 * (hmVar2 == null ? 1.0f : 1.0f - hmVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        hm hmVar3 = this.L;
        if (hmVar3 != null) {
            hmVar3.setBounds((getWidth() - this.L.s) - ul.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - ul.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        g99 g99Var = this.e;
        g99Var.setVisibility(0);
        g99Var.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
        g99Var.setTranslationX(ul.M(fg6.a0 ? 0.0f : -3.0f));
        g99Var.setImageResource(i3);
        this.O = false;
        g99Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        nvb nvbVar = this.F;
        boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
        ha7 ha7Var = new ha7((byte) 1);
        ha7Var.b(i, i2);
        ha7Var.b = b;
        g99Var.setBackground(ha7Var);
    }

    public final void g(int i, int i2) {
        nvb nvbVar = this.F;
        int w0 = svb.w0(i2, nvbVar);
        tta ttaVar = this.a;
        ttaVar.setTextColor(w0);
        ttaVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(svb.w0(i, nvbVar), PorterDuff.Mode.SRC_IN);
            g99 g99Var = this.e;
            g99Var.setColorFilter(porterDuffColorFilter);
            g99Var.setTag(Integer.valueOf(i));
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

    public g99 getImageView() {
        return this.e;
    }

    public tta getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public ao getValueTextView() {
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
        tta ttaVar = this.a;
        if (i <= 0) {
            ttaVar.i(null);
            return;
        }
        ttaVar.i(new rc(i, this.F, getContext(), false));
        ttaVar.setDrawablePadding(ul.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        tta ttaVar = this.a;
        ttaVar.l(charSequence, false);
        ttaVar.i(null);
        this.R = null;
        ao aoVar = this.c;
        aoVar.c(null, false, true);
        this.e.setVisibility(8);
        aoVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tta ttaVar = this.a;
        ttaVar.l(charSequence, false);
        ttaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tta ttaVar = this.a;
        ttaVar.l(str, false);
        ttaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i3 = svb.M6;
            int i4 = svb.N6;
            int i5 = svb.d6;
            r11.d(i3, i4, i5, i5);
            addView(this.f, n0f.d(37, 20.0f, (fg6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tta ttaVar = this.a;
        ttaVar.l(str, false);
        ttaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        g99 g99Var = this.e;
        g99Var.setVisibility(0);
        g99Var.setPadding(0, ul.M(7.0f), 0, 0);
        g99Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tta ttaVar = this.a;
        ttaVar.l(charSequence, false);
        ttaVar.i(null);
        this.R = null;
        ao aoVar = this.c;
        aoVar.c(null, false, true);
        g99 g99Var = this.e;
        g99Var.setImageResource(i);
        g99Var.setVisibility(0);
        aoVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        g99Var.setPadding(0, ul.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            nvb nvbVar = this.F;
            Paint e = nvbVar != null ? nvbVar.e("paintDivider") : null;
            if (e == null) {
                e = svb.j0;
            }
            Paint paint = e;
            int M = ul.M(this.e.getVisibility() == 0 ? this.y ? 72 : this.s : this.n);
            float f = fg6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!fg6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        tta ttaVar = this.a;
        CharSequence text = ttaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        ao aoVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = aoVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(ttaVar.getText());
            if (!TextUtils.isEmpty(aoVar.getText())) {
                sb.append('\n');
                sb.append(aoVar.getText());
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
        tta ttaVar = this.d;
        int textHeight = ttaVar.getTextHeight();
        ao aoVar = this.c;
        int max = ((i5 - Math.max(textHeight, aoVar.getTextHeight())) / 2) + 1;
        int M2 = fg6.a0 ? ul.M(this.n - 6) : (i6 - aoVar.getMeasuredWidth()) - ul.M(this.n - 6);
        if (this.E && !fg6.a0) {
            M2 = (i6 - aoVar.getMeasuredWidth()) - ul.M(this.n);
        }
        aoVar.layout(M2, max, aoVar.getMeasuredWidth() + M2, aoVar.getMeasuredHeight() + max);
        int M3 = fg6.a0 ? ul.M(this.n - 6) : (i6 - ttaVar.getMeasuredWidth()) - ul.M(this.n - 6);
        ttaVar.layout(M3, max, ttaVar.getMeasuredWidth() + M3, ttaVar.getMeasuredHeight() + max);
        boolean z2 = fg6.a0;
        g99 g99Var = this.e;
        tta ttaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - ttaVar2.getMeasuredWidth()) - ul.M(g99Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = ul.M(g99Var.getVisibility() == 0 ? this.s : this.n);
        }
        tta ttaVar3 = this.b;
        if (ttaVar3.getVisibility() == 0) {
            float f = this.w > 50 ? 4 : 2;
            int M4 = ul.M(1.0f) + er8.E(f, (i5 - ttaVar2.getTextHeight()) - ttaVar3.getTextHeight(), 2);
            ttaVar2.layout(M, M4, ttaVar2.getMeasuredWidth() + M, ttaVar2.getMeasuredHeight() + M4);
            int M5 = ul.M(f) + ttaVar2.getTextHeight() + M4;
            ttaVar3.layout(M, M5, ttaVar3.getMeasuredWidth() + M, ttaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = ul.M(1.0f) + ((i5 - ttaVar2.getTextHeight()) / 2);
            ttaVar2.layout(M, M6, ttaVar2.getMeasuredWidth() + M, ttaVar2.getMeasuredHeight() + M6);
        }
        if (g99Var.getVisibility() == 0) {
            int M7 = ul.M(1.0f) + ((((i5 - g99Var.getMeasuredHeight()) / 2) + ul.M(this.w > 50 ? 0.0f : 2.0f)) - g99Var.getPaddingTop());
            int M8 = !fg6.a0 ? ul.M(this.x) : (i6 - g99Var.getMeasuredWidth()) - ul.M(this.x);
            g99Var.layout(M8, M7, g99Var.getMeasuredWidth() + M8, g99Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = ul.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = fg6.a0 ? ul.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - ul.M(23.0f);
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = fg6.a0 ? ul.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - ul.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = ul.M(this.w);
        int i3 = this.M;
        ao aoVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.R) != null) {
            aoVar.c(TextUtils.ellipsize(charSequence, aoVar.getPaint(), ul.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        tta ttaVar = this.b;
        tta ttaVar2 = this.d;
        tta ttaVar3 = this.a;
        if (z) {
            ttaVar3.measure(er8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
            ttaVar.measure(er8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
            aoVar.measure(View.MeasureSpec.makeMeasureSpec((size - ul.M(this.n + 103)) - ttaVar3.getTextWidth(), fg6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
            ttaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - ul.M(this.n + 103)) - ttaVar3.getTextWidth(), fg6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        } else {
            aoVar.measure(View.MeasureSpec.makeMeasureSpec(size - ul.M(b), fg6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
            ttaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - ul.M(this.n), fg6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(aoVar.d(), ttaVar2.getTextWidth());
            ttaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - ul.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
            ttaVar.measure(View.MeasureSpec.makeMeasureSpec((size - ul.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        }
        g99 g99Var = this.e;
        if (g99Var.getVisibility() == 0) {
            g99Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(ul.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        tta ttaVar = this.a;
        ttaVar.l(charSequence, false);
        ttaVar.i(null);
        this.R = null;
        ao aoVar = this.c;
        aoVar.c(null, false, true);
        g99 g99Var = this.e;
        g99Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof d99) {
            g99Var.setAnimation((d99) drawable);
        } else {
            g99Var.setImageDrawable(drawable);
        }
        g99Var.setVisibility(0);
        aoVar.setVisibility(8);
        this.h.setVisibility(8);
        g99Var.setPadding(0, ul.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tta ttaVar = this.a;
        ttaVar.l(charSequence, false);
        ttaVar.i(null);
        this.R = charSequence2;
        ao aoVar = this.c;
        aoVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, aoVar.getPaint(), ul.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        aoVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tta ttaVar = this.a;
        ttaVar.l(str, false);
        ttaVar.i(null);
        this.R = str2;
        ao aoVar = this.c;
        aoVar.c(TextUtils.ellipsize(str2, aoVar.getPaint(), ul.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        aoVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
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
        tta ttaVar = this.b;
        if (isEmpty) {
            ttaVar.setVisibility(8);
        } else {
            ttaVar.setVisibility(0);
            ttaVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            hm hmVar = new hm(ul.M(30.0f), this);
            this.L = hmVar;
            if (this.G) {
                hmVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new zn8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new tk5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        tta ttaVar = this.a;
        ttaVar.l(charSequence, false);
        ttaVar.i(null);
        this.R = charSequence2;
        ao aoVar = this.c;
        aoVar.c(charSequence2, false, true);
        g99 g99Var = this.e;
        g99Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof d99) {
            g99Var.setAnimation((d99) drawable);
        } else {
            g99Var.setImageDrawable(drawable);
        }
        g99Var.setVisibility(0);
        aoVar.setVisibility(0);
        this.h.setVisibility(8);
        g99Var.setPadding(0, ul.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tta ttaVar = this.a;
        ttaVar.l(charSequence, false);
        ttaVar.i(null);
        g99 g99Var = this.e;
        g99Var.setVisibility(0);
        ao aoVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, ul.q.x - ((uk5.h(charSequence, ttaVar.getTextPaint()) + ul.M(this.s)) + ul.M(16.0f)));
            this.R = charSequence2;
            aoVar.c(TextUtils.ellipsize(charSequence2, aoVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            aoVar.c("", z, true);
        }
        aoVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        g99Var.setTranslationX(0.0f);
        g99Var.setTranslationY(0.0f);
        g99Var.setPadding(0, ul.M(7.0f), 0, 0);
        g99Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
        }
    }

    @Override // kvb
    public final void updateColors() {
        nvb nvbVar = this.F;
        if (this.N || this.O) {
            try {
                a();
                return;
            } catch (Exception e) {
                if4.g(e, true);
                return;
            }
        }
        try {
            int w0 = svb.w0(svb.y6, nvbVar);
            int w02 = svb.w0(svb.I6, nvbVar);
            int e2 = e(w0);
            int e3 = e(w02);
            if (e2 == w0 && e3 == w02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            if4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        tta ttaVar = this.a;
        ttaVar.l(charSequence, false);
        ttaVar.i(null);
        this.R = null;
        ao aoVar = this.c;
        aoVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        aoVar.setVisibility(8);
        this.d.setVisibility(8);
        g99 g99Var = this.e;
        g99Var.setVisibility(8);
        g99Var.setPadding(0, ul.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        hm hmVar = this.L;
        if (hmVar != null) {
            hmVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        ao aoVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, aoVar.getPaint(), ul.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        aoVar.c(ellipsize, z, true);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            hm hmVar = new hm(ul.M(30.0f), this);
            this.L = hmVar;
            if (this.G) {
                hmVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public ksb(Context context, nvb nvbVar) {
        this(20, nvbVar, context, false, false);
    }

    public ksb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public ksb(Context context) {
        this(20, null, context, false, false);
    }
}

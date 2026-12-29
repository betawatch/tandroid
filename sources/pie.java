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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class pie extends FrameLayout implements rle {
    public static final /* synthetic */ int d0 = 0;
    public boolean H;
    public boolean I;
    public final ule J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public an P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final bwa a;
    public Paint a0;
    public final bwa b;
    public boolean b0;
    public final vo c;
    public int c0;
    public final bwa d;
    public final lc9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public pie(int i, ule uleVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.J = uleVar;
        this.n = i;
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        ane.W(bwaVar, z ? yle.d5 : yle.A6, uleVar);
        bwaVar.setTextSize(16);
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        bwaVar.setImportantForAccessibility(2);
        addView(bwaVar, euh.c(-1.0f, -2));
        bwa bwaVar2 = new bwa(context);
        this.b = bwaVar2;
        ane.W(bwaVar2, z ? yle.j5 : yle.s6, uleVar);
        bwaVar2.setTextSize(13);
        bwaVar2.setGravity(fj6.a0 ? 5 : 3);
        bwaVar2.setImportantForAccessibility(2);
        addView(bwaVar2, euh.c(-1.0f, -2));
        vo voVar = new vo(context, false, true, true);
        this.c = voVar;
        ane.U(voVar, z ? yle.h5 : yle.C6, uleVar);
        voVar.setPadding(0, nm.M(18.0f), 0, nm.M(18.0f));
        voVar.setTextSize(nm.M(16.0f));
        voVar.setGravity(fj6.a0 ? 3 : 5);
        voVar.setImportantForAccessibility(2);
        voVar.setTranslationY(nm.M(-2.0f));
        addView(voVar);
        bwa bwaVar3 = new bwa(context);
        this.d = bwaVar3;
        Boolean bool = Boolean.FALSE;
        if (!bwaVar3.T) {
            bwaVar3.s0 = true;
            bwaVar3.u0 = bool;
            bwaVar3.m();
            bwaVar3.b();
        }
        bwaVar3.v0 = 18;
        bwaVar3.m();
        ane.W(bwaVar3, z ? yle.h5 : yle.C6, uleVar);
        bwaVar3.setGravity(fj6.a0 ? 3 : 5);
        bwaVar3.setTextSize(16);
        bwaVar3.setImportantForAccessibility(2);
        bwaVar3.setVisibility(8);
        addView(bwaVar3);
        lc9 lc9Var = new lc9(context);
        this.e = lc9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        lc9Var.setScaleType(scaleType);
        ane.s(lc9Var, z ? yle.D5 : yle.g6, uleVar, PorterDuff.Mode.SRC_IN);
        addView(lc9Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, uleVar);
            this.f = r3;
            int i2 = yle.G6;
            int i3 = yle.H6;
            int i4 = yle.X5;
            r3.d(i2, i3, i4, i4);
            addView(this.f, euh.d(37, 20.0f, (fj6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        gk4 gk4Var = new gk4();
        gk4Var.f = yle.v0(null, yle.uk, false);
        gk4Var.n = false;
        spannableStringBuilder.setSpan(gk4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        bwa bwaVar = this.a;
        int intValue = bwaVar.getTag() instanceof Integer ? ((Integer) bwaVar.getTag()).intValue() : yle.A6;
        ule uleVar = this.J;
        int u0 = yle.u0(intValue, uleVar);
        if (intValue != yle.d5 && intValue != yle.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            bwaVar.setTextColor(u0);
        }
        if (this.S) {
            lc9 lc9Var = this.e;
            if (lc9Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) lc9Var.getTag()).intValue();
                int u02 = yle.u0(intValue2, uleVar);
                if (intValue2 != yle.D5 && intValue2 != yle.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || lc9Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    lc9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(yle.u0(yle.s6, uleVar)));
        int i = yle.C6;
        this.c.setTextColor(e(yle.u0(i, uleVar)));
        this.d.setTextColor(e(yle.u0(i, uleVar)));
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
                paint.setColor(yle.u0(yle.I5, this.J));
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
            RectF rectF = nm.P;
            rectF.set((getMeasuredWidth() - nm.M(21.0f)) - nm.M(this.L), measuredHeight - nm.M(3.0f), getMeasuredWidth() - nm.M(21.0f), nm.M(3.0f) + measuredHeight);
            if (fj6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), this.a0);
            invalidate();
        }
        float f6 = 1.0f - this.O;
        an anVar = this.P;
        this.c.setAlpha(f6 * (anVar == null ? 1.0f : 1.0f - anVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.O;
        an anVar2 = this.P;
        this.d.setAlpha(f7 * (anVar2 == null ? 1.0f : 1.0f - anVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        an anVar3 = this.P;
        if (anVar3 != null) {
            anVar3.setBounds((getWidth() - this.P.s) - nm.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - nm.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        lc9 lc9Var = this.e;
        lc9Var.setVisibility(0);
        lc9Var.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        lc9Var.setTranslationX(nm.M(fj6.a0 ? 0.0f : -3.0f));
        lc9Var.setImageResource(i3);
        this.S = false;
        lc9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ule uleVar = this.J;
        boolean a = uleVar != null ? uleVar.a() : yle.I.o();
        xc7 xc7Var = new xc7((byte) 1);
        xc7Var.b(i, i2);
        xc7Var.b = a;
        lc9Var.setBackground(xc7Var);
    }

    public final void g(int i, int i2) {
        ule uleVar = this.J;
        int u0 = yle.u0(i2, uleVar);
        bwa bwaVar = this.a;
        bwaVar.setTextColor(u0);
        bwaVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(yle.u0(i, uleVar), PorterDuff.Mode.SRC_IN);
            lc9 lc9Var = this.e;
            lc9Var.setColorFilter(porterDuffColorFilter);
            lc9Var.setTag(Integer.valueOf(i));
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

    public lc9 getImageView() {
        return this.e;
    }

    public bwa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public vo getValueTextView() {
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
        bwa bwaVar = this.a;
        if (i <= 0) {
            bwaVar.i(null);
            return;
        }
        bwaVar.i(new qd(i, this.J, getContext(), false));
        bwaVar.setDrawablePadding(nm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        bwa bwaVar = this.a;
        bwaVar.l(charSequence, false);
        bwaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        this.e.setVisibility(8);
        voVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        bwa bwaVar = this.a;
        bwaVar.l(charSequence, false);
        bwaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        bwa bwaVar = this.a;
        bwaVar.l(str, false);
        bwaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i3 = yle.G6;
            int i4 = yle.H6;
            int i5 = yle.X5;
            r11.d(i3, i4, i5, i5);
            addView(this.f, euh.d(37, 20.0f, (fj6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        bwa bwaVar = this.a;
        bwaVar.l(str, false);
        bwaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        lc9 lc9Var = this.e;
        lc9Var.setVisibility(0);
        lc9Var.setPadding(0, nm.M(7.0f), 0, 0);
        lc9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        bwa bwaVar = this.a;
        bwaVar.l(charSequence, false);
        bwaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        lc9 lc9Var = this.e;
        lc9Var.setImageResource(i);
        lc9Var.setVisibility(0);
        voVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        lc9Var.setPadding(0, nm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        an anVar = this.P;
        if (anVar != null) {
            anVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        an anVar = this.P;
        if (anVar != null) {
            anVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            ule uleVar = this.J;
            Paint c = uleVar != null ? uleVar.c("paintDivider") : null;
            if (c == null) {
                c = yle.h0;
            }
            Paint paint = c;
            int M = nm.M(this.e.getVisibility() == 0 ? this.H ? 72 : this.s : this.n);
            float f = fj6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!fj6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        bwa bwaVar = this.a;
        CharSequence text = bwaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        vo voVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = voVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(bwaVar.getText());
            if (!TextUtils.isEmpty(voVar.getText())) {
                sb.append('\n');
                sb.append(voVar.getText());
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
        bwa bwaVar = this.d;
        int textHeight = bwaVar.getTextHeight();
        vo voVar = this.c;
        int max = ((i5 - Math.max(textHeight, voVar.getTextHeight())) / 2) + 1;
        int M2 = fj6.a0 ? nm.M(this.n - 6) : (i6 - voVar.getMeasuredWidth()) - nm.M(this.n - 6);
        if (this.I && !fj6.a0) {
            M2 = (i6 - voVar.getMeasuredWidth()) - nm.M(this.n);
        }
        voVar.layout(M2, max, voVar.getMeasuredWidth() + M2, voVar.getMeasuredHeight() + max);
        int M3 = fj6.a0 ? nm.M(this.n - 6) : (i6 - bwaVar.getMeasuredWidth()) - nm.M(this.n - 6);
        bwaVar.layout(M3, max, bwaVar.getMeasuredWidth() + M3, bwaVar.getMeasuredHeight() + max);
        boolean z2 = fj6.a0;
        lc9 lc9Var = this.e;
        bwa bwaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - bwaVar2.getMeasuredWidth()) - nm.M(lc9Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = nm.M(lc9Var.getVisibility() == 0 ? this.s : this.n);
        }
        bwa bwaVar3 = this.b;
        if (bwaVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = nm.M(1.0f) + nu8.E(f, (i5 - bwaVar2.getTextHeight()) - bwaVar3.getTextHeight(), 2);
            bwaVar2.layout(M, M4, bwaVar2.getMeasuredWidth() + M, bwaVar2.getMeasuredHeight() + M4);
            int M5 = nm.M(f) + bwaVar2.getTextHeight() + M4;
            bwaVar3.layout(M, M5, bwaVar3.getMeasuredWidth() + M, bwaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = nm.M(1.0f) + ((i5 - bwaVar2.getTextHeight()) / 2);
            bwaVar2.layout(M, M6, bwaVar2.getMeasuredWidth() + M, bwaVar2.getMeasuredHeight() + M6);
        }
        if (lc9Var.getVisibility() == 0) {
            int M7 = nm.M(1.0f) + ((((i5 - lc9Var.getMeasuredHeight()) / 2) + nm.M(this.x > 50 ? 0.0f : 2.0f)) - lc9Var.getPaddingTop());
            int M8 = !fj6.a0 ? nm.M(this.y) : (i6 - lc9Var.getMeasuredWidth()) - nm.M(this.y);
            lc9Var.layout(M8, M7, lc9Var.getMeasuredWidth() + M8, lc9Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = nm.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = nm.M(this.w ? this.n - 6 : 23.0f);
            if (!fj6.a0) {
                M10 = (i6 - imageView.getMeasuredWidth()) - M10;
            }
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = fj6.a0 ? nm.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - nm.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = nm.M(this.x);
        int i3 = this.Q;
        vo voVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.V) != null) {
            voVar.c(TextUtils.ellipsize(charSequence, voVar.getPaint(), nm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        bwa bwaVar = this.b;
        bwa bwaVar2 = this.d;
        bwa bwaVar3 = this.a;
        if (z) {
            bwaVar3.measure(nu8.g(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            bwaVar.measure(nu8.g(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            voVar.measure(View.MeasureSpec.makeMeasureSpec((size - nm.M(this.n + 103)) - bwaVar3.getTextWidth(), fj6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            bwaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - nm.M(this.n + 103)) - bwaVar3.getTextWidth(), fj6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        } else {
            voVar.measure(View.MeasureSpec.makeMeasureSpec(size - nm.M(b), fj6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            bwaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - nm.M(this.n), fj6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(voVar.getVisibility() == 0 ? voVar.d() : 0, bwaVar2.getVisibility() == 0 ? bwaVar2.getTextWidth() : 0);
            bwaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - nm.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            bwaVar.measure(View.MeasureSpec.makeMeasureSpec((size - nm.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        }
        lc9 lc9Var = this.e;
        if (lc9Var.getVisibility() == 0) {
            lc9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(nm.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        bwa bwaVar = this.a;
        bwaVar.l(charSequence, false);
        bwaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        lc9 lc9Var = this.e;
        lc9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof ic9) {
            lc9Var.setAnimation((ic9) drawable);
        } else {
            lc9Var.setImageDrawable(drawable);
        }
        lc9Var.setVisibility(0);
        voVar.setVisibility(8);
        this.h.setVisibility(8);
        lc9Var.setPadding(0, nm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        bwa bwaVar = this.a;
        bwaVar.l(charSequence, false);
        bwaVar.i(null);
        this.V = charSequence2;
        vo voVar = this.c;
        voVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, voVar.getPaint(), nm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        voVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        bwa bwaVar = this.a;
        bwaVar.l(str, false);
        bwaVar.i(null);
        this.V = str2;
        vo voVar = this.c;
        voVar.c(TextUtils.ellipsize(str2, voVar.getPaint(), nm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        voVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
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
        bwa bwaVar = this.b;
        if (isEmpty) {
            bwaVar.setVisibility(8);
        } else {
            bwaVar.setVisibility(0);
            bwaVar.l(charSequence, false);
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
            an anVar = new an(nm.M(30.0f), this);
            this.P = anVar;
            if (this.K) {
                anVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new jr8(imageReceiver, (byte) 1));
        imageReceiver.c0(str, "30_30", null, null, 0L);
        this.P.g(new zm5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        bwa bwaVar = this.a;
        bwaVar.l(charSequence, false);
        bwaVar.i(null);
        this.V = charSequence2;
        vo voVar = this.c;
        voVar.c(charSequence2, false, true);
        lc9 lc9Var = this.e;
        lc9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof ic9) {
            lc9Var.setAnimation((ic9) drawable);
        } else {
            lc9Var.setImageDrawable(drawable);
        }
        lc9Var.setVisibility(0);
        voVar.setVisibility(0);
        this.h.setVisibility(8);
        lc9Var.setPadding(0, nm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        bwa bwaVar = this.a;
        bwaVar.l(charSequence, false);
        bwaVar.i(null);
        lc9 lc9Var = this.e;
        lc9Var.setVisibility(0);
        vo voVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, nm.q.x - ((an5.h(charSequence, bwaVar.getTextPaint()) + nm.M(this.s)) + nm.M(16.0f)));
            this.V = charSequence2;
            voVar.c(TextUtils.ellipsize(charSequence2, voVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            voVar.c("", z, true);
        }
        voVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        lc9Var.setTranslationX(0.0f);
        lc9Var.setTranslationY(0.0f);
        lc9Var.setPadding(0, nm.M(7.0f), 0, 0);
        lc9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    @Override // rle
    public final void updateColors() {
        ule uleVar = this.J;
        if (this.R || this.S) {
            try {
                a();
                return;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        try {
            int u0 = yle.u0(yle.s6, uleVar);
            int u02 = yle.u0(yle.C6, uleVar);
            int e2 = e(u0);
            int e3 = e(u02);
            if (e2 == u0 && e3 == u02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            ug4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        bwa bwaVar = this.a;
        bwaVar.l(charSequence, false);
        bwaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        voVar.setVisibility(8);
        this.d.setVisibility(8);
        lc9 lc9Var = this.e;
        lc9Var.setVisibility(8);
        lc9Var.setPadding(0, nm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        an anVar = this.P;
        if (anVar != null) {
            anVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        vo voVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, voVar.getPaint(), nm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        voVar.c(ellipsize, z, true);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.P == null) {
            an anVar = new an(nm.M(30.0f), this);
            this.P = anVar;
            if (this.K) {
                anVar.a();
            }
        }
        this.P.h(document, 1, true);
        invalidate();
    }

    public pie(Context context, ule uleVar) {
        this(20, uleVar, context, false, false);
    }

    public pie(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public pie(Context context) {
        this(20, null, context, false, false);
    }
}

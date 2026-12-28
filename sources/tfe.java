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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class tfe extends FrameLayout implements tie {
    public static final /* synthetic */ int d0 = 0;
    public boolean H;
    public boolean I;
    public final wie J;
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
    public final hua a;
    public Paint a0;
    public final hua b;
    public boolean b0;
    public final vo c;
    public int c0;
    public final hua d;
    public final sa9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public tfe(int i, wie wieVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.J = wieVar;
        this.n = i;
        hua huaVar = new hua(context);
        this.a = huaVar;
        cke.W(huaVar, z ? aje.d5 : aje.A6, wieVar);
        huaVar.setTextSize(16);
        huaVar.setGravity(ki6.a0 ? 5 : 3);
        huaVar.setImportantForAccessibility(2);
        addView(huaVar, nqh.c(-1.0f, -2));
        hua huaVar2 = new hua(context);
        this.b = huaVar2;
        cke.W(huaVar2, z ? aje.j5 : aje.s6, wieVar);
        huaVar2.setTextSize(13);
        huaVar2.setGravity(ki6.a0 ? 5 : 3);
        huaVar2.setImportantForAccessibility(2);
        addView(huaVar2, nqh.c(-1.0f, -2));
        vo voVar = new vo(context, false, true, true);
        this.c = voVar;
        cke.U(voVar, z ? aje.h5 : aje.C6, wieVar);
        voVar.setPadding(0, nm.M(18.0f), 0, nm.M(18.0f));
        voVar.setTextSize(nm.M(16.0f));
        voVar.setGravity(ki6.a0 ? 3 : 5);
        voVar.setImportantForAccessibility(2);
        voVar.setTranslationY(nm.M(-2.0f));
        addView(voVar);
        hua huaVar3 = new hua(context);
        this.d = huaVar3;
        Boolean bool = Boolean.FALSE;
        if (!huaVar3.T) {
            huaVar3.s0 = true;
            huaVar3.u0 = bool;
            huaVar3.m();
            huaVar3.b();
        }
        huaVar3.v0 = 18;
        huaVar3.m();
        cke.W(huaVar3, z ? aje.h5 : aje.C6, wieVar);
        huaVar3.setGravity(ki6.a0 ? 3 : 5);
        huaVar3.setTextSize(16);
        huaVar3.setImportantForAccessibility(2);
        huaVar3.setVisibility(8);
        addView(huaVar3);
        sa9 sa9Var = new sa9(context);
        this.e = sa9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        sa9Var.setScaleType(scaleType);
        cke.s(sa9Var, z ? aje.D5 : aje.g6, wieVar, PorterDuff.Mode.SRC_IN);
        addView(sa9Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, wieVar);
            this.f = r3;
            int i2 = aje.G6;
            int i3 = aje.H6;
            int i4 = aje.X5;
            r3.d(i2, i3, i4, i4);
            addView(this.f, nqh.d(37, 20.0f, (ki6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        fk4 fk4Var = new fk4();
        fk4Var.f = aje.v0(null, aje.uk, false);
        fk4Var.n = false;
        spannableStringBuilder.setSpan(fk4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        hua huaVar = this.a;
        int intValue = huaVar.getTag() instanceof Integer ? ((Integer) huaVar.getTag()).intValue() : aje.A6;
        wie wieVar = this.J;
        int u0 = aje.u0(intValue, wieVar);
        if (intValue != aje.d5 && intValue != aje.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            huaVar.setTextColor(u0);
        }
        if (this.S) {
            sa9 sa9Var = this.e;
            if (sa9Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) sa9Var.getTag()).intValue();
                int u02 = aje.u0(intValue2, wieVar);
                if (intValue2 != aje.D5 && intValue2 != aje.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || sa9Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    sa9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(aje.u0(aje.s6, wieVar)));
        int i = aje.C6;
        this.c.setTextColor(e(aje.u0(i, wieVar)));
        this.d.setTextColor(e(aje.u0(i, wieVar)));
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
                paint.setColor(aje.u0(aje.I5, this.J));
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
            if (ki6.a0) {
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
        sa9 sa9Var = this.e;
        sa9Var.setVisibility(0);
        sa9Var.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        sa9Var.setTranslationX(nm.M(ki6.a0 ? 0.0f : -3.0f));
        sa9Var.setImageResource(i3);
        this.S = false;
        sa9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        wie wieVar = this.J;
        boolean a = wieVar != null ? wieVar.a() : aje.I.o();
        rb7 rb7Var = new rb7((byte) 1);
        rb7Var.b(i, i2);
        rb7Var.b = a;
        sa9Var.setBackground(rb7Var);
    }

    public final void g(int i, int i2) {
        wie wieVar = this.J;
        int u0 = aje.u0(i2, wieVar);
        hua huaVar = this.a;
        huaVar.setTextColor(u0);
        huaVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(aje.u0(i, wieVar), PorterDuff.Mode.SRC_IN);
            sa9 sa9Var = this.e;
            sa9Var.setColorFilter(porterDuffColorFilter);
            sa9Var.setTag(Integer.valueOf(i));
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

    public sa9 getImageView() {
        return this.e;
    }

    public hua getTextView() {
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
        hua huaVar = this.a;
        if (i <= 0) {
            huaVar.i(null);
            return;
        }
        huaVar.i(new qd(i, this.J, getContext(), false));
        huaVar.setDrawablePadding(nm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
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
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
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
        hua huaVar = this.a;
        huaVar.l(str, false);
        huaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i3 = aje.G6;
            int i4 = aje.H6;
            int i5 = aje.X5;
            r11.d(i3, i4, i5, i5);
            addView(this.f, nqh.d(37, 20.0f, (ki6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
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
        hua huaVar = this.a;
        huaVar.l(str, false);
        huaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        sa9 sa9Var = this.e;
        sa9Var.setVisibility(0);
        sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
        sa9Var.setImageResource(i);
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
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        sa9 sa9Var = this.e;
        sa9Var.setImageResource(i);
        sa9Var.setVisibility(0);
        voVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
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
            wie wieVar = this.J;
            Paint c = wieVar != null ? wieVar.c("paintDivider") : null;
            if (c == null) {
                c = aje.h0;
            }
            Paint paint = c;
            int M = nm.M(this.e.getVisibility() == 0 ? this.H ? 72 : this.s : this.n);
            float f = ki6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!ki6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        hua huaVar = this.a;
        CharSequence text = huaVar.getText();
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
            sb.append(huaVar.getText());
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
        hua huaVar = this.d;
        int textHeight = huaVar.getTextHeight();
        vo voVar = this.c;
        int max = ((i5 - Math.max(textHeight, voVar.getTextHeight())) / 2) + 1;
        int M2 = ki6.a0 ? nm.M(this.n - 6) : (i6 - voVar.getMeasuredWidth()) - nm.M(this.n - 6);
        if (this.I && !ki6.a0) {
            M2 = (i6 - voVar.getMeasuredWidth()) - nm.M(this.n);
        }
        voVar.layout(M2, max, voVar.getMeasuredWidth() + M2, voVar.getMeasuredHeight() + max);
        int M3 = ki6.a0 ? nm.M(this.n - 6) : (i6 - huaVar.getMeasuredWidth()) - nm.M(this.n - 6);
        huaVar.layout(M3, max, huaVar.getMeasuredWidth() + M3, huaVar.getMeasuredHeight() + max);
        boolean z2 = ki6.a0;
        sa9 sa9Var = this.e;
        hua huaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - huaVar2.getMeasuredWidth()) - nm.M(sa9Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = nm.M(sa9Var.getVisibility() == 0 ? this.s : this.n);
        }
        hua huaVar3 = this.b;
        if (huaVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = nm.M(1.0f) + vs8.E(f, (i5 - huaVar2.getTextHeight()) - huaVar3.getTextHeight(), 2);
            huaVar2.layout(M, M4, huaVar2.getMeasuredWidth() + M, huaVar2.getMeasuredHeight() + M4);
            int M5 = nm.M(f) + huaVar2.getTextHeight() + M4;
            huaVar3.layout(M, M5, huaVar3.getMeasuredWidth() + M, huaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = nm.M(1.0f) + ((i5 - huaVar2.getTextHeight()) / 2);
            huaVar2.layout(M, M6, huaVar2.getMeasuredWidth() + M, huaVar2.getMeasuredHeight() + M6);
        }
        if (sa9Var.getVisibility() == 0) {
            int M7 = nm.M(1.0f) + ((((i5 - sa9Var.getMeasuredHeight()) / 2) + nm.M(this.x > 50 ? 0.0f : 2.0f)) - sa9Var.getPaddingTop());
            int M8 = !ki6.a0 ? nm.M(this.y) : (i6 - sa9Var.getMeasuredWidth()) - nm.M(this.y);
            sa9Var.layout(M8, M7, sa9Var.getMeasuredWidth() + M8, sa9Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = nm.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = nm.M(this.w ? this.n - 6 : 23.0f);
            if (!ki6.a0) {
                M10 = (i6 - imageView.getMeasuredWidth()) - M10;
            }
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = ki6.a0 ? nm.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - nm.M(22.0f);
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
        hua huaVar = this.b;
        hua huaVar2 = this.d;
        hua huaVar3 = this.a;
        if (z) {
            huaVar3.measure(vs8.g(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            huaVar.measure(vs8.g(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            voVar.measure(View.MeasureSpec.makeMeasureSpec((size - nm.M(this.n + 103)) - huaVar3.getTextWidth(), ki6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            huaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - nm.M(this.n + 103)) - huaVar3.getTextWidth(), ki6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        } else {
            voVar.measure(View.MeasureSpec.makeMeasureSpec(size - nm.M(b), ki6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            huaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - nm.M(this.n), ki6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(voVar.getVisibility() == 0 ? voVar.d() : 0, huaVar2.getVisibility() == 0 ? huaVar2.getTextWidth() : 0);
            huaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - nm.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
            huaVar.measure(View.MeasureSpec.makeMeasureSpec((size - nm.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        }
        sa9 sa9Var = this.e;
        if (sa9Var.getVisibility() == 0) {
            sa9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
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
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        sa9 sa9Var = this.e;
        sa9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof pa9) {
            sa9Var.setAnimation((pa9) drawable);
        } else {
            sa9Var.setImageDrawable(drawable);
        }
        sa9Var.setVisibility(0);
        voVar.setVisibility(8);
        this.h.setVisibility(8);
        sa9Var.setPadding(0, nm.M(6.0f), 0, 0);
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
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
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
        hua huaVar = this.a;
        huaVar.l(str, false);
        huaVar.i(null);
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
        hua huaVar = this.b;
        if (isEmpty) {
            huaVar.setVisibility(8);
        } else {
            huaVar.setVisibility(0);
            huaVar.l(charSequence, false);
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
        addOnAttachStateChangeListener(new rp8(imageReceiver, (byte) 1));
        imageReceiver.c0(str, "30_30", null, null, 0L);
        this.P.g(new xm5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.V = charSequence2;
        vo voVar = this.c;
        voVar.c(charSequence2, false, true);
        sa9 sa9Var = this.e;
        sa9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof pa9) {
            sa9Var.setAnimation((pa9) drawable);
        } else {
            sa9Var.setImageDrawable(drawable);
        }
        sa9Var.setVisibility(0);
        voVar.setVisibility(0);
        this.h.setVisibility(8);
        sa9Var.setPadding(0, nm.M(6.0f), 0, 0);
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
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        sa9 sa9Var = this.e;
        sa9Var.setVisibility(0);
        vo voVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, nm.q.x - ((ym5.h(charSequence, huaVar.getTextPaint()) + nm.M(this.s)) + nm.M(16.0f)));
            this.V = charSequence2;
            voVar.c(TextUtils.ellipsize(charSequence2, voVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            voVar.c("", z, true);
        }
        voVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        sa9Var.setTranslationX(0.0f);
        sa9Var.setTranslationY(0.0f);
        sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
        sa9Var.setImageResource(i);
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

    @Override // tie
    public final void updateColors() {
        wie wieVar = this.J;
        if (this.R || this.S) {
            try {
                a();
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        try {
            int u0 = aje.u0(aje.s6, wieVar);
            int u02 = aje.u0(aje.C6, wieVar);
            int e2 = e(u0);
            int e3 = e(u02);
            if (e2 == u0 && e3 == u02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            tg4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        hua huaVar = this.a;
        huaVar.l(charSequence, false);
        huaVar.i(null);
        this.V = null;
        vo voVar = this.c;
        voVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        voVar.setVisibility(8);
        this.d.setVisibility(8);
        sa9 sa9Var = this.e;
        sa9Var.setVisibility(8);
        sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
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

    @Override // tie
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

    public tfe(Context context, wie wieVar) {
        this(20, wieVar, context, false, false);
    }

    public tfe(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public tfe(Context context) {
        this(20, null, context, false, false);
    }
}

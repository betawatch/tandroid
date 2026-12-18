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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class b3c extends FrameLayout implements c6c {
    public static final /* synthetic */ int d0 = 0;
    public boolean H;
    public boolean I;
    public final f6c J;
    public boolean K;
    public byte L;
    public boolean M;
    public float N;
    public float O;
    public pm P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public PorterDuffColorFilter U;
    public CharSequence V;
    public boolean W;
    public final t3b a;
    public Paint a0;
    public final t3b b;
    public boolean b0;
    public final ko c;
    public int c0;
    public final t3b d;
    public final ei9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public b3c(int i, f6c f6cVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.J = f6cVar;
        this.n = i;
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        m7c.W(t3bVar, z ? j6c.d5 : j6c.A6, f6cVar);
        t3bVar.setTextSize(16);
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        t3bVar.setImportantForAccessibility(2);
        addView(t3bVar, zdf.c(-1.0f, -2));
        t3b t3bVar2 = new t3b(context);
        this.b = t3bVar2;
        m7c.W(t3bVar2, z ? j6c.j5 : j6c.s6, f6cVar);
        t3bVar2.setTextSize(13);
        t3bVar2.setGravity(on6.a0 ? 5 : 3);
        t3bVar2.setImportantForAccessibility(2);
        addView(t3bVar2, zdf.c(-1.0f, -2));
        ko koVar = new ko(context, false, true, true);
        this.c = koVar;
        m7c.U(koVar, z ? j6c.h5 : j6c.C6, f6cVar);
        koVar.setPadding(0, cm.M(18.0f), 0, cm.M(18.0f));
        koVar.setTextSize(cm.M(16.0f));
        koVar.setGravity(on6.a0 ? 3 : 5);
        koVar.setImportantForAccessibility(2);
        koVar.setTranslationY(cm.M(-2.0f));
        addView(koVar);
        t3b t3bVar3 = new t3b(context);
        this.d = t3bVar3;
        Boolean bool = Boolean.FALSE;
        if (!t3bVar3.T) {
            t3bVar3.s0 = true;
            t3bVar3.u0 = bool;
            t3bVar3.m();
            t3bVar3.b();
        }
        t3bVar3.v0 = 18;
        t3bVar3.m();
        m7c.W(t3bVar3, z ? j6c.h5 : j6c.C6, f6cVar);
        t3bVar3.setGravity(on6.a0 ? 3 : 5);
        t3bVar3.setTextSize(16);
        t3bVar3.setImportantForAccessibility(2);
        t3bVar3.setVisibility(8);
        addView(t3bVar3);
        ei9 ei9Var = new ei9(context);
        this.e = ei9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ei9Var.setScaleType(scaleType);
        m7c.s(ei9Var, z ? j6c.D5 : j6c.g6, f6cVar, PorterDuff.Mode.SRC_IN);
        addView(ei9Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, f6cVar);
            this.f = r3;
            int i2 = j6c.G6;
            int i3 = j6c.H6;
            int i4 = j6c.X5;
            r3.d(i2, i3, i4, i4);
            addView(this.f, zdf.d(37, 20.0f, (on6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        zm4 zm4Var = new zm4();
        zm4Var.f = j6c.v0(null, j6c.uk, false);
        zm4Var.n = false;
        spannableStringBuilder.setSpan(zm4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        t3b t3bVar = this.a;
        int intValue = t3bVar.getTag() instanceof Integer ? ((Integer) t3bVar.getTag()).intValue() : j6c.A6;
        f6c f6cVar = this.J;
        int u0 = j6c.u0(intValue, f6cVar);
        if (intValue != j6c.d5 && intValue != j6c.A6) {
            u0 = e(u0);
        }
        if (this.R) {
            t3bVar.setTextColor(u0);
        }
        if (this.S) {
            ei9 ei9Var = this.e;
            if (ei9Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) ei9Var.getTag()).intValue();
                int u02 = j6c.u0(intValue2, f6cVar);
                if (intValue2 != j6c.D5 && intValue2 != j6c.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.T || ei9Var.getColorFilter() != this.U) {
                    this.T = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.U = porterDuffColorFilter;
                    ei9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(j6c.u0(j6c.s6, f6cVar)));
        int i = j6c.C6;
        this.c.setTextColor(e(j6c.u0(i, f6cVar)));
        this.d.setTextColor(e(j6c.u0(i, f6cVar)));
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
                paint.setColor(j6c.u0(j6c.I5, this.J));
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
            RectF rectF = cm.P;
            rectF.set((getMeasuredWidth() - cm.M(21.0f)) - cm.M(this.L), measuredHeight - cm.M(3.0f), getMeasuredWidth() - cm.M(21.0f), cm.M(3.0f) + measuredHeight);
            if (on6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, cm.M(3.0f), cm.M(3.0f), this.a0);
            invalidate();
        }
        float f6 = 1.0f - this.O;
        pm pmVar = this.P;
        this.c.setAlpha(f6 * (pmVar == null ? 1.0f : 1.0f - pmVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.O;
        pm pmVar2 = this.P;
        this.d.setAlpha(f7 * (pmVar2 == null ? 1.0f : 1.0f - pmVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        pm pmVar3 = this.P;
        if (pmVar3 != null) {
            pmVar3.setBounds((getWidth() - this.P.s) - cm.M(18.0f), (getHeight() - this.P.s) / 2, getWidth() - cm.M(18.0f), (getHeight() + this.P.s) / 2);
            this.P.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        ei9 ei9Var = this.e;
        ei9Var.setVisibility(0);
        ei9Var.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
        ei9Var.setTranslationX(cm.M(on6.a0 ? 0.0f : -3.0f));
        ei9Var.setImageResource(i3);
        this.S = false;
        ei9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        f6c f6cVar = this.J;
        boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
        qh7 qh7Var = new qh7((byte) 1);
        qh7Var.b(i, i2);
        qh7Var.b = a;
        ei9Var.setBackground(qh7Var);
    }

    public final void g(int i, int i2) {
        f6c f6cVar = this.J;
        int u0 = j6c.u0(i2, f6cVar);
        t3b t3bVar = this.a;
        t3bVar.setTextColor(u0);
        t3bVar.setTag(Integer.valueOf(i2));
        this.R = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(j6c.u0(i, f6cVar), PorterDuff.Mode.SRC_IN);
            ei9 ei9Var = this.e;
            ei9Var.setColorFilter(porterDuffColorFilter);
            ei9Var.setTag(Integer.valueOf(i));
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

    public ei9 getImageView() {
        return this.e;
    }

    public t3b getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public ko getValueTextView() {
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
        t3b t3bVar = this.a;
        if (i <= 0) {
            t3bVar.i(null);
            return;
        }
        t3bVar.i(new sc(i, this.J, getContext(), false));
        t3bVar.setDrawablePadding(cm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = null;
        ko koVar = this.c;
        koVar.c(null, false, true);
        this.e.setVisibility(8);
        koVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(str, false);
        t3bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.J);
            this.f = r11;
            int i3 = j6c.G6;
            int i4 = j6c.H6;
            int i5 = j6c.X5;
            r11.d(i3, i4, i5, i5);
            addView(this.f, zdf.d(37, 20.0f, (on6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(str, false);
        t3bVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        ei9 ei9Var = this.e;
        ei9Var.setVisibility(0);
        ei9Var.setPadding(0, cm.M(7.0f), 0, 0);
        ei9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = null;
        ko koVar = this.c;
        koVar.c(null, false, true);
        ei9 ei9Var = this.e;
        ei9Var.setImageResource(i);
        ei9Var.setVisibility(0);
        koVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        ei9Var.setPadding(0, cm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            f6c f6cVar = this.J;
            Paint c = f6cVar != null ? f6cVar.c("paintDivider") : null;
            if (c == null) {
                c = j6c.h0;
            }
            Paint paint = c;
            int M = cm.M(this.e.getVisibility() == 0 ? this.H ? 72 : this.s : this.n);
            float f = on6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!on6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        t3b t3bVar = this.a;
        CharSequence text = t3bVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        ko koVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = koVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(t3bVar.getText());
            if (!TextUtils.isEmpty(koVar.getText())) {
                sb.append('\n');
                sb.append(koVar.getText());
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
        t3b t3bVar = this.d;
        int textHeight = t3bVar.getTextHeight();
        ko koVar = this.c;
        int max = ((i5 - Math.max(textHeight, koVar.getTextHeight())) / 2) + 1;
        int M2 = on6.a0 ? cm.M(this.n - 6) : (i6 - koVar.getMeasuredWidth()) - cm.M(this.n - 6);
        if (this.I && !on6.a0) {
            M2 = (i6 - koVar.getMeasuredWidth()) - cm.M(this.n);
        }
        koVar.layout(M2, max, koVar.getMeasuredWidth() + M2, koVar.getMeasuredHeight() + max);
        int M3 = on6.a0 ? cm.M(this.n - 6) : (i6 - t3bVar.getMeasuredWidth()) - cm.M(this.n - 6);
        t3bVar.layout(M3, max, t3bVar.getMeasuredWidth() + M3, t3bVar.getMeasuredHeight() + max);
        boolean z2 = on6.a0;
        ei9 ei9Var = this.e;
        t3b t3bVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - t3bVar2.getMeasuredWidth()) - cm.M(ei9Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = cm.M(ei9Var.getVisibility() == 0 ? this.s : this.n);
        }
        t3b t3bVar3 = this.b;
        if (t3bVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = cm.M(1.0f) + wz8.E(f, (i5 - t3bVar2.getTextHeight()) - t3bVar3.getTextHeight(), 2);
            t3bVar2.layout(M, M4, t3bVar2.getMeasuredWidth() + M, t3bVar2.getMeasuredHeight() + M4);
            int M5 = cm.M(f) + t3bVar2.getTextHeight() + M4;
            t3bVar3.layout(M, M5, t3bVar3.getMeasuredWidth() + M, t3bVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = cm.M(1.0f) + ((i5 - t3bVar2.getTextHeight()) / 2);
            t3bVar2.layout(M, M6, t3bVar2.getMeasuredWidth() + M, t3bVar2.getMeasuredHeight() + M6);
        }
        if (ei9Var.getVisibility() == 0) {
            int M7 = cm.M(1.0f) + ((((i5 - ei9Var.getMeasuredHeight()) / 2) + cm.M(this.x > 50 ? 0.0f : 2.0f)) - ei9Var.getPaddingTop());
            int M8 = !on6.a0 ? cm.M(this.y) : (i6 - ei9Var.getMeasuredWidth()) - cm.M(this.y);
            ei9Var.layout(M8, M7, ei9Var.getMeasuredWidth() + M8, ei9Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = cm.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = cm.M(this.w ? this.n - 6 : 23.0f);
            if (!on6.a0) {
                M10 = (i6 - imageView.getMeasuredWidth()) - M10;
            }
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = on6.a0 ? cm.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - cm.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = cm.M(this.x);
        int i3 = this.Q;
        ko koVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.V) != null) {
            koVar.c(TextUtils.ellipsize(charSequence, koVar.getPaint(), cm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.Q = size;
        boolean z = this.I;
        byte b = this.n;
        t3b t3bVar = this.b;
        t3b t3bVar2 = this.d;
        t3b t3bVar3 = this.a;
        if (z) {
            t3bVar3.measure(wz8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
            t3bVar.measure(wz8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
            koVar.measure(View.MeasureSpec.makeMeasureSpec((size - cm.M(this.n + 103)) - t3bVar3.getTextWidth(), on6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
            t3bVar2.measure(View.MeasureSpec.makeMeasureSpec((size - cm.M(this.n + 103)) - t3bVar3.getTextWidth(), on6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        } else {
            koVar.measure(View.MeasureSpec.makeMeasureSpec(size - cm.M(b), on6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
            t3bVar2.measure(View.MeasureSpec.makeMeasureSpec(size - cm.M(this.n), on6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(koVar.d(), t3bVar2.getTextWidth());
            t3bVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - cm.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
            t3bVar.measure(View.MeasureSpec.makeMeasureSpec((size - cm.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        }
        ei9 ei9Var = this.e;
        if (ei9Var.getVisibility() == 0) {
            ei9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(cm.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = null;
        ko koVar = this.c;
        koVar.c(null, false, true);
        ei9 ei9Var = this.e;
        ei9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof bi9) {
            ei9Var.setAnimation((bi9) drawable);
        } else {
            ei9Var.setImageDrawable(drawable);
        }
        ei9Var.setVisibility(0);
        koVar.setVisibility(8);
        this.h.setVisibility(8);
        ei9Var.setPadding(0, cm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = charSequence2;
        ko koVar = this.c;
        koVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, koVar.getPaint(), cm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        koVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(str, false);
        t3bVar.i(null);
        this.V = str2;
        ko koVar = this.c;
        koVar.c(TextUtils.ellipsize(str2, koVar.getPaint(), cm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        koVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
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
        t3b t3bVar = this.b;
        if (isEmpty) {
            t3bVar.setVisibility(8);
        } else {
            t3bVar.setVisibility(0);
            t3bVar.l(charSequence, false);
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
            pm pmVar = new pm(cm.M(30.0f), this);
            this.P = pmVar;
            if (this.K) {
                pmVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.H();
        }
        addOnAttachStateChangeListener(new tw8(imageReceiver, (byte) 1));
        imageReceiver.d0(str, "30_30", null, null, 0L);
        this.P.g(new or5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = charSequence2;
        ko koVar = this.c;
        koVar.c(charSequence2, false, true);
        ei9 ei9Var = this.e;
        ei9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof bi9) {
            ei9Var.setAnimation((bi9) drawable);
        } else {
            ei9Var.setImageDrawable(drawable);
        }
        ei9Var.setVisibility(0);
        koVar.setVisibility(0);
        this.h.setVisibility(8);
        ei9Var.setPadding(0, cm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        ei9 ei9Var = this.e;
        ei9Var.setVisibility(0);
        ko koVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, cm.q.x - ((pr5.h(charSequence, t3bVar.getTextPaint()) + cm.M(this.s)) + cm.M(16.0f)));
            this.V = charSequence2;
            koVar.c(TextUtils.ellipsize(charSequence2, koVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            koVar.c("", z, true);
        }
        koVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        ei9Var.setTranslationX(0.0f);
        ei9Var.setTranslationY(0.0f);
        ei9Var.setPadding(0, cm.M(7.0f), 0, 0);
        ei9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    @Override // c6c
    public final void updateColors() {
        f6c f6cVar = this.J;
        if (this.R || this.S) {
            try {
                a();
                return;
            } catch (Exception e) {
                pj4.g(e, true);
                return;
            }
        }
        try {
            int u0 = j6c.u0(j6c.s6, f6cVar);
            int u02 = j6c.u0(j6c.C6, f6cVar);
            int e2 = e(u0);
            int e3 = e(u02);
            if (e2 == u0 && e3 == u02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            pj4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        t3b t3bVar = this.a;
        t3bVar.l(charSequence, false);
        t3bVar.i(null);
        this.V = null;
        ko koVar = this.c;
        koVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        koVar.setVisibility(8);
        this.d.setVisibility(8);
        ei9 ei9Var = this.e;
        ei9Var.setVisibility(8);
        ei9Var.setPadding(0, cm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        pm pmVar = this.P;
        if (pmVar != null) {
            pmVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        ko koVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.V = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, koVar.getPaint(), cm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        koVar.c(ellipsize, z, true);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.P == null) {
            pm pmVar = new pm(cm.M(30.0f), this);
            this.P = pmVar;
            if (this.K) {
                pmVar.a();
            }
        }
        this.P.h(document, 1, true);
        invalidate();
    }

    public b3c(Context context, f6c f6cVar) {
        this(20, f6cVar, context, false, false);
    }

    public b3c(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public b3c(Context context) {
        this(20, null, context, false, false);
    }
}

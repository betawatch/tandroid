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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class btb extends FrameLayout implements bwb {
    public static final /* synthetic */ int a0 = 0;
    public boolean E;
    public boolean F;
    public final ewb G;
    public boolean H;
    public byte I;
    public boolean J;
    public float K;
    public float L;
    public nm M;
    public int N;
    public boolean O;
    public boolean P;
    public int Q;
    public PorterDuffColorFilter R;
    public CharSequence S;
    public boolean T;
    public Paint U;
    public boolean V;
    public int W;
    public final kua a;
    public final kua b;
    public final io c;
    public final kua d;
    public final ca9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public btb(int i, ewb ewbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.G = ewbVar;
        this.n = i;
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        hxb.W(kuaVar, z ? jwb.j5 : jwb.G6, ewbVar);
        kuaVar.setTextSize(16);
        kuaVar.setGravity(jh6.a0 ? 5 : 3);
        kuaVar.setImportantForAccessibility(2);
        addView(kuaVar, b1f.c(-1.0f, -2));
        kua kuaVar2 = new kua(context);
        this.b = kuaVar2;
        hxb.W(kuaVar2, z ? jwb.p5 : jwb.y6, ewbVar);
        kuaVar2.setTextSize(13);
        kuaVar2.setGravity(jh6.a0 ? 5 : 3);
        kuaVar2.setImportantForAccessibility(2);
        addView(kuaVar2, b1f.c(-1.0f, -2));
        io ioVar = new io(context, false, true, true);
        this.c = ioVar;
        hxb.U(ioVar, z ? jwb.n5 : jwb.I6, ewbVar);
        ioVar.setPadding(0, am.M(18.0f), 0, am.M(18.0f));
        ioVar.setTextSize(am.M(16.0f));
        ioVar.setGravity(jh6.a0 ? 3 : 5);
        ioVar.setImportantForAccessibility(2);
        ioVar.setTranslationY(am.M(-2.0f));
        addView(ioVar);
        kua kuaVar3 = new kua(context);
        this.d = kuaVar3;
        Boolean bool = Boolean.FALSE;
        if (!kuaVar3.Q) {
            kuaVar3.p0 = true;
            kuaVar3.r0 = bool;
            kuaVar3.m();
            kuaVar3.b();
        }
        kuaVar3.s0 = 18;
        kuaVar3.m();
        hxb.W(kuaVar3, z ? jwb.n5 : jwb.I6, ewbVar);
        kuaVar3.setGravity(jh6.a0 ? 3 : 5);
        kuaVar3.setTextSize(16);
        kuaVar3.setImportantForAccessibility(2);
        kuaVar3.setVisibility(8);
        addView(kuaVar3);
        ca9 ca9Var = new ca9(context);
        this.e = ca9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ca9Var.setScaleType(scaleType);
        hxb.s(ca9Var, z ? jwb.J5 : jwb.m6, ewbVar, PorterDuff.Mode.SRC_IN);
        addView(ca9Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, ewbVar);
            this.f = r3;
            int i2 = jwb.M6;
            int i3 = jwb.N6;
            int i4 = jwb.d6;
            r3.d(i2, i3, i4, i4);
            addView(this.f, b1f.d(37, 20.0f, (jh6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        wi4 wi4Var = new wi4();
        wi4Var.f = jwb.x0(null, jwb.Ak, false);
        wi4Var.n = false;
        spannableStringBuilder.setSpan(wi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        kua kuaVar = this.a;
        int intValue = kuaVar.getTag() instanceof Integer ? ((Integer) kuaVar.getTag()).intValue() : jwb.G6;
        ewb ewbVar = this.G;
        int w0 = jwb.w0(intValue, ewbVar);
        if (intValue != jwb.j5 && intValue != jwb.G6) {
            w0 = e(w0);
        }
        if (this.O) {
            kuaVar.setTextColor(w0);
        }
        if (this.P) {
            ca9 ca9Var = this.e;
            if (ca9Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) ca9Var.getTag()).intValue();
                int w02 = jwb.w0(intValue2, ewbVar);
                if (intValue2 != jwb.J5 && intValue2 != jwb.m6) {
                    w02 = e(w02);
                }
                if (w02 != this.Q || ca9Var.getColorFilter() != this.R) {
                    this.Q = w02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN);
                    this.R = porterDuffColorFilter;
                    ca9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(jwb.w0(jwb.y6, ewbVar)));
        int i = jwb.I6;
        this.c.setTextColor(e(jwb.w0(i, ewbVar)));
        this.d.setTextColor(e(jwb.w0(i, ewbVar)));
    }

    public final int c(boolean z) {
        return this.T ? z ? 52 : 58 : z ? 65 : 71;
    }

    public final boolean d() {
        Switch r0 = this.f;
        return r0 != null && r0.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f;
        if (this.J || this.L != 0.0f) {
            if (this.U == null) {
                Paint paint = new Paint(1);
                this.U = paint;
                paint.setColor(jwb.w0(jwb.O5, this.G));
            }
            boolean z = this.V;
            float f2 = this.K;
            if (z) {
                f = f2 + 0.016f;
                this.K = f;
                if (f > 1.0f) {
                    this.K = 1.0f;
                    this.V = false;
                    f = 1.0f;
                }
            } else {
                f = f2 - 0.016f;
                this.K = f;
                if (f < 0.0f) {
                    this.K = 0.0f;
                    this.V = true;
                    f = 0.0f;
                }
            }
            int i = this.W;
            if (i > 0) {
                this.W = i - 15;
            } else {
                boolean z2 = this.J;
                float f3 = this.L;
                if (z2) {
                    if (f3 != 1.0f) {
                        float f4 = f3 + 0.10666667f;
                        this.L = f4;
                        if (f4 > 1.0f) {
                            this.L = 1.0f;
                        }
                    }
                } else if (f3 != 0.0f) {
                    float f5 = f3 - 0.10666667f;
                    this.L = f5;
                    if (f5 < 0.0f) {
                        this.L = 0.0f;
                    }
                }
            }
            this.U.setAlpha((int) (((f * 0.4f) + 0.6f) * this.L * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = am.P;
            rectF.set((getMeasuredWidth() - am.M(21.0f)) - am.M(this.I), measuredHeight - am.M(3.0f), getMeasuredWidth() - am.M(21.0f), am.M(3.0f) + measuredHeight);
            if (jh6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, am.M(3.0f), am.M(3.0f), this.U);
            invalidate();
        }
        float f6 = 1.0f - this.L;
        nm nmVar = this.M;
        this.c.setAlpha(f6 * (nmVar == null ? 1.0f : 1.0f - nmVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.L;
        nm nmVar2 = this.M;
        this.d.setAlpha(f7 * (nmVar2 == null ? 1.0f : 1.0f - nmVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        nm nmVar3 = this.M;
        if (nmVar3 != null) {
            nmVar3.setBounds((getWidth() - this.M.s) - am.M(18.0f), (getHeight() - this.M.s) / 2, getWidth() - am.M(18.0f), (getHeight() + this.M.s) / 2);
            this.M.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        ca9 ca9Var = this.e;
        ca9Var.setVisibility(0);
        ca9Var.setPadding(am.M(2.0f), am.M(2.0f), am.M(2.0f), am.M(2.0f));
        ca9Var.setTranslationX(am.M(jh6.a0 ? 0.0f : -3.0f));
        ca9Var.setImageResource(i3);
        this.P = false;
        ca9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ewb ewbVar = this.G;
        boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
        za7 za7Var = new za7((byte) 1);
        za7Var.b(i, i2);
        za7Var.b = b;
        ca9Var.setBackground(za7Var);
    }

    public final void g(int i, int i2) {
        ewb ewbVar = this.G;
        int w0 = jwb.w0(i2, ewbVar);
        kua kuaVar = this.a;
        kuaVar.setTextColor(w0);
        kuaVar.setTag(Integer.valueOf(i2));
        this.O = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(jwb.w0(i, ewbVar), PorterDuff.Mode.SRC_IN);
            ca9 ca9Var = this.e;
            ca9Var.setColorFilter(porterDuffColorFilter);
            ca9Var.setTag(Integer.valueOf(i));
            this.P = true;
        }
        a();
    }

    public Switch getCheckBox() {
        return this.f;
    }

    public int getDefaultImageLeft() {
        return this.T ? 16 : 21;
    }

    public ca9 getImageView() {
        return this.e;
    }

    public kua getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public io getValueTextView() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(int i, boolean z, boolean z2) {
        this.J = z;
        this.I = i;
        if (!z2) {
            this.L = z ? 1.0f : 0.0f;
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
        kua kuaVar = this.a;
        if (i <= 0) {
            kuaVar.i(null);
            return;
        }
        kuaVar.i(new rc(i, this.G, getContext(), false));
        kuaVar.setDrawablePadding(am.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        this.e.setVisibility(8);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(str, false);
        kuaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.G);
            this.f = r11;
            int i3 = jwb.M6;
            int i4 = jwb.N6;
            int i5 = jwb.d6;
            r11.d(i3, i4, i5, i5);
            addView(this.f, b1f.d(37, 20.0f, (jh6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(str, false);
        kuaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        ca9 ca9Var = this.e;
        ca9Var.setVisibility(0);
        ca9Var.setPadding(0, am.M(7.0f), 0, 0);
        ca9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        ca9 ca9Var = this.e;
        ca9Var.setImageResource(i);
        ca9Var.setVisibility(0);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        ca9Var.setPadding(0, am.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            ewb ewbVar = this.G;
            Paint e = ewbVar != null ? ewbVar.e("paintDivider") : null;
            if (e == null) {
                e = jwb.j0;
            }
            Paint paint = e;
            int M = am.M(this.e.getVisibility() == 0 ? this.E ? 72 : this.s : this.n);
            float f = jh6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!jh6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        kua kuaVar = this.a;
        CharSequence text = kuaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        io ioVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = ioVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(kuaVar.getText());
            if (!TextUtils.isEmpty(ioVar.getText())) {
                sb.append('\n');
                sb.append(ioVar.getText());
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
        kua kuaVar = this.d;
        int textHeight = kuaVar.getTextHeight();
        io ioVar = this.c;
        int max = ((i5 - Math.max(textHeight, ioVar.getTextHeight())) / 2) + 1;
        int M2 = jh6.a0 ? am.M(this.n - 6) : (i6 - ioVar.getMeasuredWidth()) - am.M(this.n - 6);
        if (this.F && !jh6.a0) {
            M2 = (i6 - ioVar.getMeasuredWidth()) - am.M(this.n);
        }
        ioVar.layout(M2, max, ioVar.getMeasuredWidth() + M2, ioVar.getMeasuredHeight() + max);
        int M3 = jh6.a0 ? am.M(this.n - 6) : (i6 - kuaVar.getMeasuredWidth()) - am.M(this.n - 6);
        kuaVar.layout(M3, max, kuaVar.getMeasuredWidth() + M3, kuaVar.getMeasuredHeight() + max);
        boolean z2 = jh6.a0;
        ca9 ca9Var = this.e;
        kua kuaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - kuaVar2.getMeasuredWidth()) - am.M(ca9Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = am.M(ca9Var.getVisibility() == 0 ? this.s : this.n);
        }
        kua kuaVar3 = this.b;
        if (kuaVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = am.M(1.0f) + zr8.E(f, (i5 - kuaVar2.getTextHeight()) - kuaVar3.getTextHeight(), 2);
            kuaVar2.layout(M, M4, kuaVar2.getMeasuredWidth() + M, kuaVar2.getMeasuredHeight() + M4);
            int M5 = am.M(f) + kuaVar2.getTextHeight() + M4;
            kuaVar3.layout(M, M5, kuaVar3.getMeasuredWidth() + M, kuaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = am.M(1.0f) + ((i5 - kuaVar2.getTextHeight()) / 2);
            kuaVar2.layout(M, M6, kuaVar2.getMeasuredWidth() + M, kuaVar2.getMeasuredHeight() + M6);
        }
        if (ca9Var.getVisibility() == 0) {
            int M7 = am.M(1.0f) + ((((i5 - ca9Var.getMeasuredHeight()) / 2) + am.M(this.x > 50 ? 0.0f : 2.0f)) - ca9Var.getPaddingTop());
            int M8 = !jh6.a0 ? am.M(this.y) : (i6 - ca9Var.getMeasuredWidth()) - am.M(this.y);
            ca9Var.layout(M8, M7, ca9Var.getMeasuredWidth() + M8, ca9Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = am.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = am.M(this.w ? this.n - 6 : 23.0f);
            if (!jh6.a0) {
                M10 = (i6 - imageView.getMeasuredWidth()) - M10;
            }
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = jh6.a0 ? am.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - am.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = am.M(this.x);
        int i3 = this.N;
        io ioVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.S) != null) {
            ioVar.c(TextUtils.ellipsize(charSequence, ioVar.getPaint(), am.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.N = size;
        boolean z = this.F;
        byte b = this.n;
        kua kuaVar = this.b;
        kua kuaVar2 = this.d;
        kua kuaVar3 = this.a;
        if (z) {
            kuaVar3.measure(zr8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
            kuaVar.measure(zr8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
            ioVar.measure(View.MeasureSpec.makeMeasureSpec((size - am.M(this.n + 103)) - kuaVar3.getTextWidth(), jh6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
            kuaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - am.M(this.n + 103)) - kuaVar3.getTextWidth(), jh6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        } else {
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(size - am.M(b), jh6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
            kuaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - am.M(this.n), jh6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(ioVar.d(), kuaVar2.getTextWidth());
            kuaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - am.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
            kuaVar.measure(View.MeasureSpec.makeMeasureSpec((size - am.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        }
        ca9 ca9Var = this.e;
        if (ca9Var.getVisibility() == 0) {
            ca9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(am.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        ca9 ca9Var = this.e;
        ca9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof z99) {
            ca9Var.setAnimation((z99) drawable);
        } else {
            ca9Var.setImageDrawable(drawable);
        }
        ca9Var.setVisibility(0);
        ioVar.setVisibility(8);
        this.h.setVisibility(8);
        ca9Var.setPadding(0, am.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = charSequence2;
        io ioVar = this.c;
        ioVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, ioVar.getPaint(), am.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        ioVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(str, false);
        kuaVar.i(null);
        this.S = str2;
        io ioVar = this.c;
        ioVar.c(TextUtils.ellipsize(str2, ioVar.getPaint(), am.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        ioVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void s(CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        u(charSequence, charSequence2, false, i, z);
    }

    public void setChecked(boolean z) {
        this.f.c(z, true);
    }

    public void setCompactLayout(boolean z) {
        this.T = z;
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
        if (this.F != z) {
            this.F = z;
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        kua kuaVar = this.b;
        if (isEmpty) {
            kuaVar.setVisibility(8);
        } else {
            kuaVar.setVisibility(0);
            kuaVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.O = false;
        this.a.setTextColor(i);
    }

    public void setValueImageAlignedToValue(boolean z) {
        if (this.w != z) {
            this.w = z;
            requestLayout();
        }
    }

    public void setValueSticker(String str) {
        if (this.M == null) {
            nm nmVar = new nm(am.M(30.0f), this);
            this.M = nmVar;
            if (this.H) {
                nmVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new wo8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.M.g(new wl5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = charSequence2;
        io ioVar = this.c;
        ioVar.c(charSequence2, false, true);
        ca9 ca9Var = this.e;
        ca9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof z99) {
            ca9Var.setAnimation((z99) drawable);
        } else {
            ca9Var.setImageDrawable(drawable);
        }
        ca9Var.setVisibility(0);
        ioVar.setVisibility(0);
        this.h.setVisibility(8);
        ca9Var.setPadding(0, am.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        ca9 ca9Var = this.e;
        ca9Var.setVisibility(0);
        io ioVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, am.q.x - ((xl5.h(charSequence, kuaVar.getTextPaint()) + am.M(this.s)) + am.M(16.0f)));
            this.S = charSequence2;
            ioVar.c(TextUtils.ellipsize(charSequence2, ioVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            ioVar.c("", z, true);
        }
        ioVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        ca9Var.setTranslationX(0.0f);
        ca9Var.setTranslationY(0.0f);
        ca9Var.setPadding(0, am.M(7.0f), 0, 0);
        ca9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    @Override // bwb
    public final void updateColors() {
        ewb ewbVar = this.G;
        if (this.O || this.P) {
            try {
                a();
                return;
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        try {
            int w0 = jwb.w0(jwb.y6, ewbVar);
            int w02 = jwb.w0(jwb.I6, ewbVar);
            int e2 = e(w0);
            int e3 = e(w02);
            if (e2 == w0 && e3 == w02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            lf4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        kua kuaVar = this.a;
        kuaVar.l(charSequence, false);
        kuaVar.i(null);
        this.S = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        ca9 ca9Var = this.e;
        ca9Var.setVisibility(8);
        ca9Var.setPadding(0, am.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        nm nmVar = this.M;
        if (nmVar != null) {
            nmVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        io ioVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.S = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, ioVar.getPaint(), am.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        ioVar.c(ellipsize, z, true);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.M == null) {
            nm nmVar = new nm(am.M(30.0f), this);
            this.M = nmVar;
            if (this.H) {
                nmVar.a();
            }
        }
        this.M.h(document, 1, true);
        invalidate();
    }

    public btb(Context context, ewb ewbVar) {
        this(20, ewbVar, context, false, false);
    }

    public btb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public btb(Context context) {
        this(20, null, context, false, false);
    }
}

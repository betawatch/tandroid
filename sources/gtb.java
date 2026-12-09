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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class gtb extends FrameLayout implements fwb {
    public static final /* synthetic */ int W = 0;
    public boolean E;
    public final iwb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public om L;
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
    public final qua a;
    public final qua b;
    public final io c;
    public final qua d;
    public final la9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public gtb(int i, iwb iwbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.w = (byte) 50;
        this.x = 21;
        this.F = iwbVar;
        this.n = i;
        qua quaVar = new qua(context);
        this.a = quaVar;
        lxb.W(quaVar, z ? nwb.j5 : nwb.G6, iwbVar);
        quaVar.setTextSize(16);
        quaVar.setGravity(kh6.a0 ? 5 : 3);
        quaVar.setImportantForAccessibility(2);
        addView(quaVar, k1f.c(-1.0f, -2));
        qua quaVar2 = new qua(context);
        this.b = quaVar2;
        lxb.W(quaVar2, z ? nwb.p5 : nwb.y6, iwbVar);
        quaVar2.setTextSize(13);
        quaVar2.setGravity(kh6.a0 ? 5 : 3);
        quaVar2.setImportantForAccessibility(2);
        addView(quaVar2, k1f.c(-1.0f, -2));
        io ioVar = new io(context, false, true, true);
        this.c = ioVar;
        lxb.U(ioVar, z ? nwb.n5 : nwb.I6, iwbVar);
        ioVar.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        ioVar.setTextSize(bm.M(16.0f));
        ioVar.setGravity(kh6.a0 ? 3 : 5);
        ioVar.setImportantForAccessibility(2);
        ioVar.setTranslationY(bm.M(-2.0f));
        addView(ioVar);
        qua quaVar3 = new qua(context);
        this.d = quaVar3;
        Boolean bool = Boolean.FALSE;
        if (!quaVar3.Q) {
            quaVar3.p0 = true;
            quaVar3.r0 = bool;
            quaVar3.m();
            quaVar3.b();
        }
        quaVar3.s0 = 18;
        quaVar3.m();
        lxb.W(quaVar3, z ? nwb.n5 : nwb.I6, iwbVar);
        quaVar3.setGravity(kh6.a0 ? 3 : 5);
        quaVar3.setTextSize(16);
        quaVar3.setImportantForAccessibility(2);
        quaVar3.setVisibility(8);
        addView(quaVar3);
        la9 la9Var = new la9(context);
        this.e = la9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        la9Var.setScaleType(scaleType);
        lxb.s(la9Var, z ? nwb.J5 : nwb.m6, iwbVar, PorterDuff.Mode.SRC_IN);
        addView(la9Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, iwbVar);
            this.f = r3;
            int i2 = nwb.M6;
            int i3 = nwb.N6;
            int i4 = nwb.d6;
            r3.d(i2, i3, i4, i4);
            addView(this.f, k1f.d(37, 20.0f, (kh6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        xi4 xi4Var = new xi4();
        xi4Var.f = nwb.x0(null, nwb.Ak, false);
        xi4Var.n = false;
        spannableStringBuilder.setSpan(xi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        qua quaVar = this.a;
        int intValue = quaVar.getTag() instanceof Integer ? ((Integer) quaVar.getTag()).intValue() : nwb.G6;
        iwb iwbVar = this.F;
        int w0 = nwb.w0(intValue, iwbVar);
        if (intValue != nwb.j5 && intValue != nwb.G6) {
            w0 = e(w0);
        }
        if (this.N) {
            quaVar.setTextColor(w0);
        }
        if (this.O) {
            la9 la9Var = this.e;
            if (la9Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) la9Var.getTag()).intValue();
                int w02 = nwb.w0(intValue2, iwbVar);
                if (intValue2 != nwb.J5 && intValue2 != nwb.m6) {
                    w02 = e(w02);
                }
                if (w02 != this.P || la9Var.getColorFilter() != this.Q) {
                    this.P = w02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    la9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(nwb.w0(nwb.y6, iwbVar)));
        int i = nwb.I6;
        this.c.setTextColor(e(nwb.w0(i, iwbVar)));
        this.d.setTextColor(e(nwb.w0(i, iwbVar)));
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
                paint.setColor(nwb.w0(nwb.O5, this.F));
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
            RectF rectF = bm.P;
            rectF.set((getMeasuredWidth() - bm.M(21.0f)) - bm.M(this.H), measuredHeight - bm.M(3.0f), getMeasuredWidth() - bm.M(21.0f), bm.M(3.0f) + measuredHeight);
            if (kh6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), this.T);
            invalidate();
        }
        float f6 = 1.0f - this.K;
        om omVar = this.L;
        this.c.setAlpha(f6 * (omVar == null ? 1.0f : 1.0f - omVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.K;
        om omVar2 = this.L;
        this.d.setAlpha(f7 * (omVar2 == null ? 1.0f : 1.0f - omVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        om omVar3 = this.L;
        if (omVar3 != null) {
            omVar3.setBounds((getWidth() - this.L.s) - bm.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - bm.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        la9 la9Var = this.e;
        la9Var.setVisibility(0);
        la9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        la9Var.setTranslationX(bm.M(kh6.a0 ? 0.0f : -3.0f));
        la9Var.setImageResource(i3);
        this.O = false;
        la9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        iwb iwbVar = this.F;
        boolean b = iwbVar != null ? iwbVar.b() : nwb.I.o();
        mb7 mb7Var = new mb7((byte) 1);
        mb7Var.b(i, i2);
        mb7Var.b = b;
        la9Var.setBackground(mb7Var);
    }

    public final void g(int i, int i2) {
        iwb iwbVar = this.F;
        int w0 = nwb.w0(i2, iwbVar);
        qua quaVar = this.a;
        quaVar.setTextColor(w0);
        quaVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(nwb.w0(i, iwbVar), PorterDuff.Mode.SRC_IN);
            la9 la9Var = this.e;
            la9Var.setColorFilter(porterDuffColorFilter);
            la9Var.setTag(Integer.valueOf(i));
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

    public la9 getImageView() {
        return this.e;
    }

    public qua getTextView() {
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
        qua quaVar = this.a;
        if (i <= 0) {
            quaVar.i(null);
            return;
        }
        quaVar.i(new sc(i, this.F, getContext(), false));
        quaVar.setDrawablePadding(bm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        this.e.setVisibility(8);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(str, false);
        quaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i3 = nwb.M6;
            int i4 = nwb.N6;
            int i5 = nwb.d6;
            r11.d(i3, i4, i5, i5);
            addView(this.f, k1f.d(37, 20.0f, (kh6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(str, false);
        quaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        la9 la9Var = this.e;
        la9Var.setVisibility(0);
        la9Var.setPadding(0, bm.M(7.0f), 0, 0);
        la9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        la9 la9Var = this.e;
        la9Var.setImageResource(i);
        la9Var.setVisibility(0);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        la9Var.setPadding(0, bm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        om omVar = this.L;
        if (omVar != null) {
            omVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        om omVar = this.L;
        if (omVar != null) {
            omVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            iwb iwbVar = this.F;
            Paint e = iwbVar != null ? iwbVar.e("paintDivider") : null;
            if (e == null) {
                e = nwb.j0;
            }
            Paint paint = e;
            int M = bm.M(this.e.getVisibility() == 0 ? this.y ? 72 : this.s : this.n);
            float f = kh6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!kh6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        qua quaVar = this.a;
        CharSequence text = quaVar.getText();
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
            sb.append(quaVar.getText());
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
        qua quaVar = this.d;
        int textHeight = quaVar.getTextHeight();
        io ioVar = this.c;
        int max = ((i5 - Math.max(textHeight, ioVar.getTextHeight())) / 2) + 1;
        int M2 = kh6.a0 ? bm.M(this.n - 6) : (i6 - ioVar.getMeasuredWidth()) - bm.M(this.n - 6);
        if (this.E && !kh6.a0) {
            M2 = (i6 - ioVar.getMeasuredWidth()) - bm.M(this.n);
        }
        ioVar.layout(M2, max, ioVar.getMeasuredWidth() + M2, ioVar.getMeasuredHeight() + max);
        int M3 = kh6.a0 ? bm.M(this.n - 6) : (i6 - quaVar.getMeasuredWidth()) - bm.M(this.n - 6);
        quaVar.layout(M3, max, quaVar.getMeasuredWidth() + M3, quaVar.getMeasuredHeight() + max);
        boolean z2 = kh6.a0;
        la9 la9Var = this.e;
        qua quaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - quaVar2.getMeasuredWidth()) - bm.M(la9Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = bm.M(la9Var.getVisibility() == 0 ? this.s : this.n);
        }
        qua quaVar3 = this.b;
        if (quaVar3.getVisibility() == 0) {
            float f = this.w > 50 ? 4 : 2;
            int M4 = bm.M(1.0f) + js8.E(f, (i5 - quaVar2.getTextHeight()) - quaVar3.getTextHeight(), 2);
            quaVar2.layout(M, M4, quaVar2.getMeasuredWidth() + M, quaVar2.getMeasuredHeight() + M4);
            int M5 = bm.M(f) + quaVar2.getTextHeight() + M4;
            quaVar3.layout(M, M5, quaVar3.getMeasuredWidth() + M, quaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = bm.M(1.0f) + ((i5 - quaVar2.getTextHeight()) / 2);
            quaVar2.layout(M, M6, quaVar2.getMeasuredWidth() + M, quaVar2.getMeasuredHeight() + M6);
        }
        if (la9Var.getVisibility() == 0) {
            int M7 = bm.M(1.0f) + ((((i5 - la9Var.getMeasuredHeight()) / 2) + bm.M(this.w > 50 ? 0.0f : 2.0f)) - la9Var.getPaddingTop());
            int M8 = !kh6.a0 ? bm.M(this.x) : (i6 - la9Var.getMeasuredWidth()) - bm.M(this.x);
            la9Var.layout(M8, M7, la9Var.getMeasuredWidth() + M8, la9Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = bm.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = kh6.a0 ? bm.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - bm.M(23.0f);
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = kh6.a0 ? bm.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - bm.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(this.w);
        int i3 = this.M;
        io ioVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.R) != null) {
            ioVar.c(TextUtils.ellipsize(charSequence, ioVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        qua quaVar = this.b;
        qua quaVar2 = this.d;
        qua quaVar3 = this.a;
        if (z) {
            quaVar3.measure(js8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            quaVar.measure(js8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            ioVar.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 103)) - quaVar3.getTextWidth(), kh6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            quaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 103)) - quaVar3.getTextWidth(), kh6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        } else {
            ioVar.measure(View.MeasureSpec.makeMeasureSpec(size - bm.M(b), kh6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            quaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - bm.M(this.n), kh6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(ioVar.d(), quaVar2.getTextWidth());
            quaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - bm.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            quaVar.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        la9 la9Var = this.e;
        if (la9Var.getVisibility() == 0) {
            la9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(bm.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        la9 la9Var = this.e;
        la9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof ia9) {
            la9Var.setAnimation((ia9) drawable);
        } else {
            la9Var.setImageDrawable(drawable);
        }
        la9Var.setVisibility(0);
        ioVar.setVisibility(8);
        this.h.setVisibility(8);
        la9Var.setPadding(0, bm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = charSequence2;
        io ioVar = this.c;
        ioVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, ioVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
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
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(str, false);
        quaVar.i(null);
        this.R = str2;
        io ioVar = this.c;
        ioVar.c(TextUtils.ellipsize(str2, ioVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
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
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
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
        qua quaVar = this.b;
        if (isEmpty) {
            quaVar.setVisibility(8);
        } else {
            quaVar.setVisibility(0);
            quaVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            om omVar = new om(bm.M(30.0f), this);
            this.L = omVar;
            if (this.G) {
                omVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new gp8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new xl5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = charSequence2;
        io ioVar = this.c;
        ioVar.c(charSequence2, false, true);
        la9 la9Var = this.e;
        la9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof ia9) {
            la9Var.setAnimation((ia9) drawable);
        } else {
            la9Var.setImageDrawable(drawable);
        }
        la9Var.setVisibility(0);
        ioVar.setVisibility(0);
        this.h.setVisibility(8);
        la9Var.setPadding(0, bm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        la9 la9Var = this.e;
        la9Var.setVisibility(0);
        io ioVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, bm.q.x - ((yl5.h(charSequence, quaVar.getTextPaint()) + bm.M(this.s)) + bm.M(16.0f)));
            this.R = charSequence2;
            ioVar.c(TextUtils.ellipsize(charSequence2, ioVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            ioVar.c("", z, true);
        }
        ioVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        la9Var.setTranslationX(0.0f);
        la9Var.setTranslationY(0.0f);
        la9Var.setPadding(0, bm.M(7.0f), 0, 0);
        la9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    @Override // fwb
    public final void updateColors() {
        iwb iwbVar = this.F;
        if (this.N || this.O) {
            try {
                a();
                return;
            } catch (Exception e) {
                mf4.g(e, true);
                return;
            }
        }
        try {
            int w0 = nwb.w0(nwb.y6, iwbVar);
            int w02 = nwb.w0(nwb.I6, iwbVar);
            int e2 = e(w0);
            int e3 = e(w02);
            if (e2 == w0 && e3 == w02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            mf4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qua quaVar = this.a;
        quaVar.l(charSequence, false);
        quaVar.i(null);
        this.R = null;
        io ioVar = this.c;
        ioVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        ioVar.setVisibility(8);
        this.d.setVisibility(8);
        la9 la9Var = this.e;
        la9Var.setVisibility(8);
        la9Var.setPadding(0, bm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.L;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        io ioVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, ioVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        ioVar.c(ellipsize, z, true);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            om omVar = new om(bm.M(30.0f), this);
            this.L = omVar;
            if (this.G) {
                omVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public gtb(Context context, iwb iwbVar) {
        this(20, iwbVar, context, false, false);
    }

    public gtb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public gtb(Context context) {
        this(20, null, context, false, false);
    }
}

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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class avb extends FrameLayout implements zxb {
    public static final /* synthetic */ int a0 = 0;
    public boolean E;
    public boolean F;
    public final cyb G;
    public boolean H;
    public byte I;
    public boolean J;
    public float K;
    public float L;
    public om M;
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
    public final yva a;
    public final yva b;
    public final jo c;
    public final yva d;
    public final jb9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public avb(int i, cyb cybVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.G = cybVar;
        this.n = i;
        yva yvaVar = new yva(context);
        this.a = yvaVar;
        izb.W(yvaVar, z ? gyb.d5 : gyb.A6, cybVar);
        yvaVar.setTextSize(16);
        yvaVar.setGravity(ki6.a0 ? 5 : 3);
        yvaVar.setImportantForAccessibility(2);
        addView(yvaVar, l3f.c(-1.0f, -2));
        yva yvaVar2 = new yva(context);
        this.b = yvaVar2;
        izb.W(yvaVar2, z ? gyb.j5 : gyb.s6, cybVar);
        yvaVar2.setTextSize(13);
        yvaVar2.setGravity(ki6.a0 ? 5 : 3);
        yvaVar2.setImportantForAccessibility(2);
        addView(yvaVar2, l3f.c(-1.0f, -2));
        jo joVar = new jo(context, false, true, true);
        this.c = joVar;
        izb.U(joVar, z ? gyb.h5 : gyb.C6, cybVar);
        joVar.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        joVar.setTextSize(bm.M(16.0f));
        joVar.setGravity(ki6.a0 ? 3 : 5);
        joVar.setImportantForAccessibility(2);
        joVar.setTranslationY(bm.M(-2.0f));
        addView(joVar);
        yva yvaVar3 = new yva(context);
        this.d = yvaVar3;
        Boolean bool = Boolean.FALSE;
        if (!yvaVar3.Q) {
            yvaVar3.p0 = true;
            yvaVar3.r0 = bool;
            yvaVar3.m();
            yvaVar3.b();
        }
        yvaVar3.s0 = 18;
        yvaVar3.m();
        izb.W(yvaVar3, z ? gyb.h5 : gyb.C6, cybVar);
        yvaVar3.setGravity(ki6.a0 ? 3 : 5);
        yvaVar3.setTextSize(16);
        yvaVar3.setImportantForAccessibility(2);
        yvaVar3.setVisibility(8);
        addView(yvaVar3);
        jb9 jb9Var = new jb9(context);
        this.e = jb9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        jb9Var.setScaleType(scaleType);
        izb.s(jb9Var, z ? gyb.D5 : gyb.g6, cybVar, PorterDuff.Mode.SRC_IN);
        addView(jb9Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, cybVar);
            this.f = r3;
            int i2 = gyb.G6;
            int i3 = gyb.H6;
            int i4 = gyb.X5;
            r3.d(i2, i3, i4, i4);
            addView(this.f, l3f.d(37, 20.0f, (ki6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        lj4 lj4Var = new lj4();
        lj4Var.f = gyb.v0(null, gyb.uk, false);
        lj4Var.n = false;
        spannableStringBuilder.setSpan(lj4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        yva yvaVar = this.a;
        int intValue = yvaVar.getTag() instanceof Integer ? ((Integer) yvaVar.getTag()).intValue() : gyb.A6;
        cyb cybVar = this.G;
        int u0 = gyb.u0(intValue, cybVar);
        if (intValue != gyb.d5 && intValue != gyb.A6) {
            u0 = e(u0);
        }
        if (this.O) {
            yvaVar.setTextColor(u0);
        }
        if (this.P) {
            jb9 jb9Var = this.e;
            if (jb9Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) jb9Var.getTag()).intValue();
                int u02 = gyb.u0(intValue2, cybVar);
                if (intValue2 != gyb.D5 && intValue2 != gyb.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.Q || jb9Var.getColorFilter() != this.R) {
                    this.Q = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.R = porterDuffColorFilter;
                    jb9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(gyb.u0(gyb.s6, cybVar)));
        int i = gyb.C6;
        this.c.setTextColor(e(gyb.u0(i, cybVar)));
        this.d.setTextColor(e(gyb.u0(i, cybVar)));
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
                paint.setColor(gyb.u0(gyb.I5, this.G));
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
            RectF rectF = bm.P;
            rectF.set((getMeasuredWidth() - bm.M(21.0f)) - bm.M(this.I), measuredHeight - bm.M(3.0f), getMeasuredWidth() - bm.M(21.0f), bm.M(3.0f) + measuredHeight);
            if (ki6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), this.U);
            invalidate();
        }
        float f6 = 1.0f - this.L;
        om omVar = this.M;
        this.c.setAlpha(f6 * (omVar == null ? 1.0f : 1.0f - omVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.L;
        om omVar2 = this.M;
        this.d.setAlpha(f7 * (omVar2 == null ? 1.0f : 1.0f - omVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        om omVar3 = this.M;
        if (omVar3 != null) {
            omVar3.setBounds((getWidth() - this.M.s) - bm.M(18.0f), (getHeight() - this.M.s) / 2, getWidth() - bm.M(18.0f), (getHeight() + this.M.s) / 2);
            this.M.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        jb9 jb9Var = this.e;
        jb9Var.setVisibility(0);
        jb9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        jb9Var.setTranslationX(bm.M(ki6.a0 ? 0.0f : -3.0f));
        jb9Var.setImageResource(i3);
        this.P = false;
        jb9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        cyb cybVar = this.G;
        boolean a = cybVar != null ? cybVar.a() : gyb.I.o();
        ac7 ac7Var = new ac7((byte) 1);
        ac7Var.b(i, i2);
        ac7Var.b = a;
        jb9Var.setBackground(ac7Var);
    }

    public final void g(int i, int i2) {
        cyb cybVar = this.G;
        int u0 = gyb.u0(i2, cybVar);
        yva yvaVar = this.a;
        yvaVar.setTextColor(u0);
        yvaVar.setTag(Integer.valueOf(i2));
        this.O = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(gyb.u0(i, cybVar), PorterDuff.Mode.SRC_IN);
            jb9 jb9Var = this.e;
            jb9Var.setColorFilter(porterDuffColorFilter);
            jb9Var.setTag(Integer.valueOf(i));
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

    public jb9 getImageView() {
        return this.e;
    }

    public yva getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public jo getValueTextView() {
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
        yva yvaVar = this.a;
        if (i <= 0) {
            yvaVar.i(null);
            return;
        }
        yvaVar.i(new sc(i, this.G, getContext(), false));
        yvaVar.setDrawablePadding(bm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        yva yvaVar = this.a;
        yvaVar.l(charSequence, false);
        yvaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        this.e.setVisibility(8);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        yva yvaVar = this.a;
        yvaVar.l(charSequence, false);
        yvaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        yva yvaVar = this.a;
        yvaVar.l(str, false);
        yvaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.G);
            this.f = r11;
            int i3 = gyb.G6;
            int i4 = gyb.H6;
            int i5 = gyb.X5;
            r11.d(i3, i4, i5, i5);
            addView(this.f, l3f.d(37, 20.0f, (ki6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        yva yvaVar = this.a;
        yvaVar.l(str, false);
        yvaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        jb9 jb9Var = this.e;
        jb9Var.setVisibility(0);
        jb9Var.setPadding(0, bm.M(7.0f), 0, 0);
        jb9Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        yva yvaVar = this.a;
        yvaVar.l(charSequence, false);
        yvaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        jb9 jb9Var = this.e;
        jb9Var.setImageResource(i);
        jb9Var.setVisibility(0);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        jb9Var.setPadding(0, bm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H = true;
        om omVar = this.M;
        if (omVar != null) {
            omVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H = false;
        om omVar = this.M;
        if (omVar != null) {
            omVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            cyb cybVar = this.G;
            Paint c = cybVar != null ? cybVar.c("paintDivider") : null;
            if (c == null) {
                c = gyb.h0;
            }
            Paint paint = c;
            int M = bm.M(this.e.getVisibility() == 0 ? this.E ? 72 : this.s : this.n);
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
        yva yvaVar = this.a;
        CharSequence text = yvaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        jo joVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = joVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(yvaVar.getText());
            if (!TextUtils.isEmpty(joVar.getText())) {
                sb.append('\n');
                sb.append(joVar.getText());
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
        yva yvaVar = this.d;
        int textHeight = yvaVar.getTextHeight();
        jo joVar = this.c;
        int max = ((i5 - Math.max(textHeight, joVar.getTextHeight())) / 2) + 1;
        int M2 = ki6.a0 ? bm.M(this.n - 6) : (i6 - joVar.getMeasuredWidth()) - bm.M(this.n - 6);
        if (this.F && !ki6.a0) {
            M2 = (i6 - joVar.getMeasuredWidth()) - bm.M(this.n);
        }
        joVar.layout(M2, max, joVar.getMeasuredWidth() + M2, joVar.getMeasuredHeight() + max);
        int M3 = ki6.a0 ? bm.M(this.n - 6) : (i6 - yvaVar.getMeasuredWidth()) - bm.M(this.n - 6);
        yvaVar.layout(M3, max, yvaVar.getMeasuredWidth() + M3, yvaVar.getMeasuredHeight() + max);
        boolean z2 = ki6.a0;
        jb9 jb9Var = this.e;
        yva yvaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - yvaVar2.getMeasuredWidth()) - bm.M(jb9Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = bm.M(jb9Var.getVisibility() == 0 ? this.s : this.n);
        }
        yva yvaVar3 = this.b;
        if (yvaVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = bm.M(1.0f) + ft8.E(f, (i5 - yvaVar2.getTextHeight()) - yvaVar3.getTextHeight(), 2);
            yvaVar2.layout(M, M4, yvaVar2.getMeasuredWidth() + M, yvaVar2.getMeasuredHeight() + M4);
            int M5 = bm.M(f) + yvaVar2.getTextHeight() + M4;
            yvaVar3.layout(M, M5, yvaVar3.getMeasuredWidth() + M, yvaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = bm.M(1.0f) + ((i5 - yvaVar2.getTextHeight()) / 2);
            yvaVar2.layout(M, M6, yvaVar2.getMeasuredWidth() + M, yvaVar2.getMeasuredHeight() + M6);
        }
        if (jb9Var.getVisibility() == 0) {
            int M7 = bm.M(1.0f) + ((((i5 - jb9Var.getMeasuredHeight()) / 2) + bm.M(this.x > 50 ? 0.0f : 2.0f)) - jb9Var.getPaddingTop());
            int M8 = !ki6.a0 ? bm.M(this.y) : (i6 - jb9Var.getMeasuredWidth()) - bm.M(this.y);
            jb9Var.layout(M8, M7, jb9Var.getMeasuredWidth() + M8, jb9Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = bm.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = bm.M(this.w ? this.n - 6 : 23.0f);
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
        int M11 = ki6.a0 ? bm.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - bm.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(this.x);
        int i3 = this.N;
        jo joVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.S) != null) {
            joVar.c(TextUtils.ellipsize(charSequence, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.N = size;
        boolean z = this.F;
        byte b = this.n;
        yva yvaVar = this.b;
        yva yvaVar2 = this.d;
        yva yvaVar3 = this.a;
        if (z) {
            yvaVar3.measure(ft8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            yvaVar.measure(ft8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            joVar.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 103)) - yvaVar3.getTextWidth(), ki6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            yvaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 103)) - yvaVar3.getTextWidth(), ki6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        } else {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(size - bm.M(b), ki6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            yvaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - bm.M(this.n), ki6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(joVar.d(), yvaVar2.getTextWidth());
            yvaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - bm.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            yvaVar.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        jb9 jb9Var = this.e;
        if (jb9Var.getVisibility() == 0) {
            jb9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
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
        this.y = 18;
        yva yvaVar = this.a;
        yvaVar.l(charSequence, false);
        yvaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        jb9 jb9Var = this.e;
        jb9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof gb9) {
            jb9Var.setAnimation((gb9) drawable);
        } else {
            jb9Var.setImageDrawable(drawable);
        }
        jb9Var.setVisibility(0);
        joVar.setVisibility(8);
        this.h.setVisibility(8);
        jb9Var.setPadding(0, bm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        yva yvaVar = this.a;
        yvaVar.l(charSequence, false);
        yvaVar.i(null);
        this.S = charSequence2;
        jo joVar = this.c;
        joVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        yva yvaVar = this.a;
        yvaVar.l(str, false);
        yvaVar.i(null);
        this.S = str2;
        jo joVar = this.c;
        joVar.c(TextUtils.ellipsize(str2, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.M;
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
        yva yvaVar = this.b;
        if (isEmpty) {
            yvaVar.setVisibility(8);
        } else {
            yvaVar.setVisibility(0);
            yvaVar.l(charSequence, false);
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
            om omVar = new om(bm.M(30.0f), this);
            this.M = omVar;
            if (this.H) {
                omVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new cq8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.M.g(new wm5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        yva yvaVar = this.a;
        yvaVar.l(charSequence, false);
        yvaVar.i(null);
        this.S = charSequence2;
        jo joVar = this.c;
        joVar.c(charSequence2, false, true);
        jb9 jb9Var = this.e;
        jb9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof gb9) {
            jb9Var.setAnimation((gb9) drawable);
        } else {
            jb9Var.setImageDrawable(drawable);
        }
        jb9Var.setVisibility(0);
        joVar.setVisibility(0);
        this.h.setVisibility(8);
        jb9Var.setPadding(0, bm.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        yva yvaVar = this.a;
        yvaVar.l(charSequence, false);
        yvaVar.i(null);
        jb9 jb9Var = this.e;
        jb9Var.setVisibility(0);
        jo joVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, bm.q.x - ((xm5.h(charSequence, yvaVar.getTextPaint()) + bm.M(this.s)) + bm.M(16.0f)));
            this.S = charSequence2;
            joVar.c(TextUtils.ellipsize(charSequence2, joVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            joVar.c("", z, true);
        }
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        jb9Var.setTranslationX(0.0f);
        jb9Var.setTranslationY(0.0f);
        jb9Var.setPadding(0, bm.M(7.0f), 0, 0);
        jb9Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    @Override // zxb
    public final void updateColors() {
        cyb cybVar = this.G;
        if (this.O || this.P) {
            try {
                a();
                return;
            } catch (Exception e) {
                cg4.g(e, true);
                return;
            }
        }
        try {
            int u0 = gyb.u0(gyb.s6, cybVar);
            int u02 = gyb.u0(gyb.C6, cybVar);
            int e2 = e(u0);
            int e3 = e(u02);
            if (e2 == u0 && e3 == u02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            cg4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        yva yvaVar = this.a;
        yvaVar.l(charSequence, false);
        yvaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        jb9 jb9Var = this.e;
        jb9Var.setVisibility(8);
        jb9Var.setPadding(0, bm.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        om omVar = this.M;
        if (omVar != null) {
            omVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        jo joVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.S = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, joVar.getPaint(), bm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        joVar.c(ellipsize, z, true);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.M == null) {
            om omVar = new om(bm.M(30.0f), this);
            this.M = omVar;
            if (this.H) {
                omVar.a();
            }
        }
        this.M.h(document, 1, true);
        invalidate();
    }

    public avb(Context context, cyb cybVar) {
        this(20, cybVar, context, false, false);
    }

    public avb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public avb(Context context) {
        this(20, null, context, false, false);
    }
}

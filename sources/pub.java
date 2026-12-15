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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class pub extends FrameLayout implements oxb {
    public static final /* synthetic */ int a0 = 0;
    public boolean E;
    public boolean F;
    public final rxb G;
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
    public final sva a;
    public final sva b;
    public final jo c;
    public final sva d;
    public final db9 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public boolean w;
    public byte x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public pub(int i, rxb rxbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.x = (byte) 50;
        this.y = 21;
        this.G = rxbVar;
        this.n = i;
        sva svaVar = new sva(context);
        this.a = svaVar;
        xyb.W(svaVar, z ? vxb.d5 : vxb.A6, rxbVar);
        svaVar.setTextSize(16);
        svaVar.setGravity(fi6.a0 ? 5 : 3);
        svaVar.setImportantForAccessibility(2);
        addView(svaVar, x2f.c(-1.0f, -2));
        sva svaVar2 = new sva(context);
        this.b = svaVar2;
        xyb.W(svaVar2, z ? vxb.j5 : vxb.s6, rxbVar);
        svaVar2.setTextSize(13);
        svaVar2.setGravity(fi6.a0 ? 5 : 3);
        svaVar2.setImportantForAccessibility(2);
        addView(svaVar2, x2f.c(-1.0f, -2));
        jo joVar = new jo(context, false, true, true);
        this.c = joVar;
        xyb.U(joVar, z ? vxb.h5 : vxb.C6, rxbVar);
        joVar.setPadding(0, bm.M(18.0f), 0, bm.M(18.0f));
        joVar.setTextSize(bm.M(16.0f));
        joVar.setGravity(fi6.a0 ? 3 : 5);
        joVar.setImportantForAccessibility(2);
        joVar.setTranslationY(bm.M(-2.0f));
        addView(joVar);
        sva svaVar3 = new sva(context);
        this.d = svaVar3;
        Boolean bool = Boolean.FALSE;
        if (!svaVar3.Q) {
            svaVar3.p0 = true;
            svaVar3.r0 = bool;
            svaVar3.m();
            svaVar3.b();
        }
        svaVar3.s0 = 18;
        svaVar3.m();
        xyb.W(svaVar3, z ? vxb.h5 : vxb.C6, rxbVar);
        svaVar3.setGravity(fi6.a0 ? 3 : 5);
        svaVar3.setTextSize(16);
        svaVar3.setImportantForAccessibility(2);
        svaVar3.setVisibility(8);
        addView(svaVar3);
        db9 db9Var = new db9(context);
        this.e = db9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        db9Var.setScaleType(scaleType);
        xyb.s(db9Var, z ? vxb.D5 : vxb.g6, rxbVar, PorterDuff.Mode.SRC_IN);
        addView(db9Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, rxbVar);
            this.f = r3;
            int i2 = vxb.G6;
            int i3 = vxb.H6;
            int i4 = vxb.X5;
            r3.d(i2, i3, i4, i4);
            addView(this.f, x2f.d(37, 20.0f, (fi6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ij4 ij4Var = new ij4();
        ij4Var.f = vxb.v0(null, vxb.uk, false);
        ij4Var.n = false;
        spannableStringBuilder.setSpan(ij4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        sva svaVar = this.a;
        int intValue = svaVar.getTag() instanceof Integer ? ((Integer) svaVar.getTag()).intValue() : vxb.A6;
        rxb rxbVar = this.G;
        int u0 = vxb.u0(intValue, rxbVar);
        if (intValue != vxb.d5 && intValue != vxb.A6) {
            u0 = e(u0);
        }
        if (this.O) {
            svaVar.setTextColor(u0);
        }
        if (this.P) {
            db9 db9Var = this.e;
            if (db9Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) db9Var.getTag()).intValue();
                int u02 = vxb.u0(intValue2, rxbVar);
                if (intValue2 != vxb.D5 && intValue2 != vxb.g6) {
                    u02 = e(u02);
                }
                if (u02 != this.Q || db9Var.getColorFilter() != this.R) {
                    this.Q = u02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN);
                    this.R = porterDuffColorFilter;
                    db9Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(vxb.u0(vxb.s6, rxbVar)));
        int i = vxb.C6;
        this.c.setTextColor(e(vxb.u0(i, rxbVar)));
        this.d.setTextColor(e(vxb.u0(i, rxbVar)));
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
                paint.setColor(vxb.u0(vxb.I5, this.G));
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
            if (fi6.a0) {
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
        db9 db9Var = this.e;
        db9Var.setVisibility(0);
        db9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        db9Var.setTranslationX(bm.M(fi6.a0 ? 0.0f : -3.0f));
        db9Var.setImageResource(i3);
        this.P = false;
        db9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        rxb rxbVar = this.G;
        boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
        tb7 tb7Var = new tb7((byte) 1);
        tb7Var.b(i, i2);
        tb7Var.b = a;
        db9Var.setBackground(tb7Var);
    }

    public final void g(int i, int i2) {
        rxb rxbVar = this.G;
        int u0 = vxb.u0(i2, rxbVar);
        sva svaVar = this.a;
        svaVar.setTextColor(u0);
        svaVar.setTag(Integer.valueOf(i2));
        this.O = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(vxb.u0(i, rxbVar), PorterDuff.Mode.SRC_IN);
            db9 db9Var = this.e;
            db9Var.setColorFilter(porterDuffColorFilter);
            db9Var.setTag(Integer.valueOf(i));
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

    public db9 getImageView() {
        return this.e;
    }

    public sva getTextView() {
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
        sva svaVar = this.a;
        if (i <= 0) {
            svaVar.i(null);
            return;
        }
        svaVar.i(new sc(i, this.G, getContext(), false));
        svaVar.setDrawablePadding(bm.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.y = getDefaultImageLeft();
        sva svaVar = this.a;
        svaVar.l(charSequence, false);
        svaVar.i(null);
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
        sva svaVar = this.a;
        svaVar.l(charSequence, false);
        svaVar.i(null);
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
        sva svaVar = this.a;
        svaVar.l(str, false);
        svaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.G);
            this.f = r11;
            int i3 = vxb.G6;
            int i4 = vxb.H6;
            int i5 = vxb.X5;
            r11.d(i3, i4, i5, i5);
            addView(this.f, x2f.d(37, 20.0f, (fi6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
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
        sva svaVar = this.a;
        svaVar.l(str, false);
        svaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        db9 db9Var = this.e;
        db9Var.setVisibility(0);
        db9Var.setPadding(0, bm.M(7.0f), 0, 0);
        db9Var.setImageResource(i);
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
        sva svaVar = this.a;
        svaVar.l(charSequence, false);
        svaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        db9 db9Var = this.e;
        db9Var.setImageResource(i);
        db9Var.setVisibility(0);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        db9Var.setPadding(0, bm.M(7.0f), 0, 0);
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
            rxb rxbVar = this.G;
            Paint c = rxbVar != null ? rxbVar.c("paintDivider") : null;
            if (c == null) {
                c = vxb.h0;
            }
            Paint paint = c;
            int M = bm.M(this.e.getVisibility() == 0 ? this.E ? 72 : this.s : this.n);
            float f = fi6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!fi6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        sva svaVar = this.a;
        CharSequence text = svaVar.getText();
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
            sb.append(svaVar.getText());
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
        sva svaVar = this.d;
        int textHeight = svaVar.getTextHeight();
        jo joVar = this.c;
        int max = ((i5 - Math.max(textHeight, joVar.getTextHeight())) / 2) + 1;
        int M2 = fi6.a0 ? bm.M(this.n - 6) : (i6 - joVar.getMeasuredWidth()) - bm.M(this.n - 6);
        if (this.F && !fi6.a0) {
            M2 = (i6 - joVar.getMeasuredWidth()) - bm.M(this.n);
        }
        joVar.layout(M2, max, joVar.getMeasuredWidth() + M2, joVar.getMeasuredHeight() + max);
        int M3 = fi6.a0 ? bm.M(this.n - 6) : (i6 - svaVar.getMeasuredWidth()) - bm.M(this.n - 6);
        svaVar.layout(M3, max, svaVar.getMeasuredWidth() + M3, svaVar.getMeasuredHeight() + max);
        boolean z2 = fi6.a0;
        db9 db9Var = this.e;
        sva svaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - svaVar2.getMeasuredWidth()) - bm.M(db9Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = bm.M(db9Var.getVisibility() == 0 ? this.s : this.n);
        }
        sva svaVar3 = this.b;
        if (svaVar3.getVisibility() == 0) {
            float f = this.x > 50 ? 4 : 2;
            int M4 = bm.M(1.0f) + zs8.E(f, (i5 - svaVar2.getTextHeight()) - svaVar3.getTextHeight(), 2);
            svaVar2.layout(M, M4, svaVar2.getMeasuredWidth() + M, svaVar2.getMeasuredHeight() + M4);
            int M5 = bm.M(f) + svaVar2.getTextHeight() + M4;
            svaVar3.layout(M, M5, svaVar3.getMeasuredWidth() + M, svaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = bm.M(1.0f) + ((i5 - svaVar2.getTextHeight()) / 2);
            svaVar2.layout(M, M6, svaVar2.getMeasuredWidth() + M, svaVar2.getMeasuredHeight() + M6);
        }
        if (db9Var.getVisibility() == 0) {
            int M7 = bm.M(1.0f) + ((((i5 - db9Var.getMeasuredHeight()) / 2) + bm.M(this.x > 50 ? 0.0f : 2.0f)) - db9Var.getPaddingTop());
            int M8 = !fi6.a0 ? bm.M(this.y) : (i6 - db9Var.getMeasuredWidth()) - bm.M(this.y);
            db9Var.layout(M8, M7, db9Var.getMeasuredWidth() + M8, db9Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = bm.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = bm.M(this.w ? this.n - 6 : 23.0f);
            if (!fi6.a0) {
                M10 = (i6 - imageView.getMeasuredWidth()) - M10;
            }
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = fi6.a0 ? bm.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - bm.M(22.0f);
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
        sva svaVar = this.b;
        sva svaVar2 = this.d;
        sva svaVar3 = this.a;
        if (z) {
            svaVar3.measure(zs8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            svaVar.measure(zs8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            joVar.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 103)) - svaVar3.getTextWidth(), fi6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            svaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 103)) - svaVar3.getTextWidth(), fi6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        } else {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(size - bm.M(b), fi6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            svaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - bm.M(this.n), fi6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(joVar.d(), svaVar2.getTextWidth());
            svaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - bm.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
            svaVar.measure(View.MeasureSpec.makeMeasureSpec((size - bm.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        db9 db9Var = this.e;
        if (db9Var.getVisibility() == 0) {
            db9Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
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
        sva svaVar = this.a;
        svaVar.l(charSequence, false);
        svaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        db9 db9Var = this.e;
        db9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof ab9) {
            db9Var.setAnimation((ab9) drawable);
        } else {
            db9Var.setImageDrawable(drawable);
        }
        db9Var.setVisibility(0);
        joVar.setVisibility(8);
        this.h.setVisibility(8);
        db9Var.setPadding(0, bm.M(6.0f), 0, 0);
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
        sva svaVar = this.a;
        svaVar.l(charSequence, false);
        svaVar.i(null);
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
        sva svaVar = this.a;
        svaVar.l(str, false);
        svaVar.i(null);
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
        sva svaVar = this.b;
        if (isEmpty) {
            svaVar.setVisibility(8);
        } else {
            svaVar.setVisibility(0);
            svaVar.l(charSequence, false);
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
        addOnAttachStateChangeListener(new wp8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.M.g(new rm5(imageReceiver, (byte) 8), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.y = 18;
        sva svaVar = this.a;
        svaVar.l(charSequence, false);
        svaVar.i(null);
        this.S = charSequence2;
        jo joVar = this.c;
        joVar.c(charSequence2, false, true);
        db9 db9Var = this.e;
        db9Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof ab9) {
            db9Var.setAnimation((ab9) drawable);
        } else {
            db9Var.setImageDrawable(drawable);
        }
        db9Var.setVisibility(0);
        joVar.setVisibility(0);
        this.h.setVisibility(8);
        db9Var.setPadding(0, bm.M(6.0f), 0, 0);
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
        sva svaVar = this.a;
        svaVar.l(charSequence, false);
        svaVar.i(null);
        db9 db9Var = this.e;
        db9Var.setVisibility(0);
        jo joVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, bm.q.x - ((sm5.h(charSequence, svaVar.getTextPaint()) + bm.M(this.s)) + bm.M(16.0f)));
            this.S = charSequence2;
            joVar.c(TextUtils.ellipsize(charSequence2, joVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            joVar.c("", z, true);
        }
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        db9Var.setTranslationX(0.0f);
        db9Var.setTranslationY(0.0f);
        db9Var.setPadding(0, bm.M(7.0f), 0, 0);
        db9Var.setImageResource(i);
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

    @Override // oxb
    public final void updateColors() {
        rxb rxbVar = this.G;
        if (this.O || this.P) {
            try {
                a();
                return;
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        try {
            int u0 = vxb.u0(vxb.s6, rxbVar);
            int u02 = vxb.u0(vxb.C6, rxbVar);
            int e2 = e(u0);
            int e3 = e(u02);
            if (e2 == u0 && e3 == u02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            zf4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.y = getDefaultImageLeft();
        this.s = c(false);
        sva svaVar = this.a;
        svaVar.l(charSequence, false);
        svaVar.i(null);
        this.S = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        db9 db9Var = this.e;
        db9Var.setVisibility(8);
        db9Var.setPadding(0, bm.M(7.0f), 0, 0);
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

    @Override // oxb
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

    public pub(Context context, rxb rxbVar) {
        this(20, rxbVar, context, false, false);
    }

    public pub(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public pub(Context context) {
        this(20, null, context, false, false);
    }
}

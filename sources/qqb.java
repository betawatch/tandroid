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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class qqb extends FrameLayout implements ptb {
    public static final /* synthetic */ int W = 0;
    public boolean E;
    public final stb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public bm L;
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
    public final ura a;
    public final ura b;
    public final un c;
    public final ura d;
    public final o79 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public qqb(int i, stb stbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.w = (byte) 50;
        this.x = 21;
        this.F = stbVar;
        this.n = i;
        ura uraVar = new ura(context);
        this.a = uraVar;
        vub.W(uraVar, z ? xtb.j5 : xtb.G6, stbVar);
        uraVar.setTextSize(16);
        uraVar.setGravity(pf6.a0 ? 5 : 3);
        uraVar.setImportantForAccessibility(2);
        addView(uraVar, tye.c(-1.0f, -2));
        ura uraVar2 = new ura(context);
        this.b = uraVar2;
        vub.W(uraVar2, z ? xtb.p5 : xtb.y6, stbVar);
        uraVar2.setTextSize(13);
        uraVar2.setGravity(pf6.a0 ? 5 : 3);
        uraVar2.setImportantForAccessibility(2);
        addView(uraVar2, tye.c(-1.0f, -2));
        un unVar = new un(context, false, true, true);
        this.c = unVar;
        vub.U(unVar, z ? xtb.n5 : xtb.I6, stbVar);
        unVar.setPadding(0, ol.M(18.0f), 0, ol.M(18.0f));
        unVar.setTextSize(ol.M(16.0f));
        unVar.setGravity(pf6.a0 ? 3 : 5);
        unVar.setImportantForAccessibility(2);
        unVar.setTranslationY(ol.M(-2.0f));
        addView(unVar);
        ura uraVar3 = new ura(context);
        this.d = uraVar3;
        Boolean bool = Boolean.FALSE;
        if (!uraVar3.Q) {
            uraVar3.o0 = true;
            uraVar3.q0 = bool;
            uraVar3.m();
            uraVar3.b();
        }
        uraVar3.r0 = 18;
        uraVar3.m();
        vub.W(uraVar3, z ? xtb.n5 : xtb.I6, stbVar);
        uraVar3.setGravity(pf6.a0 ? 3 : 5);
        uraVar3.setTextSize(16);
        uraVar3.setImportantForAccessibility(2);
        uraVar3.setVisibility(8);
        addView(uraVar3);
        o79 o79Var = new o79(context);
        this.e = o79Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        o79Var.setScaleType(scaleType);
        vub.s(o79Var, z ? xtb.J5 : xtb.m6, stbVar, PorterDuff.Mode.SRC_IN);
        addView(o79Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, stbVar);
            this.f = r3;
            int i2 = xtb.M6;
            int i3 = xtb.N6;
            int i4 = xtb.d6;
            r3.d(i2, i3, i4, i4);
            addView(this.f, tye.d(37, 20.0f, (pf6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        fi4 fi4Var = new fi4();
        fi4Var.f = xtb.w0(null, xtb.Ck, false);
        fi4Var.n = false;
        spannableStringBuilder.setSpan(fi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        ura uraVar = this.a;
        int intValue = uraVar.getTag() instanceof Integer ? ((Integer) uraVar.getTag()).intValue() : xtb.G6;
        stb stbVar = this.F;
        int v0 = xtb.v0(intValue, stbVar);
        if (intValue != xtb.j5 && intValue != xtb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            uraVar.setTextColor(v0);
        }
        if (this.O) {
            o79 o79Var = this.e;
            if (o79Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) o79Var.getTag()).intValue();
                int v02 = xtb.v0(intValue2, stbVar);
                if (intValue2 != xtb.J5 && intValue2 != xtb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || o79Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    o79Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(xtb.v0(xtb.y6, stbVar)));
        int i = xtb.I6;
        this.c.setTextColor(e(xtb.v0(i, stbVar)));
        this.d.setTextColor(e(xtb.v0(i, stbVar)));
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
                paint.setColor(xtb.v0(xtb.O5, this.F));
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
            RectF rectF = ol.P;
            rectF.set((getMeasuredWidth() - ol.M(21.0f)) - ol.M(this.H), measuredHeight - ol.M(3.0f), getMeasuredWidth() - ol.M(21.0f), ol.M(3.0f) + measuredHeight);
            if (pf6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, ol.M(3.0f), ol.M(3.0f), this.T);
            invalidate();
        }
        float f6 = 1.0f - this.K;
        bm bmVar = this.L;
        this.c.setAlpha(f6 * (bmVar == null ? 1.0f : 1.0f - bmVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.K;
        bm bmVar2 = this.L;
        this.d.setAlpha(f7 * (bmVar2 == null ? 1.0f : 1.0f - bmVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        bm bmVar3 = this.L;
        if (bmVar3 != null) {
            bmVar3.setBounds((getWidth() - this.L.s) - ol.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - ol.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        o79 o79Var = this.e;
        o79Var.setVisibility(0);
        o79Var.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
        o79Var.setTranslationX(ol.M(pf6.a0 ? 0.0f : -3.0f));
        o79Var.setImageResource(i3);
        this.O = false;
        o79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        stb stbVar = this.F;
        boolean b = stbVar != null ? stbVar.b() : xtb.I.o();
        q97 q97Var = new q97((byte) 1);
        q97Var.b(i, i2);
        q97Var.b = b;
        o79Var.setBackground(q97Var);
    }

    public final void g(int i, int i2) {
        stb stbVar = this.F;
        int v0 = xtb.v0(i2, stbVar);
        ura uraVar = this.a;
        uraVar.setTextColor(v0);
        uraVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(xtb.v0(i, stbVar), PorterDuff.Mode.SRC_IN);
            o79 o79Var = this.e;
            o79Var.setColorFilter(porterDuffColorFilter);
            o79Var.setTag(Integer.valueOf(i));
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

    public o79 getImageView() {
        return this.e;
    }

    public ura getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public un getValueTextView() {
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
        ura uraVar = this.a;
        if (i <= 0) {
            uraVar.i(null);
            return;
        }
        uraVar.i(new oc(i, this.F, getContext(), false));
        uraVar.setDrawablePadding(ol.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        ura uraVar = this.a;
        uraVar.l(charSequence, false);
        uraVar.i(null);
        this.R = null;
        un unVar = this.c;
        unVar.c(null, false, true);
        this.e.setVisibility(8);
        unVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ura uraVar = this.a;
        uraVar.l(charSequence, false);
        uraVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ura uraVar = this.a;
        uraVar.l(str, false);
        uraVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i3 = xtb.M6;
            int i4 = xtb.N6;
            int i5 = xtb.d6;
            r11.d(i3, i4, i5, i5);
            addView(this.f, tye.d(37, 20.0f, (pf6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ura uraVar = this.a;
        uraVar.l(str, false);
        uraVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        o79 o79Var = this.e;
        o79Var.setVisibility(0);
        o79Var.setPadding(0, ol.M(7.0f), 0, 0);
        o79Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ura uraVar = this.a;
        uraVar.l(charSequence, false);
        uraVar.i(null);
        this.R = null;
        un unVar = this.c;
        unVar.c(null, false, true);
        o79 o79Var = this.e;
        o79Var.setImageResource(i);
        o79Var.setVisibility(0);
        unVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        o79Var.setPadding(0, ol.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            stb stbVar = this.F;
            Paint e = stbVar != null ? stbVar.e("paintDivider") : null;
            if (e == null) {
                e = xtb.j0;
            }
            Paint paint = e;
            int M = ol.M(this.e.getVisibility() == 0 ? this.y ? 72 : this.s : this.n);
            float f = pf6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!pf6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ura uraVar = this.a;
        CharSequence text = uraVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        un unVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = unVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(uraVar.getText());
            if (!TextUtils.isEmpty(unVar.getText())) {
                sb.append('\n');
                sb.append(unVar.getText());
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
        ura uraVar = this.d;
        int textHeight = uraVar.getTextHeight();
        un unVar = this.c;
        int max = ((i5 - Math.max(textHeight, unVar.getTextHeight())) / 2) + 1;
        int M2 = pf6.a0 ? ol.M(this.n - 6) : (i6 - unVar.getMeasuredWidth()) - ol.M(this.n - 6);
        if (this.E && !pf6.a0) {
            M2 = (i6 - unVar.getMeasuredWidth()) - ol.M(this.n);
        }
        unVar.layout(M2, max, unVar.getMeasuredWidth() + M2, unVar.getMeasuredHeight() + max);
        int M3 = pf6.a0 ? ol.M(this.n - 6) : (i6 - uraVar.getMeasuredWidth()) - ol.M(this.n - 6);
        uraVar.layout(M3, max, uraVar.getMeasuredWidth() + M3, uraVar.getMeasuredHeight() + max);
        boolean z2 = pf6.a0;
        o79 o79Var = this.e;
        ura uraVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - uraVar2.getMeasuredWidth()) - ol.M(o79Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = ol.M(o79Var.getVisibility() == 0 ? this.s : this.n);
        }
        ura uraVar3 = this.b;
        if (uraVar3.getVisibility() == 0) {
            float f = this.w > 50 ? 4 : 2;
            int M4 = ol.M(1.0f) + op8.D(f, (i5 - uraVar2.getTextHeight()) - uraVar3.getTextHeight(), 2);
            uraVar2.layout(M, M4, uraVar2.getMeasuredWidth() + M, uraVar2.getMeasuredHeight() + M4);
            int M5 = ol.M(f) + uraVar2.getTextHeight() + M4;
            uraVar3.layout(M, M5, uraVar3.getMeasuredWidth() + M, uraVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = ol.M(1.0f) + ((i5 - uraVar2.getTextHeight()) / 2);
            uraVar2.layout(M, M6, uraVar2.getMeasuredWidth() + M, uraVar2.getMeasuredHeight() + M6);
        }
        if (o79Var.getVisibility() == 0) {
            int M7 = ol.M(1.0f) + ((((i5 - o79Var.getMeasuredHeight()) / 2) + ol.M(this.w > 50 ? 0.0f : 2.0f)) - o79Var.getPaddingTop());
            int M8 = !pf6.a0 ? ol.M(this.x) : (i6 - o79Var.getMeasuredWidth()) - ol.M(this.x);
            o79Var.layout(M8, M7, o79Var.getMeasuredWidth() + M8, o79Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = ol.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = pf6.a0 ? ol.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - ol.M(23.0f);
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = pf6.a0 ? ol.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - ol.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = ol.M(this.w);
        int i3 = this.M;
        un unVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.R) != null) {
            unVar.c(TextUtils.ellipsize(charSequence, unVar.getPaint(), ol.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        ura uraVar = this.b;
        ura uraVar2 = this.d;
        ura uraVar3 = this.a;
        if (z) {
            uraVar3.measure(op8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
            uraVar.measure(op8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
            unVar.measure(View.MeasureSpec.makeMeasureSpec((size - ol.M(this.n + 103)) - uraVar3.getTextWidth(), pf6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
            uraVar2.measure(View.MeasureSpec.makeMeasureSpec((size - ol.M(this.n + 103)) - uraVar3.getTextWidth(), pf6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        } else {
            unVar.measure(View.MeasureSpec.makeMeasureSpec(size - ol.M(b), pf6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
            uraVar2.measure(View.MeasureSpec.makeMeasureSpec(size - ol.M(this.n), pf6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(unVar.d(), uraVar2.getTextWidth());
            uraVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - ol.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
            uraVar.measure(View.MeasureSpec.makeMeasureSpec((size - ol.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        }
        o79 o79Var = this.e;
        if (o79Var.getVisibility() == 0) {
            o79Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(ol.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        ura uraVar = this.a;
        uraVar.l(charSequence, false);
        uraVar.i(null);
        this.R = null;
        un unVar = this.c;
        unVar.c(null, false, true);
        o79 o79Var = this.e;
        o79Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof l79) {
            o79Var.setAnimation((l79) drawable);
        } else {
            o79Var.setImageDrawable(drawable);
        }
        o79Var.setVisibility(0);
        unVar.setVisibility(8);
        this.h.setVisibility(8);
        o79Var.setPadding(0, ol.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ura uraVar = this.a;
        uraVar.l(charSequence, false);
        uraVar.i(null);
        this.R = charSequence2;
        un unVar = this.c;
        unVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, unVar.getPaint(), ol.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        unVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ura uraVar = this.a;
        uraVar.l(str, false);
        uraVar.i(null);
        this.R = str2;
        un unVar = this.c;
        unVar.c(TextUtils.ellipsize(str2, unVar.getPaint(), ol.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        unVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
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
        ura uraVar = this.b;
        if (isEmpty) {
            uraVar.setVisibility(8);
        } else {
            uraVar.setVisibility(0);
            uraVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            bm bmVar = new bm(ol.M(30.0f), this);
            this.L = bmVar;
            if (this.G) {
                bmVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new lm8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new ek5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        ura uraVar = this.a;
        uraVar.l(charSequence, false);
        uraVar.i(null);
        this.R = charSequence2;
        un unVar = this.c;
        unVar.c(charSequence2, false, true);
        o79 o79Var = this.e;
        o79Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof l79) {
            o79Var.setAnimation((l79) drawable);
        } else {
            o79Var.setImageDrawable(drawable);
        }
        o79Var.setVisibility(0);
        unVar.setVisibility(0);
        this.h.setVisibility(8);
        o79Var.setPadding(0, ol.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ura uraVar = this.a;
        uraVar.l(charSequence, false);
        uraVar.i(null);
        o79 o79Var = this.e;
        o79Var.setVisibility(0);
        un unVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, ol.q.x - ((fk5.h(charSequence, uraVar.getTextPaint()) + ol.M(this.s)) + ol.M(16.0f)));
            this.R = charSequence2;
            unVar.c(TextUtils.ellipsize(charSequence2, unVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            unVar.c("", z, true);
        }
        unVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        o79Var.setTranslationX(0.0f);
        o79Var.setTranslationY(0.0f);
        o79Var.setPadding(0, ol.M(7.0f), 0, 0);
        o79Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    @Override // ptb
    public final void updateColors() {
        stb stbVar = this.F;
        if (this.N || this.O) {
            try {
                a();
                return;
            } catch (Exception e) {
                ve4.g(e, true);
                return;
            }
        }
        try {
            int v0 = xtb.v0(xtb.y6, stbVar);
            int v02 = xtb.v0(xtb.I6, stbVar);
            int e2 = e(v0);
            int e3 = e(v02);
            if (e2 == v0 && e3 == v02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            ve4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        ura uraVar = this.a;
        uraVar.l(charSequence, false);
        uraVar.i(null);
        this.R = null;
        un unVar = this.c;
        unVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        unVar.setVisibility(8);
        this.d.setVisibility(8);
        o79 o79Var = this.e;
        o79Var.setVisibility(8);
        o79Var.setPadding(0, ol.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        bm bmVar = this.L;
        if (bmVar != null) {
            bmVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        un unVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, unVar.getPaint(), ol.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        unVar.c(ellipsize, z, true);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            bm bmVar = new bm(ol.M(30.0f), this);
            this.L = bmVar;
            if (this.G) {
                bmVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public qqb(Context context, stb stbVar) {
        this(20, stbVar, context, false, false);
    }

    public qqb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public qqb(Context context) {
        this(20, null, context, false, false);
    }
}

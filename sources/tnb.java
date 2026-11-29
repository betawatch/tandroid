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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class tnb extends FrameLayout implements tqb {
    public static final /* synthetic */ int W = 0;
    public boolean E;
    public final wqb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public um L;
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
    public final yoa a;
    public final yoa b;
    public final jo c;
    public final yoa d;
    public final t49 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public tnb(int i, wqb wqbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.w = (byte) 50;
        this.x = 21;
        this.F = wqbVar;
        this.n = i;
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        asb.W(yoaVar, z ? brb.j5 : brb.G6, wqbVar);
        yoaVar.setTextSize(16);
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        yoaVar.setImportantForAccessibility(2);
        addView(yoaVar, dve.c(-1.0f, -2));
        yoa yoaVar2 = new yoa(context);
        this.b = yoaVar2;
        asb.W(yoaVar2, z ? brb.p5 : brb.y6, wqbVar);
        yoaVar2.setTextSize(13);
        yoaVar2.setGravity(nd6.a0 ? 5 : 3);
        yoaVar2.setImportantForAccessibility(2);
        addView(yoaVar2, dve.c(-1.0f, -2));
        jo joVar = new jo(context, false, true, true);
        this.c = joVar;
        asb.U(joVar, z ? brb.n5 : brb.I6, wqbVar);
        joVar.setPadding(0, hm.L(18.0f), 0, hm.L(18.0f));
        joVar.setTextSize(hm.L(16.0f));
        joVar.setGravity(nd6.a0 ? 3 : 5);
        joVar.setImportantForAccessibility(2);
        joVar.setTranslationY(hm.L(-2.0f));
        addView(joVar);
        yoa yoaVar3 = new yoa(context);
        this.d = yoaVar3;
        Boolean bool = Boolean.FALSE;
        if (!yoaVar3.Q) {
            yoaVar3.o0 = true;
            yoaVar3.q0 = bool;
            yoaVar3.m();
            yoaVar3.b();
        }
        yoaVar3.r0 = 18;
        yoaVar3.m();
        asb.W(yoaVar3, z ? brb.n5 : brb.I6, wqbVar);
        yoaVar3.setGravity(nd6.a0 ? 3 : 5);
        yoaVar3.setTextSize(16);
        yoaVar3.setImportantForAccessibility(2);
        yoaVar3.setVisibility(8);
        addView(yoaVar3);
        t49 t49Var = new t49(context);
        this.e = t49Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        t49Var.setScaleType(scaleType);
        asb.s(t49Var, z ? brb.J5 : brb.m6, wqbVar, PorterDuff.Mode.SRC_IN);
        addView(t49Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, wqbVar);
            this.f = r3;
            int i2 = brb.M6;
            int i3 = brb.N6;
            int i4 = brb.d6;
            r3.d(i2, i3, i4, i4);
            addView(this.f, dve.d(37, 20.0f, (nd6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        pg4 pg4Var = new pg4();
        pg4Var.f = brb.w0(null, brb.Ck, false);
        pg4Var.n = false;
        spannableStringBuilder.setSpan(pg4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        yoa yoaVar = this.a;
        int intValue = yoaVar.getTag() instanceof Integer ? ((Integer) yoaVar.getTag()).intValue() : brb.G6;
        wqb wqbVar = this.F;
        int v0 = brb.v0(intValue, wqbVar);
        if (intValue != brb.j5 && intValue != brb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            yoaVar.setTextColor(v0);
        }
        if (this.O) {
            t49 t49Var = this.e;
            if (t49Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) t49Var.getTag()).intValue();
                int v02 = brb.v0(intValue2, wqbVar);
                if (intValue2 != brb.J5 && intValue2 != brb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || t49Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    t49Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(brb.v0(brb.y6, wqbVar)));
        int i = brb.I6;
        this.c.setTextColor(e(brb.v0(i, wqbVar)));
        this.d.setTextColor(e(brb.v0(i, wqbVar)));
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
                paint.setColor(brb.v0(brb.O5, this.F));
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
            RectF rectF = hm.P;
            rectF.set((getMeasuredWidth() - hm.L(21.0f)) - hm.L(this.H), measuredHeight - hm.L(3.0f), getMeasuredWidth() - hm.L(21.0f), hm.L(3.0f) + measuredHeight);
            if (nd6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), this.T);
            invalidate();
        }
        float f6 = 1.0f - this.K;
        um umVar = this.L;
        this.c.setAlpha(f6 * (umVar == null ? 1.0f : 1.0f - umVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.K;
        um umVar2 = this.L;
        this.d.setAlpha(f7 * (umVar2 == null ? 1.0f : 1.0f - umVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        um umVar3 = this.L;
        if (umVar3 != null) {
            umVar3.setBounds((getWidth() - this.L.s) - hm.L(18.0f), (getHeight() - this.L.s) / 2, getWidth() - hm.L(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        t49 t49Var = this.e;
        t49Var.setVisibility(0);
        t49Var.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
        t49Var.setTranslationX(hm.L(nd6.a0 ? 0.0f : -3.0f));
        t49Var.setImageResource(i3);
        this.O = false;
        t49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        wqb wqbVar = this.F;
        boolean a = wqbVar != null ? wqbVar.a() : brb.I.o();
        o77 o77Var = new o77((byte) 1);
        o77Var.b(i, i2);
        o77Var.b = a;
        t49Var.setBackground(o77Var);
    }

    public final void g(int i, int i2) {
        wqb wqbVar = this.F;
        int v0 = brb.v0(i2, wqbVar);
        yoa yoaVar = this.a;
        yoaVar.setTextColor(v0);
        yoaVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(brb.v0(i, wqbVar), PorterDuff.Mode.SRC_IN);
            t49 t49Var = this.e;
            t49Var.setColorFilter(porterDuffColorFilter);
            t49Var.setTag(Integer.valueOf(i));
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

    public t49 getImageView() {
        return this.e;
    }

    public yoa getTextView() {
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
        yoa yoaVar = this.a;
        if (i <= 0) {
            yoaVar.i(null);
            return;
        }
        yoaVar.i(new id(i, this.F, getContext(), false));
        yoaVar.setDrawablePadding(hm.L(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        this.e.setVisibility(8);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(str, false);
        yoaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i3 = brb.M6;
            int i4 = brb.N6;
            int i5 = brb.d6;
            r11.d(i3, i4, i5, i5);
            addView(this.f, dve.d(37, 20.0f, (nd6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(str, false);
        yoaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        t49 t49Var = this.e;
        t49Var.setVisibility(0);
        t49Var.setPadding(0, hm.L(7.0f), 0, 0);
        t49Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        t49 t49Var = this.e;
        t49Var.setImageResource(i);
        t49Var.setVisibility(0);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        t49Var.setPadding(0, hm.L(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        um umVar = this.L;
        if (umVar != null) {
            umVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        um umVar = this.L;
        if (umVar != null) {
            umVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            wqb wqbVar = this.F;
            Paint d = wqbVar != null ? wqbVar.d("paintDivider") : null;
            if (d == null) {
                d = brb.j0;
            }
            Paint paint = d;
            int L = hm.L(this.e.getVisibility() == 0 ? this.y ? 72 : this.s : this.n);
            float f = nd6.a0 ? 0.0f : L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!nd6.a0) {
                L = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - L, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        yoa yoaVar = this.a;
        CharSequence text = yoaVar.getText();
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
            sb.append(yoaVar.getText());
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
        int L;
        int i5 = i4 - i2;
        int i6 = i3 - i;
        yoa yoaVar = this.d;
        int textHeight = yoaVar.getTextHeight();
        jo joVar = this.c;
        int max = ((i5 - Math.max(textHeight, joVar.getTextHeight())) / 2) + 1;
        int L2 = nd6.a0 ? hm.L(this.n - 6) : (i6 - joVar.getMeasuredWidth()) - hm.L(this.n - 6);
        if (this.E && !nd6.a0) {
            L2 = (i6 - joVar.getMeasuredWidth()) - hm.L(this.n);
        }
        joVar.layout(L2, max, joVar.getMeasuredWidth() + L2, joVar.getMeasuredHeight() + max);
        int L3 = nd6.a0 ? hm.L(this.n - 6) : (i6 - yoaVar.getMeasuredWidth()) - hm.L(this.n - 6);
        yoaVar.layout(L3, max, yoaVar.getMeasuredWidth() + L3, yoaVar.getMeasuredHeight() + max);
        boolean z2 = nd6.a0;
        t49 t49Var = this.e;
        yoa yoaVar2 = this.a;
        if (z2) {
            L = (getMeasuredWidth() - yoaVar2.getMeasuredWidth()) - hm.L(t49Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            L = hm.L(t49Var.getVisibility() == 0 ? this.s : this.n);
        }
        yoa yoaVar3 = this.b;
        if (yoaVar3.getVisibility() == 0) {
            float f = this.w > 50 ? 4 : 2;
            int L4 = hm.L(1.0f) + um8.D(f, (i5 - yoaVar2.getTextHeight()) - yoaVar3.getTextHeight(), 2);
            yoaVar2.layout(L, L4, yoaVar2.getMeasuredWidth() + L, yoaVar2.getMeasuredHeight() + L4);
            int L5 = hm.L(f) + yoaVar2.getTextHeight() + L4;
            yoaVar3.layout(L, L5, yoaVar3.getMeasuredWidth() + L, yoaVar3.getMeasuredHeight() + L5);
        } else {
            int L6 = hm.L(1.0f) + ((i5 - yoaVar2.getTextHeight()) / 2);
            yoaVar2.layout(L, L6, yoaVar2.getMeasuredWidth() + L, yoaVar2.getMeasuredHeight() + L6);
        }
        if (t49Var.getVisibility() == 0) {
            int L7 = hm.L(1.0f) + ((((i5 - t49Var.getMeasuredHeight()) / 2) + hm.L(this.w > 50 ? 0.0f : 2.0f)) - t49Var.getPaddingTop());
            int L8 = !nd6.a0 ? hm.L(this.x) : (i6 - t49Var.getMeasuredWidth()) - hm.L(this.x);
            t49Var.layout(L8, L7, t49Var.getMeasuredWidth() + L8, t49Var.getMeasuredHeight() + L7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int L9 = hm.L(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int L10 = nd6.a0 ? hm.L(23.0f) : (i6 - imageView.getMeasuredWidth()) - hm.L(23.0f);
            imageView.layout(L10, L9, imageView.getMeasuredWidth() + L10, imageView.getMeasuredHeight() + L9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int L11 = nd6.a0 ? hm.L(22.0f) : (i6 - this.f.getMeasuredWidth()) - hm.L(22.0f);
        Switch r10 = this.f;
        r10.layout(L11, measuredHeight, r10.getMeasuredWidth() + L11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int L = hm.L(this.w);
        int i3 = this.M;
        jo joVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.R) != null) {
            joVar.c(TextUtils.ellipsize(charSequence, joVar.getPaint(), hm.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        yoa yoaVar = this.b;
        yoa yoaVar2 = this.d;
        yoa yoaVar3 = this.a;
        if (z) {
            yoaVar3.measure(um8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
            yoaVar.measure(um8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
            joVar.measure(View.MeasureSpec.makeMeasureSpec((size - hm.L(this.n + 103)) - yoaVar3.getTextWidth(), nd6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
            yoaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - hm.L(this.n + 103)) - yoaVar3.getTextWidth(), nd6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        } else {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(size - hm.L(b), nd6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
            yoaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - hm.L(this.n), nd6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
            int max = Math.max(joVar.d(), yoaVar2.getTextWidth());
            yoaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - hm.L(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
            yoaVar.measure(View.MeasureSpec.makeMeasureSpec((size - hm.L(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        }
        t49 t49Var = this.e;
        if (t49Var.getVisibility() == 0) {
            t49Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(L, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(hm.L(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, L + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        t49 t49Var = this.e;
        t49Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof q49) {
            t49Var.setAnimation((q49) drawable);
        } else {
            t49Var.setImageDrawable(drawable);
        }
        t49Var.setVisibility(0);
        joVar.setVisibility(8);
        this.h.setVisibility(8);
        t49Var.setPadding(0, hm.L(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = charSequence2;
        jo joVar = this.c;
        joVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, joVar.getPaint(), hm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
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
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(str, false);
        yoaVar.i(null);
        this.R = str2;
        jo joVar = this.c;
        joVar.c(TextUtils.ellipsize(str2, joVar.getPaint(), hm.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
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
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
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
        yoa yoaVar = this.b;
        if (isEmpty) {
            yoaVar.setVisibility(8);
        } else {
            yoaVar.setVisibility(0);
            yoaVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            um umVar = new um(hm.L(30.0f), this);
            this.L = umVar;
            if (this.G) {
                umVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new rj8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new di5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = charSequence2;
        jo joVar = this.c;
        joVar.c(charSequence2, false, true);
        t49 t49Var = this.e;
        t49Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof q49) {
            t49Var.setAnimation((q49) drawable);
        } else {
            t49Var.setImageDrawable(drawable);
        }
        t49Var.setVisibility(0);
        joVar.setVisibility(0);
        this.h.setVisibility(8);
        t49Var.setPadding(0, hm.L(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        t49 t49Var = this.e;
        t49Var.setVisibility(0);
        jo joVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, hm.q.x - ((ei5.h(charSequence, yoaVar.getTextPaint()) + hm.L(this.s)) + hm.L(16.0f)));
            this.R = charSequence2;
            joVar.c(TextUtils.ellipsize(charSequence2, joVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            joVar.c("", z, true);
        }
        joVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        t49Var.setTranslationX(0.0f);
        t49Var.setTranslationY(0.0f);
        t49Var.setPadding(0, hm.L(7.0f), 0, 0);
        t49Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    @Override // tqb
    public final void updateColors() {
        wqb wqbVar = this.F;
        if (this.N || this.O) {
            try {
                a();
                return;
            } catch (Exception e) {
                fd4.g(e, true);
                return;
            }
        }
        try {
            int v0 = brb.v0(brb.y6, wqbVar);
            int v02 = brb.v0(brb.I6, wqbVar);
            int e2 = e(v0);
            int e3 = e(v02);
            if (e2 == v0 && e3 == v02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            fd4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        yoa yoaVar = this.a;
        yoaVar.l(charSequence, false);
        yoaVar.i(null);
        this.R = null;
        jo joVar = this.c;
        joVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        joVar.setVisibility(8);
        this.d.setVisibility(8);
        t49 t49Var = this.e;
        t49Var.setVisibility(8);
        t49Var.setPadding(0, hm.L(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        um umVar = this.L;
        if (umVar != null) {
            umVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        jo joVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, joVar.getPaint(), hm.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        joVar.c(ellipsize, z, true);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            um umVar = new um(hm.L(30.0f), this);
            this.L = umVar;
            if (this.G) {
                umVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public tnb(Context context, wqb wqbVar) {
        this(20, wqbVar, context, false, false);
    }

    public tnb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public tnb(Context context) {
        this(20, null, context, false, false);
    }
}

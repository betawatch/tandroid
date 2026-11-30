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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class hnb extends FrameLayout implements hqb {
    public static final /* synthetic */ int W = 0;
    public boolean E;
    public final kqb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public tl L;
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
    public final qoa a;
    public final qoa b;
    public final hn c;
    public final qoa d;
    public final m49 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public hnb(int i, kqb kqbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.w = (byte) 50;
        this.x = 21;
        this.F = kqbVar;
        this.n = i;
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        nrb.W(qoaVar, z ? pqb.j5 : pqb.G6, kqbVar);
        qoaVar.setTextSize(16);
        qoaVar.setGravity(sc6.a0 ? 5 : 3);
        qoaVar.setImportantForAccessibility(2);
        addView(qoaVar, que.c(-1.0f, -2));
        qoa qoaVar2 = new qoa(context);
        this.b = qoaVar2;
        nrb.W(qoaVar2, z ? pqb.p5 : pqb.y6, kqbVar);
        qoaVar2.setTextSize(13);
        qoaVar2.setGravity(sc6.a0 ? 5 : 3);
        qoaVar2.setImportantForAccessibility(2);
        addView(qoaVar2, que.c(-1.0f, -2));
        hn hnVar = new hn(context, false, true, true);
        this.c = hnVar;
        nrb.U(hnVar, z ? pqb.n5 : pqb.I6, kqbVar);
        hnVar.setPadding(0, gl.M(18.0f), 0, gl.M(18.0f));
        hnVar.setTextSize(gl.M(16.0f));
        hnVar.setGravity(sc6.a0 ? 3 : 5);
        hnVar.setImportantForAccessibility(2);
        hnVar.setTranslationY(gl.M(-2.0f));
        addView(hnVar);
        qoa qoaVar3 = new qoa(context);
        this.d = qoaVar3;
        Boolean bool = Boolean.FALSE;
        if (!qoaVar3.Q) {
            qoaVar3.o0 = true;
            qoaVar3.q0 = bool;
            qoaVar3.m();
            qoaVar3.b();
        }
        qoaVar3.r0 = 18;
        qoaVar3.m();
        nrb.W(qoaVar3, z ? pqb.n5 : pqb.I6, kqbVar);
        qoaVar3.setGravity(sc6.a0 ? 3 : 5);
        qoaVar3.setTextSize(16);
        qoaVar3.setImportantForAccessibility(2);
        qoaVar3.setVisibility(8);
        addView(qoaVar3);
        m49 m49Var = new m49(context);
        this.e = m49Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        m49Var.setScaleType(scaleType);
        nrb.s(m49Var, z ? pqb.J5 : pqb.m6, kqbVar, PorterDuff.Mode.SRC_IN);
        addView(m49Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, kqbVar);
            this.f = r3;
            int i2 = pqb.M6;
            int i3 = pqb.N6;
            int i4 = pqb.d6;
            r3.d(i2, i3, i4, i4);
            addView(this.f, que.d(37, 20.0f, (sc6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        ig4 ig4Var = new ig4();
        ig4Var.f = pqb.w0(null, pqb.Ck, false);
        ig4Var.n = false;
        spannableStringBuilder.setSpan(ig4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        qoa qoaVar = this.a;
        int intValue = qoaVar.getTag() instanceof Integer ? ((Integer) qoaVar.getTag()).intValue() : pqb.G6;
        kqb kqbVar = this.F;
        int v0 = pqb.v0(intValue, kqbVar);
        if (intValue != pqb.j5 && intValue != pqb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            qoaVar.setTextColor(v0);
        }
        if (this.O) {
            m49 m49Var = this.e;
            if (m49Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) m49Var.getTag()).intValue();
                int v02 = pqb.v0(intValue2, kqbVar);
                if (intValue2 != pqb.J5 && intValue2 != pqb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || m49Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    m49Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(pqb.v0(pqb.y6, kqbVar)));
        int i = pqb.I6;
        this.c.setTextColor(e(pqb.v0(i, kqbVar)));
        this.d.setTextColor(e(pqb.v0(i, kqbVar)));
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
                paint.setColor(pqb.v0(pqb.O5, this.F));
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
            RectF rectF = gl.P;
            rectF.set((getMeasuredWidth() - gl.M(21.0f)) - gl.M(this.H), measuredHeight - gl.M(3.0f), getMeasuredWidth() - gl.M(21.0f), gl.M(3.0f) + measuredHeight);
            if (sc6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, gl.M(3.0f), gl.M(3.0f), this.T);
            invalidate();
        }
        float f6 = 1.0f - this.K;
        tl tlVar = this.L;
        this.c.setAlpha(f6 * (tlVar == null ? 1.0f : 1.0f - tlVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.K;
        tl tlVar2 = this.L;
        this.d.setAlpha(f7 * (tlVar2 == null ? 1.0f : 1.0f - tlVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        tl tlVar3 = this.L;
        if (tlVar3 != null) {
            tlVar3.setBounds((getWidth() - this.L.s) - gl.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - gl.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        m49 m49Var = this.e;
        m49Var.setVisibility(0);
        m49Var.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        m49Var.setTranslationX(gl.M(sc6.a0 ? 0.0f : -3.0f));
        m49Var.setImageResource(i3);
        this.O = false;
        m49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        kqb kqbVar = this.F;
        boolean a = kqbVar != null ? kqbVar.a() : pqb.I.o();
        u67 u67Var = new u67((byte) 1);
        u67Var.b(i, i2);
        u67Var.b = a;
        m49Var.setBackground(u67Var);
    }

    public final void g(int i, int i2) {
        kqb kqbVar = this.F;
        int v0 = pqb.v0(i2, kqbVar);
        qoa qoaVar = this.a;
        qoaVar.setTextColor(v0);
        qoaVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(pqb.v0(i, kqbVar), PorterDuff.Mode.SRC_IN);
            m49 m49Var = this.e;
            m49Var.setColorFilter(porterDuffColorFilter);
            m49Var.setTag(Integer.valueOf(i));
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

    public m49 getImageView() {
        return this.e;
    }

    public qoa getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public hn getValueTextView() {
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
        qoa qoaVar = this.a;
        if (i <= 0) {
            qoaVar.i(null);
            return;
        }
        qoaVar.i(new gc(i, this.F, getContext(), false));
        qoaVar.setDrawablePadding(gl.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        this.e.setVisibility(8);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qoa qoaVar = this.a;
        qoaVar.l(str, false);
        qoaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i3 = pqb.M6;
            int i4 = pqb.N6;
            int i5 = pqb.d6;
            r11.d(i3, i4, i5, i5);
            addView(this.f, que.d(37, 20.0f, (sc6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qoa qoaVar = this.a;
        qoaVar.l(str, false);
        qoaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        m49 m49Var = this.e;
        m49Var.setVisibility(0);
        m49Var.setPadding(0, gl.M(7.0f), 0, 0);
        m49Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        m49 m49Var = this.e;
        m49Var.setImageResource(i);
        m49Var.setVisibility(0);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        m49Var.setPadding(0, gl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            kqb kqbVar = this.F;
            Paint d = kqbVar != null ? kqbVar.d("paintDivider") : null;
            if (d == null) {
                d = pqb.j0;
            }
            Paint paint = d;
            int M = gl.M(this.e.getVisibility() == 0 ? this.y ? 72 : this.s : this.n);
            float f = sc6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!sc6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        qoa qoaVar = this.a;
        CharSequence text = qoaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        hn hnVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = hnVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(qoaVar.getText());
            if (!TextUtils.isEmpty(hnVar.getText())) {
                sb.append('\n');
                sb.append(hnVar.getText());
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
        qoa qoaVar = this.d;
        int textHeight = qoaVar.getTextHeight();
        hn hnVar = this.c;
        int max = ((i5 - Math.max(textHeight, hnVar.getTextHeight())) / 2) + 1;
        int M2 = sc6.a0 ? gl.M(this.n - 6) : (i6 - hnVar.getMeasuredWidth()) - gl.M(this.n - 6);
        if (this.E && !sc6.a0) {
            M2 = (i6 - hnVar.getMeasuredWidth()) - gl.M(this.n);
        }
        hnVar.layout(M2, max, hnVar.getMeasuredWidth() + M2, hnVar.getMeasuredHeight() + max);
        int M3 = sc6.a0 ? gl.M(this.n - 6) : (i6 - qoaVar.getMeasuredWidth()) - gl.M(this.n - 6);
        qoaVar.layout(M3, max, qoaVar.getMeasuredWidth() + M3, qoaVar.getMeasuredHeight() + max);
        boolean z2 = sc6.a0;
        m49 m49Var = this.e;
        qoa qoaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - qoaVar2.getMeasuredWidth()) - gl.M(m49Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = gl.M(m49Var.getVisibility() == 0 ? this.s : this.n);
        }
        qoa qoaVar3 = this.b;
        if (qoaVar3.getVisibility() == 0) {
            float f = this.w > 50 ? 4 : 2;
            int M4 = gl.M(1.0f) + km8.D(f, (i5 - qoaVar2.getTextHeight()) - qoaVar3.getTextHeight(), 2);
            qoaVar2.layout(M, M4, qoaVar2.getMeasuredWidth() + M, qoaVar2.getMeasuredHeight() + M4);
            int M5 = gl.M(f) + qoaVar2.getTextHeight() + M4;
            qoaVar3.layout(M, M5, qoaVar3.getMeasuredWidth() + M, qoaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = gl.M(1.0f) + ((i5 - qoaVar2.getTextHeight()) / 2);
            qoaVar2.layout(M, M6, qoaVar2.getMeasuredWidth() + M, qoaVar2.getMeasuredHeight() + M6);
        }
        if (m49Var.getVisibility() == 0) {
            int M7 = gl.M(1.0f) + ((((i5 - m49Var.getMeasuredHeight()) / 2) + gl.M(this.w > 50 ? 0.0f : 2.0f)) - m49Var.getPaddingTop());
            int M8 = !sc6.a0 ? gl.M(this.x) : (i6 - m49Var.getMeasuredWidth()) - gl.M(this.x);
            m49Var.layout(M8, M7, m49Var.getMeasuredWidth() + M8, m49Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = gl.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = sc6.a0 ? gl.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - gl.M(23.0f);
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = sc6.a0 ? gl.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - gl.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = gl.M(this.w);
        int i3 = this.M;
        hn hnVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.R) != null) {
            hnVar.c(TextUtils.ellipsize(charSequence, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        qoa qoaVar = this.b;
        qoa qoaVar2 = this.d;
        qoa qoaVar3 = this.a;
        if (z) {
            qoaVar3.measure(km8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            qoaVar.measure(km8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            hnVar.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 103)) - qoaVar3.getTextWidth(), sc6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            qoaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 103)) - qoaVar3.getTextWidth(), sc6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        } else {
            hnVar.measure(View.MeasureSpec.makeMeasureSpec(size - gl.M(b), sc6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            qoaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - gl.M(this.n), sc6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(hnVar.d(), qoaVar2.getTextWidth());
            qoaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - gl.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
            qoaVar.measure(View.MeasureSpec.makeMeasureSpec((size - gl.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        }
        m49 m49Var = this.e;
        if (m49Var.getVisibility() == 0) {
            m49Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(gl.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        m49 m49Var = this.e;
        m49Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof j49) {
            m49Var.setAnimation((j49) drawable);
        } else {
            m49Var.setImageDrawable(drawable);
        }
        m49Var.setVisibility(0);
        hnVar.setVisibility(8);
        this.h.setVisibility(8);
        m49Var.setPadding(0, gl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.R = charSequence2;
        hn hnVar = this.c;
        hnVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qoa qoaVar = this.a;
        qoaVar.l(str, false);
        qoaVar.i(null);
        this.R = str2;
        hn hnVar = this.c;
        hnVar.c(TextUtils.ellipsize(str2, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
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
        qoa qoaVar = this.b;
        if (isEmpty) {
            qoaVar.setVisibility(8);
        } else {
            qoaVar.setVisibility(0);
            qoaVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            tl tlVar = new tl(gl.M(30.0f), this);
            this.L = tlVar;
            if (this.G) {
                tlVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new hj8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new ih5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.R = charSequence2;
        hn hnVar = this.c;
        hnVar.c(charSequence2, false, true);
        m49 m49Var = this.e;
        m49Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof j49) {
            m49Var.setAnimation((j49) drawable);
        } else {
            m49Var.setImageDrawable(drawable);
        }
        m49Var.setVisibility(0);
        hnVar.setVisibility(0);
        this.h.setVisibility(8);
        m49Var.setPadding(0, gl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        m49 m49Var = this.e;
        m49Var.setVisibility(0);
        hn hnVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, gl.q.x - ((jh5.h(charSequence, qoaVar.getTextPaint()) + gl.M(this.s)) + gl.M(16.0f)));
            this.R = charSequence2;
            hnVar.c(TextUtils.ellipsize(charSequence2, hnVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            hnVar.c("", z, true);
        }
        hnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        m49Var.setTranslationX(0.0f);
        m49Var.setTranslationY(0.0f);
        m49Var.setPadding(0, gl.M(7.0f), 0, 0);
        m49Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    @Override // hqb
    public final void updateColors() {
        kqb kqbVar = this.F;
        if (this.N || this.O) {
            try {
                a();
                return;
            } catch (Exception e) {
                yc4.g(e, true);
                return;
            }
        }
        try {
            int v0 = pqb.v0(pqb.y6, kqbVar);
            int v02 = pqb.v0(pqb.I6, kqbVar);
            int e2 = e(v0);
            int e3 = e(v02);
            if (e2 == v0 && e3 == v02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            yc4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        qoa qoaVar = this.a;
        qoaVar.l(charSequence, false);
        qoaVar.i(null);
        this.R = null;
        hn hnVar = this.c;
        hnVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        hnVar.setVisibility(8);
        this.d.setVisibility(8);
        m49 m49Var = this.e;
        m49Var.setVisibility(8);
        m49Var.setPadding(0, gl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        tl tlVar = this.L;
        if (tlVar != null) {
            tlVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        hn hnVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, hnVar.getPaint(), gl.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        hnVar.c(ellipsize, z, true);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            tl tlVar = new tl(gl.M(30.0f), this);
            this.L = tlVar;
            if (this.G) {
                tlVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public hnb(Context context, kqb kqbVar) {
        this(20, kqbVar, context, false, false);
    }

    public hnb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public hnb(Context context) {
        this(20, null, context, false, false);
    }
}

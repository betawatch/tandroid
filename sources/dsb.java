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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class dsb extends FrameLayout implements evb {
    public static final /* synthetic */ int W = 0;
    public boolean E;
    public final hvb F;
    public boolean G;
    public byte H;
    public boolean I;
    public float J;
    public float K;
    public cm L;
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
    public final gta a;
    public final gta b;
    public final vn c;
    public final gta d;
    public final x89 e;
    public Switch f;
    public final ImageView h;
    public byte n;
    public boolean r;
    public int s;
    public byte w;
    public int x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public dsb(int i, hvb hvbVar, Context context, boolean z, boolean z2) {
        super(context);
        this.s = 71;
        this.w = (byte) 50;
        this.x = 21;
        this.F = hvbVar;
        this.n = i;
        gta gtaVar = new gta(context);
        this.a = gtaVar;
        jwb.W(gtaVar, z ? lvb.j5 : lvb.G6, hvbVar);
        gtaVar.setTextSize(16);
        gtaVar.setGravity(ag6.a0 ? 5 : 3);
        gtaVar.setImportantForAccessibility(2);
        addView(gtaVar, j0f.c(-1.0f, -2));
        gta gtaVar2 = new gta(context);
        this.b = gtaVar2;
        jwb.W(gtaVar2, z ? lvb.p5 : lvb.y6, hvbVar);
        gtaVar2.setTextSize(13);
        gtaVar2.setGravity(ag6.a0 ? 5 : 3);
        gtaVar2.setImportantForAccessibility(2);
        addView(gtaVar2, j0f.c(-1.0f, -2));
        vn vnVar = new vn(context, false, true, true);
        this.c = vnVar;
        jwb.U(vnVar, z ? lvb.n5 : lvb.I6, hvbVar);
        vnVar.setPadding(0, pl.M(18.0f), 0, pl.M(18.0f));
        vnVar.setTextSize(pl.M(16.0f));
        vnVar.setGravity(ag6.a0 ? 3 : 5);
        vnVar.setImportantForAccessibility(2);
        vnVar.setTranslationY(pl.M(-2.0f));
        addView(vnVar);
        gta gtaVar3 = new gta(context);
        this.d = gtaVar3;
        Boolean bool = Boolean.FALSE;
        if (!gtaVar3.Q) {
            gtaVar3.p0 = true;
            gtaVar3.r0 = bool;
            gtaVar3.m();
            gtaVar3.b();
        }
        gtaVar3.s0 = 18;
        gtaVar3.m();
        jwb.W(gtaVar3, z ? lvb.n5 : lvb.I6, hvbVar);
        gtaVar3.setGravity(ag6.a0 ? 3 : 5);
        gtaVar3.setTextSize(16);
        gtaVar3.setImportantForAccessibility(2);
        gtaVar3.setVisibility(8);
        addView(gtaVar3);
        x89 x89Var = new x89(context);
        this.e = x89Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        x89Var.setScaleType(scaleType);
        jwb.s(x89Var, z ? lvb.J5 : lvb.m6, hvbVar, PorterDuff.Mode.SRC_IN);
        addView(x89Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        imageView.setScaleType(scaleType);
        addView(imageView);
        if (z2) {
            Switch r3 = new Switch(context, hvbVar);
            this.f = r3;
            int i2 = lvb.M6;
            int i3 = lvb.N6;
            int i4 = lvb.d6;
            r3.d(i2, i3, i4, i4);
            addView(this.f, j0f.d(37, 20.0f, (ag6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        setFocusable(true);
    }

    public static SpannableStringBuilder b(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) "  d");
        pi4 pi4Var = new pi4();
        pi4Var.f = lvb.w0(null, lvb.Ck, false);
        pi4Var.n = false;
        spannableStringBuilder.setSpan(pi4Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        return spannableStringBuilder;
    }

    public final void a() {
        gta gtaVar = this.a;
        int intValue = gtaVar.getTag() instanceof Integer ? ((Integer) gtaVar.getTag()).intValue() : lvb.G6;
        hvb hvbVar = this.F;
        int v0 = lvb.v0(intValue, hvbVar);
        if (intValue != lvb.j5 && intValue != lvb.G6) {
            v0 = e(v0);
        }
        if (this.N) {
            gtaVar.setTextColor(v0);
        }
        if (this.O) {
            x89 x89Var = this.e;
            if (x89Var.getTag() instanceof Integer) {
                int intValue2 = ((Integer) x89Var.getTag()).intValue();
                int v02 = lvb.v0(intValue2, hvbVar);
                if (intValue2 != lvb.J5 && intValue2 != lvb.m6) {
                    v02 = e(v02);
                }
                if (v02 != this.P || x89Var.getColorFilter() != this.Q) {
                    this.P = v02;
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN);
                    this.Q = porterDuffColorFilter;
                    x89Var.setColorFilter(porterDuffColorFilter);
                }
            }
        }
        this.b.setTextColor(e(lvb.v0(lvb.y6, hvbVar)));
        int i = lvb.I6;
        this.c.setTextColor(e(lvb.v0(i, hvbVar)));
        this.d.setTextColor(e(lvb.v0(i, hvbVar)));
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
                paint.setColor(lvb.v0(lvb.O5, this.F));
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
            RectF rectF = pl.P;
            rectF.set((getMeasuredWidth() - pl.M(21.0f)) - pl.M(this.H), measuredHeight - pl.M(3.0f), getMeasuredWidth() - pl.M(21.0f), pl.M(3.0f) + measuredHeight);
            if (ag6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, pl.M(3.0f), pl.M(3.0f), this.T);
            invalidate();
        }
        float f6 = 1.0f - this.K;
        cm cmVar = this.L;
        this.c.setAlpha(f6 * (cmVar == null ? 1.0f : 1.0f - cmVar.e()) * (isEnabled() ? 1.0f : 0.5f));
        float f7 = 1.0f - this.K;
        cm cmVar2 = this.L;
        this.d.setAlpha(f7 * (cmVar2 == null ? 1.0f : 1.0f - cmVar2.e()) * (isEnabled() ? 1.0f : 0.5f));
        super.dispatchDraw(canvas);
        cm cmVar3 = this.L;
        if (cmVar3 != null) {
            cmVar3.setBounds((getWidth() - this.L.s) - pl.M(18.0f), (getHeight() - this.L.s) / 2, getWidth() - pl.M(18.0f), (getHeight() + this.L.s) / 2);
            this.L.draw(canvas);
        }
    }

    public final void f(int i, int i2, int i3) {
        this.s = c(true);
        x89 x89Var = this.e;
        x89Var.setVisibility(0);
        x89Var.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        x89Var.setTranslationX(pl.M(ag6.a0 ? 0.0f : -3.0f));
        x89Var.setImageResource(i3);
        this.O = false;
        x89Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        hvb hvbVar = this.F;
        boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
        ba7 ba7Var = new ba7((byte) 1);
        ba7Var.b(i, i2);
        ba7Var.b = b;
        x89Var.setBackground(ba7Var);
    }

    public final void g(int i, int i2) {
        hvb hvbVar = this.F;
        int v0 = lvb.v0(i2, hvbVar);
        gta gtaVar = this.a;
        gtaVar.setTextColor(v0);
        gtaVar.setTag(Integer.valueOf(i2));
        this.N = true;
        if (i >= 0) {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(lvb.v0(i, hvbVar), PorterDuff.Mode.SRC_IN);
            x89 x89Var = this.e;
            x89Var.setColorFilter(porterDuffColorFilter);
            x89Var.setTag(Integer.valueOf(i));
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

    public x89 getImageView() {
        return this.e;
    }

    public gta getTextView() {
        return this.a;
    }

    public ImageView getValueImageView() {
        return this.h;
    }

    public vn getValueTextView() {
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
        gta gtaVar = this.a;
        if (i <= 0) {
            gtaVar.i(null);
            return;
        }
        gtaVar.i(new pc(i, this.F, getContext(), false));
        gtaVar.setDrawablePadding(pl.M(6.0f));
    }

    public final void k(CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = null;
        vn vnVar = this.c;
        vnVar.c(null, false, true);
        this.e.setVisibility(8);
        vnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z;
        setWillNotDraw(!z);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void l(CharSequence charSequence, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        Switch r6 = this.f;
        if (r6 != null) {
            r6.setVisibility(0);
            this.f.c(z, false);
        }
        setWillNotDraw(!this.r);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void m(String str, boolean z, int i, int i2, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(str, false);
        gtaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        f(i2, i2, i);
        if (this.f == null) {
            Switch r11 = new Switch(getContext(), this.F);
            this.f = r11;
            int i3 = lvb.M6;
            int i4 = lvb.N6;
            int i5 = lvb.d6;
            r11.d(i3, i4, i5, i5);
            addView(this.f, j0f.d(37, 20.0f, (ag6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        }
        Switch r112 = this.f;
        if (r112 != null) {
            r112.setVisibility(0);
            this.f.c(z, false);
        }
        this.r = z2;
        setWillNotDraw(!z2);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void n(int i, String str, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(str, false);
        gtaVar.i(null);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        Switch r1 = this.f;
        if (r1 != null) {
            r1.setVisibility(0);
            this.f.c(z, false);
        }
        x89 x89Var = this.e;
        x89Var.setVisibility(0);
        x89Var.setPadding(0, pl.M(7.0f), 0, 0);
        x89Var.setImageResource(i);
        this.r = false;
        setWillNotDraw(true);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void o(int i, CharSequence charSequence, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = null;
        vn vnVar = this.c;
        vnVar.c(null, false, true);
        x89 x89Var = this.e;
        x89Var.setImageResource(i);
        x89Var.setVisibility(0);
        vnVar.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        x89Var.setPadding(0, pl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G = true;
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G = false;
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.r) {
            hvb hvbVar = this.F;
            Paint e = hvbVar != null ? hvbVar.e("paintDivider") : null;
            if (e == null) {
                e = lvb.j0;
            }
            Paint paint = e;
            int M = pl.M(this.e.getVisibility() == 0 ? this.y ? 72 : this.s : this.n);
            float f = ag6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!ag6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        gta gtaVar = this.a;
        CharSequence text = gtaVar.getText();
        boolean isEmpty = TextUtils.isEmpty(text);
        vn vnVar = this.c;
        if (!isEmpty) {
            CharSequence text2 = vnVar.getText();
            if (!TextUtils.isEmpty(text2)) {
                text = TextUtils.concat(text, ": ", text2);
            }
        }
        if (this.f != null) {
            accessibilityNodeInfo.setClassName("android.widget.Switch");
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(this.f.h);
            StringBuilder sb = new StringBuilder();
            sb.append(gtaVar.getText());
            if (!TextUtils.isEmpty(vnVar.getText())) {
                sb.append('\n');
                sb.append(vnVar.getText());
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
        gta gtaVar = this.d;
        int textHeight = gtaVar.getTextHeight();
        vn vnVar = this.c;
        int max = ((i5 - Math.max(textHeight, vnVar.getTextHeight())) / 2) + 1;
        int M2 = ag6.a0 ? pl.M(this.n - 6) : (i6 - vnVar.getMeasuredWidth()) - pl.M(this.n - 6);
        if (this.E && !ag6.a0) {
            M2 = (i6 - vnVar.getMeasuredWidth()) - pl.M(this.n);
        }
        vnVar.layout(M2, max, vnVar.getMeasuredWidth() + M2, vnVar.getMeasuredHeight() + max);
        int M3 = ag6.a0 ? pl.M(this.n - 6) : (i6 - gtaVar.getMeasuredWidth()) - pl.M(this.n - 6);
        gtaVar.layout(M3, max, gtaVar.getMeasuredWidth() + M3, gtaVar.getMeasuredHeight() + max);
        boolean z2 = ag6.a0;
        x89 x89Var = this.e;
        gta gtaVar2 = this.a;
        if (z2) {
            M = (getMeasuredWidth() - gtaVar2.getMeasuredWidth()) - pl.M(x89Var.getVisibility() == 0 ? this.s : this.n);
        } else {
            M = pl.M(x89Var.getVisibility() == 0 ? this.s : this.n);
        }
        gta gtaVar3 = this.b;
        if (gtaVar3.getVisibility() == 0) {
            float f = this.w > 50 ? 4 : 2;
            int M4 = pl.M(1.0f) + xq8.D(f, (i5 - gtaVar2.getTextHeight()) - gtaVar3.getTextHeight(), 2);
            gtaVar2.layout(M, M4, gtaVar2.getMeasuredWidth() + M, gtaVar2.getMeasuredHeight() + M4);
            int M5 = pl.M(f) + gtaVar2.getTextHeight() + M4;
            gtaVar3.layout(M, M5, gtaVar3.getMeasuredWidth() + M, gtaVar3.getMeasuredHeight() + M5);
        } else {
            int M6 = pl.M(1.0f) + ((i5 - gtaVar2.getTextHeight()) / 2);
            gtaVar2.layout(M, M6, gtaVar2.getMeasuredWidth() + M, gtaVar2.getMeasuredHeight() + M6);
        }
        if (x89Var.getVisibility() == 0) {
            int M7 = pl.M(1.0f) + ((((i5 - x89Var.getMeasuredHeight()) / 2) + pl.M(this.w > 50 ? 0.0f : 2.0f)) - x89Var.getPaddingTop());
            int M8 = !ag6.a0 ? pl.M(this.x) : (i6 - x89Var.getMeasuredWidth()) - pl.M(this.x);
            x89Var.layout(M8, M7, x89Var.getMeasuredWidth() + M8, x89Var.getMeasuredHeight() + M7);
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            int M9 = pl.M(1.0f) + ((i5 - imageView.getMeasuredHeight()) / 2);
            int M10 = ag6.a0 ? pl.M(23.0f) : (i6 - imageView.getMeasuredWidth()) - pl.M(23.0f);
            imageView.layout(M10, M9, imageView.getMeasuredWidth() + M10, imageView.getMeasuredHeight() + M9);
        }
        Switch r9 = this.f;
        if (r9 == null || r9.getVisibility() != 0) {
            return;
        }
        int measuredHeight = (i5 - this.f.getMeasuredHeight()) / 2;
        int M11 = ag6.a0 ? pl.M(22.0f) : (i6 - this.f.getMeasuredWidth()) - pl.M(22.0f);
        Switch r10 = this.f;
        r10.layout(M11, measuredHeight, r10.getMeasuredWidth() + M11, this.f.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        CharSequence charSequence;
        int size = View.MeasureSpec.getSize(i);
        int M = pl.M(this.w);
        int i3 = this.M;
        vn vnVar = this.c;
        if (i3 != 0 && i3 != size && (charSequence = this.R) != null) {
            vnVar.c(TextUtils.ellipsize(charSequence, vnVar.getPaint(), pl.q.x / 2.5f, TextUtils.TruncateAt.END), false, true);
        }
        this.M = size;
        boolean z = this.E;
        byte b = this.n;
        gta gtaVar = this.b;
        gta gtaVar2 = this.d;
        gta gtaVar3 = this.a;
        if (z) {
            gtaVar3.measure(xq8.f(b + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
            gtaVar.measure(xq8.f(this.n + 71, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
            vnVar.measure(View.MeasureSpec.makeMeasureSpec((size - pl.M(this.n + 103)) - gtaVar3.getTextWidth(), ag6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
            gtaVar2.measure(View.MeasureSpec.makeMeasureSpec((size - pl.M(this.n + 103)) - gtaVar3.getTextWidth(), ag6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        } else {
            vnVar.measure(View.MeasureSpec.makeMeasureSpec(size - pl.M(b), ag6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
            gtaVar2.measure(View.MeasureSpec.makeMeasureSpec(size - pl.M(this.n), ag6.a0 ? Integer.MIN_VALUE : 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
            int max = Math.max(vnVar.d(), gtaVar2.getTextWidth());
            gtaVar3.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (size - pl.M(this.n + 71)) - max), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
            gtaVar.measure(View.MeasureSpec.makeMeasureSpec((size - pl.M(this.n + 71)) - max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        }
        x89 x89Var = this.e;
        if (x89Var.getVisibility() == 0) {
            x89Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        ImageView imageView = this.h;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        }
        Switch r0 = this.f;
        if (r0 != null) {
            r0.measure(View.MeasureSpec.makeMeasureSpec(pl.M(37.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        }
        setMeasuredDimension(size, M + (this.r ? 1 : 0));
    }

    public final void p(CharSequence charSequence, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = null;
        vn vnVar = this.c;
        vnVar.c(null, false, true);
        x89 x89Var = this.e;
        x89Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof u89) {
            x89Var.setAnimation((u89) drawable);
        } else {
            x89Var.setImageDrawable(drawable);
        }
        x89Var.setVisibility(0);
        vnVar.setVisibility(8);
        this.h.setVisibility(8);
        x89Var.setPadding(0, pl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void q(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = charSequence2;
        vn vnVar = this.c;
        vnVar.c(charSequence2 == null ? null : TextUtils.ellipsize(charSequence2, vnVar.getPaint(), pl.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        vnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.e.setVisibility(8);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void r(String str, String str2, boolean z, int i, int i2, int i3, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(str, false);
        gtaVar.i(null);
        this.R = str2;
        vn vnVar = this.c;
        vnVar.c(TextUtils.ellipsize(str2, vnVar.getPaint(), pl.q.x / 2.5f, TextUtils.TruncateAt.END), z, true);
        vnVar.setVisibility(0);
        this.d.setVisibility(8);
        f(i2, i3, i);
        this.h.setVisibility(8);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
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
        gta gtaVar = this.b;
        if (isEmpty) {
            gtaVar.setVisibility(8);
        } else {
            gtaVar.setVisibility(0);
            gtaVar.l(charSequence, false);
        }
    }

    public void setTextColor(int i) {
        this.N = false;
        this.a.setTextColor(i);
    }

    public void setValueSticker(String str) {
        if (this.L == null) {
            cm cmVar = new cm(pl.M(30.0f), this);
            this.L = cmVar;
            if (this.G) {
                cmVar.a();
            }
        }
        ImageReceiver imageReceiver = new ImageReceiver(this);
        if (isAttachedToWindow()) {
            imageReceiver.I();
        }
        addOnAttachStateChangeListener(new sn8(imageReceiver, (byte) 1));
        imageReceiver.e0(str, "30_30", null, null, 0L);
        this.L.g(new nk5(imageReceiver, (byte) 7), true);
        invalidate();
    }

    public final void t(CharSequence charSequence, CharSequence charSequence2, Drawable drawable, boolean z) {
        this.s = c(false);
        this.x = 18;
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = charSequence2;
        vn vnVar = this.c;
        vnVar.c(charSequence2, false, true);
        x89 x89Var = this.e;
        x89Var.setColorFilter((ColorFilter) null);
        if (drawable instanceof u89) {
            x89Var.setAnimation((u89) drawable);
        } else {
            x89Var.setImageDrawable(drawable);
        }
        x89Var.setVisibility(0);
        vnVar.setVisibility(0);
        this.h.setVisibility(8);
        x89Var.setPadding(0, pl.M(6.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void u(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, boolean z2) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        x89 x89Var = this.e;
        x89Var.setVisibility(0);
        vn vnVar = this.c;
        if (charSequence2 != null) {
            int max = (int) Math.max(1.0f, pl.q.x - ((ok5.h(charSequence, gtaVar.getTextPaint()) + pl.M(this.s)) + pl.M(16.0f)));
            this.R = charSequence2;
            vnVar.c(TextUtils.ellipsize(charSequence2, vnVar.getPaint(), max, TextUtils.TruncateAt.END), z, true);
        } else {
            vnVar.c("", z, true);
        }
        vnVar.setVisibility(0);
        this.d.setVisibility(8);
        this.h.setVisibility(8);
        x89Var.setTranslationX(0.0f);
        x89Var.setTranslationY(0.0f);
        x89Var.setPadding(0, pl.M(7.0f), 0, 0);
        x89Var.setImageResource(i);
        this.r = z2;
        setWillNotDraw(!z2);
        Switch r9 = this.f;
        if (r9 != null) {
            r9.setVisibility(8);
        }
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    @Override // evb
    public final void updateColors() {
        hvb hvbVar = this.F;
        if (this.N || this.O) {
            try {
                a();
                return;
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        try {
            int v0 = lvb.v0(lvb.y6, hvbVar);
            int v02 = lvb.v0(lvb.I6, hvbVar);
            int e2 = e(v0);
            int e3 = e(v02);
            if (e2 == v0 && e3 == v02) {
                return;
            }
            this.b.setTextColor(e2);
            this.c.setTextColor(e3);
            this.d.setTextColor(e3);
        } catch (Exception e4) {
            ef4.g(e4, true);
        }
    }

    public final void v(CharSequence charSequence, Drawable drawable, boolean z) {
        this.x = getDefaultImageLeft();
        this.s = c(false);
        gta gtaVar = this.a;
        gtaVar.l(charSequence, false);
        gtaVar.i(null);
        this.R = null;
        vn vnVar = this.c;
        vnVar.c(null, false, true);
        ImageView imageView = this.h;
        imageView.setVisibility(0);
        imageView.setImageDrawable(drawable);
        vnVar.setVisibility(8);
        this.d.setVisibility(8);
        x89 x89Var = this.e;
        x89Var.setVisibility(8);
        x89Var.setPadding(0, pl.M(7.0f), 0, 0);
        this.r = z;
        setWillNotDraw(!z);
        Switch r7 = this.f;
        if (r7 != null) {
            r7.setVisibility(8);
        }
        cm cmVar = this.L;
        if (cmVar != null) {
            cmVar.g(null, false);
        }
    }

    public final void w(CharSequence charSequence, boolean z) {
        CharSequence ellipsize;
        vn vnVar = this.c;
        if (charSequence == null) {
            ellipsize = "";
        } else {
            this.R = charSequence;
            ellipsize = TextUtils.ellipsize(charSequence, vnVar.getPaint(), pl.q.x / 2.5f, TextUtils.TruncateAt.END);
        }
        vnVar.c(ellipsize, z, true);
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    public int e(int i) {
        return i;
    }

    public void setValueSticker(TLRPC.Document document) {
        if (this.L == null) {
            cm cmVar = new cm(pl.M(30.0f), this);
            this.L = cmVar;
            if (this.G) {
                cmVar.a();
            }
        }
        this.L.h(document, 1, true);
        invalidate();
    }

    public dsb(Context context, hvb hvbVar) {
        this(20, hvbVar, context, false, false);
    }

    public dsb(int i, Context context, boolean z) {
        this(i, null, context, z, false);
    }

    public dsb(Context context) {
        this(20, null, context, false, false);
    }
}

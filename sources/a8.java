// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class a8 extends FrameLayout implements otb {
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public PorterDuffColorFilter J;
    public eg0 K;
    public int L;
    public boolean M;
    public boolean N;
    public int O;
    public final rtb P;
    public Runnable Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public int U;
    public float V;
    public final nm a;
    public TextView b;
    public final n79 c;
    public boolean d;
    public di2 e;
    public ImageView f;
    public af0 h;
    public int n;
    public int r;
    public PorterDuff.Mode s;
    public int w;
    public int x;
    public int y;

    public a8(int i, rtb rtbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2 = wtb.E8;
        this.x = i2;
        int i3 = wtb.F8;
        this.y = i3;
        int i4 = wtb.I5;
        this.E = i4;
        this.L = 12;
        this.O = 48;
        this.V = 1.0f;
        this.P = rtbVar;
        this.M = z;
        this.N = z2;
        this.n = wtb.v0(i2, rtbVar);
        this.r = wtb.v0(i3, rtbVar);
        this.s = PorterDuff.Mode.MULTIPLY;
        int v0 = wtb.v0(i4, rtbVar);
        this.w = v0;
        this.F = this.n;
        this.G = this.r;
        this.H = v0;
        l();
        setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        n79 n79Var = new n79(context);
        this.c = n79Var;
        n79Var.setScaleType(ImageView.ScaleType.CENTER);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.r, PorterDuff.Mode.SRC_IN);
        this.J = porterDuffColorFilter;
        n79Var.setColorFilter(porterDuffColorFilter);
        addView(n79Var, sye.e(-2, 40, (of6.a0 ? 5 : 3) | 16));
        nm nmVar = new nm(context);
        this.a = nmVar;
        nmVar.setLines(1);
        nmVar.setSingleLine(true);
        nmVar.setGravity(3);
        nmVar.setEllipsize(TextUtils.TruncateAt.END);
        nmVar.setTextColor(this.n);
        nmVar.setTextSize(1, 16.0f);
        addView(nmVar, sye.e(-2, -2, (of6.a0 ? 5 : 3) | 16));
        this.d = of6.a0;
        a(i);
    }

    public final void a(int i) {
        if (i > 0) {
            di2 di2Var = new di2(26, this.P, getContext());
            this.e = di2Var;
            di2Var.setDrawUnchecked(false);
            this.e.b(-1, -1, wtb.E8);
            this.e.setDrawBackgroundAsArc(-1);
            nm nmVar = this.a;
            if (i != 1) {
                addView(this.e, sye.e(26, -1, (of6.a0 ? 3 : 5) | 16));
                nmVar.setPadding(of6.a0 ? ol.M(34.0f) : 0, 0, of6.a0 ? 0 : ol.M(34.0f), 0);
            } else {
                boolean z = of6.a0;
                this.d = !z;
                addView(this.e, sye.e(26, -1, (z ? 5 : 3) | 16));
                nmVar.setPadding(!of6.a0 ? ol.M(34.0f) : 0, 0, !of6.a0 ? 0 : ol.M(34.0f), 0);
            }
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        int i = this.x;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
        int i2 = this.y;
        if (i2 >= 0) {
            hashSet.add(Integer.valueOf(i2));
        }
        int i3 = this.E;
        if (i3 >= 0) {
            hashSet.add(Integer.valueOf(i3));
        }
    }

    public final void b() {
        Runnable runnable = this.Q;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c(int i, int i2) {
        rtb rtbVar = this.P;
        d(wtb.v0(i, rtbVar), wtb.v0(i2, rtbVar));
        this.x = i;
        this.y = i2;
        this.F = this.n;
        this.G = this.r;
    }

    public final void d(int i, int i2) {
        setTextColor(i);
        setIconColor(i2);
    }

    public final void e(final int i, final int i2, final int i3, boolean z) {
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T ? 1.0f : 0.0f, z ? 1.0f : 0.0f);
        this.S = ofFloat;
        this.T = z;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: x7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                int i4 = i;
                int i5 = i3;
                int f = lo2.f(floatValue, i4, i5);
                a8 a8Var = a8.this;
                a8Var.setTextColor(f);
                a8Var.setIconColor(lo2.f(floatValue, i2, i5));
            }
        });
        this.S.addListener(new z7(this, z, i, i3, i2));
        this.S.setInterpolator(j63.h);
        this.S.start();
    }

    public final void f(boolean z) {
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T ? 1.0f : 0.0f, z ? 1.0f : 0.0f);
        this.S = ofFloat;
        this.T = z;
        ofFloat.addUpdateListener(new g0(this, (byte) 2));
        this.S.addListener(new y7((byte) 0, (Object) this, z));
        this.S.setInterpolator(j63.h);
        this.S.start();
    }

    public final void g(int i, PorterDuff.Mode mode) {
        if (this.r == i && this.s == mode) {
            return;
        }
        this.r = i;
        this.s = mode;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        this.J = porterDuffColorFilter;
        this.c.setColorFilter(porterDuffColorFilter);
        this.I = true;
    }

    public di2 getCheckView() {
        return this.e;
    }

    public int getIconResId() {
        return this.U;
    }

    public ImageView getImageView() {
        return this.c;
    }

    public ImageView getRightIcon() {
        return this.f;
    }

    public TextView getSubtextView() {
        return this.b;
    }

    public nm getTextView() {
        return this.a;
    }

    public final void h(float f, int i) {
        this.V = f;
        setSelectorColor(wtb.p1(f, wtb.v0(i, this.P)));
        this.E = i;
        this.H = this.w;
    }

    public final void i(int i, CharSequence charSequence) {
        j(charSequence, i, null);
    }

    public final void j(CharSequence charSequence, int i, Drawable drawable) {
        int M;
        int M2;
        nm nmVar = this.a;
        nmVar.setText(charSequence);
        n79 n79Var = this.c;
        if (i == 0 && drawable == null && this.e == null) {
            this.U = 0;
            n79Var.setVisibility(4);
            nmVar.setPadding(0, 0, 0, 0);
            return;
        }
        if (drawable != null) {
            this.U = 0;
            n79Var.setImageDrawable(drawable);
        } else {
            this.U = i;
            n79Var.setImageResource(i);
        }
        n79Var.setVisibility(0);
        if (this.d) {
            M = this.e != null ? ol.M(43.0f) : 0;
        } else {
            M = ol.M((i == 0 && drawable == null) ? 0.0f : 43.0f);
        }
        if (this.d) {
            M2 = ol.M((i == 0 && drawable == null) ? 0.0f : 43.0f);
        } else {
            M2 = this.e != null ? ol.M(43.0f) : 0;
        }
        nmVar.setPadding(M, 0, M2, 0);
    }

    public final void k(CharSequence charSequence, cr5 cr5Var, String str, bmb bmbVar, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        nm nmVar = this.a;
        nmVar.setText(charSequence);
        nmVar.setPadding((this.d && this.e == null) ? 0 : ol.M(43.0f), 0, (this.d || this.e != null) ? ol.M(43.0f) : 0, 0);
        if (this.h == null) {
            af0 af0Var = new af0(getContext());
            this.h = af0Var;
            af0Var.setRoundRadius(ol.M(5.0f));
            addView(this.h, sye.e(28, 28, (of6.a0 ? 5 : 3) | 16));
        }
        this.c.setVisibility(4);
        this.h.n(cr5Var, str, bmbVar, tL_attachMenuBot);
    }

    public void l() {
        eg0 Y = wtb.Y(this.w, this.M ? this.L : 0, this.N ? this.L : 0);
        this.K = Y;
        setBackground(Y);
    }

    public final void m(int i, boolean z, boolean z2) {
        if (this.M == z && this.N == z2 && this.L == i) {
            return;
        }
        this.M = z;
        this.N = z2;
        this.L = i;
        l();
    }

    public final void n(boolean z, boolean z2) {
        if (this.M == z && this.N == z2) {
            return;
        }
        this.M = z;
        this.N = z2;
        l();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(isEnabled());
        di2 di2Var = this.e;
        if (di2Var == null || !di2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.e.a.q);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(this.O), TLObject.FLAG_30));
        if (!this.R || this.a.getLayout().getLineCount() <= 1) {
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(this.O + 8), TLObject.FLAG_30));
    }

    public void setAnimatedIcon(int i) {
        this.U = 0;
        this.c.f(i, 24, 24, null);
    }

    public void setCheckColor(int i) {
        this.e.b(-1, -1, i);
    }

    public void setChecked(boolean z) {
        di2 di2Var = this.e;
        if (di2Var == null) {
            return;
        }
        di2Var.a(z, true);
    }

    public void setEmojiCacheType(int i) {
        this.a.setCacheType(i);
    }

    public void setIcon(Drawable drawable) {
        this.U = 0;
        this.c.setImageDrawable(drawable);
    }

    public void setIconColor(int i) {
        g(i, PorterDuff.Mode.SRC_IN);
    }

    public void setIconColorImage(int i) {
        af0 af0Var = this.h;
        if (af0Var != null) {
            af0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setItemHeight(int i) {
        this.O = i;
    }

    public void setMultiline(boolean z) {
        nm nmVar = this.a;
        nmVar.setLines(2);
        if (z) {
            nmVar.setTextSize(1, 14.0f);
        } else {
            this.R = true;
        }
        nmVar.setSingleLine(false);
        nmVar.setGravity(16);
    }

    public void setRightIcon(int i) {
        if (this.f == null) {
            ImageView imageView = new ImageView(getContext());
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.f.setColorFilter(this.r, PorterDuff.Mode.MULTIPLY);
            if (of6.a0) {
                this.f.setScaleX(-1.0f);
            }
            addView(this.f, sye.e(24, -1, (of6.a0 ? 3 : 5) | 16));
        }
        nm nmVar = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nmVar.getLayoutParams();
        boolean z = of6.a0;
        ImageView imageView2 = this.f;
        if (z) {
            layoutParams.leftMargin = imageView2 != null ? ol.M(32.0f) : 0;
        } else {
            layoutParams.rightMargin = imageView2 != null ? ol.M(32.0f) : 0;
        }
        nmVar.setLayoutParams(layoutParams);
        setPadding(ol.M(of6.a0 ? 8.0f : 18.0f), 0, ol.M(of6.a0 ? 18.0f : 8.0f), 0);
        ImageView imageView3 = this.f;
        if (i == 0) {
            imageView3.setVisibility(8);
        } else {
            imageView3.setVisibility(0);
            this.f.setImageResource(i);
        }
    }

    public void setSelectorColor(int i) {
        if (this.w != i) {
            this.w = i;
            if (this.K != null) {
                Drawable background = getBackground();
                eg0 eg0Var = this.K;
                if (background == eg0Var) {
                    wtb.F1(eg0Var, i, true);
                    return;
                }
            }
            l();
        }
    }

    public void setSubtext(CharSequence charSequence) {
        if (this.b == null) {
            TextView textView = new TextView(getContext());
            this.b = textView;
            textView.setLines(1);
            this.b.setSingleLine(true);
            this.b.setGravity(3);
            this.b.setEllipsize(TextUtils.TruncateAt.END);
            uub.X(this.b, wtb.Ri, this.P);
            this.b.setVisibility(8);
            this.b.setTextSize(1, 13.0f);
            this.b.setPadding(of6.a0 ? 0 : ol.M(43.0f), 0, of6.a0 ? ol.M(43.0f) : 0, 0);
            addView(this.b, sye.d(-2, -2.0f, (of6.a0 ? 5 : 3) | 16, 0.0f, 10.0f, 0.0f, 0.0f));
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        if ((!isEmpty) != (this.b.getVisibility() == 0)) {
            this.b.setVisibility(isEmpty ? 8 : 0);
            nm nmVar = this.a;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) nmVar.getLayoutParams();
            layoutParams.bottomMargin = isEmpty ? 0 : ol.M(10.0f);
            nmVar.setLayoutParams(layoutParams);
        }
        this.b.setText(charSequence);
    }

    public void setSubtextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            uub.q(textView);
            this.b.setTextColor(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextColor(int i) {
        if (this.n != i) {
            this.n = i;
            this.a.setTextColor(i);
        }
    }

    @Override // otb
    public final void updateColors() {
        n79 n79Var;
        PorterDuff.Mode mode;
        nm nmVar;
        try {
            int i = this.x;
            rtb rtbVar = this.P;
            if (i >= 0 && this.n == this.F && (nmVar = this.a) != null && nmVar.getCurrentTextColor() == this.n) {
                int v0 = wtb.v0(this.x, rtbVar);
                setTextColor(v0);
                this.F = v0;
            }
            if (this.y >= 0 && this.r == this.G && (n79Var = this.c) != null && n79Var.getColorFilter() == this.J) {
                int v02 = wtb.v0(this.y, rtbVar);
                if (v02 != this.r) {
                    this.r = v02;
                    if (!this.I || (mode = this.s) == null) {
                        mode = PorterDuff.Mode.SRC_IN;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, mode);
                    this.J = porterDuffColorFilter;
                    n79Var.setColorFilter(porterDuffColorFilter);
                    ImageView imageView = this.f;
                    if (imageView != null) {
                        imageView.setColorFilter(v02, PorterDuff.Mode.MULTIPLY);
                    }
                }
                this.G = v02;
            }
            int i2 = this.E;
            if (i2 < 0 || this.w != this.H) {
                return;
            }
            int p1 = wtb.p1(this.V, wtb.v0(i2, rtbVar));
            if (p1 != this.w) {
                this.w = p1;
                Drawable background = getBackground();
                if (background == this.K && (background instanceof RippleDrawable)) {
                    ((RippleDrawable) background).setColor(ColorStateList.valueOf(p1));
                }
            }
            this.H = p1;
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public void setIcon(int i) {
        this.U = i;
        this.c.setImageResource(i);
    }

    public a8(rtb rtbVar, Context context, boolean z, boolean z2) {
        this(0, rtbVar, context, z, z2);
    }

    public a8(Context context, boolean z, boolean z2) {
        this(0, null, context, z, z2);
    }
}

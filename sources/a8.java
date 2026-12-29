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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class a8 extends FrameLayout implements rle {
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public PorterDuffColorFilter M;
    public qw9 N;
    public int O;
    public boolean P;
    public boolean Q;
    public int R;
    public final ule S;
    public Runnable T;
    public int U;
    public int V;
    public boolean W;
    public final mn a;
    public ValueAnimator a0;
    public TextView b;
    public boolean b0;
    public final lc9 c;
    public int c0;
    public boolean d;
    public float d0;
    public ki2 e;
    public ImageView f;
    public cg0 h;
    public int n;
    public int r;
    public PorterDuff.Mode s;
    public int w;
    public int x;
    public int y;

    public a8(int i, ule uleVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2 = yle.y8;
        this.x = i2;
        int i3 = yle.z8;
        this.y = i3;
        int i4 = yle.C5;
        this.H = i4;
        this.O = 12;
        this.R = 48;
        this.d0 = 1.0f;
        this.S = uleVar;
        this.P = z;
        this.Q = z2;
        this.n = yle.u0(i2, uleVar);
        this.r = yle.u0(i3, uleVar);
        this.s = PorterDuff.Mode.MULTIPLY;
        int u0 = yle.u0(i4, uleVar);
        this.w = u0;
        this.I = this.n;
        this.J = this.r;
        this.K = u0;
        m();
        setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        lc9 lc9Var = new lc9(context);
        this.c = lc9Var;
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.r, PorterDuff.Mode.SRC_IN);
        this.M = porterDuffColorFilter;
        lc9Var.setColorFilter(porterDuffColorFilter);
        addView(lc9Var, euh.e(-2, 40, (fj6.a0 ? 5 : 3) | 16));
        mn mnVar = new mn(context);
        this.a = mnVar;
        mnVar.setLines(1);
        mnVar.setSingleLine(true);
        mnVar.setGravity(3);
        mnVar.setEllipsize(TextUtils.TruncateAt.END);
        mnVar.setTextColor(this.n);
        mnVar.setTextSize(1, 16.0f);
        addView(mnVar, euh.e(-2, -2, (fj6.a0 ? 5 : 3) | 16));
        this.d = fj6.a0;
        a(i);
    }

    public final void a(int i) {
        if (i > 0) {
            ki2 ki2Var = new ki2(26, this.S, getContext());
            this.e = ki2Var;
            ki2Var.setDrawUnchecked(false);
            this.e.b(-1, -1, yle.y8);
            this.e.setDrawBackgroundAsArc(-1);
            mn mnVar = this.a;
            if (i != 1) {
                addView(this.e, euh.e(26, -1, (fj6.a0 ? 3 : 5) | 16));
                mnVar.setPadding(fj6.a0 ? nm.M(34.0f) : 0, 0, fj6.a0 ? 0 : nm.M(34.0f), 0);
            } else {
                boolean z = fj6.a0;
                this.d = !z;
                addView(this.e, euh.e(26, -1, (z ? 5 : 3) | 16));
                mnVar.setPadding(!fj6.a0 ? nm.M(34.0f) : 0, 0, !fj6.a0 ? 0 : nm.M(34.0f), 0);
            }
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        int i = this.x;
        if (i >= 0) {
            hashSet.add(Integer.valueOf(i));
        }
        int i2 = this.y;
        if (i2 >= 0) {
            hashSet.add(Integer.valueOf(i2));
        }
        int i3 = this.H;
        if (i3 >= 0) {
            hashSet.add(Integer.valueOf(i3));
        }
    }

    public final void b() {
        Runnable runnable = this.T;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c(int i, int i2) {
        ule uleVar = this.S;
        d(yle.u0(i, uleVar), yle.u0(i2, uleVar));
        this.x = i;
        this.y = i2;
        this.I = this.n;
        this.J = this.r;
    }

    public final void d(int i, int i2) {
        setTextColor(i);
        setIconColor(i2);
    }

    public final void e(int i, int i2) {
        if (this.U == i && this.V == i2) {
            return;
        }
        int paddingTop = getPaddingTop() - this.U;
        int paddingBottom = getPaddingBottom() - this.V;
        this.U = i;
        this.V = i2;
        super.setPadding(getPaddingLeft(), paddingTop + i, getPaddingRight(), paddingBottom + i2);
        requestLayout();
    }

    public final void f(final int i, final int i2, final int i3, boolean z) {
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0 ? 1.0f : 0.0f, z ? 1.0f : 0.0f);
        this.a0 = ofFloat;
        this.b0 = z;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: x7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                int i4 = i;
                int i5 = i3;
                int f = so2.f(floatValue, i4, i5);
                a8 a8Var = a8.this;
                a8Var.setTextColor(f);
                a8Var.setIconColor(so2.f(floatValue, i2, i5));
            }
        });
        this.a0.addListener(new z7(this, z, i, i3, i2));
        this.a0.setInterpolator(i63.h);
        this.a0.start();
    }

    public final void g(boolean z) {
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0 ? 1.0f : 0.0f, z ? 1.0f : 0.0f);
        this.a0 = ofFloat;
        this.b0 = z;
        ofFloat.addUpdateListener(new f0(this, (byte) 2));
        this.a0.addListener(new y7((Object) this, z, (byte) 0));
        this.a0.setInterpolator(i63.h);
        this.a0.start();
    }

    public ki2 getCheckView() {
        return this.e;
    }

    public int getIconResId() {
        return this.c0;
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

    public mn getTextView() {
        return this.a;
    }

    public final void h(int i, PorterDuff.Mode mode) {
        if (this.r == i && this.s == mode) {
            return;
        }
        this.r = i;
        this.s = mode;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        this.M = porterDuffColorFilter;
        this.c.setColorFilter(porterDuffColorFilter);
        this.L = true;
    }

    public final void i(float f, int i) {
        this.d0 = f;
        setSelectorColor(yle.q1(f, yle.u0(i, this.S)));
        this.H = i;
        this.K = this.w;
    }

    public final void j(int i, CharSequence charSequence) {
        k(charSequence, i, null);
    }

    public final void k(CharSequence charSequence, int i, Drawable drawable) {
        int M;
        int M2;
        mn mnVar = this.a;
        mnVar.setText(charSequence);
        lc9 lc9Var = this.c;
        if (i == 0 && drawable == null && this.e == null) {
            this.c0 = 0;
            lc9Var.setVisibility(4);
            mnVar.setPadding(0, 0, 0, 0);
            return;
        }
        if (drawable != null) {
            this.c0 = 0;
            lc9Var.setImageDrawable(drawable);
        } else {
            this.c0 = i;
            lc9Var.setImageResource(i);
        }
        lc9Var.setVisibility(0);
        if (this.d) {
            M = this.e != null ? nm.M(43.0f) : 0;
        } else {
            M = nm.M((i == 0 && drawable == null) ? 0.0f : 43.0f);
        }
        if (this.d) {
            M2 = nm.M((i == 0 && drawable == null) ? 0.0f : 43.0f);
        } else {
            M2 = this.e != null ? nm.M(43.0f) : 0;
        }
        mnVar.setPadding(M, 0, M2, 0);
    }

    public final void l(CharSequence charSequence, au5 au5Var, String str, tqb tqbVar, wrb wrbVar) {
        mn mnVar = this.a;
        mnVar.setText(charSequence);
        mnVar.setPadding((this.d && this.e == null) ? 0 : nm.M(43.0f), 0, (this.d || this.e != null) ? nm.M(43.0f) : 0, 0);
        if (this.h == null) {
            cg0 cg0Var = new cg0(getContext());
            this.h = cg0Var;
            cg0Var.setRoundRadius(nm.M(5.0f));
            addView(this.h, euh.e(28, 28, (fj6.a0 ? 5 : 3) | 16));
        }
        this.c.setVisibility(4);
        this.h.m(au5Var, str, tqbVar, wrbVar);
    }

    public void m() {
        qw9 W = yle.W(this.w, this.P ? this.O : 0, this.Q ? this.O : 0);
        this.N = W;
        setBackground(W);
    }

    public final void n(int i, boolean z, boolean z2) {
        if (this.P == z && this.Q == z2 && this.O == i) {
            return;
        }
        this.P = z;
        this.Q = z2;
        this.O = i;
        m();
    }

    public final void o(boolean z, boolean z2) {
        if (this.P == z && this.Q == z2) {
            return;
        }
        this.P = z;
        this.Q = z2;
        m();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(isEnabled());
        ki2 ki2Var = this.e;
        if (ki2Var == null || !ki2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.e.a.q);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.U + this.V;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(this.R) + i3, TLObject.FLAG_30));
        if (!this.W || this.a.getLayout().getLineCount() <= 1) {
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(this.R + 8) + i3, TLObject.FLAG_30));
    }

    public void setAnimatedIcon(int i) {
        this.c0 = 0;
        this.c.f(i, 24, 24, null);
    }

    public void setCheckColor(int i) {
        this.e.b(-1, -1, i);
    }

    public void setChecked(boolean z) {
        ki2 ki2Var = this.e;
        if (ki2Var == null) {
            return;
        }
        ki2Var.a(z, true);
    }

    public void setEmojiCacheType(int i) {
        this.a.setCacheType(i);
    }

    public void setIcon(Drawable drawable) {
        this.c0 = 0;
        this.c.setImageDrawable(drawable);
    }

    public void setIconColor(int i) {
        h(i, PorterDuff.Mode.SRC_IN);
    }

    public void setIconColorImage(int i) {
        cg0 cg0Var = this.h;
        if (cg0Var != null) {
            cg0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setItemHeight(int i) {
        this.R = i;
    }

    public void setMultiline(boolean z) {
        mn mnVar = this.a;
        mnVar.setLines(2);
        if (z) {
            mnVar.setTextSize(1, 14.0f);
        } else {
            this.W = true;
        }
        mnVar.setSingleLine(false);
        mnVar.setGravity(16);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2 + this.U, i3, i4 + this.V);
    }

    public void setRightIcon(int i) {
        if (this.f == null) {
            ImageView imageView = new ImageView(getContext());
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.f.setColorFilter(this.r, PorterDuff.Mode.MULTIPLY);
            if (fj6.a0) {
                this.f.setScaleX(-1.0f);
            }
            addView(this.f, euh.e(24, -1, (fj6.a0 ? 3 : 5) | 16));
        }
        mn mnVar = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mnVar.getLayoutParams();
        boolean z = fj6.a0;
        ImageView imageView2 = this.f;
        if (z) {
            layoutParams.leftMargin = imageView2 != null ? nm.M(32.0f) : 0;
        } else {
            layoutParams.rightMargin = imageView2 != null ? nm.M(32.0f) : 0;
        }
        mnVar.setLayoutParams(layoutParams);
        setPadding(nm.M(fj6.a0 ? 8.0f : 18.0f), 0, nm.M(fj6.a0 ? 18.0f : 8.0f), 0);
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
            if (this.N != null) {
                Drawable background = getBackground();
                qw9 qw9Var = this.N;
                if (background == qw9Var) {
                    yle.G1(qw9Var, i, true);
                    return;
                }
            }
            m();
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
            ane.X(this.b, yle.Ji, this.S);
            this.b.setVisibility(8);
            this.b.setTextSize(1, 13.0f);
            this.b.setPadding(fj6.a0 ? 0 : nm.M(43.0f), 0, fj6.a0 ? nm.M(43.0f) : 0, 0);
            addView(this.b, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 16, 0.0f, 10.0f, 0.0f, 0.0f));
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        if ((!isEmpty) != (this.b.getVisibility() == 0)) {
            this.b.setVisibility(isEmpty ? 8 : 0);
            mn mnVar = this.a;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) mnVar.getLayoutParams();
            layoutParams.bottomMargin = isEmpty ? 0 : nm.M(10.0f);
            mnVar.setLayoutParams(layoutParams);
        }
        this.b.setText(charSequence);
    }

    public void setSubtextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            ane.q(textView);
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

    @Override // rle
    public final void updateColors() {
        lc9 lc9Var;
        PorterDuff.Mode mode;
        mn mnVar;
        try {
            int i = this.x;
            ule uleVar = this.S;
            if (i >= 0 && this.n == this.I && (mnVar = this.a) != null && mnVar.getCurrentTextColor() == this.n) {
                int u0 = yle.u0(this.x, uleVar);
                setTextColor(u0);
                this.I = u0;
            }
            if (this.y >= 0 && this.r == this.J && (lc9Var = this.c) != null && lc9Var.getColorFilter() == this.M) {
                int u02 = yle.u0(this.y, uleVar);
                if (u02 != this.r) {
                    this.r = u02;
                    if (!this.L || (mode = this.s) == null) {
                        mode = PorterDuff.Mode.SRC_IN;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, mode);
                    this.M = porterDuffColorFilter;
                    lc9Var.setColorFilter(porterDuffColorFilter);
                    ImageView imageView = this.f;
                    if (imageView != null) {
                        imageView.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                    }
                }
                this.J = u02;
            }
            int i2 = this.H;
            if (i2 < 0 || this.w != this.K) {
                return;
            }
            int q1 = yle.q1(this.d0, yle.u0(i2, uleVar));
            if (q1 != this.w) {
                this.w = q1;
                Drawable background = getBackground();
                if (background == this.N && (background instanceof RippleDrawable)) {
                    ((RippleDrawable) background).setColor(ColorStateList.valueOf(q1));
                }
            }
            this.K = q1;
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public void setIcon(int i) {
        this.c0 = i;
        this.c.setImageResource(i);
    }

    public a8(ule uleVar, Context context, boolean z, boolean z2) {
        this(0, uleVar, context, z, z2);
    }

    public a8(Context context, boolean z, boolean z2) {
        this(0, null, context, z, z2);
    }
}

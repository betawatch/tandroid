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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class c8 extends FrameLayout implements e8c {
    public int H;
    public int I;
    public int J;
    public int K;
    public boolean L;
    public PorterDuffColorFilter M;
    public l4a N;
    public int O;
    public boolean P;
    public boolean Q;
    public int R;
    public final h8c S;
    public Runnable T;
    public int U;
    public int V;
    public boolean W;
    public final bo a;
    public ValueAnimator a0;
    public TextView b;
    public boolean b0;
    public final yj9 c;
    public int c0;
    public boolean d;
    public float d0;
    public fl2 e;
    public ImageView f;
    public yg0 h;
    public int n;
    public int r;
    public PorterDuff.Mode s;
    public int w;
    public int x;
    public int y;

    public c8(int i, h8c h8cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2 = l8c.y8;
        this.x = i2;
        int i3 = l8c.z8;
        this.y = i3;
        int i4 = l8c.C5;
        this.H = i4;
        this.O = 12;
        this.R = 48;
        this.d0 = 1.0f;
        this.S = h8cVar;
        this.P = z;
        this.Q = z2;
        this.n = l8c.u0(i2, h8cVar);
        this.r = l8c.u0(i3, h8cVar);
        this.s = PorterDuff.Mode.MULTIPLY;
        int u0 = l8c.u0(i4, h8cVar);
        this.w = u0;
        this.I = this.n;
        this.J = this.r;
        this.K = u0;
        m();
        setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        yj9 yj9Var = new yj9(context);
        this.c = yj9Var;
        yj9Var.setScaleType(ImageView.ScaleType.CENTER);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.r, PorterDuff.Mode.SRC_IN);
        this.M = porterDuffColorFilter;
        yj9Var.setColorFilter(porterDuffColorFilter);
        addView(yj9Var, mgf.e(-2, 40, (xo6.a0 ? 5 : 3) | 16));
        bo boVar = new bo(context);
        this.a = boVar;
        boVar.setLines(1);
        boVar.setSingleLine(true);
        boVar.setGravity(3);
        boVar.setEllipsize(TextUtils.TruncateAt.END);
        boVar.setTextColor(this.n);
        boVar.setTextSize(1, 16.0f);
        addView(boVar, mgf.e(-2, -2, (xo6.a0 ? 5 : 3) | 16));
        this.d = xo6.a0;
        a(i);
    }

    public final void a(int i) {
        if (i > 0) {
            fl2 fl2Var = new fl2(26, this.S, getContext());
            this.e = fl2Var;
            fl2Var.setDrawUnchecked(false);
            this.e.b(-1, -1, l8c.y8);
            this.e.setDrawBackgroundAsArc(-1);
            bo boVar = this.a;
            if (i != 1) {
                addView(this.e, mgf.e(26, -1, (xo6.a0 ? 3 : 5) | 16));
                boVar.setPadding(xo6.a0 ? cn.M(34.0f) : 0, 0, xo6.a0 ? 0 : cn.M(34.0f), 0);
            } else {
                boolean z = xo6.a0;
                this.d = !z;
                addView(this.e, mgf.e(26, -1, (z ? 5 : 3) | 16));
                boVar.setPadding(!xo6.a0 ? cn.M(34.0f) : 0, 0, !xo6.a0 ? 0 : cn.M(34.0f), 0);
            }
        }
    }

    @Override // e8c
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
        h8c h8cVar = this.S;
        d(l8c.u0(i, h8cVar), l8c.u0(i2, h8cVar));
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: z7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                int i4 = i;
                int i5 = i3;
                int f = or2.f(floatValue, i4, i5);
                c8 c8Var = c8.this;
                c8Var.setTextColor(f);
                c8Var.setIconColor(or2.f(floatValue, i2, i5));
            }
        });
        this.a0.addListener(new b8(this, z, i, i3, i2));
        this.a0.setInterpolator(m93.h);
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
        this.a0.addListener(new a8((byte) 0, (Object) this, z));
        this.a0.setInterpolator(m93.h);
        this.a0.start();
    }

    public fl2 getCheckView() {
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

    public bo getTextView() {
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
        setSelectorColor(l8c.q1(f, l8c.u0(i, this.S)));
        this.H = i;
        this.K = this.w;
    }

    public final void j(int i, CharSequence charSequence) {
        k(charSequence, i, null);
    }

    public final void k(CharSequence charSequence, int i, Drawable drawable) {
        int M;
        int M2;
        bo boVar = this.a;
        boVar.setText(charSequence);
        yj9 yj9Var = this.c;
        if (i == 0 && drawable == null && this.e == null) {
            this.c0 = 0;
            yj9Var.setVisibility(4);
            boVar.setPadding(0, 0, 0, 0);
            return;
        }
        if (drawable != null) {
            this.c0 = 0;
            yj9Var.setImageDrawable(drawable);
        } else {
            this.c0 = i;
            yj9Var.setImageResource(i);
        }
        yj9Var.setVisibility(0);
        if (this.d) {
            M = this.e != null ? cn.M(43.0f) : 0;
        } else {
            M = cn.M((i == 0 && drawable == null) ? 0.0f : 43.0f);
        }
        if (this.d) {
            M2 = cn.M((i == 0 && drawable == null) ? 0.0f : 43.0f);
        } else {
            M2 = this.e != null ? cn.M(43.0f) : 0;
        }
        boVar.setPadding(M, 0, M2, 0);
    }

    public final void l(CharSequence charSequence, xz5 xz5Var, String str, q0c q0cVar, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        bo boVar = this.a;
        boVar.setText(charSequence);
        boVar.setPadding((this.d && this.e == null) ? 0 : cn.M(43.0f), 0, (this.d || this.e != null) ? cn.M(43.0f) : 0, 0);
        if (this.h == null) {
            yg0 yg0Var = new yg0(getContext());
            this.h = yg0Var;
            yg0Var.setRoundRadius(cn.M(5.0f));
            addView(this.h, mgf.e(28, 28, (xo6.a0 ? 5 : 3) | 16));
        }
        this.c.setVisibility(4);
        this.h.m(xz5Var, str, q0cVar, tL_attachMenuBot);
    }

    public void m() {
        l4a W = l8c.W(this.w, this.P ? this.O : 0, this.Q ? this.O : 0);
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
        fl2 fl2Var = this.e;
        if (fl2Var == null || !fl2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.e.a.q);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.U + this.V;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(this.R) + i3, TLObject.FLAG_30));
        if (!this.W || this.a.getLayout().getLineCount() <= 1) {
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(this.R + 8) + i3, TLObject.FLAG_30));
    }

    public void setAnimatedIcon(int i) {
        this.c0 = 0;
        this.c.f(i, 24, 24, null);
    }

    public void setCheckColor(int i) {
        this.e.b(-1, -1, i);
    }

    public void setChecked(boolean z) {
        fl2 fl2Var = this.e;
        if (fl2Var == null) {
            return;
        }
        fl2Var.a(z, true);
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
        yg0 yg0Var = this.h;
        if (yg0Var != null) {
            yg0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setItemHeight(int i) {
        this.R = i;
    }

    public void setMultiline(boolean z) {
        bo boVar = this.a;
        boVar.setLines(2);
        if (z) {
            boVar.setTextSize(1, 14.0f);
        } else {
            this.W = true;
        }
        boVar.setSingleLine(false);
        boVar.setGravity(16);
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
            if (xo6.a0) {
                this.f.setScaleX(-1.0f);
            }
            addView(this.f, mgf.e(24, -1, (xo6.a0 ? 3 : 5) | 16));
        }
        bo boVar = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) boVar.getLayoutParams();
        boolean z = xo6.a0;
        ImageView imageView2 = this.f;
        if (z) {
            layoutParams.leftMargin = imageView2 != null ? cn.M(32.0f) : 0;
        } else {
            layoutParams.rightMargin = imageView2 != null ? cn.M(32.0f) : 0;
        }
        boVar.setLayoutParams(layoutParams);
        setPadding(cn.M(xo6.a0 ? 8.0f : 18.0f), 0, cn.M(xo6.a0 ? 18.0f : 8.0f), 0);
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
                l4a l4aVar = this.N;
                if (background == l4aVar) {
                    l8c.G1(l4aVar, i, true);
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
            n9c.X(this.b, l8c.Ji, this.S);
            this.b.setVisibility(8);
            this.b.setTextSize(1, 13.0f);
            this.b.setPadding(xo6.a0 ? 0 : cn.M(43.0f), 0, xo6.a0 ? cn.M(43.0f) : 0, 0);
            addView(this.b, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 16, 0.0f, 10.0f, 0.0f, 0.0f));
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        if ((!isEmpty) != (this.b.getVisibility() == 0)) {
            this.b.setVisibility(isEmpty ? 8 : 0);
            bo boVar = this.a;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) boVar.getLayoutParams();
            layoutParams.bottomMargin = isEmpty ? 0 : cn.M(10.0f);
            boVar.setLayoutParams(layoutParams);
        }
        this.b.setText(charSequence);
    }

    public void setSubtextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            n9c.q(textView);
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

    @Override // e8c
    public final void updateColors() {
        yj9 yj9Var;
        PorterDuff.Mode mode;
        bo boVar;
        try {
            int i = this.x;
            h8c h8cVar = this.S;
            if (i >= 0 && this.n == this.I && (boVar = this.a) != null && boVar.getCurrentTextColor() == this.n) {
                int u0 = l8c.u0(this.x, h8cVar);
                setTextColor(u0);
                this.I = u0;
            }
            if (this.y >= 0 && this.r == this.J && (yj9Var = this.c) != null && yj9Var.getColorFilter() == this.M) {
                int u02 = l8c.u0(this.y, h8cVar);
                if (u02 != this.r) {
                    this.r = u02;
                    if (!this.L || (mode = this.s) == null) {
                        mode = PorterDuff.Mode.SRC_IN;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, mode);
                    this.M = porterDuffColorFilter;
                    yj9Var.setColorFilter(porterDuffColorFilter);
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
            int q1 = l8c.q1(this.d0, l8c.u0(i2, h8cVar));
            if (q1 != this.w) {
                this.w = q1;
                Drawable background = getBackground();
                if (background == this.N && (background instanceof RippleDrawable)) {
                    ((RippleDrawable) background).setColor(ColorStateList.valueOf(q1));
                }
            }
            this.K = q1;
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public void setIcon(int i) {
        this.c0 = i;
        this.c.setImageResource(i);
    }

    public c8(h8c h8cVar, Context context, boolean z, boolean z2) {
        this(0, h8cVar, context, z, z2);
    }

    public c8(Context context, boolean z, boolean z2) {
        this(0, null, context, z, z2);
    }
}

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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class c8 extends FrameLayout implements oxb {
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public PorterDuffColorFilter J;
    public tv9 K;
    public int L;
    public boolean M;
    public boolean N;
    public int O;
    public final rxb P;
    public Runnable Q;
    public int R;
    public int S;
    public boolean T;
    public ValueAnimator U;
    public boolean V;
    public int W;
    public final an a;
    public float a0;
    public TextView b;
    public final db9 c;
    public boolean d;
    public yi2 e;
    public ImageView f;
    public mf0 h;
    public int n;
    public int r;
    public PorterDuff.Mode s;
    public int w;
    public int x;
    public int y;

    public c8(int i, rxb rxbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2 = vxb.y8;
        this.x = i2;
        int i3 = vxb.z8;
        this.y = i3;
        int i4 = vxb.C5;
        this.E = i4;
        this.L = 12;
        this.O = 48;
        this.a0 = 1.0f;
        rxb a1 = vxb.a1(rxbVar);
        this.P = a1;
        this.M = z;
        this.N = z2;
        this.n = vxb.u0(i2, a1);
        this.r = vxb.u0(i3, a1);
        this.s = PorterDuff.Mode.MULTIPLY;
        int u0 = vxb.u0(i4, a1);
        this.w = u0;
        this.F = this.n;
        this.G = this.r;
        this.H = u0;
        m();
        setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        db9 db9Var = new db9(context);
        this.c = db9Var;
        db9Var.setScaleType(ImageView.ScaleType.CENTER);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.r, PorterDuff.Mode.SRC_IN);
        this.J = porterDuffColorFilter;
        db9Var.setColorFilter(porterDuffColorFilter);
        addView(db9Var, x2f.e(-2, 40, (fi6.a0 ? 5 : 3) | 16));
        an anVar = new an(context);
        this.a = anVar;
        anVar.setLines(1);
        anVar.setSingleLine(true);
        anVar.setGravity(3);
        anVar.setEllipsize(TextUtils.TruncateAt.END);
        anVar.setTextColor(this.n);
        anVar.setTextSize(1, 16.0f);
        addView(anVar, x2f.e(-2, -2, (fi6.a0 ? 5 : 3) | 16));
        this.d = fi6.a0;
        a(i);
    }

    public final void a(int i) {
        if (i > 0) {
            yi2 yi2Var = new yi2(26, this.P, getContext());
            this.e = yi2Var;
            yi2Var.setDrawUnchecked(false);
            this.e.b(-1, -1, vxb.y8);
            this.e.setDrawBackgroundAsArc(-1);
            an anVar = this.a;
            if (i != 1) {
                addView(this.e, x2f.e(26, -1, (fi6.a0 ? 3 : 5) | 16));
                anVar.setPadding(fi6.a0 ? bm.M(34.0f) : 0, 0, fi6.a0 ? 0 : bm.M(34.0f), 0);
            } else {
                boolean z = fi6.a0;
                this.d = !z;
                addView(this.e, x2f.e(26, -1, (z ? 5 : 3) | 16));
                anVar.setPadding(!fi6.a0 ? bm.M(34.0f) : 0, 0, !fi6.a0 ? 0 : bm.M(34.0f), 0);
            }
        }
    }

    @Override // oxb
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
        rxb rxbVar = this.P;
        d(vxb.u0(i, rxbVar), vxb.u0(i2, rxbVar));
        this.x = i;
        this.y = i2;
        this.F = this.n;
        this.G = this.r;
    }

    public final void d(int i, int i2) {
        setTextColor(i);
        setIconColor(i2);
    }

    public final void e(int i, int i2) {
        if (this.R == i && this.S == i2) {
            return;
        }
        int paddingTop = getPaddingTop() - this.R;
        int paddingBottom = getPaddingBottom() - this.S;
        this.R = i;
        this.S = i2;
        super.setPadding(getPaddingLeft(), paddingTop + i, getPaddingRight(), paddingBottom + i2);
        requestLayout();
    }

    public final void f(final int i, final int i2, final int i3, boolean z) {
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V ? 1.0f : 0.0f, z ? 1.0f : 0.0f);
        this.U = ofFloat;
        this.V = z;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: z7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                int i4 = i;
                int i5 = i3;
                int f = hp2.f(floatValue, i4, i5);
                c8 c8Var = c8.this;
                c8Var.setTextColor(f);
                c8Var.setIconColor(hp2.f(floatValue, i2, i5));
            }
        });
        this.U.addListener(new b8(this, z, i, i3, i2));
        this.U.setInterpolator(f73.h);
        this.U.start();
    }

    public final void g(boolean z) {
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V ? 1.0f : 0.0f, z ? 1.0f : 0.0f);
        this.U = ofFloat;
        this.V = z;
        ofFloat.addUpdateListener(new g0(this, (byte) 2));
        this.U.addListener(new a8((byte) 0, (Object) this, z));
        this.U.setInterpolator(f73.h);
        this.U.start();
    }

    public yi2 getCheckView() {
        return this.e;
    }

    public int getIconResId() {
        return this.W;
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

    public an getTextView() {
        return this.a;
    }

    public final void h(int i, PorterDuff.Mode mode) {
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

    public final void i(float f, int i) {
        this.a0 = f;
        setSelectorColor(vxb.p1(f, vxb.u0(i, this.P)));
        this.E = i;
        this.H = this.w;
    }

    public final void j(int i, CharSequence charSequence) {
        k(charSequence, i, null);
    }

    public final void k(CharSequence charSequence, int i, Drawable drawable) {
        int M;
        int M2;
        an anVar = this.a;
        anVar.setText(charSequence);
        db9 db9Var = this.c;
        if (i == 0 && drawable == null && this.e == null) {
            this.W = 0;
            db9Var.setVisibility(4);
            anVar.setPadding(0, 0, 0, 0);
            return;
        }
        if (drawable != null) {
            this.W = 0;
            db9Var.setImageDrawable(drawable);
        } else {
            this.W = i;
            db9Var.setImageResource(i);
        }
        db9Var.setVisibility(0);
        if (this.d) {
            M = this.e != null ? bm.M(43.0f) : 0;
        } else {
            M = bm.M((i == 0 && drawable == null) ? 0.0f : 43.0f);
        }
        if (this.d) {
            M2 = bm.M((i == 0 && drawable == null) ? 0.0f : 43.0f);
        } else {
            M2 = this.e != null ? bm.M(43.0f) : 0;
        }
        anVar.setPadding(M, 0, M2, 0);
    }

    public final void l(CharSequence charSequence, qt5 qt5Var, String str, aqb aqbVar, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        an anVar = this.a;
        anVar.setText(charSequence);
        anVar.setPadding((this.d && this.e == null) ? 0 : bm.M(43.0f), 0, (this.d || this.e != null) ? bm.M(43.0f) : 0, 0);
        if (this.h == null) {
            mf0 mf0Var = new mf0(getContext());
            this.h = mf0Var;
            mf0Var.setRoundRadius(bm.M(5.0f));
            addView(this.h, x2f.e(28, 28, (fi6.a0 ? 5 : 3) | 16));
        }
        this.c.setVisibility(4);
        this.h.n(qt5Var, str, aqbVar, tL_attachMenuBot);
    }

    public void m() {
        tv9 V = vxb.V(this.w, this.M ? this.L : 0, this.N ? this.L : 0);
        this.K = V;
        setBackground(V);
    }

    public final void n(int i, boolean z, boolean z2) {
        if (this.M == z && this.N == z2 && this.L == i) {
            return;
        }
        this.M = z;
        this.N = z2;
        this.L = i;
        m();
    }

    public final void o(boolean z, boolean z2) {
        if (this.M == z && this.N == z2) {
            return;
        }
        this.M = z;
        this.N = z2;
        m();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(isEnabled());
        yi2 yi2Var = this.e;
        if (yi2Var == null || !yi2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.e.a.q);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.R + this.S;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(this.O) + i3, TLObject.FLAG_30));
        if (!this.T || this.a.getLayout().getLineCount() <= 1) {
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(this.O + 8) + i3, TLObject.FLAG_30));
    }

    public void setAnimatedIcon(int i) {
        this.W = 0;
        this.c.f(i, 24, 24, null);
    }

    public void setCheckColor(int i) {
        this.e.b(-1, -1, i);
    }

    public void setChecked(boolean z) {
        yi2 yi2Var = this.e;
        if (yi2Var == null) {
            return;
        }
        yi2Var.a(z, true);
    }

    public void setEmojiCacheType(int i) {
        this.a.setCacheType(i);
    }

    public void setIcon(Drawable drawable) {
        this.W = 0;
        this.c.setImageDrawable(drawable);
    }

    public void setIconColor(int i) {
        h(i, PorterDuff.Mode.SRC_IN);
    }

    public void setIconColorImage(int i) {
        mf0 mf0Var = this.h;
        if (mf0Var != null) {
            mf0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setItemHeight(int i) {
        this.O = i;
    }

    public void setMultiline(boolean z) {
        an anVar = this.a;
        anVar.setLines(2);
        if (z) {
            anVar.setTextSize(1, 14.0f);
        } else {
            this.T = true;
        }
        anVar.setSingleLine(false);
        anVar.setGravity(16);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2 + this.R, i3, i4 + this.S);
    }

    public void setRightIcon(int i) {
        if (this.f == null) {
            ImageView imageView = new ImageView(getContext());
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.f.setColorFilter(this.r, PorterDuff.Mode.MULTIPLY);
            if (fi6.a0) {
                this.f.setScaleX(-1.0f);
            }
            addView(this.f, x2f.e(24, -1, (fi6.a0 ? 3 : 5) | 16));
        }
        an anVar = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) anVar.getLayoutParams();
        boolean z = fi6.a0;
        ImageView imageView2 = this.f;
        if (z) {
            layoutParams.leftMargin = imageView2 != null ? bm.M(32.0f) : 0;
        } else {
            layoutParams.rightMargin = imageView2 != null ? bm.M(32.0f) : 0;
        }
        anVar.setLayoutParams(layoutParams);
        setPadding(bm.M(fi6.a0 ? 8.0f : 18.0f), 0, bm.M(fi6.a0 ? 18.0f : 8.0f), 0);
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
                tv9 tv9Var = this.K;
                if (background == tv9Var) {
                    vxb.F1(tv9Var, i, true);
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
            xyb.X(this.b, vxb.Ji, this.P);
            this.b.setVisibility(8);
            this.b.setTextSize(1, 13.0f);
            this.b.setPadding(fi6.a0 ? 0 : bm.M(43.0f), 0, fi6.a0 ? bm.M(43.0f) : 0, 0);
            addView(this.b, x2f.d(-2, -2.0f, (fi6.a0 ? 5 : 3) | 16, 0.0f, 10.0f, 0.0f, 0.0f));
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        if ((!isEmpty) != (this.b.getVisibility() == 0)) {
            this.b.setVisibility(isEmpty ? 8 : 0);
            an anVar = this.a;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) anVar.getLayoutParams();
            layoutParams.bottomMargin = isEmpty ? 0 : bm.M(10.0f);
            anVar.setLayoutParams(layoutParams);
        }
        this.b.setText(charSequence);
    }

    public void setSubtextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            xyb.q(textView);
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

    @Override // oxb
    public final void updateColors() {
        db9 db9Var;
        PorterDuff.Mode mode;
        an anVar;
        try {
            int i = this.x;
            rxb rxbVar = this.P;
            if (i >= 0 && this.n == this.F && (anVar = this.a) != null && anVar.getCurrentTextColor() == this.n) {
                int u0 = vxb.u0(this.x, rxbVar);
                setTextColor(u0);
                this.F = u0;
            }
            if (this.y >= 0 && this.r == this.G && (db9Var = this.c) != null && db9Var.getColorFilter() == this.J) {
                int u02 = vxb.u0(this.y, rxbVar);
                if (u02 != this.r) {
                    this.r = u02;
                    if (!this.I || (mode = this.s) == null) {
                        mode = PorterDuff.Mode.SRC_IN;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(u02, mode);
                    this.J = porterDuffColorFilter;
                    db9Var.setColorFilter(porterDuffColorFilter);
                    ImageView imageView = this.f;
                    if (imageView != null) {
                        imageView.setColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                    }
                }
                this.G = u02;
            }
            int i2 = this.E;
            if (i2 < 0 || this.w != this.H) {
                return;
            }
            int p1 = vxb.p1(this.a0, vxb.u0(i2, rxbVar));
            if (p1 != this.w) {
                this.w = p1;
                Drawable background = getBackground();
                if (background == this.K && (background instanceof RippleDrawable)) {
                    ((RippleDrawable) background).setColor(ColorStateList.valueOf(p1));
                }
            }
            this.H = p1;
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public void setIcon(int i) {
        this.W = i;
        this.c.setImageResource(i);
    }

    public c8(rxb rxbVar, Context context, boolean z, boolean z2) {
        this(0, rxbVar, context, z, z2);
    }

    public c8(Context context, boolean z, boolean z2) {
        this(0, null, context, z, z2);
    }
}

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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class a8 extends FrameLayout implements tqb {
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public PorterDuffColorFilter J;
    public hg0 K;
    public byte L;
    public boolean M;
    public boolean N;
    public int O;
    public final wqb P;
    public Runnable Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public int U;
    public float V;
    public final gn a;
    public TextView b;
    public final t49 c;
    public boolean d;
    public vh2 e;
    public ImageView f;
    public df0 h;
    public int n;
    public int r;
    public PorterDuff.Mode s;
    public int w;
    public int x;
    public int y;

    public a8(int i, wqb wqbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2 = brb.E8;
        this.x = i2;
        int i3 = brb.F8;
        this.y = i3;
        int i4 = brb.I5;
        this.E = i4;
        this.L = (byte) 12;
        this.O = 48;
        this.V = 1.0f;
        this.P = wqbVar;
        this.M = z;
        this.N = z2;
        this.n = brb.v0(i2, wqbVar);
        this.r = brb.v0(i3, wqbVar);
        this.s = PorterDuff.Mode.MULTIPLY;
        int v0 = brb.v0(i4, wqbVar);
        this.w = v0;
        this.F = this.n;
        this.G = this.r;
        this.H = v0;
        l();
        setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        t49 t49Var = new t49(context);
        this.c = t49Var;
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.r, PorterDuff.Mode.SRC_IN);
        this.J = porterDuffColorFilter;
        t49Var.setColorFilter(porterDuffColorFilter);
        addView(t49Var, dve.e(-2, 40, (nd6.a0 ? 5 : 3) | 16));
        gn gnVar = new gn(context);
        this.a = gnVar;
        gnVar.setLines(1);
        gnVar.setSingleLine(true);
        gnVar.setGravity(3);
        gnVar.setEllipsize(TextUtils.TruncateAt.END);
        gnVar.setTextColor(this.n);
        gnVar.setTextSize(1, 16.0f);
        addView(gnVar, dve.e(-2, -2, (nd6.a0 ? 5 : 3) | 16));
        this.d = nd6.a0;
        a(i);
    }

    public final void a(int i) {
        if (i > 0) {
            vh2 vh2Var = new vh2(26, this.P, getContext());
            this.e = vh2Var;
            vh2Var.setDrawUnchecked(false);
            this.e.b(-1, -1, brb.E8);
            this.e.setDrawBackgroundAsArc(-1);
            gn gnVar = this.a;
            if (i != 1) {
                addView(this.e, dve.e(26, -1, (nd6.a0 ? 3 : 5) | 16));
                gnVar.setPadding(nd6.a0 ? hm.L(34.0f) : 0, 0, nd6.a0 ? 0 : hm.L(34.0f), 0);
            } else {
                boolean z = nd6.a0;
                this.d = !z;
                addView(this.e, dve.e(26, -1, (z ? 5 : 3) | 16));
                gnVar.setPadding(!nd6.a0 ? hm.L(34.0f) : 0, 0, !nd6.a0 ? 0 : hm.L(34.0f), 0);
            }
        }
    }

    @Override // tqb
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
        wqb wqbVar = this.P;
        d(brb.v0(i, wqbVar), brb.v0(i2, wqbVar));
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
                int f = co2.f(floatValue, i4, i5);
                a8 a8Var = a8.this;
                a8Var.setTextColor(f);
                a8Var.setIconColor(co2.f(floatValue, i2, i5));
            }
        });
        this.S.addListener(new z7(this, z, i, i3, i2));
        this.S.setInterpolator(r53.h);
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
        this.S.setInterpolator(r53.h);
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

    public vh2 getCheckView() {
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

    public gn getTextView() {
        return this.a;
    }

    public final void h(float f, int i) {
        this.V = f;
        setSelectorColor(brb.p1(f, brb.v0(i, this.P)));
        this.E = i;
        this.H = this.w;
    }

    public final void i(int i, CharSequence charSequence) {
        j(charSequence, i, null);
    }

    public final void j(CharSequence charSequence, int i, Drawable drawable) {
        int L;
        int L2;
        gn gnVar = this.a;
        gnVar.setText(charSequence);
        t49 t49Var = this.c;
        if (i == 0 && drawable == null && this.e == null) {
            this.U = 0;
            t49Var.setVisibility(4);
            gnVar.setPadding(0, 0, 0, 0);
            return;
        }
        if (drawable != null) {
            this.U = 0;
            t49Var.setImageDrawable(drawable);
        } else {
            this.U = i;
            t49Var.setImageResource(i);
        }
        t49Var.setVisibility(0);
        if (this.d) {
            L = this.e != null ? hm.L(43.0f) : 0;
        } else {
            L = hm.L((i == 0 && drawable == null) ? 0.0f : 43.0f);
        }
        if (this.d) {
            L2 = hm.L((i == 0 && drawable == null) ? 0.0f : 43.0f);
        } else {
            L2 = this.e != null ? hm.L(43.0f) : 0;
        }
        gnVar.setPadding(L, 0, L2, 0);
    }

    public final void k(CharSequence charSequence, ep5 ep5Var, String str, gjb gjbVar, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        gn gnVar = this.a;
        gnVar.setText(charSequence);
        gnVar.setPadding((this.d && this.e == null) ? 0 : hm.L(43.0f), 0, (this.d || this.e != null) ? hm.L(43.0f) : 0, 0);
        if (this.h == null) {
            df0 df0Var = new df0(getContext());
            this.h = df0Var;
            df0Var.setRoundRadius(hm.L(5.0f));
            addView(this.h, dve.e(28, 28, (nd6.a0 ? 5 : 3) | 16));
        }
        this.c.setVisibility(4);
        this.h.n(ep5Var, str, gjbVar, tL_attachMenuBot);
    }

    public void l() {
        hg0 Y = brb.Y(this.w, this.M ? this.L : (byte) 0, this.N ? this.L : (byte) 0);
        this.K = Y;
        setBackground(Y);
    }

    public final void m(boolean z, boolean z2) {
        if (this.M == z && this.N == z2) {
            return;
        }
        this.M = z;
        this.N = z2;
        l();
    }

    public final void n(boolean z, boolean z2) {
        if (this.M == z && this.N == z2 && this.L == 12) {
            return;
        }
        this.M = z;
        this.N = z2;
        this.L = (byte) 12;
        l();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(isEnabled());
        vh2 vh2Var = this.e;
        if (vh2Var == null || !vh2Var.a.q) {
            return;
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.e.a.q);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(this.O), TLObject.FLAG_30));
        if (!this.R || this.a.getLayout().getLineCount() <= 1) {
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(this.O + 8), TLObject.FLAG_30));
    }

    public void setAnimatedIcon(int i) {
        this.U = 0;
        this.c.f(i, 24, 24, null);
    }

    public void setCheckColor(int i) {
        this.e.b(-1, -1, i);
    }

    public void setChecked(boolean z) {
        vh2 vh2Var = this.e;
        if (vh2Var == null) {
            return;
        }
        vh2Var.a(z, true);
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
        df0 df0Var = this.h;
        if (df0Var != null) {
            df0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setItemHeight(int i) {
        this.O = i;
    }

    public void setMultiline(boolean z) {
        gn gnVar = this.a;
        gnVar.setLines(2);
        if (z) {
            gnVar.setTextSize(1, 14.0f);
        } else {
            this.R = true;
        }
        gnVar.setSingleLine(false);
        gnVar.setGravity(16);
    }

    public void setRightIcon(int i) {
        if (this.f == null) {
            ImageView imageView = new ImageView(getContext());
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.f.setColorFilter(this.r, PorterDuff.Mode.MULTIPLY);
            if (nd6.a0) {
                this.f.setScaleX(-1.0f);
            }
            addView(this.f, dve.e(24, -1, (nd6.a0 ? 3 : 5) | 16));
        }
        gn gnVar = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gnVar.getLayoutParams();
        boolean z = nd6.a0;
        ImageView imageView2 = this.f;
        if (z) {
            layoutParams.leftMargin = imageView2 != null ? hm.L(32.0f) : 0;
        } else {
            layoutParams.rightMargin = imageView2 != null ? hm.L(32.0f) : 0;
        }
        gnVar.setLayoutParams(layoutParams);
        setPadding(hm.L(nd6.a0 ? 8.0f : 18.0f), 0, hm.L(nd6.a0 ? 18.0f : 8.0f), 0);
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
                hg0 hg0Var = this.K;
                if (background == hg0Var) {
                    brb.F1(hg0Var, i, true);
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
            asb.X(this.b, brb.Ri, this.P);
            this.b.setVisibility(8);
            this.b.setTextSize(1, 13.0f);
            this.b.setPadding(nd6.a0 ? 0 : hm.L(43.0f), 0, nd6.a0 ? hm.L(43.0f) : 0, 0);
            addView(this.b, dve.d(-2, -2.0f, (nd6.a0 ? 5 : 3) | 16, 0.0f, 10.0f, 0.0f, 0.0f));
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        if ((!isEmpty) != (this.b.getVisibility() == 0)) {
            this.b.setVisibility(isEmpty ? 8 : 0);
            gn gnVar = this.a;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gnVar.getLayoutParams();
            layoutParams.bottomMargin = isEmpty ? 0 : hm.L(10.0f);
            gnVar.setLayoutParams(layoutParams);
        }
        this.b.setText(charSequence);
    }

    public void setSubtextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            asb.q(textView);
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

    @Override // tqb
    public final void updateColors() {
        t49 t49Var;
        PorterDuff.Mode mode;
        gn gnVar;
        try {
            int i = this.x;
            wqb wqbVar = this.P;
            if (i >= 0 && this.n == this.F && (gnVar = this.a) != null && gnVar.getCurrentTextColor() == this.n) {
                int v0 = brb.v0(this.x, wqbVar);
                setTextColor(v0);
                this.F = v0;
            }
            if (this.y >= 0 && this.r == this.G && (t49Var = this.c) != null && t49Var.getColorFilter() == this.J) {
                int v02 = brb.v0(this.y, wqbVar);
                if (v02 != this.r) {
                    this.r = v02;
                    if (!this.I || (mode = this.s) == null) {
                        mode = PorterDuff.Mode.SRC_IN;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, mode);
                    this.J = porterDuffColorFilter;
                    t49Var.setColorFilter(porterDuffColorFilter);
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
            int p1 = brb.p1(this.V, brb.v0(i2, wqbVar));
            if (p1 != this.w) {
                this.w = p1;
                Drawable background = getBackground();
                if (background == this.K && (background instanceof RippleDrawable)) {
                    ((RippleDrawable) background).setColor(ColorStateList.valueOf(p1));
                }
            }
            this.H = p1;
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public void setIcon(int i) {
        this.U = i;
        this.c.setImageResource(i);
    }

    public a8(wqb wqbVar, Context context, boolean z, boolean z2) {
        this(0, wqbVar, context, z, z2);
    }

    public a8(Context context, boolean z, boolean z2) {
        this(0, null, context, z, z2);
    }
}

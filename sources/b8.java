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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class b8 extends FrameLayout implements evb {
    public int E;
    public int F;
    public int G;
    public int H;
    public boolean I;
    public PorterDuffColorFilter J;
    public fg0 K;
    public int L;
    public boolean M;
    public boolean N;
    public int O;
    public final hvb P;
    public Runnable Q;
    public boolean R;
    public ValueAnimator S;
    public boolean T;
    public int U;
    public float V;
    public final om a;
    public TextView b;
    public final x89 c;
    public boolean d;
    public di2 e;
    public ImageView f;
    public bf0 h;
    public int n;
    public int r;
    public PorterDuff.Mode s;
    public int w;
    public int x;
    public int y;

    public b8(int i, hvb hvbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i2 = lvb.E8;
        this.x = i2;
        int i3 = lvb.F8;
        this.y = i3;
        int i4 = lvb.I5;
        this.E = i4;
        this.L = 12;
        this.O = 48;
        this.V = 1.0f;
        this.P = hvbVar;
        this.M = z;
        this.N = z2;
        this.n = lvb.v0(i2, hvbVar);
        this.r = lvb.v0(i3, hvbVar);
        this.s = PorterDuff.Mode.MULTIPLY;
        int v0 = lvb.v0(i4, hvbVar);
        this.w = v0;
        this.F = this.n;
        this.G = this.r;
        this.H = v0;
        l();
        setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        x89 x89Var = new x89(context);
        this.c = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(this.r, PorterDuff.Mode.SRC_IN);
        this.J = porterDuffColorFilter;
        x89Var.setColorFilter(porterDuffColorFilter);
        addView(x89Var, j0f.e(-2, 40, (ag6.a0 ? 5 : 3) | 16));
        om omVar = new om(context);
        this.a = omVar;
        omVar.setLines(1);
        omVar.setSingleLine(true);
        omVar.setGravity(3);
        omVar.setEllipsize(TextUtils.TruncateAt.END);
        omVar.setTextColor(this.n);
        omVar.setTextSize(1, 16.0f);
        addView(omVar, j0f.e(-2, -2, (ag6.a0 ? 5 : 3) | 16));
        this.d = ag6.a0;
        a(i);
    }

    public final void a(int i) {
        if (i > 0) {
            di2 di2Var = new di2(26, this.P, getContext());
            this.e = di2Var;
            di2Var.setDrawUnchecked(false);
            this.e.b(-1, -1, lvb.E8);
            this.e.setDrawBackgroundAsArc(-1);
            om omVar = this.a;
            if (i != 1) {
                addView(this.e, j0f.e(26, -1, (ag6.a0 ? 3 : 5) | 16));
                omVar.setPadding(ag6.a0 ? pl.M(34.0f) : 0, 0, ag6.a0 ? 0 : pl.M(34.0f), 0);
            } else {
                boolean z = ag6.a0;
                this.d = !z;
                addView(this.e, j0f.e(26, -1, (z ? 5 : 3) | 16));
                omVar.setPadding(!ag6.a0 ? pl.M(34.0f) : 0, 0, !ag6.a0 ? 0 : pl.M(34.0f), 0);
            }
        }
    }

    @Override // evb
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
        hvb hvbVar = this.P;
        d(lvb.v0(i, hvbVar), lvb.v0(i2, hvbVar));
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
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: y7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                int i4 = i;
                int i5 = i3;
                int f = mo2.f(floatValue, i4, i5);
                b8 b8Var = b8.this;
                b8Var.setTextColor(f);
                b8Var.setIconColor(mo2.f(floatValue, i2, i5));
            }
        });
        this.S.addListener(new a8(this, z, i, i3, i2));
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
        this.S.addListener(new z7((byte) 0, (Object) this, z));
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

    public om getTextView() {
        return this.a;
    }

    public final void h(float f, int i) {
        this.V = f;
        setSelectorColor(lvb.p1(f, lvb.v0(i, this.P)));
        this.E = i;
        this.H = this.w;
    }

    public final void i(int i, CharSequence charSequence) {
        j(charSequence, i, null);
    }

    public final void j(CharSequence charSequence, int i, Drawable drawable) {
        int M;
        int M2;
        om omVar = this.a;
        omVar.setText(charSequence);
        x89 x89Var = this.c;
        if (i == 0 && drawable == null && this.e == null) {
            this.U = 0;
            x89Var.setVisibility(4);
            omVar.setPadding(0, 0, 0, 0);
            return;
        }
        if (drawable != null) {
            this.U = 0;
            x89Var.setImageDrawable(drawable);
        } else {
            this.U = i;
            x89Var.setImageResource(i);
        }
        x89Var.setVisibility(0);
        if (this.d) {
            M = this.e != null ? pl.M(43.0f) : 0;
        } else {
            M = pl.M((i == 0 && drawable == null) ? 0.0f : 43.0f);
        }
        if (this.d) {
            M2 = pl.M((i == 0 && drawable == null) ? 0.0f : 43.0f);
        } else {
            M2 = this.e != null ? pl.M(43.0f) : 0;
        }
        omVar.setPadding(M, 0, M2, 0);
    }

    public final void k(CharSequence charSequence, lr5 lr5Var, String str, pnb pnbVar, TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        om omVar = this.a;
        omVar.setText(charSequence);
        omVar.setPadding((this.d && this.e == null) ? 0 : pl.M(43.0f), 0, (this.d || this.e != null) ? pl.M(43.0f) : 0, 0);
        if (this.h == null) {
            bf0 bf0Var = new bf0(getContext());
            this.h = bf0Var;
            bf0Var.setRoundRadius(pl.M(5.0f));
            addView(this.h, j0f.e(28, 28, (ag6.a0 ? 5 : 3) | 16));
        }
        this.c.setVisibility(4);
        this.h.n(lr5Var, str, pnbVar, tL_attachMenuBot);
    }

    public void l() {
        fg0 Y = lvb.Y(this.w, this.M ? this.L : 0, this.N ? this.L : 0);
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(this.O), TLObject.FLAG_30));
        if (!this.R || this.a.getLayout().getLineCount() <= 1) {
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(this.O + 8), TLObject.FLAG_30));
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
        bf0 bf0Var = this.h;
        if (bf0Var != null) {
            bf0Var.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setItemHeight(int i) {
        this.O = i;
    }

    public void setMultiline(boolean z) {
        om omVar = this.a;
        omVar.setLines(2);
        if (z) {
            omVar.setTextSize(1, 14.0f);
        } else {
            this.R = true;
        }
        omVar.setSingleLine(false);
        omVar.setGravity(16);
    }

    public void setRightIcon(int i) {
        if (this.f == null) {
            ImageView imageView = new ImageView(getContext());
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.f.setColorFilter(this.r, PorterDuff.Mode.MULTIPLY);
            if (ag6.a0) {
                this.f.setScaleX(-1.0f);
            }
            addView(this.f, j0f.e(24, -1, (ag6.a0 ? 3 : 5) | 16));
        }
        om omVar = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) omVar.getLayoutParams();
        boolean z = ag6.a0;
        ImageView imageView2 = this.f;
        if (z) {
            layoutParams.leftMargin = imageView2 != null ? pl.M(32.0f) : 0;
        } else {
            layoutParams.rightMargin = imageView2 != null ? pl.M(32.0f) : 0;
        }
        omVar.setLayoutParams(layoutParams);
        setPadding(pl.M(ag6.a0 ? 8.0f : 18.0f), 0, pl.M(ag6.a0 ? 18.0f : 8.0f), 0);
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
                fg0 fg0Var = this.K;
                if (background == fg0Var) {
                    lvb.F1(fg0Var, i, true);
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
            jwb.X(this.b, lvb.Ri, this.P);
            this.b.setVisibility(8);
            this.b.setTextSize(1, 13.0f);
            this.b.setPadding(ag6.a0 ? 0 : pl.M(43.0f), 0, ag6.a0 ? pl.M(43.0f) : 0, 0);
            addView(this.b, j0f.d(-2, -2.0f, (ag6.a0 ? 5 : 3) | 16, 0.0f, 10.0f, 0.0f, 0.0f));
        }
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        if ((!isEmpty) != (this.b.getVisibility() == 0)) {
            this.b.setVisibility(isEmpty ? 8 : 0);
            om omVar = this.a;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) omVar.getLayoutParams();
            layoutParams.bottomMargin = isEmpty ? 0 : pl.M(10.0f);
            omVar.setLayoutParams(layoutParams);
        }
        this.b.setText(charSequence);
    }

    public void setSubtextColor(int i) {
        TextView textView = this.b;
        if (textView != null) {
            jwb.q(textView);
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

    @Override // evb
    public final void updateColors() {
        x89 x89Var;
        PorterDuff.Mode mode;
        om omVar;
        try {
            int i = this.x;
            hvb hvbVar = this.P;
            if (i >= 0 && this.n == this.F && (omVar = this.a) != null && omVar.getCurrentTextColor() == this.n) {
                int v0 = lvb.v0(this.x, hvbVar);
                setTextColor(v0);
                this.F = v0;
            }
            if (this.y >= 0 && this.r == this.G && (x89Var = this.c) != null && x89Var.getColorFilter() == this.J) {
                int v02 = lvb.v0(this.y, hvbVar);
                if (v02 != this.r) {
                    this.r = v02;
                    if (!this.I || (mode = this.s) == null) {
                        mode = PorterDuff.Mode.SRC_IN;
                    }
                    PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(v02, mode);
                    this.J = porterDuffColorFilter;
                    x89Var.setColorFilter(porterDuffColorFilter);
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
            int p1 = lvb.p1(this.V, lvb.v0(i2, hvbVar));
            if (p1 != this.w) {
                this.w = p1;
                Drawable background = getBackground();
                if (background == this.K && (background instanceof RippleDrawable)) {
                    ((RippleDrawable) background).setColor(ColorStateList.valueOf(p1));
                }
            }
            this.H = p1;
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public void setIcon(int i) {
        this.U = i;
        this.c.setImageResource(i);
    }

    public b8(hvb hvbVar, Context context, boolean z, boolean z2) {
        this(0, hvbVar, context, z, z2);
    }

    public b8(Context context, boolean z, boolean z2) {
        this(0, null, context, z, z2);
    }
}

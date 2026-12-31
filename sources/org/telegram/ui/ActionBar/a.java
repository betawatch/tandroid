package org.telegram.ui.ActionBar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class a extends FrameLayout implements ka4, tue, y57 {
    public boolean A0;
    public boolean A1;
    public boolean B0;
    private Path B1;
    public boolean C0;
    public int C1;
    public boolean D0;
    public d6 D1;
    public CharSequence E0;
    public boolean E1;
    public boolean F0;
    public boolean F1;
    public boolean G0;
    public int G1;
    public boolean H;
    public boolean H0;
    public int H1;
    public t6 I;
    public boolean I0;
    public boolean I1;
    public v5 J;
    public c6 J0;
    public float J1;
    public String K;
    public boolean K0;
    public ValueAnimator K1;
    public boolean L;
    public boolean L0;
    public boolean M;
    public View.OnTouchListener M0;
    public boolean N;
    public final wue N0;
    public boolean O;
    public f6 O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public final Paint Q0;
    public boolean R;
    public final Rect R0;
    public int S;
    public final gk4 S0;
    public AnimatorSet T;
    public boolean T0;
    public View[] U;
    public boolean U0;
    public boolean V;
    public boolean V0;
    public bra W;
    public o82 W0;
    public boolean X0;
    public en0 Y0;
    public hn0 Z0;
    public cn0 a;
    public xl4 a0;
    public en0 a1;
    public cn0 b;
    public Paint.FontMetricsInt b0;
    public h45 b1;
    public cn0 c;
    public boolean c0;
    public int c1;
    public final ao5 d;
    public Rect d0;
    public yoa d1;
    public ImageView e;
    public int e0;
    public t7 e1;
    public wf0 f;
    public boolean f0;
    public final RectF f1;
    public CharSequence g0;
    public boolean g1;
    public Drawable h;
    public cn h0;
    public Runnable h1;
    public View.OnClickListener i0;
    public jj9 i1;
    public String j0;
    public AnimatorSet j1;
    public final Object[] k0;
    public int k1;
    public Runnable l0;
    public int l1;
    public boolean m0;
    public boolean m1;
    public final kpa[] n;
    public Runnable n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public int p0;
    public float p1;
    public boolean q0;
    public final la4 q1;
    public kpa r;
    public boolean r0;
    public final zn0 r1;
    public kpa s;
    public float s0;
    public final la4 s1;
    public int t0;
    public final zn0 t1;
    public int u0;
    public int u1;
    public int v0;
    public int v1;
    public View w;
    public int w0;
    public boolean w1;
    public int x;
    public e x0;
    public boolean x1;
    public int y;
    public e6 y0;
    public boolean y1;
    public int z0;
    public boolean z1;

    public a(Context context, wue wueVar) {
        super(context);
        this.d = ao5.a;
        this.n = new kpa[2];
        this.M = true;
        this.O = true;
        this.Q = true;
        this.k0 = new Object[3];
        this.o0 = true;
        this.p0 = ws7.d4;
        this.z0 = 0;
        this.Q0 = new Paint();
        this.R0 = new Rect();
        this.S0 = new gk4(this);
        this.f1 = new RectF();
        this.n1 = -1;
        t43 t43Var = t43.h;
        this.q1 = new la4(0, this, t43Var, 380L);
        this.r1 = new zn0(0, this, t43Var, 380L, false);
        this.s1 = new la4(0, this, t43Var, 320L);
        this.t1 = new zn0(0, this, t43Var, 320L, false);
        this.A1 = true;
        this.C1 = ws7.d4;
        this.I1 = true;
        this.J1 = 1.0f;
        this.N0 = wueVar;
        setOnClickListener(new t5(this, (byte) 0));
    }

    public static View B(a aVar, float f, float f2, View view) {
        for (int childCount = aVar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = aVar.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt != view && f >= childAt.getX() && f <= childAt.getX() + childAt.getWidth() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public static int getCurrentActionBarHeight() {
        if (pm.S1()) {
            return pm.M(58.0f);
        }
        Point point = pm.q;
        return point.x > point.y ? pm.M(48.0f) : pm.M(56.0f);
    }

    public final void A(int i) {
        kpa[] kpaVarArr = this.n;
        if (kpaVarArr[i] != null) {
            return;
        }
        kpa kpaVar = new kpa(getContext());
        kpaVarArr[i] = kpaVar;
        kpaVar.setGravity(this.L0 ? 17 : 19);
        int i2 = this.z0;
        if (i2 != 0) {
            kpaVarArr[i].setTextColor(i2);
        } else {
            bwe.W(kpaVarArr[i], ave.u8, this.N0);
        }
        kpa kpaVar2 = kpaVarArr[i];
        kpaVar2.setEmojiColor(kpaVar2.getTextColor());
        kpaVarArr[i].setTypeface(pm.o());
        kpaVarArr[i].setDrawablePadding(pm.M(4.0f));
        kpaVarArr[i].setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        kpaVarArr[i].setRightDrawableTopPadding(-pm.M(1.0f));
        if (this.K0) {
            this.J0.addView(kpaVarArr[i], 0, g2i.e(-2, -2, 51));
        } else {
            addView(kpaVarArr[i], 0, g2i.e(-2, -2, 51));
        }
    }

    public void C() {
        v5 v5Var = this.J;
        if (v5Var == null || !this.N) {
            return;
        }
        int childCount = v5Var.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = v5Var.getChildAt(i);
            if (childAt instanceof t7) {
                ((t7) childAt).p();
            }
        }
        this.N = false;
        s();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(this.J, (Property<v5, Float>) property, 0.0f));
        if (this.U != null) {
            int i2 = 0;
            while (true) {
                View[] viewArr = this.U;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view != null) {
                    view.setVisibility(0);
                    arrayList.add(ObjectAnimator.ofFloat(this.U[i2], (Property<View, Float>) property, 1.0f));
                }
                i2++;
            }
        }
        boolean z = this.r0;
        kpa[] kpaVarArr = this.n;
        if (!z) {
            kpa kpaVar = kpaVarArr[0];
            if (kpaVar != null) {
                arrayList.add(ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property, 1.0f));
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<kpa, Float>) property, 1.0f));
            }
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(t6Var, (Property<t6, Float>) property, 1.0f));
        }
        int i3 = this.y;
        if (i3 == 0 || this.T0) {
            ws7.e().k(ws7.A4, new Object[0]);
        } else if (en2.h(i3) < 0.699999988079071d) {
            pm.p3((Activity) getContext(), false);
        } else {
            pm.p3((Activity) getContext(), true);
        }
        AnimatorSet animatorSet = this.T;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.T = animatorSet2;
        animatorSet2.playTogether(arrayList);
        if (this.i1 != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new s5(this, b));
            this.T.playTogether(ofFloat);
        }
        this.T.setDuration(200L);
        this.T.addListener(new x5(this, b));
        this.T.start();
        if (!this.r0) {
            kpa kpaVar2 = kpaVarArr[0];
            if (kpaVar2 != null) {
                kpaVar2.setVisibility(0);
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                this.r.setVisibility(0);
            }
        }
        t6 t6Var2 = this.I;
        if (t6Var2 != null) {
            t6Var2.setVisibility(0);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof ze0) {
                ((ze0) drawable).c(true, 0.0f);
            }
            this.e.setBackgroundDrawable(ave.d0(this.t0, 1, -1));
        }
    }

    public final boolean D() {
        return this.J != null && this.N;
    }

    public final boolean E(String str) {
        if (this.J == null || !this.N) {
            return false;
        }
        String str2 = this.K;
        return str2 == null ? str == null : str2.equals(str);
    }

    public boolean F() {
        return false;
    }

    public void G(boolean z) {
        Property property;
        this.r0 = z;
        s();
        AnimatorSet animatorSet = this.j1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.j1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        boolean F = F();
        if (!F) {
            kpa kpaVar = this.n[0];
            if (kpaVar != null) {
                arrayList.add(kpaVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(this.r);
                this.r.setVisibility(z ? 4 : 0);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s0, z ? 1.0f : 0.0f);
        ofFloat.addUpdateListener(new s5(this, (byte) 2));
        this.j1.playTogether(ofFloat);
        int i = 0;
        while (true) {
            int size = arrayList.size();
            property = View.ALPHA;
            if (i >= size) {
                break;
            }
            View view = (View) arrayList.get(i);
            float f = 0.95f;
            if (!z) {
                view.setVisibility(0);
                view.setAlpha(0.0f);
                view.setScaleX(0.95f);
                view.setScaleY(0.95f);
            }
            this.j1.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z ? 0.0f : 1.0f));
            this.j1.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            AnimatorSet animatorSet2 = this.j1;
            if (!z) {
                f = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, f));
            i++;
        }
        wf0 wf0Var = this.f;
        if (wf0Var != null) {
            wf0Var.setVisibility(0);
            this.j1.playTogether(ObjectAnimator.ofFloat(this.f, (Property<wf0, Float>) property, z ? 1.0f : 0.0f));
        }
        this.D0 = true;
        requestLayout();
        this.j1.addListener(new y5(this, arrayList, z, F));
        this.j1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof r57) {
                r57 r57Var = (r57) drawable;
                r57Var.h = true;
                r57Var.a(true, z ? 1.0f : 0.0f);
            }
        }
    }

    public final void H() {
        t6 t6Var = this.I;
        int childCount = t6Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = t6Var.getChildAt(i);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.v()) {
                    t7Var.G();
                }
            }
        }
    }

    public void I(String str) {
        t6 t6Var = this.I;
        if (t6Var != null) {
            boolean z = this.r0;
            boolean z2 = !z;
            int childCount = t6Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t6Var.getChildAt(i);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.v()) {
                        if (!z) {
                            t6Var.b.G(t7Var.U(z2));
                        }
                        t7Var.Q("", false);
                        t7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void J(RecyclerView recyclerView, int i, int i2) {
        this.G1 = i;
        this.H1 = i2;
        this.F1 = pm.S1();
        cf2 cf2Var = new cf2(this, recyclerView, (byte) 19);
        recyclerView.l(new x(cf2Var, (byte) 1));
        if (this.E1) {
            cf2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = recyclerView.canScrollVertically(-1);
        this.I1 = !canScrollVertically;
        this.J1 = !canScrollVertically ? 1.0f : 0.0f;
        o();
    }

    public final void K(int i, boolean z) {
        ImageView imageView;
        if (z) {
            this.u0 = i;
            if (this.N && (imageView = this.e) != null) {
                imageView.setBackgroundDrawable(ave.d0(i, 1, -1));
            }
            v5 v5Var = this.J;
            if (v5Var != null) {
                v5Var.r();
                return;
            }
            return;
        }
        this.t0 = i;
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(ave.d0(i, 1, -1));
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.r();
        }
    }

    public void L(int i, boolean z) {
        if (z) {
            this.w0 = i;
            v5 v5Var = this.J;
            if (v5Var != null) {
                v5Var.s();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ze0) {
                    ((ze0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.v0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof ze0) {
                    ((ze0) drawable2).a(i);
                } else if (drawable2 instanceof r57) {
                    ((r57) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            t6 t6Var = this.I;
            if (t6Var != null) {
                t6Var.s();
            }
        }
        ImageView imageView3 = this.e;
        if (imageView3 == null || !this.g1) {
            return;
        }
        imageView3.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
    }

    public final void M(int i, boolean z) {
        int i2 = 0;
        if (z) {
            v5 v5Var = this.J;
            if (v5Var != null) {
                int childCount = v5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = v5Var.getChildAt(i2);
                    if (childAt instanceof t7) {
                        ((t7) childAt).J(i);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            int childCount2 = t6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = t6Var.getChildAt(i2);
                if (childAt2 instanceof t7) {
                    ((t7) childAt2).J(i);
                }
                i2++;
            }
        }
    }

    public final void N(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (z2) {
            v5 v5Var = this.J;
            if (v5Var != null) {
                int childCount = v5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = v5Var.getChildAt(i2);
                    if (childAt instanceof t7) {
                        ((t7) childAt).P(i, z);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            int childCount2 = t6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = t6Var.getChildAt(i2);
                if (childAt2 instanceof t7) {
                    ((t7) childAt2).P(i, z);
                }
                i2++;
            }
        }
    }

    public final void O(int i, boolean z) {
        if (z) {
            v5 v5Var = this.J;
            if (v5Var != null) {
                v5Var.setPopupItemsSelectorColor(i);
                return;
            }
            return;
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.setPopupItemsSelectorColor(i);
        }
    }

    public final void P(int i, boolean z) {
        t6 t6Var = this.I;
        if (t6Var != null) {
            int childCount = t6Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t6Var.getChildAt(i2);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.v()) {
                        if (z) {
                            t7Var.getSearchField().setHintTextColor(i);
                            return;
                        } else {
                            t7Var.getSearchField().setTextColor(i);
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        invalidate();
    }

    public final void R(CharSequence charSequence, cn cnVar) {
        kpa[] kpaVarArr = this.n;
        if (charSequence != null && kpaVarArr[0] == null) {
            A(0);
        }
        kpa kpaVar = kpaVarArr[0];
        if (kpaVar != null) {
            kpaVar.setVisibility((charSequence == null || this.r0) ? 4 : 0);
            kpa kpaVar2 = kpaVarArr[0];
            this.g0 = charSequence;
            kpaVar2.k(charSequence);
            if (this.G0) {
                cn cnVar2 = this.h0;
                if (qp8.B(cnVar2)) {
                    cnVar2.l(null);
                }
            }
            kpa kpaVar3 = kpaVarArr[0];
            this.h0 = cnVar;
            kpaVar3.i(cnVar);
            if (this.G0) {
                cn cnVar3 = this.h0;
                if (qp8.B(cnVar3)) {
                    cnVar3.l(kpaVarArr[0]);
                }
            }
            kpaVarArr[0].setRightDrawableOnClick(this.i0);
        }
        this.C0 = false;
    }

    public final void S(CharSequence charSequence, boolean z, long j, t43 t43Var) {
        kpa[] kpaVarArr = this.n;
        byte b = 0;
        if (kpaVarArr[0] == null || charSequence == null) {
            setTitle(charSequence);
            return;
        }
        boolean z2 = this.A0 && !TextUtils.isEmpty(this.E0);
        if (z2) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.setAlpha(0.0f);
            }
            qp8.t(this.r.animate(), z ? 0.0f : 1.0f, 220L);
        }
        kpa kpaVar = kpaVarArr[1];
        if (kpaVar != null) {
            if (kpaVar.getParent() != null) {
                ((ViewGroup) kpaVarArr[1].getParent()).removeView(kpaVarArr[1]);
            }
            kpaVarArr[1] = null;
        }
        kpaVarArr[1] = kpaVarArr[0];
        kpaVarArr[0] = null;
        setTitle(charSequence);
        this.C0 = z;
        kpaVarArr[0].setAlpha(0.0f);
        if (!z2) {
            kpa kpaVar2 = kpaVarArr[0];
            int M = pm.M(20.0f);
            if (!z) {
                M = -M;
            }
            kpaVar2.setTranslationY(M);
        }
        ViewPropertyAnimator duration = kpaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
        if (t43Var != null) {
            duration.setInterpolator(t43Var);
        }
        duration.start();
        this.B0 = true;
        ViewPropertyAnimator alpha = kpaVarArr[1].animate().alpha(0.0f);
        if (!z2) {
            int M2 = pm.M(20.0f);
            if (z) {
                M2 = -M2;
            }
            alpha.translationY(M2);
        }
        if (t43Var != null) {
            alpha.setInterpolator(t43Var);
        }
        alpha.setDuration(j).setListener(new z5(this, z2, z, b)).start();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(String str, int i, Runnable runnable) {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        a2b a2bVar;
        int indexOf;
        if (!this.f0 || this.x0.parentLayout == null) {
            return;
        }
        Object[] objArr = this.k0;
        objArr[0] = str;
        byte b = 1;
        objArr[1] = Integer.valueOf(i);
        objArr[2] = runnable;
        if (this.m1) {
            return;
        }
        String str2 = this.j0;
        if (str2 == null) {
            if (str == null) {
                return;
            }
        } else if (str2.equals(str)) {
            return;
        }
        this.j0 = str;
        cn cnVar = null;
        if (this.D1 != null) {
            this.D1.b(i == 2131751728 ? pm.J2(rf6.M0(2131743524, null), true, pm.M(2.6666667f), pm.M(2.0f)) : null, true);
        }
        if (str != null) {
            charSequence = rf6.M0(i, str);
        } else {
            CharSequence charSequence3 = this.g0;
            cnVar = this.h0;
            charSequence = charSequence3;
        }
        gk4 gk4Var = this.S0;
        if (str == null || (indexOf = TextUtils.indexOf(charSequence, "...")) < 0) {
            z = false;
            charSequence2 = charSequence;
        } else {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            gk4Var.a0(valueOf, indexOf);
            z = true;
            charSequence2 = valueOf;
        }
        this.m0 = str != null;
        kpa[] kpaVarArr = this.n;
        if ((charSequence2 == null || kpaVarArr[0] != 0) && getMeasuredWidth() != 0 && ((a2bVar = kpaVarArr[0]) == 0 || a2bVar.getVisibility() == 0)) {
            a2b a2bVar2 = kpaVarArr[0];
            if (a2bVar2 != 0) {
                a2bVar2.animate().cancel();
                a2b a2bVar3 = kpaVarArr[1];
                if (a2bVar3 != 0) {
                    a2bVar3.animate().cancel();
                }
                if (kpaVarArr[1] == 0) {
                    A(1);
                }
                kpaVarArr[1].k(charSequence2);
                kpaVarArr[1].setDrawablePadding(pm.M(4.0f));
                kpaVarArr[1].i(cnVar);
                kpaVarArr[1].setRightDrawableOnClick(this.i0);
                if (qp8.B(cnVar)) {
                    cnVar.l(kpaVarArr[1]);
                }
                if (z) {
                    gk4Var.c(kpaVarArr[1]);
                }
                this.m1 = true;
                float alpha = kpaVarArr[0].getAlpha();
                a2b a2bVar4 = kpaVarArr[1];
                kpaVarArr[1] = kpaVarArr[0];
                kpaVarArr[0] = a2bVar4;
                a2bVar4.setAlpha(0.0f);
                kpaVarArr[0].setTranslationY(-pm.M(20.0f));
                kpaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                ViewPropertyAnimator alpha2 = kpaVarArr[1].animate().alpha(0.0f);
                if (this.r == null) {
                    alpha2.translationY(pm.M(20.0f));
                } else {
                    alpha2.scaleY(0.7f).scaleX(0.7f);
                }
                requestLayout();
                this.D0 = true;
                alpha2.setDuration(220L).setListener(new x5(this, b)).start();
            }
        } else {
            A(0);
            if (this.V) {
                kpaVarArr[0].invalidate();
                invalidate();
            }
            kpaVarArr[0].k(charSequence2);
            kpaVarArr[0].setDrawablePadding(pm.M(4.0f));
            kpaVarArr[0].i(cnVar);
            kpaVarArr[0].setRightDrawableOnClick(this.i0);
            if (qp8.B(cnVar)) {
                cnVar.l(kpaVarArr[0]);
            }
            if (z) {
                gk4Var.c(kpaVarArr[0]);
            } else {
                gk4Var.Q(kpaVarArr[0]);
            }
        }
        if (runnable == null) {
            runnable = this.l0;
        }
        this.n0 = runnable;
    }

    public final void U(en0 en0Var, hn0 hn0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.T0 = true;
        this.V0 = z;
        this.Y0 = en0Var;
        this.Z0 = hn0Var;
        cn0 c = en0Var.c(this, null, false);
        c.q(hn0Var);
        c.r(pm.M(6.0f));
        this.a = c;
        if (z) {
            c.t(pm.M(18.33f), pm.M(23.0f), pm.M(23.0f), pm.M(18.33f));
        } else {
            c.s(pm.M(23.0f));
        }
        cn0 c2 = en0Var.c(this, null, false);
        c2.q(hn0Var);
        qp8.s(c2, pm.M(23.0f), 6.0f);
        this.b = c2;
        cn0 c3 = en0Var.c(this, null, false);
        c3.q(hn0Var);
        qp8.s(c3, pm.M(23.0f), 6.0f);
        this.c = c3;
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.setTranslationX(-pm.M(10.0f));
            this.I.setGlassMode(true);
        }
        v5 v5Var = this.J;
        if (v5Var != null) {
            v5Var.setTranslationX(-pm.M(10.0f));
            this.J.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(pm.M(2.0f));
        }
    }

    public boolean V(View view) {
        if (this.P) {
            kpa[] kpaVarArr = this.n;
            if (view == kpaVarArr[0] || view == kpaVarArr[1] || view == this.r || view == this.I || view == this.e || view == this.s || view == this.J0) {
                return true;
            }
        }
        return false;
    }

    public void W(View[] viewArr, boolean[] zArr) {
        if (this.J == null || this.N) {
            return;
        }
        byte b = 1;
        this.N = true;
        s();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(this.J, (Property<v5, Float>) property, 0.0f, 1.0f));
        byte b2 = 0;
        if (viewArr != null) {
            for (View view : viewArr) {
                if (view != null) {
                    arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 1.0f, 0.0f));
                }
            }
        }
        this.U = viewArr;
        if (this.x == 0) {
            if (!this.r0) {
                kpa kpaVar = this.n[0];
                if (kpaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(kpaVar, (Property<kpa, Float>) property, 0.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<kpa, Float>) property, 0.0f));
                }
            }
            t6 t6Var = this.I;
            if (t6Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(t6Var, (Property<t6, Float>) property, 0.0f));
            }
        }
        int i = this.x;
        if (i == 0) {
            i = this.y;
        }
        if (i == 0 || this.T0) {
            ws7.e().k(ws7.A4, new Object[0]);
        } else if (en2.h(i) < 0.699999988079071d) {
            pm.p3((Activity) getContext(), false);
        } else {
            pm.p3((Activity) getContext(), true);
        }
        AnimatorSet animatorSet = this.T;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.T = animatorSet2;
        animatorSet2.playTogether(arrayList);
        if (this.i1 != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new s5(this, b));
            this.T.playTogether(ofFloat);
        }
        this.T.setDuration(200L);
        this.T.addListener(new w5(this, zArr, b2));
        this.T.start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof ze0) {
                ((ze0) drawable).c(true, 1.0f);
            }
            this.e.setBackgroundDrawable(ave.d0(this.u0, 1, -1));
        }
    }

    public final void X() {
        boolean z = this.G0 && this.H0;
        if (this.I0 != z) {
            this.I0 = z;
            gk4 gk4Var = this.S0;
            if (!z) {
                gk4Var.b = false;
                ((AnimatorSet) gk4Var.e).cancel();
                return;
            }
            gk4Var.b = true;
            AnimatorSet animatorSet = (AnimatorSet) gk4Var.e;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // y57
    public final boolean a() {
        return false;
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.H1));
        hashSet.add(Integer.valueOf(this.G1));
    }

    @Override // y57
    public final void b(yoa yoaVar, t7 t7Var) {
        this.d1 = yoaVar;
        this.e1 = t7Var;
        invalidate();
    }

    @Override // y57
    public final boolean c(t7 t7Var, RectF rectF) {
        int M = pm.M(6.0f);
        if (t7Var.getParent() == this.I && this.c != null && !this.z1 && !this.U0 && this.p1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f = M;
            rectF.inset(f, f);
            return true;
        }
        float M2 = pm.M(46.0f) / 2.0f;
        View view = (View) t7Var.getParent();
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + (view != null ? view.getX() : 0.0f);
        float height = ((getHeight() - this.S) - ((getCurrentActionBarHeight() + r0) / 2.0f)) + M2;
        rectF.set(width - M2, height - M2, width + M2, height + M2);
        return false;
    }

    @Override // y57
    public final boolean d() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i;
        t7 t7Var;
        kpa[] kpaVarArr;
        kpa kpaVar;
        int M = pm.M(6.0f);
        int M2 = pm.M(46.0f);
        float actionModeFactor = getActionModeFactor();
        int i2 = this.w1 ? this.u1 : (int) this.s1.f;
        if (this.x1) {
            i2 = Math.max((int) ((1.0f - this.p1) * this.v1), i2);
        }
        ImageView imageView = this.e;
        boolean z = imageView != null && imageView.getVisibility() == 0;
        int height = ((getHeight() - this.S) - ((getCurrentActionBarHeight() + M2) / 2)) - M;
        int i3 = M << 1;
        int i4 = height + M2 + i3;
        cn0 cn0Var = this.a;
        zn0 zn0Var = this.t1;
        if (cn0Var == null || this.U0 || !this.A1) {
            i = 0;
        } else if (this.L0 && (kpaVar = (kpaVarArr = this.n)[0]) != null && kpaVar.getVisibility() == 0) {
            i = 0;
            int M3 = pm.M(48.0f) + ((int) Math.ceil(kpaVarArr[0].getTextWidth())) + i3;
            int round = Math.round(kpaVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
            this.a.setBounds(round, height, M3 + round, i4);
            if (!this.X0) {
                this.a.draw(canvas);
            }
        } else {
            i = 0;
            int i5 = ((this.w1 || this.x1) ? i2 > 0 ? M : 0 : (int) (M * zn0Var.e)) + i2;
            int i6 = M + M2;
            int max = Math.max(i5, i6);
            o82 o82Var = this.W0;
            zn0 zn0Var2 = this.r1;
            int Y1 = pm.Y1(o82Var == null ? 0.0f : 1.0f - zn0Var2.e, i5, max);
            int Y12 = pm.Y1(this.W0 != null ? 1.0f - zn0Var2.e : 0.0f, z ? i6 : 0, i6);
            int width = getWidth() - Y1;
            int i7 = width - Y12;
            if (this.W0 != null) {
                int Y13 = pm.Y1(Math.max(this.p1, actionModeFactor), Math.min(i7, ((int) this.q1.f) + i3), i7);
                Y12 = ((width + Y12) - Y13) / 2;
                width = Y12 + Y13;
                float M4 = pm.M(3.0f) + ((Y12 - ((ViewGroup.MarginLayoutParams) this.W0.getLayoutParams()).leftMargin) - this.W0.getLeftPadding()) + M;
                this.W0.setTranslationX(M4);
                this.W0.setPivotX((r4.getMeasuredWidth() / 2.0f) - M4);
            }
            this.a.setBounds(Y12, height, width, i4);
            if (!this.X0) {
                this.a.draw(canvas);
            }
        }
        cn0 cn0Var2 = this.b;
        if (cn0Var2 != null && z) {
            cn0Var2.setBounds(i, height, M2 + i3, i4);
            this.b.draw(canvas);
        }
        if (this.c != null && i2 > 0 && !this.U0 && !this.z1 && ((t7Var = this.e1) == null || t7Var.getParent() != this.I || !c(this.e1, this.f1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
            this.c.setAlpha(this.w1 ? ws7.d4 : (int) (zn0Var.e * 255.0f));
            this.c.draw(canvas);
        }
        if (this.P0 && this.y != 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.R0;
            rect.set(0, 0, measuredWidth, measuredHeight);
            int i8 = this.y;
            Paint paint = this.Q0;
            paint.setColor(i8);
            this.O0.b(canvas, getY(), rect, paint);
        }
        this.y1 = true;
        if (!this.o1) {
            super.dispatchDraw(canvas);
            return;
        }
        ImageView imageView2 = this.e;
        if (imageView2 == null || imageView2.getVisibility() != 0) {
            return;
        }
        drawChild(canvas, this.e, getDrawingTime());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.W0 != null && this.T0 && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            float f = x;
            float f2 = y;
            View B = B(this, f, f2, this.W0);
            if (B == null) {
                B = B(this, f, f2, null);
            }
            cn0 cn0Var = this.a;
            boolean z = cn0Var != null && cn0Var.getBounds().contains(x, y);
            if (B != null && B != this.W0) {
                cn0 cn0Var2 = this.b;
                boolean z2 = z | (cn0Var2 != null && cn0Var2.getBounds().contains(x, y));
                cn0 cn0Var3 = this.c;
                z = z2 | (cn0Var3 != null && cn0Var3.getBounds().contains(x, y));
            }
            if (!z) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02f7  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        Drawable z0;
        float f;
        float f2;
        boolean z2;
        wl4 wl4Var;
        t7 t7Var;
        e eVar = this.x0;
        if (eVar != null && eVar.getParentLayout() != null) {
            this.x0.getParentLayout().getClass();
        }
        boolean z3 = true;
        if (this.F0 && view == this.e) {
            return true;
        }
        if (view == this.I && (t7Var = this.e1) != null && t7Var != null && t7Var.getParent() == this.I && c(this.e1, this.f1)) {
            return true;
        }
        boolean V = V(view);
        if (V) {
            canvas.save();
            canvas.clipRect(0.0f, (-getTranslationY()) + (this.M ? getStatusBarInset() : 0), getMeasuredWidth(), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.V && !this.m0 && !rf6.a0) {
            kpa[] kpaVarArr = this.n;
            if ((view == kpaVarArr[0] || view == kpaVarArr[1] || (view == this.J0 && this.K0)) && (z0 = ave.z0()) != null) {
                kpa kpaVar = view == this.J0 ? kpaVarArr[0] : (kpa) view;
                if (kpaVar != null && kpaVar.getVisibility() == 0 && (kpaVar.getText() instanceof String)) {
                    TextPaint textPaint = kpaVar.getTextPaint();
                    textPaint.getFontMetricsInt(this.b0);
                    textPaint.getTextBounds((String) kpaVar.getText(), 0, 1, this.d0);
                    int width = ((this.d0.width() - (z0.getIntrinsicWidth() + ave.B1)) / 2) + kpaVar.getTextStartX() + ave.B1;
                    f = 255.0f;
                    f2 = 1.0f;
                    int textStartY = kpaVar.getTextStartY() + ave.C1 + ((int) Math.ceil((kpaVar.getTextHeight() - this.d0.height()) / 2.0f)) + ((int) ((1.0f - this.J0.getScaleY()) * pm.M(8.0f)));
                    z0.setBounds(width, textStartY - z0.getIntrinsicHeight(), z0.getIntrinsicWidth() + width, textStartY);
                    z0.setAlpha((int) (kpaVar.getAlpha() * this.J0.getAlpha() * 255.0f));
                    z0.draw(canvas);
                    if (this.m1) {
                        view.invalidate();
                        invalidate();
                    }
                } else {
                    f = 255.0f;
                    f2 = 1.0f;
                }
                if (ave.E1) {
                    if (this.W == null) {
                        this.W = new bra(0);
                    }
                } else if (!this.c0 && this.W != null) {
                    this.W = null;
                }
                bra braVar = this.W;
                if (braVar != null) {
                    braVar.b(canvas, this);
                } else {
                    xl4 xl4Var = this.a0;
                    if (xl4Var != null) {
                        ArrayList arrayList = (ArrayList) xl4Var.d;
                        ArrayList arrayList2 = (ArrayList) xl4Var.c;
                        if (canvas != null) {
                            int size = arrayList2.size();
                            for (int i = 0; i < size; i++) {
                                wl4 wl4Var2 = (wl4) arrayList2.get(i);
                                Paint paint = (Paint) wl4Var2.k.b;
                                paint.setColor(wl4Var2.j);
                                paint.setStrokeWidth(pm.M(1.5f) * wl4Var2.i);
                                paint.setAlpha((int) (wl4Var2.f * f));
                                canvas.drawPoint(wl4Var2.a, wl4Var2.b, paint);
                            }
                            SecureRandom secureRandom = Utilities.b;
                            if (secureRandom.nextBoolean() && arrayList2.size() + 8 < 150) {
                                int i2 = pm.m;
                                float nextFloat = secureRandom.nextFloat() * getMeasuredWidth();
                                float f3 = 20.0f;
                                float nextFloat2 = (secureRandom.nextFloat() * zo6.A(20.0f, getMeasuredHeight(), i2)) + i2;
                                int nextInt = secureRandom.nextInt(4);
                                int i3 = nextInt != 0 ? nextInt != 1 ? nextInt != 2 ? nextInt != 3 ? -5752 : -15088582 : -207021 : -843755 : -13357350;
                                int i4 = 0;
                                while (i4 < 8) {
                                    SecureRandom secureRandom2 = Utilities.b;
                                    float f4 = f3;
                                    boolean z4 = drawChild;
                                    double nextInt2 = (secureRandom2.nextInt(ws7.s4) - 225) * 0.017453292519943295d;
                                    boolean z5 = z3;
                                    int i5 = i3;
                                    float cos = (float) Math.cos(nextInt2);
                                    float sin = (float) Math.sin(nextInt2);
                                    if (arrayList.isEmpty()) {
                                        wl4Var = new wl4(xl4Var);
                                    } else {
                                        wl4Var = (wl4) arrayList.get(0);
                                        arrayList.remove(0);
                                    }
                                    wl4Var.a = nextFloat;
                                    wl4Var.b = nextFloat2;
                                    wl4Var.c = cos * 1.5f;
                                    wl4Var.d = sin;
                                    i3 = i5;
                                    wl4Var.j = i3;
                                    float f5 = f2;
                                    wl4Var.f = f5;
                                    wl4Var.h = 0.0f;
                                    wl4Var.i = Math.max(f5, secureRandom2.nextFloat() * 1.5f);
                                    wl4Var.g = secureRandom2.nextInt(1000) + 1000;
                                    wl4Var.e = (secureRandom2.nextFloat() * 4.0f) + f4;
                                    arrayList2.add(wl4Var);
                                    i4++;
                                    drawChild = z4;
                                    z3 = z5;
                                    f3 = f4;
                                    f2 = 1.0f;
                                }
                            }
                            boolean z6 = z3;
                            z = drawChild;
                            long currentTimeMillis = System.currentTimeMillis();
                            long min = Math.min(17L, currentTimeMillis - xl4Var.a);
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                wl4 wl4Var3 = (wl4) arrayList2.get(i6);
                                float f6 = wl4Var3.h;
                                float f7 = wl4Var3.g;
                                if (f6 >= f7) {
                                    if (arrayList.size() < 40) {
                                        arrayList.add(wl4Var3);
                                    }
                                    arrayList2.remove(i6);
                                    i6--;
                                    size2--;
                                    z2 = z6;
                                } else {
                                    z2 = z6;
                                    wl4Var3.f = 1.0f - pm.F.getInterpolation(f6 / f7);
                                    float f8 = wl4Var3.a;
                                    float f9 = wl4Var3.c;
                                    float f10 = wl4Var3.e;
                                    float f11 = min;
                                    wl4Var3.a = zo6.e(f9 * f10, f11, 500.0f, f8);
                                    float f12 = wl4Var3.b;
                                    float f13 = wl4Var3.d;
                                    wl4Var3.b = (((f10 * f13) * f11) / 500.0f) + f12;
                                    wl4Var3.d = (f11 / 100.0f) + f13;
                                    wl4Var3.h += f11;
                                }
                                i6++;
                                z6 = z2;
                            }
                            xl4Var.a = currentTimeMillis;
                            invalidate();
                            if (V) {
                                canvas.restore();
                            }
                            return z;
                        }
                    }
                }
            }
        }
        z = drawChild;
        if (V) {
        }
        return z;
    }

    public final boolean e(String str) {
        if (this.J == null) {
            return false;
        }
        String str2 = this.K;
        return str2 == null ? str == null : str2.equals(str);
    }

    @Override // y57
    public final boolean f() {
        return true;
    }

    @Override // y57
    public final boolean g(t7 t7Var) {
        return false;
    }

    public e6 getActionBarMenuOnItemClick() {
        return this.y0;
    }

    public t6 getActionMode() {
        return this.J;
    }

    public float getActionModeFactor() {
        v5 v5Var = this.J;
        if (v5Var != null) {
            return v5Var.getAlpha();
        }
        return 0.0f;
    }

    public FrameLayout getAdditionalSubTitleOverlayContainer() {
        return this.D1;
    }

    public kpa getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public ao5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override // y57
    public int getButtonsGlassBackgroundColor() {
        hn0 hn0Var = this.Z0;
        if (hn0Var != null) {
            return hn0Var.a(hn0Var.e);
        }
        return 0;
    }

    @Override // y57
    public um0 getButtonsGlassColorProvider() {
        return this.Z0;
    }

    public boolean getCastShadows() {
        return this.o0;
    }

    public int getExtraHeight() {
        return this.S;
    }

    public int getMeasuredHeightNoExtra() {
        return getMeasuredHeight() - this.S;
    }

    @Override // y57
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // y57
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // y57
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // y57
    public um0 getMenuGlassColorProvider() {
        return this.Z0;
    }

    @Override // y57
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // y57
    public View getMenuLiftedView() {
        return null;
    }

    @Override // y57
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override // y57
    public wue getMenuResourcesProvider() {
        return this.N0;
    }

    @Override // y57
    public int getMenuRise() {
        return this.c1;
    }

    @Override // y57
    public int getMenuShiftX() {
        return 0;
    }

    @Override // y57
    public int getMenuShiftY() {
        return 0;
    }

    @Override // y57
    public View getMenuView() {
        return this.I;
    }

    public boolean getOccupyStatusBar() {
        return this.M;
    }

    @Override // y57
    public yoa getOpenMenuOverlay() {
        return this.d1;
    }

    public wf0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.p0;
    }

    public int getStatusBarInset() {
        int i = this.n1;
        return i >= 0 ? i : pm.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r == null || (charSequence = this.E0) == null) {
            return null;
        }
        return charSequence.toString();
    }

    public int getSubtitleColorInternal() {
        kpa kpaVar = this.r;
        if (kpaVar != null) {
            return kpaVar.getTextColor();
        }
        return 0;
    }

    public kpa getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        kpa kpaVar = this.n[0];
        if (kpaVar == null) {
            return null;
        }
        return kpaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.z0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        kpa kpaVar = this.n[0];
        if (kpaVar != null) {
            return kpaVar.getPaint().getFontMetricsInt();
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(pm.M((pm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        return textPaint.getFontMetricsInt();
    }

    public kpa getTitleTextView() {
        return this.n[0];
    }

    public kpa getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.J0;
    }

    @Override // y57
    public final boolean h() {
        return true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // y57
    public final boolean i() {
        return false;
    }

    @Override // y57
    public final /* synthetic */ float j(RectF rectF) {
        zo6.b(this, rectF);
        return 0.0f;
    }

    @Override // y57
    public final boolean k() {
        return false;
    }

    @Override // y57
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // y57
    public final cn0 m(yoa yoaVar) {
        en0 en0Var = this.a1;
        if (en0Var == null) {
            en0Var = this.Y0;
        }
        if (en0Var == null) {
            return null;
        }
        cn0 c = en0Var.c(yoaVar, null, false);
        c.q(this.Z0);
        qp8.s(c, pm.M(23.0f), 6.0f);
        return c;
    }

    @Override // y57
    public final boolean n() {
        return false;
    }

    public final void o() {
        if (this.E1) {
            float f = this.F1 ? 1.0f : this.J1;
            int i = this.H1;
            wue wueVar = this.N0;
            int u0 = i == -1 ? 0 : ave.u0(i, wueVar);
            int i2 = this.G1;
            int u02 = i2 == -1 ? 0 : ave.u0(i2, wueVar);
            if (u02 == 0) {
                u02 = en2.p(u0, 0);
            }
            if (u0 == 0) {
                u0 = en2.p(u02, 0);
            }
            setBackgroundColor(en2.f(f, u0, u02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.P0) {
                invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.G0 = true;
        X();
        if (this.N) {
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i == 0 || this.T0) {
                ws7.e().k(ws7.A4, new Object[0]);
            } else if (en2.h(i) < 0.699999988079071d) {
                pm.p3((Activity) getContext(), false);
            } else {
                pm.p3((Activity) getContext(), true);
            }
        }
        cn cnVar = this.h0;
        if (qp8.B(cnVar)) {
            cnVar.l(this.n[0]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.G0 = false;
        X();
        if (this.N) {
            int i = this.y;
            if (i == 0 || this.x == 0 || this.T0) {
                ws7.e().k(ws7.A4, new Object[0]);
            } else if (en2.h(i) < 0.699999988079071d) {
                pm.p3((Activity) getContext(), false);
            } else {
                pm.p3((Activity) getContext(), true);
            }
        }
        cn cnVar = this.h0;
        if (qp8.B(cnVar)) {
            cnVar.l(null);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.V && !this.m0 && !rf6.a0 && motionEvent.getAction() == 0 && (z0 = ave.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.c0 = true;
            bra braVar = this.W;
            kpa[] kpaVarArr = this.n;
            if (braVar == null) {
                this.a0 = null;
                this.W = new bra(0);
                kpaVarArr[0].invalidate();
                invalidate();
            } else {
                this.W = null;
                xl4 xl4Var = new xl4();
                xl4Var.c = new ArrayList();
                xl4Var.d = new ArrayList();
                Paint paint = new Paint(1);
                xl4Var.b = paint;
                paint.setStrokeWidth(pm.M(1.5f));
                paint.setColor(ave.v0(null, ave.u8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) xl4Var.d).add(new wl4(xl4Var));
                }
                this.a0 = xl4Var;
                kpaVarArr[0].invalidate();
                invalidate();
            }
        }
        View.OnTouchListener onTouchListener = this.M0;
        return (onTouchListener != null && onTouchListener.onTouch(this, motionEvent)) || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cf, code lost:
    
        if (r13.A0 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
    
        if (r13.B0 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d5, code lost:
    
        r4 = (getCurrentActionBarHeight() - r6[r3].getTextHeight()) / 2;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c8  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        kpa[] kpaVarArr;
        int measuredWidth;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int currentActionBarHeight;
        int statusBarInset = this.M ? getStatusBarInset() : 0;
        if (this.l1 != getMeasuredWidth()) {
            this.l1 = getMeasuredWidth();
            q(this.q1.h);
        }
        ImageView imageView = this.e;
        if (imageView == null || imageView.getVisibility() == 8) {
            M = pm.M(this.T0 ? 24.0f : pm.S1() ? 26.0f : 18.0f);
        } else {
            ImageView imageView2 = this.e;
            imageView2.layout(0, statusBarInset, imageView2.getMeasuredWidth(), this.e.getMeasuredHeight() + statusBarInset);
            M = pm.M(this.T0 ? 76.0f : pm.S1() ? 80.0f : 72.0f);
        }
        int i10 = M + this.k1;
        t6 t6Var = this.I;
        if (t6Var != null && t6Var.getVisibility() != 8) {
            int M2 = this.I.o() ? pm.M(this.q0 ? 0.0f : pm.S1() ? 74.0f : 66.0f) : getMeasuredWidth() - this.I.getMeasuredWidth();
            t6 t6Var2 = this.I;
            t6Var2.layout(M2, statusBarInset, t6Var2.getMeasuredWidth() + M2, this.I.getMeasuredHeight() + statusBarInset);
        }
        int i11 = 0;
        while (true) {
            kpaVarArr = this.n;
            if (i11 >= 2) {
                break;
            }
            kpa kpaVar = kpaVarArr[i11];
            if (kpaVar != null && kpaVar.getVisibility() != 8) {
                if (this.C0) {
                    kpa kpaVar2 = this.r;
                    currentActionBarHeight = (kpaVar2 != null || kpaVar2.getVisibility() == 8) ? (getCurrentActionBarHeight() - kpaVarArr[i11].getTextHeight()) / 2 : pm.M((pm.S1() || getResources().getConfiguration().orientation != 2) ? 3.0f : 2.0f) + pm.M(2.0f) + (((getCurrentActionBarHeight() / 2) - kpaVarArr[i11].getTextHeight()) / 2);
                } else {
                    kpa kpaVar22 = this.r;
                    if (kpaVar22 != null) {
                    }
                }
                int measuredWidth2 = this.L0 ? (getMeasuredWidth() - kpaVarArr[i11].getMeasuredWidth()) / 2 : i10;
                kpa kpaVar3 = kpaVarArr[i11];
                int i12 = currentActionBarHeight + statusBarInset;
                kpaVar3.layout(measuredWidth2, i12 - kpaVar3.getPaddingTop(), kpaVarArr[i11].getMeasuredWidth() + measuredWidth2, kpaVarArr[i11].getPaddingBottom() + ((kpaVarArr[i11].getTextHeight() + i12) - kpaVarArr[i11].getPaddingTop()));
            }
            i11++;
        }
        if (this.D1 != null) {
            int currentActionBarHeight2 = ((((getCurrentActionBarHeight() / 2) - this.D1.getMeasuredHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - pm.M(2.0f);
            d6 d6Var = this.D1;
            int i13 = currentActionBarHeight2 + statusBarInset;
            d6Var.layout(i10, i13, d6Var.getMeasuredWidth() + i10, this.D1.getMeasuredHeight() + i13);
        }
        kpa kpaVar4 = this.r;
        if (kpaVar4 != null && kpaVar4.getVisibility() != 8) {
            int currentActionBarHeight3 = ((((getCurrentActionBarHeight() / 2) - this.r.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - pm.M(2.0f);
            int measuredWidth3 = this.L0 ? (getMeasuredWidth() - this.r.getMeasuredWidth()) / 2 : i10;
            kpa kpaVar5 = this.r;
            int i14 = currentActionBarHeight3 + statusBarInset;
            kpaVar5.layout(measuredWidth3, i14, kpaVar5.getMeasuredWidth() + measuredWidth3, this.r.getTextHeight() + i14);
        }
        kpa kpaVar6 = this.s;
        if (kpaVar6 != null && kpaVar6.getVisibility() != 8) {
            int currentActionBarHeight4 = (((getCurrentActionBarHeight() / 2) - this.s.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2);
            if (!pm.S1()) {
                int i15 = getResources().getConfiguration().orientation;
            }
            int M3 = currentActionBarHeight4 - pm.M(1.0f);
            kpa kpaVar7 = this.s;
            int i16 = M3 + statusBarInset;
            kpaVar7.layout(i10, i16, kpaVar7.getMeasuredWidth() + i10, this.s.getTextHeight() + i16);
        }
        wf0 wf0Var = this.f;
        if (wf0Var != null) {
            wf0Var.layout(pm.M(64.0f), ((getCurrentActionBarHeight() - this.f.getMeasuredHeight()) / 2) + statusBarInset, this.f.getMeasuredWidth() + pm.M(64.0f), ((this.f.getMeasuredHeight() + getCurrentActionBarHeight()) / 2) + statusBarInset);
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && childAt != kpaVarArr[0] && childAt != kpaVarArr[1] && childAt != this.D1 && childAt != this.r && childAt != this.I && childAt != this.e && childAt != this.s && childAt != this.f) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth4 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i18 = layoutParams.gravity;
                if (i18 == -1) {
                    i18 = 51;
                }
                int i19 = i18 & ws7.w1;
                int i20 = i18 & 7;
                if (i20 == 1) {
                    measuredWidth = ((getMeasuredWidth() - measuredWidth4) / 2) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i20 != 5) {
                    i6 = layoutParams.leftMargin;
                    if (i19 != 16) {
                        i7 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i8 = layoutParams.bottomMargin;
                    } else if (i19 != 80) {
                        i9 = layoutParams.topMargin;
                        childAt.layout(i6, i9, measuredWidth4 + i6, measuredHeight + i9);
                    } else {
                        i7 = (i4 - i2) - measuredHeight;
                        i8 = layoutParams.bottomMargin;
                    }
                    i9 = i7 - i8;
                    childAt.layout(i6, i9, measuredWidth4 + i6, measuredHeight + i9);
                } else {
                    measuredWidth = getMeasuredWidth() - measuredWidth4;
                    i5 = layoutParams.rightMargin;
                }
                i6 = measuredWidth - i5;
                if (i19 != 16) {
                }
                i9 = i7 - i8;
                childAt.layout(i6, i9, measuredWidth4 + i6, measuredHeight + i9);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02d4  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int M;
        kpa[] kpaVarArr;
        kpa kpaVar;
        int i3;
        kpa kpaVar2;
        kpa kpaVar3;
        kpa kpaVar4;
        d6 d6Var;
        kpa kpaVar5;
        int makeMeasureSpec;
        a aVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int currentActionBarHeight = getCurrentActionBarHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(currentActionBarHeight, TLObject.FLAG_30);
        int i4 = 1;
        aVar.L = true;
        View view = aVar.w;
        if (view != null) {
            ((FrameLayout.LayoutParams) view.getLayoutParams()).height = aVar.getStatusBarInset();
        }
        v5 v5Var = aVar.J;
        if (v5Var != null) {
            v5Var.setPadding(0, aVar.M ? aVar.getStatusBarInset() : 0, 0, 0);
        }
        aVar.L = false;
        aVar.setMeasuredDimension(size, currentActionBarHeight + (aVar.M ? aVar.getStatusBarInset() : 0) + aVar.S);
        ImageView imageView = aVar.e;
        if (imageView == null || imageView.getVisibility() == 8) {
            M = pm.M(pm.S1() ? 26.0f : 18.0f);
        } else {
            aVar.e.measure(View.MeasureSpec.makeMeasureSpec(pm.M(54.0f), TLObject.FLAG_30), makeMeasureSpec2);
            M = pm.M(pm.S1() ? 80.0f : 72.0f);
        }
        t6 t6Var = aVar.I;
        if (t6Var != null && t6Var.getVisibility() != 8) {
            float f = 66.0f;
            if (aVar.I.o() && !aVar.r0) {
                aVar.I.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), makeMeasureSpec2);
                int j = aVar.I.j();
                if (aVar.q0) {
                    f = 0.0f;
                } else if (pm.S1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(aVar.I.j() + (size - pm.M(f)), TLObject.FLAG_30);
                if (!aVar.H) {
                    aVar.I.q(-j);
                }
            } else if (aVar.r0) {
                if (aVar.q0) {
                    f = 0.0f;
                } else if (pm.S1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = qp8.g(f, size, TLObject.FLAG_30);
                if (!aVar.H) {
                    aVar.I.q(0.0f);
                }
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31);
                if (!aVar.H) {
                    aVar.I.q(0.0f);
                }
            }
            aVar.I.measure(makeMeasureSpec, makeMeasureSpec2);
        }
        int i5 = 0;
        while (true) {
            kpaVarArr = aVar.n;
            if (i5 >= 2) {
                break;
            }
            kpa kpaVar6 = kpaVarArr[0];
            if ((kpaVar6 == null || kpaVar6.getVisibility() == 8) && ((kpaVar = aVar.r) == null || kpaVar.getVisibility() == 8)) {
                i3 = i4;
            } else {
                t6 t6Var2 = aVar.I;
                int measuredWidth = t6Var2 != null ? t6Var2.getMeasuredWidth() : 0;
                int max = Math.max(aVar.L0 ? size - (Math.max(M, (pm.M(16.0f) + measuredWidth) + aVar.e0) << i4) : zo6.A(16.0f, size - measuredWidth, M) - aVar.e0, 0);
                int i6 = 20;
                if (!aVar.C0 ? i5 == i4 : i5 == 0) {
                    if (aVar.A0 && aVar.B0) {
                        kpa kpaVar7 = kpaVarArr[i5];
                        i3 = i4;
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!pm.S1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        kpaVar7.setTextSize(i6);
                        kpaVar3 = kpaVarArr[i5];
                        if (kpaVar3 != null && kpaVar3.getVisibility() != 8) {
                            kpaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(kpaVarArr[i5].getPaddingBottom() + kpaVarArr[i5].getPaddingTop() + pm.M(24.0f), TLObject.FLAG_31));
                            if (aVar.D0) {
                                kpaVarArr[i5].setPivotX(0.0f);
                                kpaVarArr[i5].setPivotY(0.0f);
                            } else {
                                CharSequence text = kpaVarArr[i5].getText();
                                kpa kpaVar8 = kpaVarArr[i5];
                                kpaVar8.setPivotX(kpaVar8.getTextPaint().measureText(text, 0, text.length()) / 2.0f);
                                kpaVarArr[i5].setPivotY(pm.M(24.0f) >> 1);
                            }
                        }
                        kpaVar4 = aVar.r;
                        if (kpaVar4 != null && kpaVar4.getVisibility() != 8) {
                            aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_31));
                        }
                        d6Var = aVar.D1;
                        if (d6Var != null) {
                            d6Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                        }
                        kpaVar5 = aVar.s;
                        if (kpaVar5 != null && kpaVar5.getVisibility() != 8) {
                            aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_31));
                        }
                    }
                }
                i3 = i4;
                kpa kpaVar9 = kpaVarArr[0];
                if (kpaVar9 == null || kpaVar9.getVisibility() == 8 || (kpaVar2 = aVar.r) == null || kpaVar2.getVisibility() == 8) {
                    kpa kpaVar10 = kpaVarArr[i5];
                    if (kpaVar10 != null && kpaVar10.getVisibility() != 8) {
                        kpa kpaVar11 = kpaVarArr[i5];
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!pm.S1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        kpaVar11.setTextSize(i6);
                    }
                    kpa kpaVar12 = aVar.r;
                    if (kpaVar12 != null && kpaVar12.getVisibility() != 8) {
                        aVar.r.setTextSize((pm.S1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                    kpa kpaVar13 = aVar.s;
                    if (kpaVar13 != null) {
                        kpaVar13.setTextSize((pm.S1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                } else {
                    kpa kpaVar14 = kpaVarArr[i5];
                    if (kpaVar14 != null) {
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!pm.S1()) {
                            i6 = 18;
                        }
                        kpaVar14.setTextSize(i6);
                    }
                    aVar.r.setTextSize(pm.S1() ? 16 : 14);
                    kpa kpaVar15 = aVar.s;
                    if (kpaVar15 != null) {
                        kpaVar15.setTextSize(pm.S1() ? 16 : 14);
                    }
                }
                kpaVar3 = kpaVarArr[i5];
                if (kpaVar3 != null) {
                    kpaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(kpaVarArr[i5].getPaddingBottom() + kpaVarArr[i5].getPaddingTop() + pm.M(24.0f), TLObject.FLAG_31));
                    if (aVar.D0) {
                    }
                }
                kpaVar4 = aVar.r;
                if (kpaVar4 != null) {
                    aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_31));
                }
                d6Var = aVar.D1;
                if (d6Var != null) {
                }
                kpaVar5 = aVar.s;
                if (kpaVar5 != null) {
                    aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_31));
                }
            }
            i5++;
            i4 = i3;
        }
        int i7 = i4;
        wf0 wf0Var = aVar.f;
        if (wf0Var != null) {
            wf0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(42.0f), TLObject.FLAG_30));
        }
        int childCount = aVar.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = aVar.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != kpaVarArr[0] && childAt != kpaVarArr[i7] && childAt != aVar.D1 && childAt != aVar.r && childAt != aVar.I && childAt != aVar.e && childAt != aVar.s && childAt != aVar.f) {
                aVar.measureChildWithMargins(childAt, i, 0, View.MeasureSpec.makeMeasureSpec(aVar.getMeasuredHeight(), TLObject.FLAG_30), 0);
            }
            i8++;
            aVar = this;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.R) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || this.Q;
    }

    public final void p() {
        if (rf6.a0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new Fade());
        transitionSet.addTransition(new b6((byte) 0));
        this.D0 = false;
        transitionSet.setDuration(220L);
        transitionSet.setInterpolator((TimeInterpolator) t43.f);
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void q(boolean z) {
        o82 o82Var = this.W0;
        if (o82Var == null) {
            return;
        }
        l82 l82Var = o82Var.e;
        boolean z2 = l82Var != null && l82Var.getVisibility() == 0;
        int min = Math.min(getMeasuredWidth() - pm.M(116.0f), this.W0.getVisualWidth());
        la4 la4Var = this.q1;
        if (z) {
            float f = min;
            if ((la4Var.h ? la4Var.g : la4Var.f) != f) {
                la4Var.a(f);
            }
        } else {
            la4Var.c(min);
        }
        this.r1.a(z2, z);
    }

    public final void r() {
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            int i = ((drawable instanceof ze0) || (drawable instanceof r57)) ? 2 : 0;
            if (this.e.getLayerType() != i) {
                this.e.setLayerType(i, null);
                this.e.invalidate();
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.L) {
            return;
        }
        super.requestLayout();
    }

    public final void s() {
        t6 t6Var = this.I;
        int max = Math.max(0, t6Var != null ? (t6Var.getItemsWidth() - pm.M(1.0f)) - pm.M(1.0f) : 0);
        v5 v5Var = this.J;
        int max2 = Math.max(0, v5Var != null ? (v5Var.getItemsWidth() - pm.M(1.0f)) - pm.M(1.0f) : 0);
        Typeface typeface = pm.a;
        if (this.N) {
            max = max2;
        }
        this.t1.a(max > 0, this.y1);
        la4 la4Var = this.s1;
        float f = max;
        if ((la4Var.h ? la4Var.g : la4Var.f) != f) {
            if (this.y1) {
                la4Var.a(f);
            } else {
                la4Var.c(f);
            }
        }
    }

    public void setActionBarMenuOnItemClick(e6 e6Var) {
        this.y0 = e6Var;
    }

    public void setActionModeColor(int i) {
        v5 v5Var = this.J;
        if (v5Var != null) {
            awe aweVar = bwe.a;
            v5Var.setTag(R.id.theme_bind, null);
            this.J.setBackgroundColor(i);
        }
    }

    public void setActionModeOverrideColor(int i) {
        this.x = i;
    }

    public void setActionModeTopColor(int i) {
        View view = this.w;
        if (view != null) {
            bwe.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(l2a l2aVar) {
        int i = ave.U6;
        int i2 = ave.m8;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = pm.S1();
        o();
        cf2 cf2Var = new cf2(this, l2aVar, (byte) 18);
        l2aVar.P.add(cf2Var);
        if (this.E1) {
            cf2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = l2aVar.canScrollVertically(-1);
        this.I1 = !canScrollVertically;
        this.J1 = !canScrollVertically ? 1.0f : 0.0f;
        o();
    }

    public void setAddToContainer(boolean z) {
        this.O = z;
    }

    public void setAdditionalTextLeft(int i) {
        this.k1 = i;
    }

    public void setAllowOverlayTitle(boolean z) {
        this.f0 = z;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setBackButtonDrawable(Drawable drawable) {
        if (this.e == null) {
            x();
        }
        this.e.setVisibility(drawable == null ? 8 : 0);
        ImageView imageView = this.e;
        this.h = drawable;
        imageView.setImageDrawable(drawable);
        if (drawable instanceof ze0) {
            ze0 ze0Var = (ze0) drawable;
            ze0Var.c(false, D() ? 1.0f : 0.0f);
            ze0Var.b(this.w0);
            ze0Var.a(this.v0);
        } else if (drawable instanceof r57) {
            r57 r57Var = (r57) drawable;
            r57Var.k = this.y;
            r57Var.j = this.v0;
        } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        }
        if (this.g1) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        }
        r();
    }

    public void setBackButtonImage(int i) {
        if (this.e == null) {
            x();
        }
        this.e.setVisibility(i == 0 ? 8 : 0);
        this.e.setImageResource(i);
        this.e.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
        r();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.y = i;
        if (!this.P0) {
            super.setBackgroundColor(i);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof r57) {
                ((r57) drawable).k = i;
            }
        }
    }

    public void setCastShadows(boolean z) {
        if (this.o0 != z && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
            invalidate();
        }
        this.o0 = z;
    }

    public void setCenterTitleAndGlass(boolean z) {
        if (this.L0 == z) {
            return;
        }
        this.L0 = z;
        kpa[] kpaVarArr = this.n;
        int length = kpaVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            kpa kpaVar = kpaVarArr[i];
            if (kpaVar != null) {
                kpaVar.setGravity(z ? 17 : 19);
            }
            i++;
        }
        kpa kpaVar2 = this.r;
        if (kpaVar2 != null) {
            kpaVar2.setGravity(z ? 17 : 19);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(o82 o82Var) {
        this.W0 = o82Var;
    }

    public void setClipContent(boolean z) {
        this.P = z;
    }

    public void setDrawBackButton(boolean z) {
        this.F0 = z;
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.invalidate();
        }
    }

    public void setDrawBlurBackground(f6 f6Var) {
        this.P0 = true;
        this.O0 = f6Var;
        setBackground(null);
    }

    public void setDrawGlassTitle(boolean z) {
        if (this.A1 != z) {
            this.A1 = z;
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setEnabled(z);
        }
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.setEnabled(z);
        }
        v5 v5Var = this.J;
        if (v5Var != null) {
            v5Var.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        this.S = i;
        v5 v5Var = this.J;
        if (v5Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) v5Var.getLayoutParams();
            layoutParams.bottomMargin = this.S;
            this.J.setLayoutParams(layoutParams);
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.R = z;
    }

    public void setForcedMenuMinWidth(int i) {
        this.x1 = true;
        if (this.v1 != i) {
            this.v1 = i;
            invalidate();
        }
    }

    public void setForcedMenuWidth(int i) {
        this.w1 = true;
        if (this.u1 != i) {
            this.u1 = i;
            invalidate();
        }
    }

    public void setGlassCenterAlpha(int i) {
        if (this.C1 != i) {
            this.C1 = i;
            invalidate();
        }
        cn0 cn0Var = this.a;
        if (cn0Var == null || cn0Var.c == i) {
            return;
        }
        cn0Var.setAlpha(i);
        invalidate();
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.M0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.Q = z;
    }

    @Override // y57
    public void setMenuGlassFrostedProgress(float f) {
        h45 h45Var = this.b1;
        if (h45Var != null) {
            h45Var.l(f);
        }
    }

    public void setMenuOffsetSuppressed(boolean z) {
        this.H = z;
    }

    public void setMenuRise(int i) {
        this.c1 = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.M = z;
        v5 v5Var = this.J;
        if (v5Var != null) {
            v5Var.setPadding(0, z ? getStatusBarInset() : 0, 0, 0);
        }
    }

    public void setOnActionModeFactorChangeListener(Runnable runnable) {
        this.h1 = runnable;
    }

    public void setOverlayTitleAnimation(boolean z) {
        this.A0 = z;
    }

    public void setRightDrawableOnClick(View.OnClickListener onClickListener) {
        this.i0 = onClickListener;
        kpa[] kpaVarArr = this.n;
        kpa kpaVar = kpaVarArr[0];
        if (kpaVar != null) {
            kpaVar.setRightDrawableOnClick(onClickListener);
        }
        kpa kpaVar2 = kpaVarArr[1];
        if (kpaVar2 != null) {
            kpaVar2.setRightDrawableOnClick(this.i0);
        }
    }

    public void setSearchAvatarImageView(wf0 wf0Var) {
        wf0 wf0Var2 = this.f;
        if (wf0Var2 != wf0Var) {
            if (wf0Var2 != null) {
                removeView(wf0Var2);
            }
            this.f = wf0Var;
            if (wf0Var != null) {
                addView(wf0Var);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.setSearchCursorColor(i);
        }
    }

    public void setSearchFactor(float f) {
        if (this.p1 != f) {
            this.p1 = f;
            invalidate();
        }
    }

    public void setSearchFieldText(String str) {
        this.I.setSearchFieldText(str);
    }

    public void setSearchFilter(yj4 yj4Var) {
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.setFilter(yj4Var);
        }
    }

    public void setShadowAlpha(int i) {
        if (this.p0 == i) {
            return;
        }
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
            invalidate();
        }
        this.p0 = i;
    }

    public void setSkipDrawChild(boolean z) {
        if (this.o1 != z) {
            this.o1 = z;
            invalidate();
        }
    }

    public void setStatusBarInsetOverride(int i) {
        if (this.n1 != i) {
            this.n1 = i;
            v5 v5Var = this.J;
            if (v5Var != null) {
                v5Var.setPadding(0, this.M ? getStatusBarInset() : 0, 0, 0);
            }
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (charSequence != null && this.r == null) {
            z();
        }
        if (this.r != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            this.r.setVisibility((isEmpty || this.r0) ? 8 : 0);
            this.r.setAlpha(1.0f);
            if (!isEmpty) {
                this.r.l(charSequence, false);
            }
            this.E0 = charSequence;
        }
    }

    public void setSubtitleColor(int i) {
        if (this.r == null) {
            z();
        }
        bwe.q(this.r);
        this.r.setTextColor(i);
    }

    public void setSupportsHolidayImage(boolean z) {
        this.V = z;
        if (z) {
            this.b0 = new Paint.FontMetricsInt();
            this.d0 = new Rect();
        }
        invalidate();
    }

    public void setTitle(CharSequence charSequence) {
        R(charSequence, null);
    }

    public void setTitleActionRunnable(Runnable runnable) {
        this.n0 = runnable;
        this.l0 = runnable;
    }

    public void setTitleColor(int i) {
        kpa[] kpaVarArr = this.n;
        if (kpaVarArr[0] == null) {
            A(0);
        }
        this.z0 = i;
        bwe.q(kpaVarArr[0]);
        kpaVarArr[0].setTextColor(i);
        kpaVarArr[0].setEmojiColor(i);
        kpa kpaVar = kpaVarArr[1];
        if (kpaVar != null) {
            bwe.q(kpaVar);
            kpaVarArr[1].setTextColor(i);
            kpaVarArr[1].setEmojiColor(i);
        }
    }

    public void setTitleRightMargin(int i) {
        this.e0 = i;
    }

    public void setTitleScrollNonFitText(boolean z) {
        this.n[0].setScrollNonFitText(z);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        if (this.P) {
            invalidate();
        }
    }

    public void t(boolean z) {
        t6 t6Var;
        if (!this.r0 || (t6Var = this.I) == null) {
            return;
        }
        t6Var.h(z);
    }

    public final t6 u() {
        return v(null);
    }

    @Override // tue
    public final void updateColors() {
        o();
        cn0 cn0Var = this.a;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        cn0 cn0Var2 = this.c;
        if (cn0Var2 != null) {
            cn0Var2.updateColors();
        }
        cn0 cn0Var3 = this.b;
        if (cn0Var3 != null) {
            cn0Var3.updateColors();
        }
        d6 d6Var = this.D1;
        if (d6Var != null) {
            d6Var.c();
        }
    }

    public final t6 v(String str) {
        boolean e = e(str);
        v5 v5Var = this.J;
        if (e) {
            return v5Var;
        }
        if (v5Var != null) {
            removeView(v5Var);
            this.J = null;
        }
        this.K = str;
        v5 v5Var2 = new v5(this, getContext(), this);
        this.J = v5Var2;
        v5Var2.setTranslationX(this.T0 ? -pm.M(10.0f) : 0.0f);
        this.J.setGlassMode(this.T0);
        v5 v5Var3 = this.J;
        v5Var3.c = true;
        v5Var3.setClickable(true);
        if (!this.T0) {
            bwe.h(ave.q8, this.N0, this.J);
        }
        addView(this.J, indexOfChild(this.e));
        this.J.setPadding(0, this.M ? getStatusBarInset() : 0, 0, 0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.J.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.bottomMargin = this.S;
        layoutParams.gravity = 5;
        this.J.setLayoutParams(layoutParams);
        this.J.setVisibility(4);
        return this.J;
    }

    public final void w() {
        if (this.s != null) {
            return;
        }
        kpa kpaVar = new kpa(getContext());
        this.s = kpaVar;
        kpaVar.setGravity(3);
        this.s.setVisibility(8);
        bwe.W(this.s, ave.v8, this.N0);
        addView(this.s, 0, g2i.e(-2, -2, 51));
    }

    public final void x() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(ave.d0(this.t0, 1, -1));
        this.e.setPadding(pm.M(1.0f), 0, 0, 0);
        addView(this.e, g2i.e(54, 54, 51));
        this.e.setOnClickListener(new t5(this, (byte) 1));
        this.e.setContentDescription(rf6.M0(2131754874, null));
    }

    public final t6 y() {
        t6 t6Var = this.I;
        if (t6Var != null) {
            return t6Var;
        }
        t6 t6Var2 = new t6(getContext(), this);
        this.I = t6Var2;
        addView(t6Var2, 0, g2i.e(-2, -1, 5));
        return this.I;
    }

    public final void z() {
        if (this.r != null) {
            return;
        }
        kpa kpaVar = new kpa(getContext());
        this.r = kpaVar;
        kpaVar.setGravity(3);
        this.r.setVisibility(8);
        bwe.W(this.r, ave.v8, this.N0);
        addView(this.r, 0, g2i.e(-2, -2, 51));
    }

    @Override // y57
    public View getMenuHostView() {
        return this;
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, ave.U6, ave.m8);
    }
}

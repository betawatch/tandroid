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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class a extends FrameLayout implements wa4, kvb, d77 {
    public boolean A0;
    public c6 A1;
    public CharSequence B0;
    public boolean B1;
    public boolean C0;
    public boolean C1;
    public boolean D0;
    public int D1;
    public boolean E;
    public boolean E0;
    public int E1;
    public s6 F;
    public boolean F0;
    public boolean F1;
    public u5 G;
    public b6 G0;
    public float G1;
    public String H;
    public boolean H0;
    public ValueAnimator H1;
    public boolean I;
    public boolean I0;
    public boolean J;
    public View.OnTouchListener J0;
    public boolean K;
    public final nvb K0;
    public boolean L;
    public e6 L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public final Paint N0;
    public boolean O;
    public final Rect O0;
    public int P;
    public final dl4 P0;
    public AnimatorSet Q;
    public boolean Q0;
    public View[] R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public kva T;
    public y92 T0;
    public vm4 U;
    public boolean U0;
    public Paint.FontMetricsInt V;
    public nm0 V0;
    public boolean W;
    public rm0 W0;
    public nm0 X0;
    public o35 Y0;
    public int Z0;
    public lm0 a;
    public Rect a0;
    public jta a1;
    public lm0 b;
    public int b0;
    public t7 b1;
    public lm0 c;
    public boolean c0;
    public final RectF c1;
    public final ap5 d;
    public CharSequence d0;
    public boolean d1;
    public ImageView e;
    public hm e0;
    public Runnable e1;
    public gf0 f;
    public View.OnClickListener f0;
    public u79 f1;
    public String g0;
    public AnimatorSet g1;
    public Drawable h;
    public final Object[] h0;
    public int h1;
    public Runnable i0;
    public int i1;
    public boolean j0;
    public boolean j1;
    public Runnable k0;
    public int k1;
    public boolean l0;
    public boolean l1;
    public int m0;
    public float m1;
    public final tta[] n;
    public boolean n0;
    public final xa4 n1;
    public boolean o0;
    public final in0 o1;
    public float p0;
    public final xa4 p1;
    public int q0;
    public final in0 q1;
    public tta r;
    public int r0;
    public int r1;
    public tta s;
    public int s0;
    public int s1;
    public int t0;
    public boolean t1;
    public e u0;
    public boolean u1;
    public d6 v0;
    public boolean v1;
    public View w;
    public int w0;
    public boolean w1;
    public int x;
    public boolean x0;
    public boolean x1;
    public int y;
    public boolean y0;
    private Path y1;
    public boolean z0;
    public int z1;

    public a(Context context, nvb nvbVar) {
        super(context);
        this.d = ap5.a;
        this.n = new tta[2];
        this.J = true;
        this.L = true;
        this.N = true;
        this.h0 = new Object[3];
        this.l0 = true;
        this.m0 = yt7.d4;
        this.w0 = 0;
        this.N0 = new Paint();
        this.O0 = new Rect();
        this.P0 = new dl4(this);
        this.c1 = new RectF();
        this.k1 = -1;
        n63 n63Var = n63.h;
        this.n1 = new xa4(0, this, n63Var, 380L);
        this.o1 = new in0(0, this, n63Var, 380L, false);
        this.p1 = new xa4(0, this, n63Var, 320L);
        this.q1 = new in0(0, this, n63Var, 320L, false);
        this.x1 = true;
        this.z1 = yt7.d4;
        this.F1 = true;
        this.G1 = 1.0f;
        this.K0 = nvbVar;
        setOnClickListener(new s5(this, (byte) 0));
    }

    public static View A(a aVar, float f, float f2, View view) {
        for (int childCount = aVar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = aVar.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt != view && f >= childAt.getX() && f <= childAt.getX() + childAt.getWidth() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public static int getCurrentActionBarHeight() {
        if (ul.Q1()) {
            return ul.M(58.0f);
        }
        Point point = ul.q;
        return point.x > point.y ? ul.M(48.0f) : ul.M(56.0f);
    }

    public void B() {
        u5 u5Var = this.G;
        if (u5Var == null || !this.K) {
            return;
        }
        int childCount = u5Var.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = u5Var.getChildAt(i);
            if (childAt instanceof t7) {
                ((t7) childAt).p();
            }
        }
        this.K = false;
        r();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(this.G, (Property<u5, Float>) property, 0.0f));
        if (this.R != null) {
            int i2 = 0;
            while (true) {
                View[] viewArr = this.R;
                if (i2 >= viewArr.length) {
                    break;
                }
                View view = viewArr[i2];
                if (view != null) {
                    view.setVisibility(0);
                    arrayList.add(ObjectAnimator.ofFloat(this.R[i2], (Property<View, Float>) property, 1.0f));
                }
                i2++;
            }
        }
        boolean z = this.o0;
        tta[] ttaVarArr = this.n;
        if (!z) {
            tta ttaVar = ttaVarArr[0];
            if (ttaVar != null) {
                arrayList.add(ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property, 1.0f));
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<tta, Float>) property, 1.0f));
            }
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(s6Var, (Property<s6, Float>) property, 1.0f));
        }
        int i3 = this.y;
        if (i3 == 0 || this.Q0) {
            yt7.e().k(yt7.w4, new Object[0]);
        } else if (qo2.h(i3) < 0.699999988079071d) {
            ul.m3((Activity) getContext(), false);
        } else {
            ul.m3((Activity) getContext(), true);
        }
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.Q = animatorSet2;
        animatorSet2.playTogether(arrayList);
        if (this.f1 != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new r5(this, b));
            this.Q.playTogether(ofFloat);
        }
        this.Q.setDuration(200L);
        this.Q.addListener(new w5(this, b));
        this.Q.start();
        if (!this.o0) {
            tta ttaVar2 = ttaVarArr[0];
            if (ttaVar2 != null) {
                ttaVar2.setVisibility(0);
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                this.r.setVisibility(0);
            }
        }
        s6 s6Var2 = this.F;
        if (s6Var2 != null) {
            s6Var2.setVisibility(0);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof je0) {
                ((je0) drawable).c(true, 0.0f);
            }
            this.e.setBackgroundDrawable(svb.f0(this.q0, 1, -1));
        }
    }

    public final boolean C() {
        return this.G != null && this.K;
    }

    public final boolean D(String str) {
        if (this.G == null || !this.K) {
            return false;
        }
        String str2 = this.H;
        return str2 == null ? str == null : str2.equals(str);
    }

    public boolean E() {
        return false;
    }

    public void F(boolean z) {
        Property property;
        this.o0 = z;
        r();
        AnimatorSet animatorSet = this.g1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.g1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        boolean E = E();
        if (!E) {
            tta ttaVar = this.n[0];
            if (ttaVar != null) {
                arrayList.add(ttaVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(this.r);
                this.r.setVisibility(z ? 4 : 0);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.p0, z ? 1.0f : 0.0f);
        ofFloat.addUpdateListener(new r5(this, (byte) 2));
        this.g1.playTogether(ofFloat);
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
            this.g1.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z ? 0.0f : 1.0f));
            this.g1.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, z ? 0.95f : 1.0f));
            AnimatorSet animatorSet2 = this.g1;
            if (!z) {
                f = 1.0f;
            }
            animatorSet2.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, f));
            i++;
        }
        gf0 gf0Var = this.f;
        if (gf0Var != null) {
            gf0Var.setVisibility(0);
            this.g1.playTogether(ObjectAnimator.ofFloat(this.f, (Property<gf0, Float>) property, z ? 1.0f : 0.0f));
        }
        this.A0 = true;
        requestLayout();
        this.g1.addListener(new x5(this, arrayList, z, E));
        this.g1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof w67) {
                w67 w67Var = (w67) drawable;
                w67Var.h = true;
                w67Var.a(true, z ? 1.0f : 0.0f);
            }
        }
    }

    public final void G() {
        s6 s6Var = this.F;
        int childCount = s6Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = s6Var.getChildAt(i);
            if (childAt instanceof t7) {
                t7 t7Var = (t7) childAt;
                if (t7Var.v()) {
                    t7Var.F();
                }
            }
        }
    }

    public void H(String str) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            boolean z = this.o0;
            boolean z2 = !z;
            int childCount = s6Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = s6Var.getChildAt(i);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.v()) {
                        if (!z) {
                            s6Var.b.F(t7Var.T(z2));
                        }
                        t7Var.P("", false);
                        t7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void I(RecyclerView recyclerView, int i, int i2) {
        this.D1 = i;
        this.E1 = i2;
        this.C1 = ul.Q1();
        qg2 qg2Var = new qg2(this, recyclerView, (byte) 19);
        recyclerView.j(new y(qg2Var, (byte) 1));
        if (this.B1) {
            qg2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = recyclerView.canScrollVertically(-1);
        this.F1 = !canScrollVertically;
        this.G1 = !canScrollVertically ? 1.0f : 0.0f;
        m();
    }

    public final void K(int i, boolean z) {
        ImageView imageView;
        if (z) {
            this.r0 = i;
            if (this.K && (imageView = this.e) != null) {
                imageView.setBackgroundDrawable(svb.f0(i, 1, -1));
            }
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.s();
                return;
            }
            return;
        }
        this.q0 = i;
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(svb.f0(i, 1, -1));
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.s();
        }
    }

    public void L(int i, boolean z) {
        if (z) {
            this.t0 = i;
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.t();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof je0) {
                    ((je0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.s0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof je0) {
                    ((je0) drawable2).a(i);
                } else if (drawable2 instanceof w67) {
                    ((w67) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            s6 s6Var = this.F;
            if (s6Var != null) {
                s6Var.t();
            }
        }
        ImageView imageView3 = this.e;
        if (imageView3 == null || !this.d1) {
            return;
        }
        imageView3.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
    }

    public final void M(int i, boolean z) {
        int i2 = 0;
        if (z) {
            u5 u5Var = this.G;
            if (u5Var != null) {
                int childCount = u5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = u5Var.getChildAt(i2);
                    if (childAt instanceof t7) {
                        ((t7) childAt).I(i);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            int childCount2 = s6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = s6Var.getChildAt(i2);
                if (childAt2 instanceof t7) {
                    ((t7) childAt2).I(i);
                }
                i2++;
            }
        }
    }

    public final void N(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (z2) {
            u5 u5Var = this.G;
            if (u5Var != null) {
                int childCount = u5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = u5Var.getChildAt(i2);
                    if (childAt instanceof t7) {
                        ((t7) childAt).O(i, z);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            int childCount2 = s6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = s6Var.getChildAt(i2);
                if (childAt2 instanceof t7) {
                    ((t7) childAt2).O(i, z);
                }
                i2++;
            }
        }
    }

    public final void O(int i, boolean z) {
        if (z) {
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.setPopupItemsSelectorColor(i);
                return;
            }
            return;
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setPopupItemsSelectorColor(i);
        }
    }

    public final void P(int i, boolean z) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            int childCount = s6Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = s6Var.getChildAt(i2);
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

    public final void Q(CharSequence charSequence, hm hmVar) {
        tta[] ttaVarArr = this.n;
        if (charSequence != null && ttaVarArr[0] == null) {
            z(0);
        }
        tta ttaVar = ttaVarArr[0];
        if (ttaVar != null) {
            ttaVar.setVisibility((charSequence == null || this.o0) ? 4 : 0);
            tta ttaVar2 = ttaVarArr[0];
            this.d0 = charSequence;
            ttaVar2.k(charSequence);
            if (this.D0) {
                hm hmVar2 = this.e0;
                if (er8.A(hmVar2)) {
                    hmVar2.l(null);
                }
            }
            tta ttaVar3 = ttaVarArr[0];
            this.e0 = hmVar;
            ttaVar3.i(hmVar);
            if (this.D0) {
                hm hmVar3 = this.e0;
                if (er8.A(hmVar3)) {
                    hmVar3.l(ttaVarArr[0]);
                }
            }
            ttaVarArr[0].setRightDrawableOnClick(this.f0);
        }
        this.z0 = false;
    }

    public final void R(CharSequence charSequence, boolean z, long j, n63 n63Var) {
        tta[] ttaVarArr = this.n;
        byte b = 0;
        if (ttaVarArr[0] == null || charSequence == null) {
            setTitle(charSequence);
            return;
        }
        boolean z2 = this.x0 && !TextUtils.isEmpty(this.B0);
        if (z2) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.setAlpha(0.0f);
            }
            er8.s(this.r.animate(), z ? 0.0f : 1.0f, 220L);
        }
        tta ttaVar = ttaVarArr[1];
        if (ttaVar != null) {
            if (ttaVar.getParent() != null) {
                ((ViewGroup) ttaVarArr[1].getParent()).removeView(ttaVarArr[1]);
            }
            ttaVarArr[1] = null;
        }
        ttaVarArr[1] = ttaVarArr[0];
        ttaVarArr[0] = null;
        setTitle(charSequence);
        this.z0 = z;
        ttaVarArr[0].setAlpha(0.0f);
        if (!z2) {
            tta ttaVar2 = ttaVarArr[0];
            int M = ul.M(20.0f);
            if (!z) {
                M = -M;
            }
            ttaVar2.setTranslationY(M);
        }
        ViewPropertyAnimator duration = ttaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
        if (n63Var != null) {
            duration.setInterpolator(n63Var);
        }
        duration.start();
        this.y0 = true;
        ViewPropertyAnimator alpha = ttaVarArr[1].animate().alpha(0.0f);
        if (!z2) {
            int M2 = ul.M(20.0f);
            if (z) {
                M2 = -M2;
            }
            alpha.translationY(M2);
        }
        if (n63Var != null) {
            alpha.setInterpolator(n63Var);
        }
        alpha.setDuration(j).setListener(new y5(this, z2, z, b)).start();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(String str, int i, Runnable runnable) {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        a3a a3aVar;
        int indexOf;
        if (!this.c0 || this.u0.parentLayout == null) {
            return;
        }
        Object[] objArr = this.h0;
        objArr[0] = str;
        byte b = 1;
        objArr[1] = Integer.valueOf(i);
        objArr[2] = runnable;
        if (this.j1) {
            return;
        }
        String str2 = this.g0;
        if (str2 == null) {
            if (str == null) {
                return;
            }
        } else if (str2.equals(str)) {
            return;
        }
        this.g0 = str;
        hm hmVar = null;
        if (this.A1 != null) {
            this.A1.b(i == 2131751763 ? ul.G2(fg6.M0(2131743708, null), true, ul.M(2.6666667f), ul.M(2.0f)) : null, true);
        }
        if (str != null) {
            charSequence = fg6.M0(i, str);
        } else {
            CharSequence charSequence3 = this.d0;
            hmVar = this.e0;
            charSequence = charSequence3;
        }
        dl4 dl4Var = this.P0;
        if (str == null || (indexOf = TextUtils.indexOf(charSequence, "...")) < 0) {
            z = false;
            charSequence2 = charSequence;
        } else {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            dl4Var.M(valueOf, indexOf);
            z = true;
            charSequence2 = valueOf;
        }
        this.j0 = str != null;
        tta[] ttaVarArr = this.n;
        if ((charSequence2 == null || ttaVarArr[0] != 0) && getMeasuredWidth() != 0 && ((a3aVar = ttaVarArr[0]) == 0 || a3aVar.getVisibility() == 0)) {
            a3a a3aVar2 = ttaVarArr[0];
            if (a3aVar2 != 0) {
                a3aVar2.animate().cancel();
                a3a a3aVar3 = ttaVarArr[1];
                if (a3aVar3 != 0) {
                    a3aVar3.animate().cancel();
                }
                if (ttaVarArr[1] == 0) {
                    z(1);
                }
                ttaVarArr[1].k(charSequence2);
                ttaVarArr[1].setDrawablePadding(ul.M(4.0f));
                ttaVarArr[1].i(hmVar);
                ttaVarArr[1].setRightDrawableOnClick(this.f0);
                if (er8.A(hmVar)) {
                    hmVar.l(ttaVarArr[1]);
                }
                if (z) {
                    dl4Var.c(ttaVarArr[1]);
                }
                this.j1 = true;
                float alpha = ttaVarArr[0].getAlpha();
                a3a a3aVar4 = ttaVarArr[1];
                ttaVarArr[1] = ttaVarArr[0];
                ttaVarArr[0] = a3aVar4;
                a3aVar4.setAlpha(0.0f);
                ttaVarArr[0].setTranslationY(-ul.M(20.0f));
                ttaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                ViewPropertyAnimator alpha2 = ttaVarArr[1].animate().alpha(0.0f);
                if (this.r == null) {
                    alpha2.translationY(ul.M(20.0f));
                } else {
                    alpha2.scaleY(0.7f).scaleX(0.7f);
                }
                requestLayout();
                this.A0 = true;
                alpha2.setDuration(220L).setListener(new w5(this, b)).start();
            }
        } else {
            z(0);
            if (this.S) {
                ttaVarArr[0].invalidate();
                invalidate();
            }
            ttaVarArr[0].k(charSequence2);
            ttaVarArr[0].setDrawablePadding(ul.M(4.0f));
            ttaVarArr[0].i(hmVar);
            ttaVarArr[0].setRightDrawableOnClick(this.f0);
            if (er8.A(hmVar)) {
                hmVar.l(ttaVarArr[0]);
            }
            if (z) {
                dl4Var.c(ttaVarArr[0]);
            } else {
                dl4Var.F(ttaVarArr[0]);
            }
        }
        if (runnable == null) {
            runnable = this.i0;
        }
        this.k0 = runnable;
    }

    public final void T(nm0 nm0Var, rm0 rm0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.Q0 = true;
        this.S0 = z;
        this.V0 = nm0Var;
        this.W0 = rm0Var;
        lm0 c = nm0Var.c(this, null, false);
        c.q(rm0Var);
        c.r(ul.M(6.0f));
        this.a = c;
        if (z) {
            c.t(ul.M(18.33f), ul.M(23.0f), ul.M(23.0f), ul.M(18.33f));
        } else {
            c.s(ul.M(23.0f));
        }
        lm0 c2 = nm0Var.c(this, null, false);
        c2.q(rm0Var);
        er8.r(c2, ul.M(23.0f), 6.0f);
        this.b = c2;
        lm0 c3 = nm0Var.c(this, null, false);
        c3.q(rm0Var);
        er8.r(c3, ul.M(23.0f), 6.0f);
        this.c = c3;
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setTranslationX(-ul.M(10.0f));
            this.F.setGlassMode(true);
        }
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setTranslationX(-ul.M(10.0f));
            this.G.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(ul.M(2.0f));
        }
    }

    public boolean U(View view) {
        if (this.M) {
            tta[] ttaVarArr = this.n;
            if (view == ttaVarArr[0] || view == ttaVarArr[1] || view == this.r || view == this.F || view == this.e || view == this.s || view == this.G0) {
                return true;
            }
        }
        return false;
    }

    public void V(View[] viewArr, boolean[] zArr) {
        if (this.G == null || this.K) {
            return;
        }
        byte b = 1;
        this.K = true;
        r();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(this.G, (Property<u5, Float>) property, 0.0f, 1.0f));
        byte b2 = 0;
        if (viewArr != null) {
            for (View view : viewArr) {
                if (view != null) {
                    arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 1.0f, 0.0f));
                }
            }
        }
        this.R = viewArr;
        if (this.x == 0) {
            if (!this.o0) {
                tta ttaVar = this.n[0];
                if (ttaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(ttaVar, (Property<tta, Float>) property, 0.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<tta, Float>) property, 0.0f));
                }
            }
            s6 s6Var = this.F;
            if (s6Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(s6Var, (Property<s6, Float>) property, 0.0f));
            }
        }
        int i = this.x;
        if (i == 0) {
            i = this.y;
        }
        if (i == 0 || this.Q0) {
            yt7.e().k(yt7.w4, new Object[0]);
        } else if (qo2.h(i) < 0.699999988079071d) {
            ul.m3((Activity) getContext(), false);
        } else {
            ul.m3((Activity) getContext(), true);
        }
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.Q = animatorSet2;
        animatorSet2.playTogether(arrayList);
        if (this.f1 != null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new r5(this, b));
            this.Q.playTogether(ofFloat);
        }
        this.Q.setDuration(200L);
        this.Q.addListener(new v5(this, zArr, b2));
        this.Q.start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof je0) {
                ((je0) drawable).c(true, 1.0f);
            }
            this.e.setBackgroundDrawable(svb.f0(this.r0, 1, -1));
        }
    }

    public final void W() {
        boolean z = this.D0 && this.E0;
        if (this.F0 != z) {
            this.F0 = z;
            dl4 dl4Var = this.P0;
            if (!z) {
                dl4Var.a = false;
                ((AnimatorSet) dl4Var.d).cancel();
                return;
            }
            dl4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) dl4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // d77
    public final boolean a() {
        return false;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.E1));
        hashSet.add(Integer.valueOf(this.D1));
    }

    @Override // d77
    public final void b(jta jtaVar, t7 t7Var) {
        this.a1 = jtaVar;
        this.b1 = t7Var;
        invalidate();
    }

    @Override // d77
    public final boolean c(t7 t7Var, RectF rectF) {
        int M = ul.M(6.0f);
        if (t7Var.getParent() == this.F && this.c != null && !this.w1 && !this.R0 && this.m1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f = M;
            rectF.inset(f, f);
            return true;
        }
        float M2 = ul.M(46.0f) / 2.0f;
        View view = (View) t7Var.getParent();
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + (view != null ? view.getX() : 0.0f);
        float height = ((getHeight() - this.P) - ((getCurrentActionBarHeight() + r0) / 2.0f)) + M2;
        rectF.set(width - M2, height - M2, width + M2, height + M2);
        return false;
    }

    @Override // d77
    public final boolean d() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i;
        t7 t7Var;
        tta[] ttaVarArr;
        tta ttaVar;
        int M = ul.M(6.0f);
        int M2 = ul.M(46.0f);
        float actionModeFactor = getActionModeFactor();
        int i2 = this.t1 ? this.r1 : (int) this.p1.f;
        if (this.u1) {
            i2 = Math.max((int) ((1.0f - this.m1) * this.s1), i2);
        }
        ImageView imageView = this.e;
        boolean z = imageView != null && imageView.getVisibility() == 0;
        int height = ((getHeight() - this.P) - ((getCurrentActionBarHeight() + M2) / 2)) - M;
        int i3 = M << 1;
        int i4 = height + M2 + i3;
        lm0 lm0Var = this.a;
        in0 in0Var = this.q1;
        if (lm0Var == null || this.R0 || !this.x1) {
            i = 0;
        } else if (this.I0 && (ttaVar = (ttaVarArr = this.n)[0]) != null && ttaVar.getVisibility() == 0) {
            i = 0;
            int M3 = ul.M(48.0f) + ((int) Math.ceil(ttaVarArr[0].getTextWidth())) + i3;
            int round = Math.round(ttaVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
            this.a.setBounds(round, height, M3 + round, i4);
            if (!this.U0) {
                this.a.draw(canvas);
            }
        } else {
            i = 0;
            int i5 = ((this.t1 || this.u1) ? i2 > 0 ? M : 0 : (int) (M * in0Var.e)) + i2;
            int i6 = M + M2;
            int max = Math.max(i5, i6);
            y92 y92Var = this.T0;
            in0 in0Var2 = this.o1;
            int W1 = ul.W1(y92Var == null ? 0.0f : 1.0f - in0Var2.e, i5, max);
            int W12 = ul.W1(this.T0 != null ? 1.0f - in0Var2.e : 0.0f, z ? i6 : 0, i6);
            int width = getWidth() - W1;
            int i7 = width - W12;
            if (this.T0 != null) {
                int W13 = ul.W1(Math.max(this.m1, actionModeFactor), Math.min(i7, ((int) this.n1.f) + i3), i7);
                W12 = ((width + W12) - W13) / 2;
                width = W12 + W13;
                float M4 = ul.M(3.0f) + ((W12 - ((ViewGroup.MarginLayoutParams) this.T0.getLayoutParams()).leftMargin) - this.T0.getLeftPadding()) + M;
                this.T0.setTranslationX(M4);
                this.T0.setPivotX((r4.getMeasuredWidth() / 2.0f) - M4);
            }
            this.a.setBounds(W12, height, width, i4);
            if (!this.U0) {
                this.a.draw(canvas);
            }
        }
        lm0 lm0Var2 = this.b;
        if (lm0Var2 != null && z) {
            lm0Var2.setBounds(i, height, M2 + i3, i4);
            this.b.draw(canvas);
        }
        if (this.c != null && i2 > 0 && !this.R0 && !this.w1 && ((t7Var = this.b1) == null || t7Var.getParent() != this.F || !c(this.b1, this.c1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
            this.c.setAlpha(this.t1 ? yt7.d4 : (int) (in0Var.e * 255.0f));
            this.c.draw(canvas);
        }
        if (this.M0 && this.y != 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.O0;
            rect.set(0, 0, measuredWidth, measuredHeight);
            int i8 = this.y;
            Paint paint = this.N0;
            paint.setColor(i8);
            this.L0.h(canvas, getY(), rect, paint);
        }
        this.v1 = true;
        if (!this.l1) {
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
        if (this.T0 != null && this.Q0 && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            float f = x;
            float f2 = y;
            View A = A(this, f, f2, this.T0);
            if (A == null) {
                A = A(this, f, f2, null);
            }
            lm0 lm0Var = this.a;
            boolean z = lm0Var != null && lm0Var.getBounds().contains(x, y);
            if (A != null && A != this.T0) {
                lm0 lm0Var2 = this.b;
                boolean z2 = z | (lm0Var2 != null && lm0Var2.getBounds().contains(x, y));
                lm0 lm0Var3 = this.c;
                z = z2 | (lm0Var3 != null && lm0Var3.getBounds().contains(x, y));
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
        Drawable A0;
        float f;
        float f2;
        boolean z2;
        um4 um4Var;
        t7 t7Var;
        e eVar = this.u0;
        if (eVar != null && eVar.getParentLayout() != null) {
            this.u0.getParentLayout().getClass();
        }
        boolean z3 = true;
        if (this.C0 && view == this.e) {
            return true;
        }
        if (view == this.F && (t7Var = this.b1) != null && t7Var != null && t7Var.getParent() == this.F && c(this.b1, this.c1)) {
            return true;
        }
        boolean U = U(view);
        if (U) {
            canvas.save();
            canvas.clipRect(0.0f, (-getTranslationY()) + (this.J ? getStatusBarInset() : 0), getMeasuredWidth(), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.S && !this.j0 && !fg6.a0) {
            tta[] ttaVarArr = this.n;
            if ((view == ttaVarArr[0] || view == ttaVarArr[1] || (view == this.G0 && this.H0)) && (A0 = svb.A0()) != null) {
                tta ttaVar = view == this.G0 ? ttaVarArr[0] : (tta) view;
                if (ttaVar != null && ttaVar.getVisibility() == 0 && (ttaVar.getText() instanceof String)) {
                    TextPaint textPaint = ttaVar.getTextPaint();
                    textPaint.getFontMetricsInt(this.V);
                    textPaint.getTextBounds((String) ttaVar.getText(), 0, 1, this.a0);
                    int width = ((this.a0.width() - (A0.getIntrinsicWidth() + svb.D1)) / 2) + ttaVar.getTextStartX() + svb.D1;
                    f = 255.0f;
                    f2 = 1.0f;
                    int textStartY = ttaVar.getTextStartY() + svb.E1 + ((int) Math.ceil((ttaVar.getTextHeight() - this.a0.height()) / 2.0f)) + ((int) ((1.0f - this.G0.getScaleY()) * ul.M(8.0f)));
                    A0.setBounds(width, textStartY - A0.getIntrinsicHeight(), A0.getIntrinsicWidth() + width, textStartY);
                    A0.setAlpha((int) (ttaVar.getAlpha() * this.G0.getAlpha() * 255.0f));
                    A0.draw(canvas);
                    if (this.j1) {
                        view.invalidate();
                        invalidate();
                    }
                } else {
                    f = 255.0f;
                    f2 = 1.0f;
                }
                if (svb.G1) {
                    if (this.T == null) {
                        this.T = new kva(0);
                    }
                } else if (!this.W && this.T != null) {
                    this.T = null;
                }
                kva kvaVar = this.T;
                if (kvaVar != null) {
                    kvaVar.b(canvas, this);
                } else {
                    vm4 vm4Var = this.U;
                    if (vm4Var != null) {
                        ArrayList arrayList = (ArrayList) vm4Var.d;
                        ArrayList arrayList2 = (ArrayList) vm4Var.c;
                        if (canvas != null) {
                            int size = arrayList2.size();
                            for (int i = 0; i < size; i++) {
                                um4 um4Var2 = (um4) arrayList2.get(i);
                                Paint paint = (Paint) um4Var2.k.b;
                                paint.setColor(um4Var2.j);
                                paint.setStrokeWidth(ul.M(1.5f) * um4Var2.i);
                                paint.setAlpha((int) (um4Var2.f * f));
                                canvas.drawPoint(um4Var2.a, um4Var2.b, paint);
                            }
                            SecureRandom secureRandom = Utilities.b;
                            if (secureRandom.nextBoolean() && arrayList2.size() + 8 < 150) {
                                int i2 = ul.m;
                                float nextFloat = secureRandom.nextFloat() * getMeasuredWidth();
                                float f3 = 20.0f;
                                float nextFloat2 = (secureRandom.nextFloat() * ez6.x(20.0f, getMeasuredHeight(), i2)) + i2;
                                int nextInt = secureRandom.nextInt(4);
                                int i3 = nextInt != 0 ? nextInt != 1 ? nextInt != 2 ? nextInt != 3 ? -5752 : -15088582 : -207021 : -843755 : -13357350;
                                int i4 = 0;
                                while (i4 < 8) {
                                    SecureRandom secureRandom2 = Utilities.b;
                                    float f4 = f3;
                                    boolean z4 = drawChild;
                                    double nextInt2 = (secureRandom2.nextInt(yt7.s4) - 225) * 0.017453292519943295d;
                                    boolean z5 = z3;
                                    int i5 = i3;
                                    float cos = (float) Math.cos(nextInt2);
                                    float sin = (float) Math.sin(nextInt2);
                                    if (arrayList.isEmpty()) {
                                        um4Var = new um4(vm4Var);
                                    } else {
                                        um4Var = (um4) arrayList.get(0);
                                        arrayList.remove(0);
                                    }
                                    um4Var.a = nextFloat;
                                    um4Var.b = nextFloat2;
                                    um4Var.c = cos * 1.5f;
                                    um4Var.d = sin;
                                    i3 = i5;
                                    um4Var.j = i3;
                                    float f5 = f2;
                                    um4Var.f = f5;
                                    um4Var.h = 0.0f;
                                    um4Var.i = Math.max(f5, secureRandom2.nextFloat() * 1.5f);
                                    um4Var.g = secureRandom2.nextInt(1000) + 1000;
                                    um4Var.e = (secureRandom2.nextFloat() * 4.0f) + f4;
                                    arrayList2.add(um4Var);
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
                            long min = Math.min(17L, currentTimeMillis - vm4Var.a);
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                um4 um4Var3 = (um4) arrayList2.get(i6);
                                float f6 = um4Var3.h;
                                float f7 = um4Var3.g;
                                if (f6 >= f7) {
                                    if (arrayList.size() < 40) {
                                        arrayList.add(um4Var3);
                                    }
                                    arrayList2.remove(i6);
                                    i6--;
                                    size2--;
                                    z2 = z6;
                                } else {
                                    z2 = z6;
                                    um4Var3.f = 1.0f - ul.F.getInterpolation(f6 / f7);
                                    float f8 = um4Var3.a;
                                    float f9 = um4Var3.c;
                                    float f10 = um4Var3.e;
                                    float f11 = min;
                                    um4Var3.a = ez6.d(f9 * f10, f11, 500.0f, f8);
                                    float f12 = um4Var3.b;
                                    float f13 = um4Var3.d;
                                    um4Var3.b = (((f10 * f13) * f11) / 500.0f) + f12;
                                    um4Var3.d = (f11 / 100.0f) + f13;
                                    um4Var3.h += f11;
                                }
                                i6++;
                                z6 = z2;
                            }
                            vm4Var.a = currentTimeMillis;
                            invalidate();
                            if (U) {
                                canvas.restore();
                            }
                            return z;
                        }
                    }
                }
            }
        }
        z = drawChild;
        if (U) {
        }
        return z;
    }

    @Override // d77
    public final boolean e(t7 t7Var) {
        return false;
    }

    public final boolean f(String str) {
        if (this.G == null) {
            return false;
        }
        String str2 = this.H;
        return str2 == null ? str == null : str2.equals(str);
    }

    @Override // d77
    public final boolean g() {
        return true;
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.v0;
    }

    public s6 getActionMode() {
        return this.G;
    }

    public float getActionModeFactor() {
        u5 u5Var = this.G;
        if (u5Var != null) {
            return u5Var.getAlpha();
        }
        return 0.0f;
    }

    public FrameLayout getAdditionalSubTitleOverlayContainer() {
        return this.A1;
    }

    public tta getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public ap5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override // d77
    public int getButtonsGlassBackgroundColor() {
        rm0 rm0Var = this.W0;
        if (rm0Var != null) {
            return rm0Var.a(rm0Var.e);
        }
        return 0;
    }

    @Override // d77
    public dm0 getButtonsGlassColorProvider() {
        return this.W0;
    }

    public boolean getCastShadows() {
        return this.l0;
    }

    public int getExtraHeight() {
        return this.P;
    }

    public int getMeasuredHeightNoExtra() {
        return getMeasuredHeight() - this.P;
    }

    @Override // d77
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // d77
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // d77
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // d77
    public dm0 getMenuGlassColorProvider() {
        return this.W0;
    }

    @Override // d77
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override // d77
    public nvb getMenuResourcesProvider() {
        return this.K0;
    }

    @Override // d77
    public int getMenuRise() {
        return this.Z0;
    }

    @Override // d77
    public View getMenuView() {
        return this.F;
    }

    public boolean getOccupyStatusBar() {
        return this.J;
    }

    @Override // d77
    public jta getOpenMenuOverlay() {
        return this.a1;
    }

    public gf0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.m0;
    }

    public int getStatusBarInset() {
        int i = this.k1;
        return i >= 0 ? i : ul.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r == null || (charSequence = this.B0) == null) {
            return null;
        }
        return charSequence.toString();
    }

    public int getSubtitleColorInternal() {
        tta ttaVar = this.r;
        if (ttaVar != null) {
            return ttaVar.getTextColor();
        }
        return 0;
    }

    public tta getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        tta ttaVar = this.n[0];
        if (ttaVar == null) {
            return null;
        }
        return ttaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.w0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        tta ttaVar = this.n[0];
        if (ttaVar != null) {
            return ttaVar.getPaint().getFontMetricsInt();
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(ul.M((ul.Q1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        return textPaint.getFontMetricsInt();
    }

    public tta getTitleTextView() {
        return this.n[0];
    }

    public tta getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.G0;
    }

    @Override // d77
    public final boolean h() {
        return false;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // d77
    public final boolean i() {
        return false;
    }

    @Override // d77
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // d77
    public final lm0 k(jta jtaVar) {
        nm0 nm0Var = this.X0;
        if (nm0Var == null) {
            nm0Var = this.V0;
        }
        if (nm0Var == null) {
            return null;
        }
        lm0 c = nm0Var.c(jtaVar, null, false);
        c.q(this.W0);
        er8.r(c, ul.M(23.0f), 6.0f);
        return c;
    }

    @Override // d77
    public final boolean l() {
        return false;
    }

    public final void m() {
        if (this.B1) {
            float f = this.C1 ? 1.0f : this.G1;
            int i = this.E1;
            nvb nvbVar = this.K0;
            int w0 = i == -1 ? 0 : svb.w0(i, nvbVar);
            int i2 = this.D1;
            int w02 = i2 == -1 ? 0 : svb.w0(i2, nvbVar);
            if (w02 == 0) {
                w02 = qo2.o(w0, 0);
            }
            if (w0 == 0) {
                w0 = qo2.o(w02, 0);
            }
            setBackgroundColor(qo2.f(f, w0, w02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.M0) {
                invalidate();
            }
        }
    }

    public final void n() {
        if (fg6.a0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new Fade());
        transitionSet.addTransition(new a6((byte) 0));
        this.A0 = false;
        transitionSet.setDuration(220L);
        transitionSet.setInterpolator((TimeInterpolator) n63.f);
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void o(boolean z) {
        y92 y92Var = this.T0;
        if (y92Var == null) {
            return;
        }
        u92 u92Var = y92Var.e;
        boolean z2 = u92Var != null && u92Var.getVisibility() == 0;
        int min = Math.min(getMeasuredWidth() - ul.M(116.0f), this.T0.getVisualWidth());
        xa4 xa4Var = this.n1;
        if (z) {
            float f = min;
            if ((xa4Var.h ? xa4Var.g : xa4Var.f) != f) {
                xa4Var.a(f);
            }
        } else {
            xa4Var.c(min);
        }
        this.o1.a(z2, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.D0 = true;
        W();
        if (this.K) {
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i == 0 || this.Q0) {
                yt7.e().k(yt7.w4, new Object[0]);
            } else if (qo2.h(i) < 0.699999988079071d) {
                ul.m3((Activity) getContext(), false);
            } else {
                ul.m3((Activity) getContext(), true);
            }
        }
        hm hmVar = this.e0;
        if (er8.A(hmVar)) {
            hmVar.l(this.n[0]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.D0 = false;
        W();
        if (this.K) {
            int i = this.y;
            if (i == 0 || this.x == 0 || this.Q0) {
                yt7.e().k(yt7.w4, new Object[0]);
            } else if (qo2.h(i) < 0.699999988079071d) {
                ul.m3((Activity) getContext(), false);
            } else {
                ul.m3((Activity) getContext(), true);
            }
        }
        hm hmVar = this.e0;
        if (er8.A(hmVar)) {
            hmVar.l(null);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable A0;
        if (this.S && !this.j0 && !fg6.a0 && motionEvent.getAction() == 0 && (A0 = svb.A0()) != null && A0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.W = true;
            kva kvaVar = this.T;
            tta[] ttaVarArr = this.n;
            if (kvaVar == null) {
                this.U = null;
                this.T = new kva(0);
                ttaVarArr[0].invalidate();
                invalidate();
            } else {
                this.T = null;
                vm4 vm4Var = new vm4();
                vm4Var.c = new ArrayList();
                vm4Var.d = new ArrayList();
                Paint paint = new Paint(1);
                vm4Var.b = paint;
                paint.setStrokeWidth(ul.M(1.5f));
                paint.setColor(svb.x0(null, svb.A8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) vm4Var.d).add(new um4(vm4Var));
                }
                this.U = vm4Var;
                ttaVarArr[0].invalidate();
                invalidate();
            }
        }
        View.OnTouchListener onTouchListener = this.J0;
        return (onTouchListener != null && onTouchListener.onTouch(this, motionEvent)) || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cf, code lost:
    
        if (r13.x0 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
    
        if (r13.y0 == false) goto L62;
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
        tta[] ttaVarArr;
        int measuredWidth;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int currentActionBarHeight;
        int statusBarInset = this.J ? getStatusBarInset() : 0;
        if (this.i1 != getMeasuredWidth()) {
            this.i1 = getMeasuredWidth();
            o(this.n1.h);
        }
        ImageView imageView = this.e;
        if (imageView == null || imageView.getVisibility() == 8) {
            M = ul.M(this.Q0 ? 24.0f : ul.Q1() ? 26.0f : 18.0f);
        } else {
            ImageView imageView2 = this.e;
            imageView2.layout(0, statusBarInset, imageView2.getMeasuredWidth(), this.e.getMeasuredHeight() + statusBarInset);
            M = ul.M(this.Q0 ? 76.0f : ul.Q1() ? 80.0f : 72.0f);
        }
        int i10 = M + this.h1;
        s6 s6Var = this.F;
        if (s6Var != null && s6Var.getVisibility() != 8) {
            int M2 = this.F.p() ? ul.M(this.n0 ? 0.0f : ul.Q1() ? 74.0f : 66.0f) : getMeasuredWidth() - this.F.getMeasuredWidth();
            s6 s6Var2 = this.F;
            s6Var2.layout(M2, statusBarInset, s6Var2.getMeasuredWidth() + M2, this.F.getMeasuredHeight() + statusBarInset);
        }
        int i11 = 0;
        while (true) {
            ttaVarArr = this.n;
            if (i11 >= 2) {
                break;
            }
            tta ttaVar = ttaVarArr[i11];
            if (ttaVar != null && ttaVar.getVisibility() != 8) {
                if (this.z0) {
                    tta ttaVar2 = this.r;
                    currentActionBarHeight = (ttaVar2 != null || ttaVar2.getVisibility() == 8) ? (getCurrentActionBarHeight() - ttaVarArr[i11].getTextHeight()) / 2 : ul.M((ul.Q1() || getResources().getConfiguration().orientation != 2) ? 3.0f : 2.0f) + ul.M(2.0f) + (((getCurrentActionBarHeight() / 2) - ttaVarArr[i11].getTextHeight()) / 2);
                } else {
                    tta ttaVar22 = this.r;
                    if (ttaVar22 != null) {
                    }
                }
                int measuredWidth2 = this.I0 ? (getMeasuredWidth() - ttaVarArr[i11].getMeasuredWidth()) / 2 : i10;
                tta ttaVar3 = ttaVarArr[i11];
                int i12 = currentActionBarHeight + statusBarInset;
                ttaVar3.layout(measuredWidth2, i12 - ttaVar3.getPaddingTop(), ttaVarArr[i11].getMeasuredWidth() + measuredWidth2, ttaVarArr[i11].getPaddingBottom() + ((ttaVarArr[i11].getTextHeight() + i12) - ttaVarArr[i11].getPaddingTop()));
            }
            i11++;
        }
        if (this.A1 != null) {
            int currentActionBarHeight2 = ((((getCurrentActionBarHeight() / 2) - this.A1.getMeasuredHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - ul.M(2.0f);
            c6 c6Var = this.A1;
            int i13 = currentActionBarHeight2 + statusBarInset;
            c6Var.layout(i10, i13, c6Var.getMeasuredWidth() + i10, this.A1.getMeasuredHeight() + i13);
        }
        tta ttaVar4 = this.r;
        if (ttaVar4 != null && ttaVar4.getVisibility() != 8) {
            int currentActionBarHeight3 = ((((getCurrentActionBarHeight() / 2) - this.r.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - ul.M(2.0f);
            int measuredWidth3 = this.I0 ? (getMeasuredWidth() - this.r.getMeasuredWidth()) / 2 : i10;
            tta ttaVar5 = this.r;
            int i14 = currentActionBarHeight3 + statusBarInset;
            ttaVar5.layout(measuredWidth3, i14, ttaVar5.getMeasuredWidth() + measuredWidth3, this.r.getTextHeight() + i14);
        }
        tta ttaVar6 = this.s;
        if (ttaVar6 != null && ttaVar6.getVisibility() != 8) {
            int currentActionBarHeight4 = (((getCurrentActionBarHeight() / 2) - this.s.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2);
            if (!ul.Q1()) {
                int i15 = getResources().getConfiguration().orientation;
            }
            int M3 = currentActionBarHeight4 - ul.M(1.0f);
            tta ttaVar7 = this.s;
            int i16 = M3 + statusBarInset;
            ttaVar7.layout(i10, i16, ttaVar7.getMeasuredWidth() + i10, this.s.getTextHeight() + i16);
        }
        gf0 gf0Var = this.f;
        if (gf0Var != null) {
            gf0Var.layout(ul.M(64.0f), ((getCurrentActionBarHeight() - this.f.getMeasuredHeight()) / 2) + statusBarInset, this.f.getMeasuredWidth() + ul.M(64.0f), ((this.f.getMeasuredHeight() + getCurrentActionBarHeight()) / 2) + statusBarInset);
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && childAt != ttaVarArr[0] && childAt != ttaVarArr[1] && childAt != this.A1 && childAt != this.r && childAt != this.F && childAt != this.e && childAt != this.s && childAt != this.f) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth4 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i18 = layoutParams.gravity;
                if (i18 == -1) {
                    i18 = 51;
                }
                int i19 = i18 & yt7.w1;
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
        tta[] ttaVarArr;
        tta ttaVar;
        int i3;
        tta ttaVar2;
        tta ttaVar3;
        tta ttaVar4;
        c6 c6Var;
        tta ttaVar5;
        int makeMeasureSpec;
        a aVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int currentActionBarHeight = getCurrentActionBarHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(currentActionBarHeight, TLObject.FLAG_30);
        int i4 = 1;
        aVar.I = true;
        View view = aVar.w;
        if (view != null) {
            ((FrameLayout.LayoutParams) view.getLayoutParams()).height = aVar.getStatusBarInset();
        }
        u5 u5Var = aVar.G;
        if (u5Var != null) {
            u5Var.setPadding(0, aVar.J ? aVar.getStatusBarInset() : 0, 0, 0);
        }
        aVar.I = false;
        aVar.setMeasuredDimension(size, currentActionBarHeight + (aVar.J ? aVar.getStatusBarInset() : 0) + aVar.P);
        ImageView imageView = aVar.e;
        if (imageView == null || imageView.getVisibility() == 8) {
            M = ul.M(ul.Q1() ? 26.0f : 18.0f);
        } else {
            aVar.e.measure(View.MeasureSpec.makeMeasureSpec(ul.M(54.0f), TLObject.FLAG_30), makeMeasureSpec2);
            M = ul.M(ul.Q1() ? 80.0f : 72.0f);
        }
        s6 s6Var = aVar.F;
        if (s6Var != null && s6Var.getVisibility() != 8) {
            float f = 66.0f;
            if (aVar.F.p() && !aVar.o0) {
                aVar.F.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), makeMeasureSpec2);
                int k = aVar.F.k();
                if (aVar.n0) {
                    f = 0.0f;
                } else if (ul.Q1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(aVar.F.k() + (size - ul.M(f)), TLObject.FLAG_30);
                if (!aVar.E) {
                    aVar.F.r(-k);
                }
            } else if (aVar.o0) {
                if (aVar.n0) {
                    f = 0.0f;
                } else if (ul.Q1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = er8.f(f, size, TLObject.FLAG_30);
                if (!aVar.E) {
                    aVar.F.r(0.0f);
                }
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31);
                if (!aVar.E) {
                    aVar.F.r(0.0f);
                }
            }
            aVar.F.measure(makeMeasureSpec, makeMeasureSpec2);
        }
        int i5 = 0;
        while (true) {
            ttaVarArr = aVar.n;
            if (i5 >= 2) {
                break;
            }
            tta ttaVar6 = ttaVarArr[0];
            if ((ttaVar6 == null || ttaVar6.getVisibility() == 8) && ((ttaVar = aVar.r) == null || ttaVar.getVisibility() == 8)) {
                i3 = i4;
            } else {
                s6 s6Var2 = aVar.F;
                int measuredWidth = s6Var2 != null ? s6Var2.getMeasuredWidth() : 0;
                int max = Math.max(aVar.I0 ? size - (Math.max(M, (ul.M(16.0f) + measuredWidth) + aVar.b0) << i4) : ez6.x(16.0f, size - measuredWidth, M) - aVar.b0, 0);
                int i6 = 20;
                if (!aVar.z0 ? i5 == i4 : i5 == 0) {
                    if (aVar.x0 && aVar.y0) {
                        tta ttaVar7 = ttaVarArr[i5];
                        i3 = i4;
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!ul.Q1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        ttaVar7.setTextSize(i6);
                        ttaVar3 = ttaVarArr[i5];
                        if (ttaVar3 != null && ttaVar3.getVisibility() != 8) {
                            ttaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ttaVarArr[i5].getPaddingBottom() + ttaVarArr[i5].getPaddingTop() + ul.M(24.0f), TLObject.FLAG_31));
                            if (aVar.A0) {
                                ttaVarArr[i5].setPivotX(0.0f);
                                ttaVarArr[i5].setPivotY(0.0f);
                            } else {
                                CharSequence text = ttaVarArr[i5].getText();
                                tta ttaVar8 = ttaVarArr[i5];
                                ttaVar8.setPivotX(ttaVar8.getTextPaint().measureText(text, 0, text.length()) / 2.0f);
                                ttaVarArr[i5].setPivotY(ul.M(24.0f) >> 1);
                            }
                        }
                        ttaVar4 = aVar.r;
                        if (ttaVar4 != null && ttaVar4.getVisibility() != 8) {
                            aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_31));
                        }
                        c6Var = aVar.A1;
                        if (c6Var != null) {
                            c6Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                        }
                        ttaVar5 = aVar.s;
                        if (ttaVar5 != null && ttaVar5.getVisibility() != 8) {
                            aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_31));
                        }
                    }
                }
                i3 = i4;
                tta ttaVar9 = ttaVarArr[0];
                if (ttaVar9 == null || ttaVar9.getVisibility() == 8 || (ttaVar2 = aVar.r) == null || ttaVar2.getVisibility() == 8) {
                    tta ttaVar10 = ttaVarArr[i5];
                    if (ttaVar10 != null && ttaVar10.getVisibility() != 8) {
                        tta ttaVar11 = ttaVarArr[i5];
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!ul.Q1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        ttaVar11.setTextSize(i6);
                    }
                    tta ttaVar12 = aVar.r;
                    if (ttaVar12 != null && ttaVar12.getVisibility() != 8) {
                        aVar.r.setTextSize((ul.Q1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                    tta ttaVar13 = aVar.s;
                    if (ttaVar13 != null) {
                        ttaVar13.setTextSize((ul.Q1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                } else {
                    tta ttaVar14 = ttaVarArr[i5];
                    if (ttaVar14 != null) {
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!ul.Q1()) {
                            i6 = 18;
                        }
                        ttaVar14.setTextSize(i6);
                    }
                    aVar.r.setTextSize(ul.Q1() ? 16 : 14);
                    tta ttaVar15 = aVar.s;
                    if (ttaVar15 != null) {
                        ttaVar15.setTextSize(ul.Q1() ? 16 : 14);
                    }
                }
                ttaVar3 = ttaVarArr[i5];
                if (ttaVar3 != null) {
                    ttaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ttaVarArr[i5].getPaddingBottom() + ttaVarArr[i5].getPaddingTop() + ul.M(24.0f), TLObject.FLAG_31));
                    if (aVar.A0) {
                    }
                }
                ttaVar4 = aVar.r;
                if (ttaVar4 != null) {
                    aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_31));
                }
                c6Var = aVar.A1;
                if (c6Var != null) {
                }
                ttaVar5 = aVar.s;
                if (ttaVar5 != null) {
                    aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_31));
                }
            }
            i5++;
            i4 = i3;
        }
        int i7 = i4;
        gf0 gf0Var = aVar.f;
        if (gf0Var != null) {
            gf0Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(42.0f), TLObject.FLAG_30));
        }
        int childCount = aVar.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = aVar.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != ttaVarArr[0] && childAt != ttaVarArr[i7] && childAt != aVar.A1 && childAt != aVar.r && childAt != aVar.F && childAt != aVar.e && childAt != aVar.s && childAt != aVar.f) {
                aVar.measureChildWithMargins(childAt, i, 0, View.MeasureSpec.makeMeasureSpec(aVar.getMeasuredHeight(), TLObject.FLAG_30), 0);
            }
            i8++;
            aVar = this;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.O) {
            return false;
        }
        return super.onTouchEvent(motionEvent) || this.N;
    }

    public final void p() {
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            int i = ((drawable instanceof je0) || (drawable instanceof w67)) ? 2 : 0;
            if (this.e.getLayerType() != i) {
                this.e.setLayerType(i, null);
                this.e.invalidate();
            }
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        invalidate();
    }

    public final void r() {
        s6 s6Var = this.F;
        int max = Math.max(0, s6Var != null ? (s6Var.getItemsWidth() - ul.M(1.0f)) - ul.M(1.0f) : 0);
        u5 u5Var = this.G;
        int max2 = Math.max(0, u5Var != null ? (u5Var.getItemsWidth() - ul.M(1.0f)) - ul.M(1.0f) : 0);
        Typeface typeface = ul.a;
        if (this.K) {
            max = max2;
        }
        this.q1.a(max > 0, this.v1);
        xa4 xa4Var = this.p1;
        float f = max;
        if ((xa4Var.h ? xa4Var.g : xa4Var.f) != f) {
            if (this.v1) {
                xa4Var.a(f);
            } else {
                xa4Var.c(f);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public void s(boolean z) {
        s6 s6Var;
        if (!this.o0 || (s6Var = this.F) == null) {
            return;
        }
        s6Var.i(z);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.v0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.G;
        if (u5Var != null) {
            pwb pwbVar = qwb.a;
            u5Var.setTag(R.id.theme_bind, null);
            this.G.setBackgroundColor(i);
        }
    }

    public void setActionModeOverrideColor(int i) {
        this.x = i;
    }

    public void setActionModeTopColor(int i) {
        View view = this.w;
        if (view != null) {
            qwb.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(q5a q5aVar) {
        int i = svb.a7;
        int i2 = svb.s8;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = ul.Q1();
        m();
        qg2 qg2Var = new qg2(this, q5aVar, (byte) 18);
        q5aVar.M.add(qg2Var);
        if (this.B1) {
            qg2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = q5aVar.canScrollVertically(-1);
        this.F1 = !canScrollVertically;
        this.G1 = !canScrollVertically ? 1.0f : 0.0f;
        m();
    }

    public void setAddToContainer(boolean z) {
        this.L = z;
    }

    public void setAdditionalTextLeft(int i) {
        this.h1 = i;
    }

    public void setAllowOverlayTitle(boolean z) {
        this.c0 = z;
    }

    public void setBackButtonContentDescription(CharSequence charSequence) {
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setBackButtonDrawable(Drawable drawable) {
        if (this.e == null) {
            w();
        }
        this.e.setVisibility(drawable == null ? 8 : 0);
        ImageView imageView = this.e;
        this.h = drawable;
        imageView.setImageDrawable(drawable);
        if (drawable instanceof je0) {
            je0 je0Var = (je0) drawable;
            je0Var.c(false, C() ? 1.0f : 0.0f);
            je0Var.b(this.t0);
            je0Var.a(this.s0);
        } else if (drawable instanceof w67) {
            w67 w67Var = (w67) drawable;
            w67Var.k = this.y;
            w67Var.j = this.s0;
        } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
        }
        if (this.d1) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
        }
        p();
    }

    public void setBackButtonImage(int i) {
        if (this.e == null) {
            w();
        }
        this.e.setVisibility(i == 0 ? 8 : 0);
        this.e.setImageResource(i);
        this.e.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
        p();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.y = i;
        if (!this.M0) {
            super.setBackgroundColor(i);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof w67) {
                ((w67) drawable).k = i;
            }
        }
    }

    public void setCastShadows(boolean z) {
        if (this.l0 != z && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
            invalidate();
        }
        this.l0 = z;
    }

    public void setCenterTitleAndGlass(boolean z) {
        if (this.I0 == z) {
            return;
        }
        this.I0 = z;
        tta[] ttaVarArr = this.n;
        int length = ttaVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            tta ttaVar = ttaVarArr[i];
            if (ttaVar != null) {
                ttaVar.setGravity(z ? 17 : 19);
            }
            i++;
        }
        tta ttaVar2 = this.r;
        if (ttaVar2 != null) {
            ttaVar2.setGravity(z ? 17 : 19);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(y92 y92Var) {
        this.T0 = y92Var;
    }

    public void setClipContent(boolean z) {
        this.M = z;
    }

    public void setDrawBackButton(boolean z) {
        this.C0 = z;
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.invalidate();
        }
    }

    public void setDrawBlurBackground(e6 e6Var) {
        this.M0 = true;
        this.L0 = e6Var;
        setBackground(null);
    }

    public void setDrawGlassTitle(boolean z) {
        if (this.x1 != z) {
            this.x1 = z;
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
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setEnabled(z);
        }
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        this.P = i;
        u5 u5Var = this.G;
        if (u5Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u5Var.getLayoutParams();
            layoutParams.bottomMargin = this.P;
            this.G.setLayoutParams(layoutParams);
        }
    }

    public void setForceSkipTouches(boolean z) {
        this.O = z;
    }

    public void setForcedMenuMinWidth(int i) {
        this.u1 = true;
        if (this.s1 != i) {
            this.s1 = i;
            invalidate();
        }
    }

    public void setForcedMenuWidth(int i) {
        this.t1 = true;
        if (this.r1 != i) {
            this.r1 = i;
            invalidate();
        }
    }

    public void setGlassCenterAlpha(int i) {
        if (this.z1 != i) {
            this.z1 = i;
            invalidate();
        }
        lm0 lm0Var = this.a;
        if (lm0Var == null || lm0Var.c == i) {
            return;
        }
        lm0Var.setAlpha(i);
        invalidate();
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.J0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.N = z;
    }

    @Override // d77
    public void setMenuGlassFrostedProgress(float f) {
        o35 o35Var = this.Y0;
        if (o35Var != null) {
            o35Var.j(f);
        }
    }

    public void setMenuOffsetSuppressed(boolean z) {
        this.E = z;
    }

    public void setMenuRise(int i) {
        this.Z0 = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.J = z;
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setPadding(0, z ? getStatusBarInset() : 0, 0, 0);
        }
    }

    public void setOnActionModeFactorChangeListener(Runnable runnable) {
        this.e1 = runnable;
    }

    public void setOverlayTitleAnimation(boolean z) {
        this.x0 = z;
    }

    public void setRightDrawableOnClick(View.OnClickListener onClickListener) {
        this.f0 = onClickListener;
        tta[] ttaVarArr = this.n;
        tta ttaVar = ttaVarArr[0];
        if (ttaVar != null) {
            ttaVar.setRightDrawableOnClick(onClickListener);
        }
        tta ttaVar2 = ttaVarArr[1];
        if (ttaVar2 != null) {
            ttaVar2.setRightDrawableOnClick(this.f0);
        }
    }

    public void setSearchAvatarImageView(gf0 gf0Var) {
        gf0 gf0Var2 = this.f;
        if (gf0Var2 != gf0Var) {
            if (gf0Var2 != null) {
                removeView(gf0Var2);
            }
            this.f = gf0Var;
            if (gf0Var != null) {
                addView(gf0Var);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setSearchCursorColor(i);
        }
    }

    public void setSearchFactor(float f) {
        if (this.m1 != f) {
            this.m1 = f;
            invalidate();
        }
    }

    public void setSearchFieldText(String str) {
        this.F.setSearchFieldText(str);
    }

    public void setSearchFilter(xk4 xk4Var) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setFilter(xk4Var);
        }
    }

    public void setShadowAlpha(int i) {
        if (this.m0 == i) {
            return;
        }
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
            invalidate();
        }
        this.m0 = i;
    }

    public void setSkipDrawChild(boolean z) {
        if (this.l1 != z) {
            this.l1 = z;
            invalidate();
        }
    }

    public void setStatusBarInsetOverride(int i) {
        if (this.k1 != i) {
            this.k1 = i;
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.setPadding(0, this.J ? getStatusBarInset() : 0, 0, 0);
            }
            requestLayout();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (charSequence != null && this.r == null) {
            y();
        }
        if (this.r != null) {
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            this.r.setVisibility((isEmpty || this.o0) ? 8 : 0);
            this.r.setAlpha(1.0f);
            if (!isEmpty) {
                this.r.l(charSequence, false);
            }
            this.B0 = charSequence;
        }
    }

    public void setSubtitleColor(int i) {
        if (this.r == null) {
            y();
        }
        qwb.q(this.r);
        this.r.setTextColor(i);
    }

    public void setSupportsHolidayImage(boolean z) {
        this.S = z;
        if (z) {
            this.V = new Paint.FontMetricsInt();
            this.a0 = new Rect();
        }
        invalidate();
    }

    public void setTitle(CharSequence charSequence) {
        Q(charSequence, null);
    }

    public void setTitleActionRunnable(Runnable runnable) {
        this.k0 = runnable;
        this.i0 = runnable;
    }

    public void setTitleColor(int i) {
        tta[] ttaVarArr = this.n;
        if (ttaVarArr[0] == null) {
            z(0);
        }
        this.w0 = i;
        qwb.q(ttaVarArr[0]);
        ttaVarArr[0].setTextColor(i);
        ttaVarArr[0].setEmojiColor(i);
        tta ttaVar = ttaVarArr[1];
        if (ttaVar != null) {
            qwb.q(ttaVar);
            ttaVarArr[1].setTextColor(i);
            ttaVarArr[1].setEmojiColor(i);
        }
    }

    public void setTitleRightMargin(int i) {
        this.b0 = i;
    }

    public void setTitleScrollNonFitText(boolean z) {
        this.n[0].setScrollNonFitText(z);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        if (this.M) {
            invalidate();
        }
    }

    public final s6 t() {
        return u(null);
    }

    public final s6 u(String str) {
        boolean f = f(str);
        u5 u5Var = this.G;
        if (f) {
            return u5Var;
        }
        if (u5Var != null) {
            removeView(u5Var);
            this.G = null;
        }
        this.H = str;
        u5 u5Var2 = new u5(this, getContext(), this);
        this.G = u5Var2;
        u5Var2.setTranslationX(this.Q0 ? -ul.M(10.0f) : 0.0f);
        this.G.setGlassMode(this.Q0);
        u5 u5Var3 = this.G;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.Q0) {
            qwb.h(svb.w8, this.K0, this.G);
        }
        addView(this.G, indexOfChild(this.e));
        this.G.setPadding(0, this.J ? getStatusBarInset() : 0, 0, 0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.G.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.bottomMargin = this.P;
        layoutParams.gravity = 5;
        this.G.setLayoutParams(layoutParams);
        this.G.setVisibility(4);
        return this.G;
    }

    @Override // kvb
    public final void updateColors() {
        m();
        lm0 lm0Var = this.a;
        if (lm0Var != null) {
            lm0Var.updateColors();
        }
        lm0 lm0Var2 = this.c;
        if (lm0Var2 != null) {
            lm0Var2.updateColors();
        }
        lm0 lm0Var3 = this.b;
        if (lm0Var3 != null) {
            lm0Var3.updateColors();
        }
        c6 c6Var = this.A1;
        if (c6Var != null) {
            c6Var.c();
        }
    }

    public final void v() {
        if (this.s != null) {
            return;
        }
        tta ttaVar = new tta(getContext());
        this.s = ttaVar;
        ttaVar.setGravity(3);
        this.s.setVisibility(8);
        qwb.W(this.s, svb.B8, this.K0);
        addView(this.s, 0, n0f.e(-2, -2, 51));
    }

    public final void w() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(svb.f0(this.q0, 1, -1));
        this.e.setPadding(ul.M(1.0f), 0, 0, 0);
        addView(this.e, n0f.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(fg6.M0(2131754874, null));
    }

    public final s6 x() {
        s6 s6Var = this.F;
        if (s6Var != null) {
            return s6Var;
        }
        s6 s6Var2 = new s6(getContext(), this);
        this.F = s6Var2;
        addView(s6Var2, 0, n0f.e(-2, -1, 5));
        return this.F;
    }

    public final void y() {
        if (this.r != null) {
            return;
        }
        tta ttaVar = new tta(getContext());
        this.r = ttaVar;
        ttaVar.setGravity(3);
        this.r.setVisibility(8);
        qwb.W(this.r, svb.B8, this.K0);
        addView(this.r, 0, n0f.e(-2, -2, 51));
    }

    public final void z(int i) {
        tta[] ttaVarArr = this.n;
        if (ttaVarArr[i] != null) {
            return;
        }
        tta ttaVar = new tta(getContext());
        ttaVarArr[i] = ttaVar;
        ttaVar.setGravity(this.I0 ? 17 : 19);
        int i2 = this.w0;
        if (i2 != 0) {
            ttaVarArr[i].setTextColor(i2);
        } else {
            qwb.W(ttaVarArr[i], svb.A8, this.K0);
        }
        tta ttaVar2 = ttaVarArr[i];
        ttaVar2.setEmojiColor(ttaVar2.getTextColor());
        ttaVarArr[i].setTypeface(ul.o());
        ttaVarArr[i].setDrawablePadding(ul.M(4.0f));
        ttaVarArr[i].setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        ttaVarArr[i].setRightDrawableTopPadding(-ul.M(1.0f));
        if (this.H0) {
            this.G0.addView(ttaVarArr[i], 0, n0f.e(-2, -2, 51));
        } else {
            addView(ttaVarArr[i], 0, n0f.e(-2, -2, 51));
        }
    }

    @Override // d77
    public View getMenuHostView() {
        return this;
    }

    @Override // wa4
    public final void J(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        I(recyclerView, svb.a7, svb.s8);
    }
}

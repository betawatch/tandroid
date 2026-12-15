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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class a extends FrameLayout implements nb4, oxb, q87 {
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
    public final rxb K0;
    public boolean L;
    public e6 L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public final Paint N0;
    public boolean O;
    public final Rect O0;
    public int P;
    public final tl4 P0;
    public AnimatorSet Q;
    public boolean Q0;
    public View[] R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public jxa T;
    public aa2 T0;
    public mn4 U;
    public boolean U0;
    public Paint.FontMetricsInt V;
    public tm0 V0;
    public boolean W;
    public xm0 W0;
    public tm0 X0;
    public h55 Y0;
    public int Z0;
    public rm0 a;
    public Rect a0;
    public hva a1;
    public rm0 b;
    public int b0;
    public t7 b1;
    public rm0 c;
    public boolean c0;
    public final RectF c1;
    public final yq5 d;
    public CharSequence d0;
    public boolean d1;
    public ImageView e;
    public om e0;
    public Runnable e1;
    public mf0 f;
    public View.OnClickListener f0;
    public fv9 f1;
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
    public final sva[] n;
    public boolean n0;
    public final ob4 n1;
    public boolean o0;
    public final on0 o1;
    public float p0;
    public final ob4 p1;
    public int q0;
    public final on0 q1;
    public sva r;
    public int r0;
    public int r1;
    public sva s;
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

    public a(Context context, rxb rxbVar) {
        super(context);
        this.d = yq5.a;
        this.n = new sva[2];
        this.J = true;
        this.L = true;
        this.N = true;
        this.h0 = new Object[3];
        this.l0 = true;
        this.m0 = ov7.d4;
        this.w0 = 0;
        this.N0 = new Paint();
        this.O0 = new Rect();
        this.P0 = new tl4(this);
        this.c1 = new RectF();
        this.k1 = -1;
        f73 f73Var = f73.h;
        this.n1 = new ob4(0, this, f73Var, 380L);
        this.o1 = new on0(0, this, f73Var, 380L, false);
        this.p1 = new ob4(0, this, f73Var, 320L);
        this.q1 = new on0(0, this, f73Var, 320L, false);
        this.x1 = true;
        this.z1 = ov7.d4;
        this.F1 = true;
        this.G1 = 1.0f;
        this.K0 = rxbVar;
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
        if (bm.R1()) {
            return bm.M(58.0f);
        }
        Point point = bm.q;
        return point.x > point.y ? bm.M(48.0f) : bm.M(56.0f);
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
        q();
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
        sva[] svaVarArr = this.n;
        if (!z) {
            sva svaVar = svaVarArr[0];
            if (svaVar != null) {
                arrayList.add(ObjectAnimator.ofFloat(svaVar, (Property<sva, Float>) property, 1.0f));
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<sva, Float>) property, 1.0f));
            }
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(s6Var, (Property<s6, Float>) property, 1.0f));
        }
        int i3 = this.y;
        if (i3 == 0 || this.Q0) {
            ov7.e().k(ov7.w4, new Object[0]);
        } else if (hp2.h(i3) < 0.699999988079071d) {
            bm.n3((Activity) getContext(), false);
        } else {
            bm.n3((Activity) getContext(), true);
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
            sva svaVar2 = svaVarArr[0];
            if (svaVar2 != null) {
                svaVar2.setVisibility(0);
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
            if (drawable instanceof pe0) {
                ((pe0) drawable).c(true, 0.0f);
            }
            this.e.setBackgroundDrawable(vxb.c0(this.q0, 1, -1));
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

    public void G(boolean z) {
        Property property;
        this.o0 = z;
        q();
        AnimatorSet animatorSet = this.g1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.g1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        boolean E = E();
        if (!E) {
            sva svaVar = this.n[0];
            if (svaVar != null) {
                arrayList.add(svaVar);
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
        mf0 mf0Var = this.f;
        if (mf0Var != null) {
            mf0Var.setVisibility(0);
            this.g1.playTogether(ObjectAnimator.ofFloat(this.f, (Property<mf0, Float>) property, z ? 1.0f : 0.0f));
        }
        this.A0 = true;
        requestLayout();
        this.g1.addListener(new x5(this, arrayList, z, E));
        this.g1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof j87) {
                j87 j87Var = (j87) drawable;
                j87Var.h = true;
                j87Var.a(true, z ? 1.0f : 0.0f);
            }
        }
    }

    public final void H() {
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

    public void I(String str) {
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
                            s6Var.b.G(t7Var.T(z2));
                        }
                        t7Var.P("", false);
                        t7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void J(RecyclerView recyclerView, int i, int i2) {
        this.D1 = i;
        this.E1 = i2;
        this.C1 = bm.R1();
        ch2 ch2Var = new ch2(this, recyclerView, (byte) 19);
        recyclerView.k(new y(ch2Var, (byte) 1));
        if (this.B1) {
            ch2Var.run();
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
                imageView.setBackgroundDrawable(vxb.c0(i, 1, -1));
            }
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.r();
                return;
            }
            return;
        }
        this.q0 = i;
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(vxb.c0(i, 1, -1));
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.r();
        }
    }

    public void L(int i, boolean z) {
        if (z) {
            this.t0 = i;
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.s();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof pe0) {
                    ((pe0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.s0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof pe0) {
                    ((pe0) drawable2).a(i);
                } else if (drawable2 instanceof j87) {
                    ((j87) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            s6 s6Var = this.F;
            if (s6Var != null) {
                s6Var.s();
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

    public final void Q(CharSequence charSequence, om omVar) {
        sva[] svaVarArr = this.n;
        if (charSequence != null && svaVarArr[0] == null) {
            z(0);
        }
        sva svaVar = svaVarArr[0];
        if (svaVar != null) {
            svaVar.setVisibility((charSequence == null || this.o0) ? 4 : 0);
            sva svaVar2 = svaVarArr[0];
            this.d0 = charSequence;
            svaVar2.k(charSequence);
            if (this.D0) {
                om omVar2 = this.e0;
                if (zs8.B(omVar2)) {
                    omVar2.l(null);
                }
            }
            sva svaVar3 = svaVarArr[0];
            this.e0 = omVar;
            svaVar3.i(omVar);
            if (this.D0) {
                om omVar3 = this.e0;
                if (zs8.B(omVar3)) {
                    omVar3.l(svaVarArr[0]);
                }
            }
            svaVarArr[0].setRightDrawableOnClick(this.f0);
        }
        this.z0 = false;
    }

    public final void R(CharSequence charSequence, boolean z, long j, f73 f73Var) {
        sva[] svaVarArr = this.n;
        byte b = 0;
        if (svaVarArr[0] == null || charSequence == null) {
            setTitle(charSequence);
            return;
        }
        boolean z2 = this.x0 && !TextUtils.isEmpty(this.B0);
        if (z2) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.setAlpha(0.0f);
            }
            zs8.t(this.r.animate(), z ? 0.0f : 1.0f, 220L);
        }
        sva svaVar = svaVarArr[1];
        if (svaVar != null) {
            if (svaVar.getParent() != null) {
                ((ViewGroup) svaVarArr[1].getParent()).removeView(svaVarArr[1]);
            }
            svaVarArr[1] = null;
        }
        svaVarArr[1] = svaVarArr[0];
        svaVarArr[0] = null;
        setTitle(charSequence);
        this.z0 = z;
        svaVarArr[0].setAlpha(0.0f);
        if (!z2) {
            sva svaVar2 = svaVarArr[0];
            int M = bm.M(20.0f);
            if (!z) {
                M = -M;
            }
            svaVar2.setTranslationY(M);
        }
        ViewPropertyAnimator duration = svaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
        if (f73Var != null) {
            duration.setInterpolator(f73Var);
        }
        duration.start();
        this.y0 = true;
        ViewPropertyAnimator alpha = svaVarArr[1].animate().alpha(0.0f);
        if (!z2) {
            int M2 = bm.M(20.0f);
            if (z) {
                M2 = -M2;
            }
            alpha.translationY(M2);
        }
        if (f73Var != null) {
            alpha.setInterpolator(f73Var);
        }
        alpha.setDuration(j).setListener(new y5(this, z2, z, b)).start();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(String str, int i, Runnable runnable) {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        a54 a54Var;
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
        om omVar = null;
        if (this.A1 != null) {
            this.A1.a(i == 2131751764 ? bm.H2(fi6.M0(2131743669, null), true, bm.M(2.6666667f), bm.M(2.0f)) : null, true);
        }
        if (str != null) {
            charSequence = fi6.M0(i, str);
        } else {
            CharSequence charSequence3 = this.d0;
            omVar = this.e0;
            charSequence = charSequence3;
        }
        tl4 tl4Var = this.P0;
        if (str == null || (indexOf = TextUtils.indexOf(charSequence, "...")) < 0) {
            z = false;
            charSequence2 = charSequence;
        } else {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            tl4Var.M(valueOf, indexOf);
            z = true;
            charSequence2 = valueOf;
        }
        this.j0 = str != null;
        sva[] svaVarArr = this.n;
        if ((charSequence2 == null || svaVarArr[0] != 0) && getMeasuredWidth() != 0 && ((a54Var = svaVarArr[0]) == 0 || a54Var.getVisibility() == 0)) {
            a54 a54Var2 = svaVarArr[0];
            if (a54Var2 != 0) {
                a54Var2.animate().cancel();
                a54 a54Var3 = svaVarArr[1];
                if (a54Var3 != 0) {
                    a54Var3.animate().cancel();
                }
                if (svaVarArr[1] == 0) {
                    z(1);
                }
                svaVarArr[1].k(charSequence2);
                svaVarArr[1].setDrawablePadding(bm.M(4.0f));
                svaVarArr[1].i(omVar);
                svaVarArr[1].setRightDrawableOnClick(this.f0);
                if (zs8.B(omVar)) {
                    omVar.l(svaVarArr[1]);
                }
                if (z) {
                    tl4Var.c(svaVarArr[1]);
                }
                this.j1 = true;
                float alpha = svaVarArr[0].getAlpha();
                a54 a54Var4 = svaVarArr[1];
                svaVarArr[1] = svaVarArr[0];
                svaVarArr[0] = a54Var4;
                a54Var4.setAlpha(0.0f);
                svaVarArr[0].setTranslationY(-bm.M(20.0f));
                svaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                ViewPropertyAnimator alpha2 = svaVarArr[1].animate().alpha(0.0f);
                if (this.r == null) {
                    alpha2.translationY(bm.M(20.0f));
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
                svaVarArr[0].invalidate();
                invalidate();
            }
            svaVarArr[0].k(charSequence2);
            svaVarArr[0].setDrawablePadding(bm.M(4.0f));
            svaVarArr[0].i(omVar);
            svaVarArr[0].setRightDrawableOnClick(this.f0);
            if (zs8.B(omVar)) {
                omVar.l(svaVarArr[0]);
            }
            if (z) {
                tl4Var.c(svaVarArr[0]);
            } else {
                tl4Var.F(svaVarArr[0]);
            }
        }
        if (runnable == null) {
            runnable = this.i0;
        }
        this.k0 = runnable;
    }

    public final void T(tm0 tm0Var, xm0 xm0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.Q0 = true;
        this.S0 = z;
        this.V0 = tm0Var;
        this.W0 = xm0Var;
        rm0 c = tm0Var.c(this, null, false);
        c.q(xm0Var);
        c.r(bm.M(6.0f));
        this.a = c;
        if (z) {
            c.t(bm.M(18.33f), bm.M(23.0f), bm.M(23.0f), bm.M(18.33f));
        } else {
            c.s(bm.M(23.0f));
        }
        rm0 c2 = tm0Var.c(this, null, false);
        c2.q(xm0Var);
        zs8.s(c2, bm.M(23.0f), 6.0f);
        this.b = c2;
        rm0 c3 = tm0Var.c(this, null, false);
        c3.q(xm0Var);
        zs8.s(c3, bm.M(23.0f), 6.0f);
        this.c = c3;
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setTranslationX(-bm.M(10.0f));
            this.F.setGlassMode(true);
        }
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setTranslationX(-bm.M(10.0f));
            this.G.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(bm.M(2.0f));
        }
    }

    public boolean U(View view) {
        if (this.M) {
            sva[] svaVarArr = this.n;
            if (view == svaVarArr[0] || view == svaVarArr[1] || view == this.r || view == this.F || view == this.e || view == this.s || view == this.G0) {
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
        q();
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
                sva svaVar = this.n[0];
                if (svaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(svaVar, (Property<sva, Float>) property, 0.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<sva, Float>) property, 0.0f));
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
            ov7.e().k(ov7.w4, new Object[0]);
        } else if (hp2.h(i) < 0.699999988079071d) {
            bm.n3((Activity) getContext(), false);
        } else {
            bm.n3((Activity) getContext(), true);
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
            if (drawable instanceof pe0) {
                ((pe0) drawable).c(true, 1.0f);
            }
            this.e.setBackgroundDrawable(vxb.c0(this.r0, 1, -1));
        }
    }

    public final void W() {
        boolean z = this.D0 && this.E0;
        if (this.F0 != z) {
            this.F0 = z;
            tl4 tl4Var = this.P0;
            if (!z) {
                tl4Var.a = false;
                ((AnimatorSet) tl4Var.d).cancel();
                return;
            }
            tl4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) tl4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // q87
    public final boolean a() {
        return false;
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.E1));
        hashSet.add(Integer.valueOf(this.D1));
    }

    @Override // q87
    public final void b(hva hvaVar, t7 t7Var) {
        this.a1 = hvaVar;
        this.b1 = t7Var;
        invalidate();
    }

    @Override // q87
    public final boolean c(t7 t7Var, RectF rectF) {
        int M = bm.M(6.0f);
        if (t7Var.getParent() == this.F && this.c != null && !this.w1 && !this.R0 && this.m1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f = M;
            rectF.inset(f, f);
            return true;
        }
        float M2 = bm.M(46.0f) / 2.0f;
        View view = (View) t7Var.getParent();
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + (view != null ? view.getX() : 0.0f);
        float height = ((getHeight() - this.P) - ((getCurrentActionBarHeight() + r0) / 2.0f)) + M2;
        rectF.set(width - M2, height - M2, width + M2, height + M2);
        return false;
    }

    public final boolean d(String str) {
        if (this.G == null) {
            return false;
        }
        String str2 = this.H;
        return str2 == null ? str == null : str2.equals(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i;
        t7 t7Var;
        sva[] svaVarArr;
        sva svaVar;
        int M = bm.M(6.0f);
        int M2 = bm.M(46.0f);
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
        rm0 rm0Var = this.a;
        on0 on0Var = this.q1;
        if (rm0Var == null || this.R0 || !this.x1) {
            i = 0;
        } else if (this.I0 && (svaVar = (svaVarArr = this.n)[0]) != null && svaVar.getVisibility() == 0) {
            i = 0;
            int M3 = bm.M(48.0f) + ((int) Math.ceil(svaVarArr[0].getTextWidth())) + i3;
            int round = Math.round(svaVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
            this.a.setBounds(round, height, M3 + round, i4);
            if (!this.U0) {
                this.a.draw(canvas);
            }
        } else {
            i = 0;
            int i5 = ((this.t1 || this.u1) ? i2 > 0 ? M : 0 : (int) (M * on0Var.e)) + i2;
            int i6 = M + M2;
            int max = Math.max(i5, i6);
            aa2 aa2Var = this.T0;
            on0 on0Var2 = this.o1;
            int X1 = bm.X1(aa2Var == null ? 0.0f : 1.0f - on0Var2.e, i5, max);
            int X12 = bm.X1(this.T0 != null ? 1.0f - on0Var2.e : 0.0f, z ? i6 : 0, i6);
            int width = getWidth() - X1;
            int i7 = width - X12;
            if (this.T0 != null) {
                int X13 = bm.X1(Math.max(this.m1, actionModeFactor), Math.min(i7, ((int) this.n1.f) + i3), i7);
                X12 = ((width + X12) - X13) / 2;
                width = X12 + X13;
                float M4 = bm.M(3.0f) + ((X12 - ((ViewGroup.MarginLayoutParams) this.T0.getLayoutParams()).leftMargin) - this.T0.getLeftPadding()) + M;
                this.T0.setTranslationX(M4);
                this.T0.setPivotX((r4.getMeasuredWidth() / 2.0f) - M4);
            }
            this.a.setBounds(X12, height, width, i4);
            if (!this.U0) {
                this.a.draw(canvas);
            }
        }
        rm0 rm0Var2 = this.b;
        if (rm0Var2 != null && z) {
            rm0Var2.setBounds(i, height, M2 + i3, i4);
            this.b.draw(canvas);
        }
        if (this.c != null && i2 > 0 && !this.R0 && !this.w1 && ((t7Var = this.b1) == null || t7Var.getParent() != this.F || !c(this.b1, this.c1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
            this.c.setAlpha(this.t1 ? ov7.d4 : (int) (on0Var.e * 255.0f));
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
            this.L0.i(canvas, getY(), rect, paint);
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
            rm0 rm0Var = this.a;
            boolean z = rm0Var != null && rm0Var.getBounds().contains(x, y);
            if (A != null && A != this.T0) {
                rm0 rm0Var2 = this.b;
                boolean z2 = z | (rm0Var2 != null && rm0Var2.getBounds().contains(x, y));
                rm0 rm0Var3 = this.c;
                z = z2 | (rm0Var3 != null && rm0Var3.getBounds().contains(x, y));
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
        Drawable y0;
        float f;
        float f2;
        boolean z2;
        ln4 ln4Var;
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
        if (this.S && !this.j0 && !fi6.a0) {
            sva[] svaVarArr = this.n;
            if ((view == svaVarArr[0] || view == svaVarArr[1] || (view == this.G0 && this.H0)) && (y0 = vxb.y0()) != null) {
                sva svaVar = view == this.G0 ? svaVarArr[0] : (sva) view;
                if (svaVar != null && svaVar.getVisibility() == 0 && (svaVar.getText() instanceof String)) {
                    TextPaint textPaint = svaVar.getTextPaint();
                    textPaint.getFontMetricsInt(this.V);
                    textPaint.getTextBounds((String) svaVar.getText(), 0, 1, this.a0);
                    int width = ((this.a0.width() - (y0.getIntrinsicWidth() + vxb.B1)) / 2) + svaVar.getTextStartX() + vxb.B1;
                    f = 255.0f;
                    f2 = 1.0f;
                    int textStartY = svaVar.getTextStartY() + vxb.C1 + ((int) Math.ceil((svaVar.getTextHeight() - this.a0.height()) / 2.0f)) + ((int) ((1.0f - this.G0.getScaleY()) * bm.M(8.0f)));
                    y0.setBounds(width, textStartY - y0.getIntrinsicHeight(), y0.getIntrinsicWidth() + width, textStartY);
                    y0.setAlpha((int) (svaVar.getAlpha() * this.G0.getAlpha() * 255.0f));
                    y0.draw(canvas);
                    if (this.j1) {
                        view.invalidate();
                        invalidate();
                    }
                } else {
                    f = 255.0f;
                    f2 = 1.0f;
                }
                if (vxb.E1) {
                    if (this.T == null) {
                        this.T = new jxa(0);
                    }
                } else if (!this.W && this.T != null) {
                    this.T = null;
                }
                jxa jxaVar = this.T;
                if (jxaVar != null) {
                    jxaVar.b(canvas, this);
                } else {
                    mn4 mn4Var = this.U;
                    if (mn4Var != null) {
                        ArrayList arrayList = (ArrayList) mn4Var.d;
                        ArrayList arrayList2 = (ArrayList) mn4Var.c;
                        if (canvas != null) {
                            int size = arrayList2.size();
                            for (int i = 0; i < size; i++) {
                                ln4 ln4Var2 = (ln4) arrayList2.get(i);
                                Paint paint = (Paint) ln4Var2.k.b;
                                paint.setColor(ln4Var2.j);
                                paint.setStrokeWidth(bm.M(1.5f) * ln4Var2.i);
                                paint.setAlpha((int) (ln4Var2.f * f));
                                canvas.drawPoint(ln4Var2.a, ln4Var2.b, paint);
                            }
                            SecureRandom secureRandom = Utilities.b;
                            if (secureRandom.nextBoolean() && arrayList2.size() + 8 < 150) {
                                int i2 = bm.m;
                                float nextFloat = secureRandom.nextFloat() * getMeasuredWidth();
                                float f3 = 20.0f;
                                float nextFloat2 = (secureRandom.nextFloat() * a37.x(20.0f, getMeasuredHeight(), i2)) + i2;
                                int nextInt = secureRandom.nextInt(4);
                                int i3 = nextInt != 0 ? nextInt != 1 ? nextInt != 2 ? nextInt != 3 ? -5752 : -15088582 : -207021 : -843755 : -13357350;
                                int i4 = 0;
                                while (i4 < 8) {
                                    SecureRandom secureRandom2 = Utilities.b;
                                    float f4 = f3;
                                    boolean z4 = drawChild;
                                    double nextInt2 = (secureRandom2.nextInt(ov7.s4) - 225) * 0.017453292519943295d;
                                    boolean z5 = z3;
                                    int i5 = i3;
                                    float cos = (float) Math.cos(nextInt2);
                                    float sin = (float) Math.sin(nextInt2);
                                    if (arrayList.isEmpty()) {
                                        ln4Var = new ln4(mn4Var);
                                    } else {
                                        ln4Var = (ln4) arrayList.get(0);
                                        arrayList.remove(0);
                                    }
                                    ln4Var.a = nextFloat;
                                    ln4Var.b = nextFloat2;
                                    ln4Var.c = cos * 1.5f;
                                    ln4Var.d = sin;
                                    i3 = i5;
                                    ln4Var.j = i3;
                                    float f5 = f2;
                                    ln4Var.f = f5;
                                    ln4Var.h = 0.0f;
                                    ln4Var.i = Math.max(f5, secureRandom2.nextFloat() * 1.5f);
                                    ln4Var.g = secureRandom2.nextInt(1000) + 1000;
                                    ln4Var.e = (secureRandom2.nextFloat() * 4.0f) + f4;
                                    arrayList2.add(ln4Var);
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
                            long min = Math.min(17L, currentTimeMillis - mn4Var.a);
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                ln4 ln4Var3 = (ln4) arrayList2.get(i6);
                                float f6 = ln4Var3.h;
                                float f7 = ln4Var3.g;
                                if (f6 >= f7) {
                                    if (arrayList.size() < 40) {
                                        arrayList.add(ln4Var3);
                                    }
                                    arrayList2.remove(i6);
                                    i6--;
                                    size2--;
                                    z2 = z6;
                                } else {
                                    z2 = z6;
                                    ln4Var3.f = 1.0f - bm.F.getInterpolation(f6 / f7);
                                    float f8 = ln4Var3.a;
                                    float f9 = ln4Var3.c;
                                    float f10 = ln4Var3.e;
                                    float f11 = min;
                                    ln4Var3.a = go4.A(f9 * f10, f11, 500.0f, f8);
                                    float f12 = ln4Var3.b;
                                    float f13 = ln4Var3.d;
                                    ln4Var3.b = (((f10 * f13) * f11) / 500.0f) + f12;
                                    ln4Var3.d = (f11 / 100.0f) + f13;
                                    ln4Var3.h += f11;
                                }
                                i6++;
                                z6 = z2;
                            }
                            mn4Var.a = currentTimeMillis;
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

    @Override // q87
    public final boolean e() {
        return true;
    }

    @Override // q87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // q87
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

    public sva getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public yq5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override // q87
    public int getButtonsGlassBackgroundColor() {
        xm0 xm0Var = this.W0;
        if (xm0Var != null) {
            return xm0Var.a(xm0Var.e);
        }
        return 0;
    }

    @Override // q87
    public jm0 getButtonsGlassColorProvider() {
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

    @Override // q87
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // q87
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // q87
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // q87
    public jm0 getMenuGlassColorProvider() {
        return this.W0;
    }

    @Override // q87
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override // q87
    public rxb getMenuResourcesProvider() {
        return this.K0;
    }

    @Override // q87
    public int getMenuRise() {
        return this.Z0;
    }

    @Override // q87
    public int getMenuShiftX() {
        return 0;
    }

    @Override // q87
    public int getMenuShiftY() {
        return 0;
    }

    @Override // q87
    public View getMenuView() {
        return this.F;
    }

    public boolean getOccupyStatusBar() {
        return this.J;
    }

    @Override // q87
    public hva getOpenMenuOverlay() {
        return this.a1;
    }

    public mf0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.m0;
    }

    public int getStatusBarInset() {
        int i = this.k1;
        return i >= 0 ? i : bm.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r == null || (charSequence = this.B0) == null) {
            return null;
        }
        return charSequence.toString();
    }

    public int getSubtitleColorInternal() {
        sva svaVar = this.r;
        if (svaVar != null) {
            return svaVar.getTextColor();
        }
        return 0;
    }

    public sva getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        sva svaVar = this.n[0];
        if (svaVar == null) {
            return null;
        }
        return svaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.w0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        sva svaVar = this.n[0];
        if (svaVar != null) {
            return svaVar.getPaint().getFontMetricsInt();
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(bm.M((bm.R1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        return textPaint.getFontMetricsInt();
    }

    public sva getTitleTextView() {
        return this.n[0];
    }

    public sva getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.G0;
    }

    @Override // q87
    public final boolean h() {
        return false;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // q87
    public final boolean i() {
        return false;
    }

    @Override // q87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // q87
    public final rm0 k(hva hvaVar) {
        tm0 tm0Var = this.X0;
        if (tm0Var == null) {
            tm0Var = this.V0;
        }
        if (tm0Var == null) {
            return null;
        }
        rm0 c = tm0Var.c(hvaVar, null, false);
        c.q(this.W0);
        zs8.s(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override // q87
    public final boolean l() {
        return false;
    }

    public final void m() {
        if (this.B1) {
            float f = this.C1 ? 1.0f : this.G1;
            int i = this.E1;
            rxb rxbVar = this.K0;
            int u0 = i == -1 ? 0 : vxb.u0(i, rxbVar);
            int i2 = this.D1;
            int u02 = i2 == -1 ? 0 : vxb.u0(i2, rxbVar);
            if (u02 == 0) {
                u02 = hp2.o(u0, 0);
            }
            if (u0 == 0) {
                u0 = hp2.o(u02, 0);
            }
            setBackgroundColor(hp2.f(f, u0, u02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.M0) {
                invalidate();
            }
        }
    }

    public final void n() {
        if (fi6.a0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new Fade());
        transitionSet.addTransition(new a6((byte) 0));
        this.A0 = false;
        transitionSet.setDuration(220L);
        transitionSet.setInterpolator((TimeInterpolator) f73.f);
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void o(boolean z) {
        aa2 aa2Var = this.T0;
        if (aa2Var == null) {
            return;
        }
        w92 w92Var = aa2Var.e;
        boolean z2 = w92Var != null && w92Var.getVisibility() == 0;
        int min = Math.min(getMeasuredWidth() - bm.M(116.0f), this.T0.getVisualWidth());
        ob4 ob4Var = this.n1;
        if (z) {
            float f = min;
            if ((ob4Var.h ? ob4Var.g : ob4Var.f) != f) {
                ob4Var.a(f);
            }
        } else {
            ob4Var.c(min);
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
                ov7.e().k(ov7.w4, new Object[0]);
            } else if (hp2.h(i) < 0.699999988079071d) {
                bm.n3((Activity) getContext(), false);
            } else {
                bm.n3((Activity) getContext(), true);
            }
        }
        om omVar = this.e0;
        if (zs8.B(omVar)) {
            omVar.l(this.n[0]);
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
                ov7.e().k(ov7.w4, new Object[0]);
            } else if (hp2.h(i) < 0.699999988079071d) {
                bm.n3((Activity) getContext(), false);
            } else {
                bm.n3((Activity) getContext(), true);
            }
        }
        om omVar = this.e0;
        if (zs8.B(omVar)) {
            omVar.l(null);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable y0;
        if (this.S && !this.j0 && !fi6.a0 && motionEvent.getAction() == 0 && (y0 = vxb.y0()) != null && y0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.W = true;
            jxa jxaVar = this.T;
            sva[] svaVarArr = this.n;
            if (jxaVar == null) {
                this.U = null;
                this.T = new jxa(0);
                svaVarArr[0].invalidate();
                invalidate();
            } else {
                this.T = null;
                mn4 mn4Var = new mn4();
                mn4Var.c = new ArrayList();
                mn4Var.d = new ArrayList();
                Paint paint = new Paint(1);
                mn4Var.b = paint;
                paint.setStrokeWidth(bm.M(1.5f));
                paint.setColor(vxb.v0(null, vxb.u8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) mn4Var.d).add(new ln4(mn4Var));
                }
                this.U = mn4Var;
                svaVarArr[0].invalidate();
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
        sva[] svaVarArr;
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
            M = bm.M(this.Q0 ? 24.0f : bm.R1() ? 26.0f : 18.0f);
        } else {
            ImageView imageView2 = this.e;
            imageView2.layout(0, statusBarInset, imageView2.getMeasuredWidth(), this.e.getMeasuredHeight() + statusBarInset);
            M = bm.M(this.Q0 ? 76.0f : bm.R1() ? 80.0f : 72.0f);
        }
        int i10 = M + this.h1;
        s6 s6Var = this.F;
        if (s6Var != null && s6Var.getVisibility() != 8) {
            int M2 = this.F.o() ? bm.M(this.n0 ? 0.0f : bm.R1() ? 74.0f : 66.0f) : getMeasuredWidth() - this.F.getMeasuredWidth();
            s6 s6Var2 = this.F;
            s6Var2.layout(M2, statusBarInset, s6Var2.getMeasuredWidth() + M2, this.F.getMeasuredHeight() + statusBarInset);
        }
        int i11 = 0;
        while (true) {
            svaVarArr = this.n;
            if (i11 >= 2) {
                break;
            }
            sva svaVar = svaVarArr[i11];
            if (svaVar != null && svaVar.getVisibility() != 8) {
                if (this.z0) {
                    sva svaVar2 = this.r;
                    currentActionBarHeight = (svaVar2 != null || svaVar2.getVisibility() == 8) ? (getCurrentActionBarHeight() - svaVarArr[i11].getTextHeight()) / 2 : bm.M((bm.R1() || getResources().getConfiguration().orientation != 2) ? 3.0f : 2.0f) + bm.M(2.0f) + (((getCurrentActionBarHeight() / 2) - svaVarArr[i11].getTextHeight()) / 2);
                } else {
                    sva svaVar22 = this.r;
                    if (svaVar22 != null) {
                    }
                }
                int measuredWidth2 = this.I0 ? (getMeasuredWidth() - svaVarArr[i11].getMeasuredWidth()) / 2 : i10;
                sva svaVar3 = svaVarArr[i11];
                int i12 = currentActionBarHeight + statusBarInset;
                svaVar3.layout(measuredWidth2, i12 - svaVar3.getPaddingTop(), svaVarArr[i11].getMeasuredWidth() + measuredWidth2, svaVarArr[i11].getPaddingBottom() + ((svaVarArr[i11].getTextHeight() + i12) - svaVarArr[i11].getPaddingTop()));
            }
            i11++;
        }
        if (this.A1 != null) {
            int currentActionBarHeight2 = ((((getCurrentActionBarHeight() / 2) - this.A1.getMeasuredHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - bm.M(2.0f);
            c6 c6Var = this.A1;
            int i13 = currentActionBarHeight2 + statusBarInset;
            c6Var.layout(i10, i13, c6Var.getMeasuredWidth() + i10, this.A1.getMeasuredHeight() + i13);
        }
        sva svaVar4 = this.r;
        if (svaVar4 != null && svaVar4.getVisibility() != 8) {
            int currentActionBarHeight3 = ((((getCurrentActionBarHeight() / 2) - this.r.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - bm.M(2.0f);
            int measuredWidth3 = this.I0 ? (getMeasuredWidth() - this.r.getMeasuredWidth()) / 2 : i10;
            sva svaVar5 = this.r;
            int i14 = currentActionBarHeight3 + statusBarInset;
            svaVar5.layout(measuredWidth3, i14, svaVar5.getMeasuredWidth() + measuredWidth3, this.r.getTextHeight() + i14);
        }
        sva svaVar6 = this.s;
        if (svaVar6 != null && svaVar6.getVisibility() != 8) {
            int currentActionBarHeight4 = (((getCurrentActionBarHeight() / 2) - this.s.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2);
            if (!bm.R1()) {
                int i15 = getResources().getConfiguration().orientation;
            }
            int M3 = currentActionBarHeight4 - bm.M(1.0f);
            sva svaVar7 = this.s;
            int i16 = M3 + statusBarInset;
            svaVar7.layout(i10, i16, svaVar7.getMeasuredWidth() + i10, this.s.getTextHeight() + i16);
        }
        mf0 mf0Var = this.f;
        if (mf0Var != null) {
            mf0Var.layout(bm.M(64.0f), ((getCurrentActionBarHeight() - this.f.getMeasuredHeight()) / 2) + statusBarInset, this.f.getMeasuredWidth() + bm.M(64.0f), ((this.f.getMeasuredHeight() + getCurrentActionBarHeight()) / 2) + statusBarInset);
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && childAt != svaVarArr[0] && childAt != svaVarArr[1] && childAt != this.A1 && childAt != this.r && childAt != this.F && childAt != this.e && childAt != this.s && childAt != this.f) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth4 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i18 = layoutParams.gravity;
                if (i18 == -1) {
                    i18 = 51;
                }
                int i19 = i18 & ov7.w1;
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
        sva[] svaVarArr;
        sva svaVar;
        int i3;
        sva svaVar2;
        sva svaVar3;
        sva svaVar4;
        c6 c6Var;
        sva svaVar5;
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
            M = bm.M(bm.R1() ? 26.0f : 18.0f);
        } else {
            aVar.e.measure(View.MeasureSpec.makeMeasureSpec(bm.M(54.0f), TLObject.FLAG_30), makeMeasureSpec2);
            M = bm.M(bm.R1() ? 80.0f : 72.0f);
        }
        s6 s6Var = aVar.F;
        if (s6Var != null && s6Var.getVisibility() != 8) {
            float f = 66.0f;
            if (aVar.F.o() && !aVar.o0) {
                aVar.F.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), makeMeasureSpec2);
                int j = aVar.F.j();
                if (aVar.n0) {
                    f = 0.0f;
                } else if (bm.R1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(aVar.F.j() + (size - bm.M(f)), TLObject.FLAG_30);
                if (!aVar.E) {
                    aVar.F.q(-j);
                }
            } else if (aVar.o0) {
                if (aVar.n0) {
                    f = 0.0f;
                } else if (bm.R1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = zs8.f(f, size, TLObject.FLAG_30);
                if (!aVar.E) {
                    aVar.F.q(0.0f);
                }
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31);
                if (!aVar.E) {
                    aVar.F.q(0.0f);
                }
            }
            aVar.F.measure(makeMeasureSpec, makeMeasureSpec2);
        }
        int i5 = 0;
        while (true) {
            svaVarArr = aVar.n;
            if (i5 >= 2) {
                break;
            }
            sva svaVar6 = svaVarArr[0];
            if ((svaVar6 == null || svaVar6.getVisibility() == 8) && ((svaVar = aVar.r) == null || svaVar.getVisibility() == 8)) {
                i3 = i4;
            } else {
                s6 s6Var2 = aVar.F;
                int measuredWidth = s6Var2 != null ? s6Var2.getMeasuredWidth() : 0;
                int max = Math.max(aVar.I0 ? size - (Math.max(M, (bm.M(16.0f) + measuredWidth) + aVar.b0) << i4) : a37.x(16.0f, size - measuredWidth, M) - aVar.b0, 0);
                int i6 = 20;
                if (!aVar.z0 ? i5 == i4 : i5 == 0) {
                    if (aVar.x0 && aVar.y0) {
                        sva svaVar7 = svaVarArr[i5];
                        i3 = i4;
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!bm.R1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        svaVar7.setTextSize(i6);
                        svaVar3 = svaVarArr[i5];
                        if (svaVar3 != null && svaVar3.getVisibility() != 8) {
                            svaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(svaVarArr[i5].getPaddingBottom() + svaVarArr[i5].getPaddingTop() + bm.M(24.0f), TLObject.FLAG_31));
                            if (aVar.A0) {
                                svaVarArr[i5].setPivotX(0.0f);
                                svaVarArr[i5].setPivotY(0.0f);
                            } else {
                                CharSequence text = svaVarArr[i5].getText();
                                sva svaVar8 = svaVarArr[i5];
                                svaVar8.setPivotX(svaVar8.getTextPaint().measureText(text, 0, text.length()) / 2.0f);
                                svaVarArr[i5].setPivotY(bm.M(24.0f) >> 1);
                            }
                        }
                        svaVar4 = aVar.r;
                        if (svaVar4 != null && svaVar4.getVisibility() != 8) {
                            aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
                        }
                        c6Var = aVar.A1;
                        if (c6Var != null) {
                            c6Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                        }
                        svaVar5 = aVar.s;
                        if (svaVar5 != null && svaVar5.getVisibility() != 8) {
                            aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
                        }
                    }
                }
                i3 = i4;
                sva svaVar9 = svaVarArr[0];
                if (svaVar9 == null || svaVar9.getVisibility() == 8 || (svaVar2 = aVar.r) == null || svaVar2.getVisibility() == 8) {
                    sva svaVar10 = svaVarArr[i5];
                    if (svaVar10 != null && svaVar10.getVisibility() != 8) {
                        sva svaVar11 = svaVarArr[i5];
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!bm.R1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        svaVar11.setTextSize(i6);
                    }
                    sva svaVar12 = aVar.r;
                    if (svaVar12 != null && svaVar12.getVisibility() != 8) {
                        aVar.r.setTextSize((bm.R1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                    sva svaVar13 = aVar.s;
                    if (svaVar13 != null) {
                        svaVar13.setTextSize((bm.R1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                } else {
                    sva svaVar14 = svaVarArr[i5];
                    if (svaVar14 != null) {
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!bm.R1()) {
                            i6 = 18;
                        }
                        svaVar14.setTextSize(i6);
                    }
                    aVar.r.setTextSize(bm.R1() ? 16 : 14);
                    sva svaVar15 = aVar.s;
                    if (svaVar15 != null) {
                        svaVar15.setTextSize(bm.R1() ? 16 : 14);
                    }
                }
                svaVar3 = svaVarArr[i5];
                if (svaVar3 != null) {
                    svaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(svaVarArr[i5].getPaddingBottom() + svaVarArr[i5].getPaddingTop() + bm.M(24.0f), TLObject.FLAG_31));
                    if (aVar.A0) {
                    }
                }
                svaVar4 = aVar.r;
                if (svaVar4 != null) {
                    aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
                }
                c6Var = aVar.A1;
                if (c6Var != null) {
                }
                svaVar5 = aVar.s;
                if (svaVar5 != null) {
                    aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
                }
            }
            i5++;
            i4 = i3;
        }
        int i7 = i4;
        mf0 mf0Var = aVar.f;
        if (mf0Var != null) {
            mf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30));
        }
        int childCount = aVar.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = aVar.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != svaVarArr[0] && childAt != svaVarArr[i7] && childAt != aVar.A1 && childAt != aVar.r && childAt != aVar.F && childAt != aVar.e && childAt != aVar.s && childAt != aVar.f) {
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
            int i = ((drawable instanceof pe0) || (drawable instanceof j87)) ? 2 : 0;
            if (this.e.getLayerType() != i) {
                this.e.setLayerType(i, null);
                this.e.invalidate();
            }
        }
    }

    public final void q() {
        s6 s6Var = this.F;
        int max = Math.max(0, s6Var != null ? (s6Var.getItemsWidth() - bm.M(1.0f)) - bm.M(1.0f) : 0);
        u5 u5Var = this.G;
        int max2 = Math.max(0, u5Var != null ? (u5Var.getItemsWidth() - bm.M(1.0f)) - bm.M(1.0f) : 0);
        Typeface typeface = bm.a;
        if (this.K) {
            max = max2;
        }
        this.q1.a(max > 0, this.v1);
        ob4 ob4Var = this.p1;
        float f = max;
        if ((ob4Var.h ? ob4Var.g : ob4Var.f) != f) {
            if (this.v1) {
                ob4Var.a(f);
            } else {
                ob4Var.c(f);
            }
        }
    }

    public void r(boolean z) {
        s6 s6Var;
        if (!this.o0 || (s6Var = this.F) == null) {
            return;
        }
        s6Var.h(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public final s6 s() {
        return t(null);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.v0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.G;
        if (u5Var != null) {
            wyb wybVar = xyb.a;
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
            xyb.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(g7a g7aVar) {
        int i = vxb.U6;
        int i2 = vxb.m8;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = bm.R1();
        m();
        ch2 ch2Var = new ch2(this, g7aVar, (byte) 18);
        g7aVar.M.add(ch2Var);
        if (this.B1) {
            ch2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = g7aVar.canScrollVertically(-1);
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
            v();
        }
        this.e.setVisibility(drawable == null ? 8 : 0);
        ImageView imageView = this.e;
        this.h = drawable;
        imageView.setImageDrawable(drawable);
        if (drawable instanceof pe0) {
            pe0 pe0Var = (pe0) drawable;
            pe0Var.c(false, C() ? 1.0f : 0.0f);
            pe0Var.b(this.t0);
            pe0Var.a(this.s0);
        } else if (drawable instanceof j87) {
            j87 j87Var = (j87) drawable;
            j87Var.k = this.y;
            j87Var.j = this.s0;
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
            v();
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
            if (drawable instanceof j87) {
                ((j87) drawable).k = i;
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
        sva[] svaVarArr = this.n;
        int length = svaVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            sva svaVar = svaVarArr[i];
            if (svaVar != null) {
                svaVar.setGravity(z ? 17 : 19);
            }
            i++;
        }
        sva svaVar2 = this.r;
        if (svaVar2 != null) {
            svaVar2.setGravity(z ? 17 : 19);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(aa2 aa2Var) {
        this.T0 = aa2Var;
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
        rm0 rm0Var = this.a;
        if (rm0Var == null || rm0Var.c == i) {
            return;
        }
        rm0Var.setAlpha(i);
        invalidate();
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.J0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.N = z;
    }

    @Override // q87
    public void setMenuGlassFrostedProgress(float f) {
        h55 h55Var = this.Y0;
        if (h55Var != null) {
            h55Var.j(f);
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
        sva[] svaVarArr = this.n;
        sva svaVar = svaVarArr[0];
        if (svaVar != null) {
            svaVar.setRightDrawableOnClick(onClickListener);
        }
        sva svaVar2 = svaVarArr[1];
        if (svaVar2 != null) {
            svaVar2.setRightDrawableOnClick(this.f0);
        }
    }

    public void setSearchAvatarImageView(mf0 mf0Var) {
        mf0 mf0Var2 = this.f;
        if (mf0Var2 != mf0Var) {
            if (mf0Var2 != null) {
                removeView(mf0Var2);
            }
            this.f = mf0Var;
            if (mf0Var != null) {
                addView(mf0Var);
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

    public void setSearchFilter(nl4 nl4Var) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setFilter(nl4Var);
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
        xyb.q(this.r);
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
        sva[] svaVarArr = this.n;
        if (svaVarArr[0] == null) {
            z(0);
        }
        this.w0 = i;
        xyb.q(svaVarArr[0]);
        svaVarArr[0].setTextColor(i);
        svaVarArr[0].setEmojiColor(i);
        sva svaVar = svaVarArr[1];
        if (svaVar != null) {
            xyb.q(svaVar);
            svaVarArr[1].setTextColor(i);
            svaVarArr[1].setEmojiColor(i);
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

    public final s6 t(String str) {
        boolean d = d(str);
        u5 u5Var = this.G;
        if (d) {
            return u5Var;
        }
        if (u5Var != null) {
            removeView(u5Var);
            this.G = null;
        }
        this.H = str;
        u5 u5Var2 = new u5(this, getContext(), this);
        this.G = u5Var2;
        u5Var2.setTranslationX(this.Q0 ? -bm.M(10.0f) : 0.0f);
        this.G.setGlassMode(this.Q0);
        u5 u5Var3 = this.G;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.Q0) {
            xyb.h(vxb.q8, this.K0, this.G);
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

    public final void u() {
        if (this.s != null) {
            return;
        }
        sva svaVar = new sva(getContext());
        this.s = svaVar;
        svaVar.setGravity(3);
        this.s.setVisibility(8);
        xyb.W(this.s, vxb.v8, this.K0);
        addView(this.s, 0, x2f.e(-2, -2, 51));
    }

    @Override // oxb
    public final void updateColors() {
        m();
        rm0 rm0Var = this.a;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        rm0 rm0Var2 = this.c;
        if (rm0Var2 != null) {
            rm0Var2.updateColors();
        }
        rm0 rm0Var3 = this.b;
        if (rm0Var3 != null) {
            rm0Var3.updateColors();
        }
        c6 c6Var = this.A1;
        if (c6Var != null) {
            c6Var.b();
        }
    }

    public final void v() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(vxb.c0(this.q0, 1, -1));
        this.e.setPadding(bm.M(1.0f), 0, 0, 0);
        addView(this.e, x2f.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(fi6.M0(2131754874, null));
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        invalidate();
    }

    public final s6 x() {
        s6 s6Var = this.F;
        if (s6Var != null) {
            return s6Var;
        }
        s6 s6Var2 = new s6(getContext(), this);
        this.F = s6Var2;
        addView(s6Var2, 0, x2f.e(-2, -1, 5));
        return this.F;
    }

    public final void y() {
        if (this.r != null) {
            return;
        }
        sva svaVar = new sva(getContext());
        this.r = svaVar;
        svaVar.setGravity(3);
        this.r.setVisibility(8);
        xyb.W(this.r, vxb.v8, this.K0);
        addView(this.r, 0, x2f.e(-2, -2, 51));
    }

    public final void z(int i) {
        sva[] svaVarArr = this.n;
        if (svaVarArr[i] != null) {
            return;
        }
        sva svaVar = new sva(getContext());
        svaVarArr[i] = svaVar;
        svaVar.setGravity(this.I0 ? 17 : 19);
        int i2 = this.w0;
        if (i2 != 0) {
            svaVarArr[i].setTextColor(i2);
        } else {
            xyb.W(svaVarArr[i], vxb.u8, this.K0);
        }
        sva svaVar2 = svaVarArr[i];
        svaVar2.setEmojiColor(svaVar2.getTextColor());
        svaVarArr[i].setTypeface(bm.o());
        svaVarArr[i].setDrawablePadding(bm.M(4.0f));
        svaVarArr[i].setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        svaVarArr[i].setRightDrawableTopPadding(-bm.M(1.0f));
        if (this.H0) {
            this.G0.addView(svaVarArr[i], 0, x2f.e(-2, -2, 51));
        } else {
            addView(svaVarArr[i], 0, x2f.e(-2, -2, 51));
        }
    }

    @Override // q87
    public View getMenuHostView() {
        return this;
    }

    @Override // nb4
    public final void F(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, vxb.U6, vxb.m8);
    }
}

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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class a extends FrameLayout implements ab4, fwb, h87 {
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
    public final iwb K0;
    public boolean L;
    public e6 L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public final Paint N0;
    public boolean O;
    public final Rect O0;
    public int P;
    public final hl4 P0;
    public AnimatorSet Q;
    public boolean Q0;
    public View[] R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public gwa T;
    public ca2 T0;
    public zm4 U;
    public boolean U0;
    public Paint.FontMetricsInt V;
    public sm0 V0;
    public boolean W;
    public wm0 W0;
    public sm0 X0;
    public t45 Y0;
    public int Z0;
    public qm0 a;
    public Rect a0;
    public gua a1;
    public qm0 b;
    public int b0;
    public t7 b1;
    public qm0 c;
    public boolean c0;
    public final RectF c1;
    public final eq5 d;
    public CharSequence d0;
    public boolean d1;
    public ImageView e;
    public om e0;
    public Runnable e1;
    public lf0 f;
    public View.OnClickListener f0;
    public ku9 f1;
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
    public final qua[] n;
    public boolean n0;
    public final bb4 n1;
    public boolean o0;
    public final nn0 o1;
    public float p0;
    public final bb4 p1;
    public int q0;
    public final nn0 q1;
    public qua r;
    public int r0;
    public int r1;
    public qua s;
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

    public a(Context context, iwb iwbVar) {
        super(context);
        this.d = eq5.a;
        this.n = new qua[2];
        this.J = true;
        this.L = true;
        this.N = true;
        this.h0 = new Object[3];
        this.l0 = true;
        this.m0 = dv7.d4;
        this.w0 = 0;
        this.N0 = new Paint();
        this.O0 = new Rect();
        this.P0 = new hl4(this);
        this.c1 = new RectF();
        this.k1 = -1;
        t63 t63Var = t63.h;
        this.n1 = new bb4(0, this, t63Var, 380L);
        this.o1 = new nn0(0, this, t63Var, 380L, false);
        this.p1 = new bb4(0, this, t63Var, 320L);
        this.q1 = new nn0(0, this, t63Var, 320L, false);
        this.x1 = true;
        this.z1 = dv7.d4;
        this.F1 = true;
        this.G1 = 1.0f;
        this.K0 = iwbVar;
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
        qua[] quaVarArr = this.n;
        if (!z) {
            qua quaVar = quaVarArr[0];
            if (quaVar != null) {
                arrayList.add(ObjectAnimator.ofFloat(quaVar, (Property<qua, Float>) property, 1.0f));
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<qua, Float>) property, 1.0f));
            }
        }
        s6 s6Var = this.F;
        if (s6Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(s6Var, (Property<s6, Float>) property, 1.0f));
        }
        int i3 = this.y;
        if (i3 == 0 || this.Q0) {
            dv7.e().k(dv7.w4, new Object[0]);
        } else if (vo2.h(i3) < 0.699999988079071d) {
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
            qua quaVar2 = quaVarArr[0];
            if (quaVar2 != null) {
                quaVar2.setVisibility(0);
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
            if (drawable instanceof oe0) {
                ((oe0) drawable).c(true, 0.0f);
            }
            this.e.setBackgroundDrawable(nwb.f0(this.q0, 1, -1));
        }
    }

    public final boolean C() {
        return this.G != null && this.K;
    }

    public final boolean E(String str) {
        if (this.G == null || !this.K) {
            return false;
        }
        String str2 = this.H;
        return str2 == null ? str == null : str2.equals(str);
    }

    public boolean F() {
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
        boolean F = F();
        if (!F) {
            qua quaVar = this.n[0];
            if (quaVar != null) {
                arrayList.add(quaVar);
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
        lf0 lf0Var = this.f;
        if (lf0Var != null) {
            lf0Var.setVisibility(0);
            this.g1.playTogether(ObjectAnimator.ofFloat(this.f, (Property<lf0, Float>) property, z ? 1.0f : 0.0f));
        }
        this.A0 = true;
        requestLayout();
        this.g1.addListener(new x5(this, arrayList, z, F));
        this.g1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof a87) {
                a87 a87Var = (a87) drawable;
                a87Var.h = true;
                a87Var.a(true, z ? 1.0f : 0.0f);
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
        ug2 ug2Var = new ug2(this, recyclerView, (byte) 19);
        recyclerView.j(new y(ug2Var, (byte) 1));
        if (this.B1) {
            ug2Var.run();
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
                imageView.setBackgroundDrawable(nwb.f0(i, 1, -1));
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
            imageView2.setBackgroundDrawable(nwb.f0(i, 1, -1));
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
                if (drawable instanceof oe0) {
                    ((oe0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.s0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof oe0) {
                    ((oe0) drawable2).a(i);
                } else if (drawable2 instanceof a87) {
                    ((a87) drawable2).j = i;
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

    public final void Q(CharSequence charSequence, om omVar) {
        qua[] quaVarArr = this.n;
        if (charSequence != null && quaVarArr[0] == null) {
            z(0);
        }
        qua quaVar = quaVarArr[0];
        if (quaVar != null) {
            quaVar.setVisibility((charSequence == null || this.o0) ? 4 : 0);
            qua quaVar2 = quaVarArr[0];
            this.d0 = charSequence;
            quaVar2.k(charSequence);
            if (this.D0) {
                om omVar2 = this.e0;
                if (js8.A(omVar2)) {
                    omVar2.l(null);
                }
            }
            qua quaVar3 = quaVarArr[0];
            this.e0 = omVar;
            quaVar3.i(omVar);
            if (this.D0) {
                om omVar3 = this.e0;
                if (js8.A(omVar3)) {
                    omVar3.l(quaVarArr[0]);
                }
            }
            quaVarArr[0].setRightDrawableOnClick(this.f0);
        }
        this.z0 = false;
    }

    public final void R(CharSequence charSequence, boolean z, long j, t63 t63Var) {
        qua[] quaVarArr = this.n;
        byte b = 0;
        if (quaVarArr[0] == null || charSequence == null) {
            setTitle(charSequence);
            return;
        }
        boolean z2 = this.x0 && !TextUtils.isEmpty(this.B0);
        if (z2) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.setAlpha(0.0f);
            }
            js8.s(this.r.animate(), z ? 0.0f : 1.0f, 220L);
        }
        qua quaVar = quaVarArr[1];
        if (quaVar != null) {
            if (quaVar.getParent() != null) {
                ((ViewGroup) quaVarArr[1].getParent()).removeView(quaVarArr[1]);
            }
            quaVarArr[1] = null;
        }
        quaVarArr[1] = quaVarArr[0];
        quaVarArr[0] = null;
        setTitle(charSequence);
        this.z0 = z;
        quaVarArr[0].setAlpha(0.0f);
        if (!z2) {
            qua quaVar2 = quaVarArr[0];
            int M = bm.M(20.0f);
            if (!z) {
                M = -M;
            }
            quaVar2.setTranslationY(M);
        }
        ViewPropertyAnimator duration = quaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
        if (t63Var != null) {
            duration.setInterpolator(t63Var);
        }
        duration.start();
        this.y0 = true;
        ViewPropertyAnimator alpha = quaVarArr[1].animate().alpha(0.0f);
        if (!z2) {
            int M2 = bm.M(20.0f);
            if (z) {
                M2 = -M2;
            }
            alpha.translationY(M2);
        }
        if (t63Var != null) {
            alpha.setInterpolator(t63Var);
        }
        alpha.setDuration(j).setListener(new y5(this, z2, z, b)).start();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(String str, int i, Runnable runnable) {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        a39 a39Var;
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
            this.A1.b(i == 2131751763 ? bm.H2(kh6.M0(2131743699, null), true, bm.M(2.6666667f), bm.M(2.0f)) : null, true);
        }
        if (str != null) {
            charSequence = kh6.M0(i, str);
        } else {
            CharSequence charSequence3 = this.d0;
            omVar = this.e0;
            charSequence = charSequence3;
        }
        hl4 hl4Var = this.P0;
        if (str == null || (indexOf = TextUtils.indexOf(charSequence, "...")) < 0) {
            z = false;
            charSequence2 = charSequence;
        } else {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            hl4Var.M(valueOf, indexOf);
            z = true;
            charSequence2 = valueOf;
        }
        this.j0 = str != null;
        qua[] quaVarArr = this.n;
        if ((charSequence2 == null || quaVarArr[0] != 0) && getMeasuredWidth() != 0 && ((a39Var = quaVarArr[0]) == 0 || a39Var.getVisibility() == 0)) {
            a39 a39Var2 = quaVarArr[0];
            if (a39Var2 != 0) {
                a39Var2.animate().cancel();
                a39 a39Var3 = quaVarArr[1];
                if (a39Var3 != 0) {
                    a39Var3.animate().cancel();
                }
                if (quaVarArr[1] == 0) {
                    z(1);
                }
                quaVarArr[1].k(charSequence2);
                quaVarArr[1].setDrawablePadding(bm.M(4.0f));
                quaVarArr[1].i(omVar);
                quaVarArr[1].setRightDrawableOnClick(this.f0);
                if (js8.A(omVar)) {
                    omVar.l(quaVarArr[1]);
                }
                if (z) {
                    hl4Var.c(quaVarArr[1]);
                }
                this.j1 = true;
                float alpha = quaVarArr[0].getAlpha();
                a39 a39Var4 = quaVarArr[1];
                quaVarArr[1] = quaVarArr[0];
                quaVarArr[0] = a39Var4;
                a39Var4.setAlpha(0.0f);
                quaVarArr[0].setTranslationY(-bm.M(20.0f));
                quaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                ViewPropertyAnimator alpha2 = quaVarArr[1].animate().alpha(0.0f);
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
                quaVarArr[0].invalidate();
                invalidate();
            }
            quaVarArr[0].k(charSequence2);
            quaVarArr[0].setDrawablePadding(bm.M(4.0f));
            quaVarArr[0].i(omVar);
            quaVarArr[0].setRightDrawableOnClick(this.f0);
            if (js8.A(omVar)) {
                omVar.l(quaVarArr[0]);
            }
            if (z) {
                hl4Var.c(quaVarArr[0]);
            } else {
                hl4Var.F(quaVarArr[0]);
            }
        }
        if (runnable == null) {
            runnable = this.i0;
        }
        this.k0 = runnable;
    }

    public final void T(sm0 sm0Var, wm0 wm0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.Q0 = true;
        this.S0 = z;
        this.V0 = sm0Var;
        this.W0 = wm0Var;
        qm0 c = sm0Var.c(this, null, false);
        c.q(wm0Var);
        c.r(bm.M(6.0f));
        this.a = c;
        if (z) {
            c.t(bm.M(18.33f), bm.M(23.0f), bm.M(23.0f), bm.M(18.33f));
        } else {
            c.s(bm.M(23.0f));
        }
        qm0 c2 = sm0Var.c(this, null, false);
        c2.q(wm0Var);
        js8.r(c2, bm.M(23.0f), 6.0f);
        this.b = c2;
        qm0 c3 = sm0Var.c(this, null, false);
        c3.q(wm0Var);
        js8.r(c3, bm.M(23.0f), 6.0f);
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
            qua[] quaVarArr = this.n;
            if (view == quaVarArr[0] || view == quaVarArr[1] || view == this.r || view == this.F || view == this.e || view == this.s || view == this.G0) {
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
                qua quaVar = this.n[0];
                if (quaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(quaVar, (Property<qua, Float>) property, 0.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<qua, Float>) property, 0.0f));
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
            dv7.e().k(dv7.w4, new Object[0]);
        } else if (vo2.h(i) < 0.699999988079071d) {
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
            if (drawable instanceof oe0) {
                ((oe0) drawable).c(true, 1.0f);
            }
            this.e.setBackgroundDrawable(nwb.f0(this.r0, 1, -1));
        }
    }

    public final void W() {
        boolean z = this.D0 && this.E0;
        if (this.F0 != z) {
            this.F0 = z;
            hl4 hl4Var = this.P0;
            if (!z) {
                hl4Var.a = false;
                ((AnimatorSet) hl4Var.d).cancel();
                return;
            }
            hl4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) hl4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // h87
    public final boolean a() {
        return false;
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.E1));
        hashSet.add(Integer.valueOf(this.D1));
    }

    @Override // h87
    public final void b(gua guaVar, t7 t7Var) {
        this.a1 = guaVar;
        this.b1 = t7Var;
        invalidate();
    }

    @Override // h87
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
        qua[] quaVarArr;
        qua quaVar;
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
        qm0 qm0Var = this.a;
        nn0 nn0Var = this.q1;
        if (qm0Var == null || this.R0 || !this.x1) {
            i = 0;
        } else if (this.I0 && (quaVar = (quaVarArr = this.n)[0]) != null && quaVar.getVisibility() == 0) {
            i = 0;
            int M3 = bm.M(48.0f) + ((int) Math.ceil(quaVarArr[0].getTextWidth())) + i3;
            int round = Math.round(quaVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
            this.a.setBounds(round, height, M3 + round, i4);
            if (!this.U0) {
                this.a.draw(canvas);
            }
        } else {
            i = 0;
            int i5 = ((this.t1 || this.u1) ? i2 > 0 ? M : 0 : (int) (M * nn0Var.e)) + i2;
            int i6 = M + M2;
            int max = Math.max(i5, i6);
            ca2 ca2Var = this.T0;
            nn0 nn0Var2 = this.o1;
            int X1 = bm.X1(ca2Var == null ? 0.0f : 1.0f - nn0Var2.e, i5, max);
            int X12 = bm.X1(this.T0 != null ? 1.0f - nn0Var2.e : 0.0f, z ? i6 : 0, i6);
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
        qm0 qm0Var2 = this.b;
        if (qm0Var2 != null && z) {
            qm0Var2.setBounds(i, height, M2 + i3, i4);
            this.b.draw(canvas);
        }
        if (this.c != null && i2 > 0 && !this.R0 && !this.w1 && ((t7Var = this.b1) == null || t7Var.getParent() != this.F || !c(this.b1, this.c1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
            this.c.setAlpha(this.t1 ? dv7.d4 : (int) (nn0Var.e * 255.0f));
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
            this.L0.l(canvas, getY(), rect, paint);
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
            qm0 qm0Var = this.a;
            boolean z = qm0Var != null && qm0Var.getBounds().contains(x, y);
            if (A != null && A != this.T0) {
                qm0 qm0Var2 = this.b;
                boolean z2 = z | (qm0Var2 != null && qm0Var2.getBounds().contains(x, y));
                qm0 qm0Var3 = this.c;
                z = z2 | (qm0Var3 != null && qm0Var3.getBounds().contains(x, y));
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
        ym4 ym4Var;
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
        if (this.S && !this.j0 && !kh6.a0) {
            qua[] quaVarArr = this.n;
            if ((view == quaVarArr[0] || view == quaVarArr[1] || (view == this.G0 && this.H0)) && (A0 = nwb.A0()) != null) {
                qua quaVar = view == this.G0 ? quaVarArr[0] : (qua) view;
                if (quaVar != null && quaVar.getVisibility() == 0 && (quaVar.getText() instanceof String)) {
                    TextPaint textPaint = quaVar.getTextPaint();
                    textPaint.getFontMetricsInt(this.V);
                    textPaint.getTextBounds((String) quaVar.getText(), 0, 1, this.a0);
                    int width = ((this.a0.width() - (A0.getIntrinsicWidth() + nwb.D1)) / 2) + quaVar.getTextStartX() + nwb.D1;
                    f = 255.0f;
                    f2 = 1.0f;
                    int textStartY = quaVar.getTextStartY() + nwb.E1 + ((int) Math.ceil((quaVar.getTextHeight() - this.a0.height()) / 2.0f)) + ((int) ((1.0f - this.G0.getScaleY()) * bm.M(8.0f)));
                    A0.setBounds(width, textStartY - A0.getIntrinsicHeight(), A0.getIntrinsicWidth() + width, textStartY);
                    A0.setAlpha((int) (quaVar.getAlpha() * this.G0.getAlpha() * 255.0f));
                    A0.draw(canvas);
                    if (this.j1) {
                        view.invalidate();
                        invalidate();
                    }
                } else {
                    f = 255.0f;
                    f2 = 1.0f;
                }
                if (nwb.G1) {
                    if (this.T == null) {
                        this.T = new gwa(0);
                    }
                } else if (!this.W && this.T != null) {
                    this.T = null;
                }
                gwa gwaVar = this.T;
                if (gwaVar != null) {
                    gwaVar.b(canvas, this);
                } else {
                    zm4 zm4Var = this.U;
                    if (zm4Var != null) {
                        ArrayList arrayList = (ArrayList) zm4Var.d;
                        ArrayList arrayList2 = (ArrayList) zm4Var.c;
                        if (canvas != null) {
                            int size = arrayList2.size();
                            for (int i = 0; i < size; i++) {
                                ym4 ym4Var2 = (ym4) arrayList2.get(i);
                                Paint paint = (Paint) ym4Var2.k.b;
                                paint.setColor(ym4Var2.j);
                                paint.setStrokeWidth(bm.M(1.5f) * ym4Var2.i);
                                paint.setAlpha((int) (ym4Var2.f * f));
                                canvas.drawPoint(ym4Var2.a, ym4Var2.b, paint);
                            }
                            SecureRandom secureRandom = Utilities.b;
                            if (secureRandom.nextBoolean() && arrayList2.size() + 8 < 150) {
                                int i2 = bm.m;
                                float nextFloat = secureRandom.nextFloat() * getMeasuredWidth();
                                float f3 = 20.0f;
                                float nextFloat2 = (secureRandom.nextFloat() * j07.x(20.0f, getMeasuredHeight(), i2)) + i2;
                                int nextInt = secureRandom.nextInt(4);
                                int i3 = nextInt != 0 ? nextInt != 1 ? nextInt != 2 ? nextInt != 3 ? -5752 : -15088582 : -207021 : -843755 : -13357350;
                                int i4 = 0;
                                while (i4 < 8) {
                                    SecureRandom secureRandom2 = Utilities.b;
                                    float f4 = f3;
                                    boolean z4 = drawChild;
                                    double nextInt2 = (secureRandom2.nextInt(dv7.s4) - 225) * 0.017453292519943295d;
                                    boolean z5 = z3;
                                    int i5 = i3;
                                    float cos = (float) Math.cos(nextInt2);
                                    float sin = (float) Math.sin(nextInt2);
                                    if (arrayList.isEmpty()) {
                                        ym4Var = new ym4(zm4Var);
                                    } else {
                                        ym4Var = (ym4) arrayList.get(0);
                                        arrayList.remove(0);
                                    }
                                    ym4Var.a = nextFloat;
                                    ym4Var.b = nextFloat2;
                                    ym4Var.c = cos * 1.5f;
                                    ym4Var.d = sin;
                                    i3 = i5;
                                    ym4Var.j = i3;
                                    float f5 = f2;
                                    ym4Var.f = f5;
                                    ym4Var.h = 0.0f;
                                    ym4Var.i = Math.max(f5, secureRandom2.nextFloat() * 1.5f);
                                    ym4Var.g = secureRandom2.nextInt(1000) + 1000;
                                    ym4Var.e = (secureRandom2.nextFloat() * 4.0f) + f4;
                                    arrayList2.add(ym4Var);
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
                            long min = Math.min(17L, currentTimeMillis - zm4Var.a);
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                ym4 ym4Var3 = (ym4) arrayList2.get(i6);
                                float f6 = ym4Var3.h;
                                float f7 = ym4Var3.g;
                                if (f6 >= f7) {
                                    if (arrayList.size() < 40) {
                                        arrayList.add(ym4Var3);
                                    }
                                    arrayList2.remove(i6);
                                    i6--;
                                    size2--;
                                    z2 = z6;
                                } else {
                                    z2 = z6;
                                    ym4Var3.f = 1.0f - bm.F.getInterpolation(f6 / f7);
                                    float f8 = ym4Var3.a;
                                    float f9 = ym4Var3.c;
                                    float f10 = ym4Var3.e;
                                    float f11 = min;
                                    ym4Var3.a = j07.d(f9 * f10, f11, 500.0f, f8);
                                    float f12 = ym4Var3.b;
                                    float f13 = ym4Var3.d;
                                    ym4Var3.b = (((f10 * f13) * f11) / 500.0f) + f12;
                                    ym4Var3.d = (f11 / 100.0f) + f13;
                                    ym4Var3.h += f11;
                                }
                                i6++;
                                z6 = z2;
                            }
                            zm4Var.a = currentTimeMillis;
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

    @Override // h87
    public final boolean e() {
        return true;
    }

    @Override // h87
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override // h87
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

    public qua getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public eq5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override // h87
    public int getButtonsGlassBackgroundColor() {
        wm0 wm0Var = this.W0;
        if (wm0Var != null) {
            return wm0Var.a(wm0Var.e);
        }
        return 0;
    }

    @Override // h87
    public im0 getButtonsGlassColorProvider() {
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

    @Override // h87
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // h87
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // h87
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // h87
    public im0 getMenuGlassColorProvider() {
        return this.W0;
    }

    @Override // h87
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override // h87
    public iwb getMenuResourcesProvider() {
        return this.K0;
    }

    @Override // h87
    public int getMenuRise() {
        return this.Z0;
    }

    @Override // h87
    public View getMenuView() {
        return this.F;
    }

    public boolean getOccupyStatusBar() {
        return this.J;
    }

    @Override // h87
    public gua getOpenMenuOverlay() {
        return this.a1;
    }

    public lf0 getSearchAvatarImageView() {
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
        qua quaVar = this.r;
        if (quaVar != null) {
            return quaVar.getTextColor();
        }
        return 0;
    }

    public qua getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        qua quaVar = this.n[0];
        if (quaVar == null) {
            return null;
        }
        return quaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.w0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        qua quaVar = this.n[0];
        if (quaVar != null) {
            return quaVar.getPaint().getFontMetricsInt();
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(bm.M((bm.R1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        return textPaint.getFontMetricsInt();
    }

    public qua getTitleTextView() {
        return this.n[0];
    }

    public qua getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.G0;
    }

    @Override // h87
    public final boolean h() {
        return false;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // h87
    public final boolean i() {
        return false;
    }

    @Override // h87
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override // h87
    public final qm0 k(gua guaVar) {
        sm0 sm0Var = this.X0;
        if (sm0Var == null) {
            sm0Var = this.V0;
        }
        if (sm0Var == null) {
            return null;
        }
        qm0 c = sm0Var.c(guaVar, null, false);
        c.q(this.W0);
        js8.r(c, bm.M(23.0f), 6.0f);
        return c;
    }

    @Override // h87
    public final boolean l() {
        return false;
    }

    public final void m() {
        if (this.B1) {
            float f = this.C1 ? 1.0f : this.G1;
            int i = this.E1;
            iwb iwbVar = this.K0;
            int w0 = i == -1 ? 0 : nwb.w0(i, iwbVar);
            int i2 = this.D1;
            int w02 = i2 == -1 ? 0 : nwb.w0(i2, iwbVar);
            if (w02 == 0) {
                w02 = vo2.o(w0, 0);
            }
            if (w0 == 0) {
                w0 = vo2.o(w02, 0);
            }
            setBackgroundColor(vo2.f(f, w0, w02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.M0) {
                invalidate();
            }
        }
    }

    public final void n() {
        if (kh6.a0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new Fade());
        transitionSet.addTransition(new a6((byte) 0));
        this.A0 = false;
        transitionSet.setDuration(220L);
        transitionSet.setInterpolator((TimeInterpolator) t63.f);
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void o(boolean z) {
        ca2 ca2Var = this.T0;
        if (ca2Var == null) {
            return;
        }
        y92 y92Var = ca2Var.e;
        boolean z2 = y92Var != null && y92Var.getVisibility() == 0;
        int min = Math.min(getMeasuredWidth() - bm.M(116.0f), this.T0.getVisualWidth());
        bb4 bb4Var = this.n1;
        if (z) {
            float f = min;
            if ((bb4Var.h ? bb4Var.g : bb4Var.f) != f) {
                bb4Var.a(f);
            }
        } else {
            bb4Var.c(min);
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
                dv7.e().k(dv7.w4, new Object[0]);
            } else if (vo2.h(i) < 0.699999988079071d) {
                bm.n3((Activity) getContext(), false);
            } else {
                bm.n3((Activity) getContext(), true);
            }
        }
        om omVar = this.e0;
        if (js8.A(omVar)) {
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
                dv7.e().k(dv7.w4, new Object[0]);
            } else if (vo2.h(i) < 0.699999988079071d) {
                bm.n3((Activity) getContext(), false);
            } else {
                bm.n3((Activity) getContext(), true);
            }
        }
        om omVar = this.e0;
        if (js8.A(omVar)) {
            omVar.l(null);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable A0;
        if (this.S && !this.j0 && !kh6.a0 && motionEvent.getAction() == 0 && (A0 = nwb.A0()) != null && A0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.W = true;
            gwa gwaVar = this.T;
            qua[] quaVarArr = this.n;
            if (gwaVar == null) {
                this.U = null;
                this.T = new gwa(0);
                quaVarArr[0].invalidate();
                invalidate();
            } else {
                this.T = null;
                zm4 zm4Var = new zm4();
                zm4Var.c = new ArrayList();
                zm4Var.d = new ArrayList();
                Paint paint = new Paint(1);
                zm4Var.b = paint;
                paint.setStrokeWidth(bm.M(1.5f));
                paint.setColor(nwb.x0(null, nwb.A8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) zm4Var.d).add(new ym4(zm4Var));
                }
                this.U = zm4Var;
                quaVarArr[0].invalidate();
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
        qua[] quaVarArr;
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
            int M2 = this.F.p() ? bm.M(this.n0 ? 0.0f : bm.R1() ? 74.0f : 66.0f) : getMeasuredWidth() - this.F.getMeasuredWidth();
            s6 s6Var2 = this.F;
            s6Var2.layout(M2, statusBarInset, s6Var2.getMeasuredWidth() + M2, this.F.getMeasuredHeight() + statusBarInset);
        }
        int i11 = 0;
        while (true) {
            quaVarArr = this.n;
            if (i11 >= 2) {
                break;
            }
            qua quaVar = quaVarArr[i11];
            if (quaVar != null && quaVar.getVisibility() != 8) {
                if (this.z0) {
                    qua quaVar2 = this.r;
                    currentActionBarHeight = (quaVar2 != null || quaVar2.getVisibility() == 8) ? (getCurrentActionBarHeight() - quaVarArr[i11].getTextHeight()) / 2 : bm.M((bm.R1() || getResources().getConfiguration().orientation != 2) ? 3.0f : 2.0f) + bm.M(2.0f) + (((getCurrentActionBarHeight() / 2) - quaVarArr[i11].getTextHeight()) / 2);
                } else {
                    qua quaVar22 = this.r;
                    if (quaVar22 != null) {
                    }
                }
                int measuredWidth2 = this.I0 ? (getMeasuredWidth() - quaVarArr[i11].getMeasuredWidth()) / 2 : i10;
                qua quaVar3 = quaVarArr[i11];
                int i12 = currentActionBarHeight + statusBarInset;
                quaVar3.layout(measuredWidth2, i12 - quaVar3.getPaddingTop(), quaVarArr[i11].getMeasuredWidth() + measuredWidth2, quaVarArr[i11].getPaddingBottom() + ((quaVarArr[i11].getTextHeight() + i12) - quaVarArr[i11].getPaddingTop()));
            }
            i11++;
        }
        if (this.A1 != null) {
            int currentActionBarHeight2 = ((((getCurrentActionBarHeight() / 2) - this.A1.getMeasuredHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - bm.M(2.0f);
            c6 c6Var = this.A1;
            int i13 = currentActionBarHeight2 + statusBarInset;
            c6Var.layout(i10, i13, c6Var.getMeasuredWidth() + i10, this.A1.getMeasuredHeight() + i13);
        }
        qua quaVar4 = this.r;
        if (quaVar4 != null && quaVar4.getVisibility() != 8) {
            int currentActionBarHeight3 = ((((getCurrentActionBarHeight() / 2) - this.r.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - bm.M(2.0f);
            int measuredWidth3 = this.I0 ? (getMeasuredWidth() - this.r.getMeasuredWidth()) / 2 : i10;
            qua quaVar5 = this.r;
            int i14 = currentActionBarHeight3 + statusBarInset;
            quaVar5.layout(measuredWidth3, i14, quaVar5.getMeasuredWidth() + measuredWidth3, this.r.getTextHeight() + i14);
        }
        qua quaVar6 = this.s;
        if (quaVar6 != null && quaVar6.getVisibility() != 8) {
            int currentActionBarHeight4 = (((getCurrentActionBarHeight() / 2) - this.s.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2);
            if (!bm.R1()) {
                int i15 = getResources().getConfiguration().orientation;
            }
            int M3 = currentActionBarHeight4 - bm.M(1.0f);
            qua quaVar7 = this.s;
            int i16 = M3 + statusBarInset;
            quaVar7.layout(i10, i16, quaVar7.getMeasuredWidth() + i10, this.s.getTextHeight() + i16);
        }
        lf0 lf0Var = this.f;
        if (lf0Var != null) {
            lf0Var.layout(bm.M(64.0f), ((getCurrentActionBarHeight() - this.f.getMeasuredHeight()) / 2) + statusBarInset, this.f.getMeasuredWidth() + bm.M(64.0f), ((this.f.getMeasuredHeight() + getCurrentActionBarHeight()) / 2) + statusBarInset);
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && childAt != quaVarArr[0] && childAt != quaVarArr[1] && childAt != this.A1 && childAt != this.r && childAt != this.F && childAt != this.e && childAt != this.s && childAt != this.f) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth4 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i18 = layoutParams.gravity;
                if (i18 == -1) {
                    i18 = 51;
                }
                int i19 = i18 & dv7.w1;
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
        qua[] quaVarArr;
        qua quaVar;
        int i3;
        qua quaVar2;
        qua quaVar3;
        qua quaVar4;
        c6 c6Var;
        qua quaVar5;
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
            if (aVar.F.p() && !aVar.o0) {
                aVar.F.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), makeMeasureSpec2);
                int k = aVar.F.k();
                if (aVar.n0) {
                    f = 0.0f;
                } else if (bm.R1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(aVar.F.k() + (size - bm.M(f)), TLObject.FLAG_30);
                if (!aVar.E) {
                    aVar.F.r(-k);
                }
            } else if (aVar.o0) {
                if (aVar.n0) {
                    f = 0.0f;
                } else if (bm.R1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = js8.f(f, size, TLObject.FLAG_30);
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
            quaVarArr = aVar.n;
            if (i5 >= 2) {
                break;
            }
            qua quaVar6 = quaVarArr[0];
            if ((quaVar6 == null || quaVar6.getVisibility() == 8) && ((quaVar = aVar.r) == null || quaVar.getVisibility() == 8)) {
                i3 = i4;
            } else {
                s6 s6Var2 = aVar.F;
                int measuredWidth = s6Var2 != null ? s6Var2.getMeasuredWidth() : 0;
                int max = Math.max(aVar.I0 ? size - (Math.max(M, (bm.M(16.0f) + measuredWidth) + aVar.b0) << i4) : j07.x(16.0f, size - measuredWidth, M) - aVar.b0, 0);
                int i6 = 20;
                if (!aVar.z0 ? i5 == i4 : i5 == 0) {
                    if (aVar.x0 && aVar.y0) {
                        qua quaVar7 = quaVarArr[i5];
                        i3 = i4;
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!bm.R1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        quaVar7.setTextSize(i6);
                        quaVar3 = quaVarArr[i5];
                        if (quaVar3 != null && quaVar3.getVisibility() != 8) {
                            quaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(quaVarArr[i5].getPaddingBottom() + quaVarArr[i5].getPaddingTop() + bm.M(24.0f), TLObject.FLAG_31));
                            if (aVar.A0) {
                                quaVarArr[i5].setPivotX(0.0f);
                                quaVarArr[i5].setPivotY(0.0f);
                            } else {
                                CharSequence text = quaVarArr[i5].getText();
                                qua quaVar8 = quaVarArr[i5];
                                quaVar8.setPivotX(quaVar8.getTextPaint().measureText(text, 0, text.length()) / 2.0f);
                                quaVarArr[i5].setPivotY(bm.M(24.0f) >> 1);
                            }
                        }
                        quaVar4 = aVar.r;
                        if (quaVar4 != null && quaVar4.getVisibility() != 8) {
                            aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
                        }
                        c6Var = aVar.A1;
                        if (c6Var != null) {
                            c6Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                        }
                        quaVar5 = aVar.s;
                        if (quaVar5 != null && quaVar5.getVisibility() != 8) {
                            aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
                        }
                    }
                }
                i3 = i4;
                qua quaVar9 = quaVarArr[0];
                if (quaVar9 == null || quaVar9.getVisibility() == 8 || (quaVar2 = aVar.r) == null || quaVar2.getVisibility() == 8) {
                    qua quaVar10 = quaVarArr[i5];
                    if (quaVar10 != null && quaVar10.getVisibility() != 8) {
                        qua quaVar11 = quaVarArr[i5];
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!bm.R1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        quaVar11.setTextSize(i6);
                    }
                    qua quaVar12 = aVar.r;
                    if (quaVar12 != null && quaVar12.getVisibility() != 8) {
                        aVar.r.setTextSize((bm.R1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                    qua quaVar13 = aVar.s;
                    if (quaVar13 != null) {
                        quaVar13.setTextSize((bm.R1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                } else {
                    qua quaVar14 = quaVarArr[i5];
                    if (quaVar14 != null) {
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!bm.R1()) {
                            i6 = 18;
                        }
                        quaVar14.setTextSize(i6);
                    }
                    aVar.r.setTextSize(bm.R1() ? 16 : 14);
                    qua quaVar15 = aVar.s;
                    if (quaVar15 != null) {
                        quaVar15.setTextSize(bm.R1() ? 16 : 14);
                    }
                }
                quaVar3 = quaVarArr[i5];
                if (quaVar3 != null) {
                    quaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(quaVarArr[i5].getPaddingBottom() + quaVarArr[i5].getPaddingTop() + bm.M(24.0f), TLObject.FLAG_31));
                    if (aVar.A0) {
                    }
                }
                quaVar4 = aVar.r;
                if (quaVar4 != null) {
                    aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
                }
                c6Var = aVar.A1;
                if (c6Var != null) {
                }
                quaVar5 = aVar.s;
                if (quaVar5 != null) {
                    aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_31));
                }
            }
            i5++;
            i4 = i3;
        }
        int i7 = i4;
        lf0 lf0Var = aVar.f;
        if (lf0Var != null) {
            lf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(42.0f), TLObject.FLAG_30));
        }
        int childCount = aVar.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = aVar.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != quaVarArr[0] && childAt != quaVarArr[i7] && childAt != aVar.A1 && childAt != aVar.r && childAt != aVar.F && childAt != aVar.e && childAt != aVar.s && childAt != aVar.f) {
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
            int i = ((drawable instanceof oe0) || (drawable instanceof a87)) ? 2 : 0;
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
        bb4 bb4Var = this.p1;
        float f = max;
        if ((bb4Var.h ? bb4Var.g : bb4Var.f) != f) {
            if (this.v1) {
                bb4Var.a(f);
            } else {
                bb4Var.c(f);
            }
        }
    }

    public void r(boolean z) {
        s6 s6Var;
        if (!this.o0 || (s6Var = this.F) == null) {
            return;
        }
        s6Var.i(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public final s6 s() {
        return u(null);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.v0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.G;
        if (u5Var != null) {
            kxb kxbVar = lxb.a;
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
            lxb.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(k6a k6aVar) {
        int i = nwb.a7;
        int i2 = nwb.s8;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = bm.R1();
        m();
        ug2 ug2Var = new ug2(this, k6aVar, (byte) 18);
        k6aVar.M.add(ug2Var);
        if (this.B1) {
            ug2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = k6aVar.canScrollVertically(-1);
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
        if (drawable instanceof oe0) {
            oe0 oe0Var = (oe0) drawable;
            oe0Var.c(false, C() ? 1.0f : 0.0f);
            oe0Var.b(this.t0);
            oe0Var.a(this.s0);
        } else if (drawable instanceof a87) {
            a87 a87Var = (a87) drawable;
            a87Var.k = this.y;
            a87Var.j = this.s0;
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
            if (drawable instanceof a87) {
                ((a87) drawable).k = i;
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
        qua[] quaVarArr = this.n;
        int length = quaVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            qua quaVar = quaVarArr[i];
            if (quaVar != null) {
                quaVar.setGravity(z ? 17 : 19);
            }
            i++;
        }
        qua quaVar2 = this.r;
        if (quaVar2 != null) {
            quaVar2.setGravity(z ? 17 : 19);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(ca2 ca2Var) {
        this.T0 = ca2Var;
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
        qm0 qm0Var = this.a;
        if (qm0Var == null || qm0Var.c == i) {
            return;
        }
        qm0Var.setAlpha(i);
        invalidate();
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.J0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.N = z;
    }

    @Override // h87
    public void setMenuGlassFrostedProgress(float f) {
        t45 t45Var = this.Y0;
        if (t45Var != null) {
            t45Var.j(f);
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
        qua[] quaVarArr = this.n;
        qua quaVar = quaVarArr[0];
        if (quaVar != null) {
            quaVar.setRightDrawableOnClick(onClickListener);
        }
        qua quaVar2 = quaVarArr[1];
        if (quaVar2 != null) {
            quaVar2.setRightDrawableOnClick(this.f0);
        }
    }

    public void setSearchAvatarImageView(lf0 lf0Var) {
        lf0 lf0Var2 = this.f;
        if (lf0Var2 != lf0Var) {
            if (lf0Var2 != null) {
                removeView(lf0Var2);
            }
            this.f = lf0Var;
            if (lf0Var != null) {
                addView(lf0Var);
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

    public void setSearchFilter(bl4 bl4Var) {
        s6 s6Var = this.F;
        if (s6Var != null) {
            s6Var.setFilter(bl4Var);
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
        lxb.q(this.r);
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
        qua[] quaVarArr = this.n;
        if (quaVarArr[0] == null) {
            z(0);
        }
        this.w0 = i;
        lxb.q(quaVarArr[0]);
        quaVarArr[0].setTextColor(i);
        quaVarArr[0].setEmojiColor(i);
        qua quaVar = quaVarArr[1];
        if (quaVar != null) {
            lxb.q(quaVar);
            quaVarArr[1].setTextColor(i);
            quaVarArr[1].setEmojiColor(i);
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

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        invalidate();
    }

    public final s6 u(String str) {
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
            lxb.h(nwb.w8, this.K0, this.G);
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

    @Override // fwb
    public final void updateColors() {
        m();
        qm0 qm0Var = this.a;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        qm0 qm0Var2 = this.c;
        if (qm0Var2 != null) {
            qm0Var2.updateColors();
        }
        qm0 qm0Var3 = this.b;
        if (qm0Var3 != null) {
            qm0Var3.updateColors();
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
        qua quaVar = new qua(getContext());
        this.s = quaVar;
        quaVar.setGravity(3);
        this.s.setVisibility(8);
        lxb.W(this.s, nwb.B8, this.K0);
        addView(this.s, 0, k1f.e(-2, -2, 51));
    }

    public final void w() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(nwb.f0(this.q0, 1, -1));
        this.e.setPadding(bm.M(1.0f), 0, 0, 0);
        addView(this.e, k1f.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(kh6.M0(2131754874, null));
    }

    public final s6 x() {
        s6 s6Var = this.F;
        if (s6Var != null) {
            return s6Var;
        }
        s6 s6Var2 = new s6(getContext(), this);
        this.F = s6Var2;
        addView(s6Var2, 0, k1f.e(-2, -1, 5));
        return this.F;
    }

    public final void y() {
        if (this.r != null) {
            return;
        }
        qua quaVar = new qua(getContext());
        this.r = quaVar;
        quaVar.setGravity(3);
        this.r.setVisibility(8);
        lxb.W(this.r, nwb.B8, this.K0);
        addView(this.r, 0, k1f.e(-2, -2, 51));
    }

    public final void z(int i) {
        qua[] quaVarArr = this.n;
        if (quaVarArr[i] != null) {
            return;
        }
        qua quaVar = new qua(getContext());
        quaVarArr[i] = quaVar;
        quaVar.setGravity(this.I0 ? 17 : 19);
        int i2 = this.w0;
        if (i2 != 0) {
            quaVarArr[i].setTextColor(i2);
        } else {
            lxb.W(quaVarArr[i], nwb.A8, this.K0);
        }
        qua quaVar2 = quaVarArr[i];
        quaVar2.setEmojiColor(quaVar2.getTextColor());
        quaVarArr[i].setTypeface(bm.o());
        quaVarArr[i].setDrawablePadding(bm.M(4.0f));
        quaVarArr[i].setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        quaVarArr[i].setRightDrawableTopPadding(-bm.M(1.0f));
        if (this.H0) {
            this.G0.addView(quaVarArr[i], 0, k1f.e(-2, -2, 51));
        } else {
            addView(quaVarArr[i], 0, k1f.e(-2, -2, 51));
        }
    }

    @Override // h87
    public View getMenuHostView() {
        return this;
    }

    @Override // ab4
    public final void D(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, nwb.a7, nwb.s8);
    }
}

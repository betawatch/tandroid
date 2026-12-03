package org.telegram.ui.ActionBar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class a extends FrameLayout implements ta4, ptb, n67 {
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
    public r6 F;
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
    public final stb K0;
    public boolean L;
    public psa L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public final Paint N0;
    public boolean O;
    public final Rect O0;
    public int P;
    public final qk4 P0;
    public AnimatorSet Q;
    public boolean Q0;
    public View[] R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public pta T;
    public u92 T0;
    public km4 U;
    public boolean U0;
    public Paint.FontMetricsInt V;
    public jm0 V0;
    public boolean W;
    public mm0 W0;
    public jm0 X0;
    public a35 Y0;
    public int Z0;
    public hm0 a;
    public Rect a0;
    public kra a1;
    public hm0 b;
    public int b0;
    public r7 b1;
    public hm0 c;
    public boolean c0;
    public final RectF c1;
    public final no5 d;
    public CharSequence d0;
    public boolean d1;
    public ImageView e;
    public cm e0;
    public Runnable e1;
    public bf0 f;
    public View.OnClickListener f0;
    public n99 f1;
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
    public final ura[] n;
    public boolean n0;
    public final ua4 n1;
    public boolean o0;
    public final dn0 o1;
    public float p0;
    public final ua4 p1;
    public int q0;
    public final dn0 q1;
    public ura r;
    public int r0;
    public int r1;
    public ura s;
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

    public a(Context context, stb stbVar) {
        super(context);
        this.d = no5.a;
        this.n = new ura[2];
        this.J = true;
        this.L = true;
        this.N = true;
        this.h0 = new Object[3];
        this.l0 = true;
        this.m0 = es7.d4;
        this.w0 = 0;
        this.N0 = new Paint();
        this.O0 = new Rect();
        this.P0 = new qk4(this);
        this.c1 = new RectF();
        this.k1 = -1;
        k63 k63Var = k63.h;
        this.n1 = new ua4(0, this, k63Var, 380L);
        this.o1 = new dn0(0, this, k63Var, 380L, false);
        this.p1 = new ua4(0, this, k63Var, 320L);
        this.q1 = new dn0(0, this, k63Var, 320L, false);
        this.x1 = true;
        this.z1 = es7.d4;
        this.F1 = true;
        this.G1 = 1.0f;
        this.K0 = stbVar;
        setOnClickListener(new s5(this, (byte) 0));
    }

    public static int getCurrentActionBarHeight() {
        if (pl.Q1()) {
            return pl.M(58.0f);
        }
        Point point = pl.q;
        return point.x > point.y ? pl.M(48.0f) : pl.M(56.0f);
    }

    public static View z(a aVar, float f, float f2, View view) {
        for (int childCount = aVar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = aVar.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt != view && f >= childAt.getX() && f <= childAt.getX() + childAt.getWidth() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public void A() {
        u5 u5Var = this.G;
        if (u5Var == null || !this.K) {
            return;
        }
        int childCount = u5Var.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = u5Var.getChildAt(i);
            if (childAt instanceof r7) {
                ((r7) childAt).p();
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
        ura[] uraVarArr = this.n;
        if (!z) {
            ura uraVar = uraVarArr[0];
            if (uraVar != null) {
                arrayList.add(ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property, 1.0f));
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<ura, Float>) property, 1.0f));
            }
        }
        r6 r6Var = this.F;
        if (r6Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(r6Var, (Property<r6, Float>) property, 1.0f));
        }
        int i3 = this.y;
        if (i3 == 0 || this.Q0) {
            es7.e().k(es7.u4, new Object[0]);
        } else if (mo2.h(i3) < 0.699999988079071d) {
            pl.m3((Activity) getContext(), false);
        } else {
            pl.m3((Activity) getContext(), true);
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
            ura uraVar2 = uraVarArr[0];
            if (uraVar2 != null) {
                uraVar2.setVisibility(0);
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                this.r.setVisibility(0);
            }
        }
        r6 r6Var2 = this.F;
        if (r6Var2 != null) {
            r6Var2.setVisibility(0);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof ee0) {
                ((ee0) drawable).c(true, 0.0f);
            }
            this.e.setBackgroundDrawable(wtb.f0(this.q0, 1, -1));
        }
    }

    public final boolean B() {
        return this.G != null && this.K;
    }

    public final boolean C(String str) {
        if (this.G == null || !this.K) {
            return false;
        }
        String str2 = this.H;
        return str2 == null ? str == null : str2.equals(str);
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        invalidate();
    }

    public boolean E() {
        return false;
    }

    public void F(boolean z) {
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
            ura uraVar = this.n[0];
            if (uraVar != null) {
                arrayList.add(uraVar);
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
        bf0 bf0Var = this.f;
        if (bf0Var != null) {
            bf0Var.setVisibility(0);
            this.g1.playTogether(ObjectAnimator.ofFloat(this.f, (Property<bf0, Float>) property, z ? 1.0f : 0.0f));
        }
        this.A0 = true;
        requestLayout();
        this.g1.addListener(new x5(this, arrayList, z, E));
        this.g1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof g67) {
                g67 g67Var = (g67) drawable;
                g67Var.h = true;
                g67Var.a(true, z ? 1.0f : 0.0f);
            }
        }
    }

    public final void H() {
        r6 r6Var = this.F;
        int childCount = r6Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = r6Var.getChildAt(i);
            if (childAt instanceof r7) {
                r7 r7Var = (r7) childAt;
                if (r7Var.v()) {
                    r7Var.F();
                }
            }
        }
    }

    public void I(String str) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            boolean z = this.o0;
            boolean z2 = !z;
            int childCount = r6Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = r6Var.getChildAt(i);
                if (childAt instanceof r7) {
                    r7 r7Var = (r7) childAt;
                    if (r7Var.v()) {
                        if (!z) {
                            r6Var.b.F(r7Var.T(z2));
                        }
                        r7Var.P("", false);
                        r7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void J(RecyclerView recyclerView, int i, int i2) {
        this.D1 = i;
        this.E1 = i2;
        this.C1 = pl.Q1();
        mg2 mg2Var = new mg2(this, recyclerView, (byte) 19);
        recyclerView.j(new y(mg2Var, (byte) 1));
        if (this.B1) {
            mg2Var.run();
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
                imageView.setBackgroundDrawable(wtb.f0(i, 1, -1));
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
            imageView2.setBackgroundDrawable(wtb.f0(i, 1, -1));
        }
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.s();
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
                if (drawable instanceof ee0) {
                    ((ee0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.s0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof ee0) {
                    ((ee0) drawable2).a(i);
                } else if (drawable2 instanceof g67) {
                    ((g67) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            r6 r6Var = this.F;
            if (r6Var != null) {
                r6Var.t();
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
                    if (childAt instanceof r7) {
                        ((r7) childAt).I(i);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        r6 r6Var = this.F;
        if (r6Var != null) {
            int childCount2 = r6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = r6Var.getChildAt(i2);
                if (childAt2 instanceof r7) {
                    ((r7) childAt2).I(i);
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
                    if (childAt instanceof r7) {
                        ((r7) childAt).O(i, z);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        r6 r6Var = this.F;
        if (r6Var != null) {
            int childCount2 = r6Var.getChildCount();
            while (i2 < childCount2) {
                View childAt2 = r6Var.getChildAt(i2);
                if (childAt2 instanceof r7) {
                    ((r7) childAt2).O(i, z);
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
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setPopupItemsSelectorColor(i);
        }
    }

    public final void P(int i, boolean z) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            int childCount = r6Var.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = r6Var.getChildAt(i2);
                if (childAt instanceof r7) {
                    r7 r7Var = (r7) childAt;
                    if (r7Var.v()) {
                        if (z) {
                            r7Var.getSearchField().setHintTextColor(i);
                            return;
                        } else {
                            r7Var.getSearchField().setTextColor(i);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void Q(CharSequence charSequence, cm cmVar) {
        ura[] uraVarArr = this.n;
        if (charSequence != null && uraVarArr[0] == null) {
            y(0);
        }
        ura uraVar = uraVarArr[0];
        if (uraVar != null) {
            uraVar.setVisibility((charSequence == null || this.o0) ? 4 : 0);
            ura uraVar2 = uraVarArr[0];
            this.d0 = charSequence;
            uraVar2.k(charSequence);
            if (this.D0) {
                cm cmVar2 = this.e0;
                if (op8.A(cmVar2)) {
                    cmVar2.l(null);
                }
            }
            ura uraVar3 = uraVarArr[0];
            this.e0 = cmVar;
            uraVar3.i(cmVar);
            if (this.D0) {
                cm cmVar3 = this.e0;
                if (op8.A(cmVar3)) {
                    cmVar3.l(uraVarArr[0]);
                }
            }
            uraVarArr[0].setRightDrawableOnClick(this.f0);
        }
        this.z0 = false;
    }

    public final void R(CharSequence charSequence, boolean z, long j, k63 k63Var) {
        ura[] uraVarArr = this.n;
        byte b = 0;
        if (uraVarArr[0] == null || charSequence == null) {
            setTitle(charSequence);
            return;
        }
        boolean z2 = this.x0 && !TextUtils.isEmpty(this.B0);
        if (z2) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.setAlpha(0.0f);
            }
            op8.s(this.r.animate(), z ? 0.0f : 1.0f, 220L);
        }
        ura uraVar = uraVarArr[1];
        if (uraVar != null) {
            if (uraVar.getParent() != null) {
                ((ViewGroup) uraVarArr[1].getParent()).removeView(uraVarArr[1]);
            }
            uraVarArr[1] = null;
        }
        uraVarArr[1] = uraVarArr[0];
        uraVarArr[0] = null;
        setTitle(charSequence);
        this.z0 = z;
        uraVarArr[0].setAlpha(0.0f);
        if (!z2) {
            ura uraVar2 = uraVarArr[0];
            int M = pl.M(20.0f);
            if (!z) {
                M = -M;
            }
            uraVar2.setTranslationY(M);
        }
        ViewPropertyAnimator duration = uraVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
        if (k63Var != null) {
            duration.setInterpolator(k63Var);
        }
        duration.start();
        this.y0 = true;
        ViewPropertyAnimator alpha = uraVarArr[1].animate().alpha(0.0f);
        if (!z2) {
            int M2 = pl.M(20.0f);
            if (z) {
                M2 = -M2;
            }
            alpha.translationY(M2);
        }
        if (k63Var != null) {
            alpha.setInterpolator(k63Var);
        }
        alpha.setDuration(j).setListener(new y5(this, z2, z, b)).start();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(String str, int i, Runnable runnable) {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        a28 a28Var;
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
        cm cmVar = null;
        if (this.A1 != null) {
            this.A1.a(i == 2131751762 ? pl.G2(qf6.M0(2131743749, null), true, pl.M(2.6666667f), pl.M(2.0f)) : null, true);
        }
        if (str != null) {
            charSequence = qf6.M0(i, str);
        } else {
            CharSequence charSequence3 = this.d0;
            cmVar = this.e0;
            charSequence = charSequence3;
        }
        qk4 qk4Var = this.P0;
        if (str == null || (indexOf = TextUtils.indexOf(charSequence, "...")) < 0) {
            z = false;
            charSequence2 = charSequence;
        } else {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            qk4Var.M(valueOf, indexOf);
            z = true;
            charSequence2 = valueOf;
        }
        this.j0 = str != null;
        ura[] uraVarArr = this.n;
        if ((charSequence2 == null || uraVarArr[0] != 0) && getMeasuredWidth() != 0 && ((a28Var = uraVarArr[0]) == 0 || a28Var.getVisibility() == 0)) {
            a28 a28Var2 = uraVarArr[0];
            if (a28Var2 != 0) {
                a28Var2.animate().cancel();
                a28 a28Var3 = uraVarArr[1];
                if (a28Var3 != 0) {
                    a28Var3.animate().cancel();
                }
                if (uraVarArr[1] == 0) {
                    y(1);
                }
                uraVarArr[1].k(charSequence2);
                uraVarArr[1].setDrawablePadding(pl.M(4.0f));
                uraVarArr[1].i(cmVar);
                uraVarArr[1].setRightDrawableOnClick(this.f0);
                if (op8.A(cmVar)) {
                    cmVar.l(uraVarArr[1]);
                }
                if (z) {
                    qk4Var.e(uraVarArr[1]);
                }
                this.j1 = true;
                float alpha = uraVarArr[0].getAlpha();
                a28 a28Var4 = uraVarArr[1];
                uraVarArr[1] = uraVarArr[0];
                uraVarArr[0] = a28Var4;
                a28Var4.setAlpha(0.0f);
                uraVarArr[0].setTranslationY(-pl.M(20.0f));
                uraVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                ViewPropertyAnimator alpha2 = uraVarArr[1].animate().alpha(0.0f);
                if (this.r == null) {
                    alpha2.translationY(pl.M(20.0f));
                } else {
                    alpha2.scaleY(0.7f).scaleX(0.7f);
                }
                requestLayout();
                this.A0 = true;
                alpha2.setDuration(220L).setListener(new w5(this, b)).start();
            }
        } else {
            y(0);
            if (this.S) {
                uraVarArr[0].invalidate();
                invalidate();
            }
            uraVarArr[0].k(charSequence2);
            uraVarArr[0].setDrawablePadding(pl.M(4.0f));
            uraVarArr[0].i(cmVar);
            uraVarArr[0].setRightDrawableOnClick(this.f0);
            if (op8.A(cmVar)) {
                cmVar.l(uraVarArr[0]);
            }
            if (z) {
                qk4Var.e(uraVarArr[0]);
            } else {
                qk4Var.F(uraVarArr[0]);
            }
        }
        if (runnable == null) {
            runnable = this.i0;
        }
        this.k0 = runnable;
    }

    public final void T(jm0 jm0Var, mm0 mm0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.Q0 = true;
        this.S0 = z;
        this.V0 = jm0Var;
        this.W0 = mm0Var;
        hm0 c = jm0Var.c(this, null, false);
        c.q(mm0Var);
        c.r(pl.M(6.0f));
        this.a = c;
        if (z) {
            c.t(pl.M(18.33f), pl.M(23.0f), pl.M(23.0f), pl.M(18.33f));
        } else {
            c.s(pl.M(23.0f));
        }
        hm0 c2 = jm0Var.c(this, null, false);
        c2.q(mm0Var);
        op8.r(c2, pl.M(23.0f), 6.0f);
        this.b = c2;
        hm0 c3 = jm0Var.c(this, null, false);
        c3.q(mm0Var);
        op8.r(c3, pl.M(23.0f), 6.0f);
        this.c = c3;
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setTranslationX(-pl.M(10.0f));
            this.F.setGlassMode(true);
        }
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setTranslationX(-pl.M(10.0f));
            this.G.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(pl.M(2.0f));
        }
    }

    public boolean U(View view) {
        if (this.M) {
            ura[] uraVarArr = this.n;
            if (view == uraVarArr[0] || view == uraVarArr[1] || view == this.r || view == this.F || view == this.e || view == this.s || view == this.G0) {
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
                ura uraVar = this.n[0];
                if (uraVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(uraVar, (Property<ura, Float>) property, 0.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<ura, Float>) property, 0.0f));
                }
            }
            r6 r6Var = this.F;
            if (r6Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(r6Var, (Property<r6, Float>) property, 0.0f));
            }
        }
        int i = this.x;
        if (i == 0) {
            i = this.y;
        }
        if (i == 0 || this.Q0) {
            es7.e().k(es7.u4, new Object[0]);
        } else if (mo2.h(i) < 0.699999988079071d) {
            pl.m3((Activity) getContext(), false);
        } else {
            pl.m3((Activity) getContext(), true);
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
            if (drawable instanceof ee0) {
                ((ee0) drawable).c(true, 1.0f);
            }
            this.e.setBackgroundDrawable(wtb.f0(this.r0, 1, -1));
        }
    }

    public final void W() {
        boolean z = this.D0 && this.E0;
        if (this.F0 != z) {
            this.F0 = z;
            qk4 qk4Var = this.P0;
            if (!z) {
                qk4Var.a = false;
                ((AnimatorSet) qk4Var.d).cancel();
                return;
            }
            qk4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) qk4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // n67
    public final boolean a() {
        return false;
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.E1));
        hashSet.add(Integer.valueOf(this.D1));
    }

    @Override // n67
    public final void b(kra kraVar, r7 r7Var) {
        this.a1 = kraVar;
        this.b1 = r7Var;
        invalidate();
    }

    @Override // n67
    public final boolean c(r7 r7Var, RectF rectF) {
        int M = pl.M(6.0f);
        if (r7Var.getParent() == this.F && this.c != null && !this.w1 && !this.R0 && this.m1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f = M;
            rectF.inset(f, f);
            return true;
        }
        float M2 = pl.M(46.0f) / 2.0f;
        View view = (View) r7Var.getParent();
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + (view != null ? view.getX() : 0.0f);
        float height = ((getHeight() - this.P) - ((getCurrentActionBarHeight() + r0) / 2.0f)) + M2;
        rectF.set(width - M2, height - M2, width + M2, height + M2);
        return false;
    }

    @Override // n67
    public final boolean d() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0245  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        hm0 hm0Var;
        boolean z;
        r7 r7Var;
        ura[] uraVarArr;
        ura uraVar;
        Canvas canvas2 = canvas;
        int M = pl.M(6.0f);
        int M2 = pl.M(46.0f);
        float actionModeFactor = getActionModeFactor();
        int i2 = this.t1 ? this.r1 : (int) this.p1.f;
        if (this.u1) {
            i2 = Math.max((int) ((1.0f - this.m1) * this.s1), i2);
        }
        ImageView imageView = this.e;
        boolean z2 = imageView != null && imageView.getVisibility() == 0;
        int height = ((getHeight() - this.P) - ((getCurrentActionBarHeight() + M2) / 2)) - M;
        int i3 = M << 1;
        int i4 = height + M2 + i3;
        hm0 hm0Var2 = this.a;
        dn0 dn0Var = this.q1;
        if (hm0Var2 == null || this.R0 || !this.x1) {
            f = 1.0f;
        } else {
            if (!this.I0 || (uraVar = (uraVarArr = this.n)[0]) == null || uraVar.getVisibility() != 0) {
                f = 1.0f;
                int i5 = ((this.t1 || this.u1) ? i2 > 0 ? M : 0 : (int) (M * dn0Var.e)) + i2;
                int i6 = M + M2;
                int max = Math.max(i5, i6);
                i = 2;
                u92 u92Var = this.T0;
                dn0 dn0Var2 = this.o1;
                int W1 = pl.W1(u92Var == null ? 0.0f : 1.0f - dn0Var2.e, i5, max);
                int W12 = pl.W1(this.T0 != null ? 1.0f - dn0Var2.e : 0.0f, z2 ? i6 : 0, i6);
                int width = getWidth() - W1;
                int i7 = width - W12;
                if (this.T0 != null) {
                    int W13 = pl.W1(Math.max(this.m1, actionModeFactor), Math.min(i7, ((int) this.n1.f) + i3), i7);
                    W12 = ((width + W12) - W13) / 2;
                    width = W12 + W13;
                    float M3 = pl.M(3.0f) + ((W12 - ((ViewGroup.MarginLayoutParams) this.T0.getLayoutParams()).leftMargin) - this.T0.getLeftPadding()) + M;
                    this.T0.setTranslationX(M3);
                    this.T0.setPivotX((r4.getMeasuredWidth() / 2.0f) - M3);
                }
                this.a.setBounds(W12, height, width, i4);
                if (!this.U0) {
                    this.a.draw(canvas2);
                }
                hm0Var = this.b;
                if (hm0Var != null && z2) {
                    hm0Var.setBounds(0, height, M2 + i3, i4);
                    this.b.draw(canvas2);
                }
                if (this.c != null && i2 > 0 && !this.R0 && !this.w1 && ((r7Var = this.b1) == null || r7Var.getParent() != this.F || !c(this.b1, this.c1))) {
                    this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
                    this.c.setAlpha(!this.t1 ? 255 : (int) (dn0Var.e * 255.0f));
                    this.c.draw(canvas2);
                }
                if (this.M0 && this.y != 0) {
                    this.O0.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    int i8 = this.y;
                    Paint paint = this.N0;
                    paint.setColor(i8);
                    z = this.B1;
                    psa psaVar = this.L0;
                    if (z) {
                        canvas2 = canvas;
                        psaVar.I(canvas2, getY(), this.O0, paint, true);
                    } else {
                        float y = getY();
                        float f2 = f - (this.C1 ? f : this.G1);
                        psaVar.getClass();
                        psaVar.J(canvas2, y, this.O0, paint, true, pl.W1(f2, es7.d4, Color.alpha(wtb.v0((psa.E() && mka.o() == i) ? wtb.og : wtb.pg, psaVar.getResourceProvider()))));
                        canvas2 = canvas;
                    }
                }
                this.v1 = true;
                if (this.l1) {
                    super.dispatchDraw(canvas);
                    return;
                }
                ImageView imageView2 = this.e;
                if (imageView2 == null || imageView2.getVisibility() != 0) {
                    return;
                }
                drawChild(canvas2, this.e, getDrawingTime());
                return;
            }
            f = 1.0f;
            int M4 = pl.M(48.0f) + ((int) Math.ceil(uraVarArr[0].getTextWidth())) + i3;
            int round = Math.round(uraVarArr[0].getTranslationX()) + ((getWidth() - M4) / 2);
            this.a.setBounds(round, height, M4 + round, i4);
            if (!this.U0) {
                this.a.draw(canvas2);
            }
        }
        i = 2;
        hm0Var = this.b;
        if (hm0Var != null) {
            hm0Var.setBounds(0, height, M2 + i3, i4);
            this.b.draw(canvas2);
        }
        if (this.c != null) {
            this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
            this.c.setAlpha(!this.t1 ? 255 : (int) (dn0Var.e * 255.0f));
            this.c.draw(canvas2);
        }
        if (this.M0) {
            this.O0.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
            int i82 = this.y;
            Paint paint2 = this.N0;
            paint2.setColor(i82);
            z = this.B1;
            psa psaVar2 = this.L0;
            if (z) {
            }
        }
        this.v1 = true;
        if (this.l1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.T0 != null && this.Q0 && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            float f = x;
            float f2 = y;
            View z = z(this, f, f2, this.T0);
            if (z == null) {
                z = z(this, f, f2, null);
            }
            hm0 hm0Var = this.a;
            boolean z2 = hm0Var != null && hm0Var.getBounds().contains(x, y);
            if (z != null && z != this.T0) {
                hm0 hm0Var2 = this.b;
                boolean z3 = z2 | (hm0Var2 != null && hm0Var2.getBounds().contains(x, y));
                hm0 hm0Var3 = this.c;
                z2 = z3 | (hm0Var3 != null && hm0Var3.getBounds().contains(x, y));
            }
            if (!z2) {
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
        jm4 jm4Var;
        r7 r7Var;
        e eVar = this.u0;
        if (eVar != null && eVar.getParentLayout() != null) {
            this.u0.getParentLayout().getClass();
        }
        boolean z3 = true;
        if (this.C0 && view == this.e) {
            return true;
        }
        if (view == this.F && (r7Var = this.b1) != null && r7Var != null && r7Var.getParent() == this.F && c(this.b1, this.c1)) {
            return true;
        }
        boolean U = U(view);
        if (U) {
            canvas.save();
            canvas.clipRect(0.0f, (-getTranslationY()) + (this.J ? getStatusBarInset() : 0), getMeasuredWidth(), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.S && !this.j0 && !qf6.a0) {
            ura[] uraVarArr = this.n;
            if ((view == uraVarArr[0] || view == uraVarArr[1] || (view == this.G0 && this.H0)) && (z0 = wtb.z0()) != null) {
                ura uraVar = view == this.G0 ? uraVarArr[0] : (ura) view;
                if (uraVar != null && uraVar.getVisibility() == 0 && (uraVar.getText() instanceof String)) {
                    TextPaint textPaint = uraVar.getTextPaint();
                    textPaint.getFontMetricsInt(this.V);
                    textPaint.getTextBounds((String) uraVar.getText(), 0, 1, this.a0);
                    int width = ((this.a0.width() - (z0.getIntrinsicWidth() + wtb.D1)) / 2) + uraVar.getTextStartX() + wtb.D1;
                    f = 255.0f;
                    f2 = 1.0f;
                    int textStartY = uraVar.getTextStartY() + wtb.E1 + ((int) Math.ceil((uraVar.getTextHeight() - this.a0.height()) / 2.0f)) + ((int) ((1.0f - this.G0.getScaleY()) * pl.M(8.0f)));
                    z0.setBounds(width, textStartY - z0.getIntrinsicHeight(), z0.getIntrinsicWidth() + width, textStartY);
                    z0.setAlpha((int) (uraVar.getAlpha() * this.G0.getAlpha() * 255.0f));
                    z0.draw(canvas);
                    if (this.j1) {
                        view.invalidate();
                        invalidate();
                    }
                } else {
                    f = 255.0f;
                    f2 = 1.0f;
                }
                if (wtb.G1) {
                    if (this.T == null) {
                        this.T = new pta(0);
                    }
                } else if (!this.W && this.T != null) {
                    this.T = null;
                }
                pta ptaVar = this.T;
                if (ptaVar != null) {
                    ptaVar.b(canvas, this);
                } else {
                    km4 km4Var = this.U;
                    if (km4Var != null) {
                        ArrayList arrayList = (ArrayList) km4Var.d;
                        ArrayList arrayList2 = (ArrayList) km4Var.c;
                        if (canvas != null) {
                            int size = arrayList2.size();
                            for (int i = 0; i < size; i++) {
                                jm4 jm4Var2 = (jm4) arrayList2.get(i);
                                Paint paint = (Paint) jm4Var2.k.b;
                                paint.setColor(jm4Var2.j);
                                paint.setStrokeWidth(pl.M(1.5f) * jm4Var2.i);
                                paint.setAlpha((int) (jm4Var2.f * f));
                                canvas.drawPoint(jm4Var2.a, jm4Var2.b, paint);
                            }
                            SecureRandom secureRandom = Utilities.b;
                            if (secureRandom.nextBoolean() && arrayList2.size() + 8 < 150) {
                                int i2 = pl.m;
                                float nextFloat = secureRandom.nextFloat() * getMeasuredWidth();
                                float f3 = 20.0f;
                                float nextFloat2 = (secureRandom.nextFloat() * x07.x(20.0f, getMeasuredHeight(), i2)) + i2;
                                int nextInt = secureRandom.nextInt(4);
                                int i3 = nextInt != 0 ? nextInt != 1 ? nextInt != 2 ? nextInt != 3 ? -5752 : -15088582 : -207021 : -843755 : -13357350;
                                int i4 = 0;
                                while (i4 < 8) {
                                    SecureRandom secureRandom2 = Utilities.b;
                                    float f4 = f3;
                                    boolean z4 = drawChild;
                                    double nextInt2 = (secureRandom2.nextInt(es7.s4) - 225) * 0.017453292519943295d;
                                    boolean z5 = z3;
                                    int i5 = i3;
                                    float cos = (float) Math.cos(nextInt2);
                                    float sin = (float) Math.sin(nextInt2);
                                    if (arrayList.isEmpty()) {
                                        jm4Var = new jm4(km4Var);
                                    } else {
                                        jm4Var = (jm4) arrayList.get(0);
                                        arrayList.remove(0);
                                    }
                                    jm4Var.a = nextFloat;
                                    jm4Var.b = nextFloat2;
                                    jm4Var.c = cos * 1.5f;
                                    jm4Var.d = sin;
                                    i3 = i5;
                                    jm4Var.j = i3;
                                    float f5 = f2;
                                    jm4Var.f = f5;
                                    jm4Var.h = 0.0f;
                                    jm4Var.i = Math.max(f5, secureRandom2.nextFloat() * 1.5f);
                                    jm4Var.g = secureRandom2.nextInt(1000) + 1000;
                                    jm4Var.e = (secureRandom2.nextFloat() * 4.0f) + f4;
                                    arrayList2.add(jm4Var);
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
                            long min = Math.min(17L, currentTimeMillis - km4Var.a);
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                jm4 jm4Var3 = (jm4) arrayList2.get(i6);
                                float f6 = jm4Var3.h;
                                float f7 = jm4Var3.g;
                                if (f6 >= f7) {
                                    if (arrayList.size() < 40) {
                                        arrayList.add(jm4Var3);
                                    }
                                    arrayList2.remove(i6);
                                    i6--;
                                    size2--;
                                    z2 = z6;
                                } else {
                                    z2 = z6;
                                    jm4Var3.f = 1.0f - pl.F.getInterpolation(f6 / f7);
                                    float f8 = jm4Var3.a;
                                    float f9 = jm4Var3.c;
                                    float f10 = jm4Var3.e;
                                    float f11 = min;
                                    jm4Var3.a = en4.A(f9 * f10, f11, 500.0f, f8);
                                    float f12 = jm4Var3.b;
                                    float f13 = jm4Var3.d;
                                    jm4Var3.b = (((f10 * f13) * f11) / 500.0f) + f12;
                                    jm4Var3.d = (f11 / 100.0f) + f13;
                                    jm4Var3.h += f11;
                                }
                                i6++;
                                z6 = z2;
                            }
                            km4Var.a = currentTimeMillis;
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

    @Override // n67
    public final boolean e(r7 r7Var) {
        return false;
    }

    public final boolean f(String str) {
        if (this.G == null) {
            return false;
        }
        String str2 = this.H;
        return str2 == null ? str == null : str2.equals(str);
    }

    @Override // n67
    public final boolean g() {
        return true;
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.v0;
    }

    public r6 getActionMode() {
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

    public ura getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public no5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override // n67
    public int getButtonsGlassBackgroundColor() {
        mm0 mm0Var = this.W0;
        if (mm0Var != null) {
            return mm0Var.a(mm0Var.e);
        }
        return 0;
    }

    @Override // n67
    public zl0 getButtonsGlassColorProvider() {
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

    @Override // n67
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // n67
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // n67
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // n67
    public zl0 getMenuGlassColorProvider() {
        return this.W0;
    }

    @Override // n67
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override // n67
    public stb getMenuResourcesProvider() {
        return this.K0;
    }

    @Override // n67
    public int getMenuRise() {
        return this.Z0;
    }

    @Override // n67
    public View getMenuView() {
        return this.F;
    }

    public boolean getOccupyStatusBar() {
        return this.J;
    }

    @Override // n67
    public kra getOpenMenuOverlay() {
        return this.a1;
    }

    public bf0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.m0;
    }

    public int getStatusBarInset() {
        int i = this.k1;
        return i >= 0 ? i : pl.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r == null || (charSequence = this.B0) == null) {
            return null;
        }
        return charSequence.toString();
    }

    public int getSubtitleColorInternal() {
        ura uraVar = this.r;
        if (uraVar != null) {
            return uraVar.getTextColor();
        }
        return 0;
    }

    public ura getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        ura uraVar = this.n[0];
        if (uraVar == null) {
            return null;
        }
        return uraVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.w0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        ura uraVar = this.n[0];
        if (uraVar != null) {
            return uraVar.getPaint().getFontMetricsInt();
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(pl.M((pl.Q1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        return textPaint.getFontMetricsInt();
    }

    public ura getTitleTextView() {
        return this.n[0];
    }

    public ura getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.G0;
    }

    @Override // n67
    public final boolean h() {
        return false;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // n67
    public final boolean i() {
        return false;
    }

    @Override // n67
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override // n67
    public final hm0 k(kra kraVar) {
        jm0 jm0Var = this.X0;
        if (jm0Var == null) {
            jm0Var = this.V0;
        }
        if (jm0Var == null) {
            return null;
        }
        hm0 c = jm0Var.c(kraVar, null, false);
        c.q(this.W0);
        op8.r(c, pl.M(23.0f), 6.0f);
        return c;
    }

    @Override // n67
    public final boolean l() {
        return false;
    }

    public final void m() {
        if (this.B1) {
            float f = this.C1 ? 1.0f : this.G1;
            int i = this.E1;
            stb stbVar = this.K0;
            int v0 = i == -1 ? 0 : wtb.v0(i, stbVar);
            int i2 = this.D1;
            int v02 = i2 == -1 ? 0 : wtb.v0(i2, stbVar);
            if (v02 == 0) {
                v02 = mo2.o(v0, 0);
            }
            if (v0 == 0) {
                v0 = mo2.o(v02, 0);
            }
            setBackgroundColor(mo2.f(f, v0, v02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.M0) {
                invalidate();
            }
        }
    }

    public final void n() {
        if (qf6.a0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new Fade());
        transitionSet.addTransition(new a6((byte) 0));
        this.A0 = false;
        transitionSet.setDuration(220L);
        transitionSet.setInterpolator((TimeInterpolator) k63.f);
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void o(boolean z) {
        u92 u92Var = this.T0;
        if (u92Var == null) {
            return;
        }
        q92 q92Var = u92Var.e;
        boolean z2 = q92Var != null && q92Var.getVisibility() == 0;
        int min = Math.min(getMeasuredWidth() - pl.M(116.0f), this.T0.getVisualWidth());
        ua4 ua4Var = this.n1;
        if (z) {
            float f = min;
            if ((ua4Var.h ? ua4Var.g : ua4Var.f) != f) {
                ua4Var.a(f);
            }
        } else {
            ua4Var.c(min);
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
                es7.e().k(es7.u4, new Object[0]);
            } else if (mo2.h(i) < 0.699999988079071d) {
                pl.m3((Activity) getContext(), false);
            } else {
                pl.m3((Activity) getContext(), true);
            }
        }
        cm cmVar = this.e0;
        if (op8.A(cmVar)) {
            cmVar.l(this.n[0]);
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
                es7.e().k(es7.u4, new Object[0]);
            } else if (mo2.h(i) < 0.699999988079071d) {
                pl.m3((Activity) getContext(), false);
            } else {
                pl.m3((Activity) getContext(), true);
            }
        }
        cm cmVar = this.e0;
        if (op8.A(cmVar)) {
            cmVar.l(null);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.S && !this.j0 && !qf6.a0 && motionEvent.getAction() == 0 && (z0 = wtb.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.W = true;
            pta ptaVar = this.T;
            ura[] uraVarArr = this.n;
            if (ptaVar == null) {
                this.U = null;
                this.T = new pta(0);
                uraVarArr[0].invalidate();
                invalidate();
            } else {
                this.T = null;
                km4 km4Var = new km4();
                km4Var.c = new ArrayList();
                km4Var.d = new ArrayList();
                Paint paint = new Paint(1);
                km4Var.b = paint;
                paint.setStrokeWidth(pl.M(1.5f));
                paint.setColor(wtb.w0(null, wtb.A8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) km4Var.d).add(new jm4(km4Var));
                }
                this.U = km4Var;
                uraVarArr[0].invalidate();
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
        ura[] uraVarArr;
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
            M = pl.M(this.Q0 ? 24.0f : pl.Q1() ? 26.0f : 18.0f);
        } else {
            ImageView imageView2 = this.e;
            imageView2.layout(0, statusBarInset, imageView2.getMeasuredWidth(), this.e.getMeasuredHeight() + statusBarInset);
            M = pl.M(this.Q0 ? 76.0f : pl.Q1() ? 80.0f : 72.0f);
        }
        int i10 = M + this.h1;
        r6 r6Var = this.F;
        if (r6Var != null && r6Var.getVisibility() != 8) {
            int M2 = this.F.p() ? pl.M(this.n0 ? 0.0f : pl.Q1() ? 74.0f : 66.0f) : getMeasuredWidth() - this.F.getMeasuredWidth();
            r6 r6Var2 = this.F;
            r6Var2.layout(M2, statusBarInset, r6Var2.getMeasuredWidth() + M2, this.F.getMeasuredHeight() + statusBarInset);
        }
        int i11 = 0;
        while (true) {
            uraVarArr = this.n;
            if (i11 >= 2) {
                break;
            }
            ura uraVar = uraVarArr[i11];
            if (uraVar != null && uraVar.getVisibility() != 8) {
                if (this.z0) {
                    ura uraVar2 = this.r;
                    currentActionBarHeight = (uraVar2 != null || uraVar2.getVisibility() == 8) ? (getCurrentActionBarHeight() - uraVarArr[i11].getTextHeight()) / 2 : pl.M((pl.Q1() || getResources().getConfiguration().orientation != 2) ? 3.0f : 2.0f) + pl.M(2.0f) + (((getCurrentActionBarHeight() / 2) - uraVarArr[i11].getTextHeight()) / 2);
                } else {
                    ura uraVar22 = this.r;
                    if (uraVar22 != null) {
                    }
                }
                int measuredWidth2 = this.I0 ? (getMeasuredWidth() - uraVarArr[i11].getMeasuredWidth()) / 2 : i10;
                ura uraVar3 = uraVarArr[i11];
                int i12 = currentActionBarHeight + statusBarInset;
                uraVar3.layout(measuredWidth2, i12 - uraVar3.getPaddingTop(), uraVarArr[i11].getMeasuredWidth() + measuredWidth2, uraVarArr[i11].getPaddingBottom() + ((uraVarArr[i11].getTextHeight() + i12) - uraVarArr[i11].getPaddingTop()));
            }
            i11++;
        }
        if (this.A1 != null) {
            int currentActionBarHeight2 = ((((getCurrentActionBarHeight() / 2) - this.A1.getMeasuredHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - pl.M(2.0f);
            c6 c6Var = this.A1;
            int i13 = currentActionBarHeight2 + statusBarInset;
            c6Var.layout(i10, i13, c6Var.getMeasuredWidth() + i10, this.A1.getMeasuredHeight() + i13);
        }
        ura uraVar4 = this.r;
        if (uraVar4 != null && uraVar4.getVisibility() != 8) {
            int currentActionBarHeight3 = ((((getCurrentActionBarHeight() / 2) - this.r.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - pl.M(2.0f);
            int measuredWidth3 = this.I0 ? (getMeasuredWidth() - this.r.getMeasuredWidth()) / 2 : i10;
            ura uraVar5 = this.r;
            int i14 = currentActionBarHeight3 + statusBarInset;
            uraVar5.layout(measuredWidth3, i14, uraVar5.getMeasuredWidth() + measuredWidth3, this.r.getTextHeight() + i14);
        }
        ura uraVar6 = this.s;
        if (uraVar6 != null && uraVar6.getVisibility() != 8) {
            int currentActionBarHeight4 = (((getCurrentActionBarHeight() / 2) - this.s.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2);
            if (!pl.Q1()) {
                int i15 = getResources().getConfiguration().orientation;
            }
            int M3 = currentActionBarHeight4 - pl.M(1.0f);
            ura uraVar7 = this.s;
            int i16 = M3 + statusBarInset;
            uraVar7.layout(i10, i16, uraVar7.getMeasuredWidth() + i10, this.s.getTextHeight() + i16);
        }
        bf0 bf0Var = this.f;
        if (bf0Var != null) {
            bf0Var.layout(pl.M(64.0f), ((getCurrentActionBarHeight() - this.f.getMeasuredHeight()) / 2) + statusBarInset, this.f.getMeasuredWidth() + pl.M(64.0f), ((this.f.getMeasuredHeight() + getCurrentActionBarHeight()) / 2) + statusBarInset);
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && childAt != uraVarArr[0] && childAt != uraVarArr[1] && childAt != this.A1 && childAt != this.r && childAt != this.F && childAt != this.e && childAt != this.s && childAt != this.f) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth4 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i18 = layoutParams.gravity;
                if (i18 == -1) {
                    i18 = 51;
                }
                int i19 = i18 & es7.w1;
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
        ura[] uraVarArr;
        ura uraVar;
        int i3;
        ura uraVar2;
        ura uraVar3;
        ura uraVar4;
        c6 c6Var;
        ura uraVar5;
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
            M = pl.M(pl.Q1() ? 26.0f : 18.0f);
        } else {
            aVar.e.measure(View.MeasureSpec.makeMeasureSpec(pl.M(54.0f), TLObject.FLAG_30), makeMeasureSpec2);
            M = pl.M(pl.Q1() ? 80.0f : 72.0f);
        }
        r6 r6Var = aVar.F;
        if (r6Var != null && r6Var.getVisibility() != 8) {
            float f = 66.0f;
            if (aVar.F.p() && !aVar.o0) {
                aVar.F.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), makeMeasureSpec2);
                int k = aVar.F.k();
                if (aVar.n0) {
                    f = 0.0f;
                } else if (pl.Q1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(aVar.F.k() + (size - pl.M(f)), TLObject.FLAG_30);
                if (!aVar.E) {
                    aVar.F.r(-k);
                }
            } else if (aVar.o0) {
                if (aVar.n0) {
                    f = 0.0f;
                } else if (pl.Q1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = op8.f(f, size, TLObject.FLAG_30);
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
            uraVarArr = aVar.n;
            if (i5 >= 2) {
                break;
            }
            ura uraVar6 = uraVarArr[0];
            if ((uraVar6 == null || uraVar6.getVisibility() == 8) && ((uraVar = aVar.r) == null || uraVar.getVisibility() == 8)) {
                i3 = i4;
            } else {
                r6 r6Var2 = aVar.F;
                int measuredWidth = r6Var2 != null ? r6Var2.getMeasuredWidth() : 0;
                int max = Math.max(aVar.I0 ? size - (Math.max(M, (pl.M(16.0f) + measuredWidth) + aVar.b0) << i4) : x07.x(16.0f, size - measuredWidth, M) - aVar.b0, 0);
                int i6 = 20;
                if (!aVar.z0 ? i5 == i4 : i5 == 0) {
                    if (aVar.x0 && aVar.y0) {
                        ura uraVar7 = uraVarArr[i5];
                        i3 = i4;
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!pl.Q1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        uraVar7.setTextSize(i6);
                        uraVar3 = uraVarArr[i5];
                        if (uraVar3 != null && uraVar3.getVisibility() != 8) {
                            uraVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(uraVarArr[i5].getPaddingBottom() + uraVarArr[i5].getPaddingTop() + pl.M(24.0f), TLObject.FLAG_31));
                            if (aVar.A0) {
                                uraVarArr[i5].setPivotX(0.0f);
                                uraVarArr[i5].setPivotY(0.0f);
                            } else {
                                CharSequence text = uraVarArr[i5].getText();
                                ura uraVar8 = uraVarArr[i5];
                                uraVar8.setPivotX(uraVar8.getTextPaint().measureText(text, 0, text.length()) / 2.0f);
                                uraVarArr[i5].setPivotY(pl.M(24.0f) >> 1);
                            }
                        }
                        uraVar4 = aVar.r;
                        if (uraVar4 != null && uraVar4.getVisibility() != 8) {
                            aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_31));
                        }
                        c6Var = aVar.A1;
                        if (c6Var != null) {
                            c6Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                        }
                        uraVar5 = aVar.s;
                        if (uraVar5 != null && uraVar5.getVisibility() != 8) {
                            aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_31));
                        }
                    }
                }
                i3 = i4;
                ura uraVar9 = uraVarArr[0];
                if (uraVar9 == null || uraVar9.getVisibility() == 8 || (uraVar2 = aVar.r) == null || uraVar2.getVisibility() == 8) {
                    ura uraVar10 = uraVarArr[i5];
                    if (uraVar10 != null && uraVar10.getVisibility() != 8) {
                        ura uraVar11 = uraVarArr[i5];
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!pl.Q1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        uraVar11.setTextSize(i6);
                    }
                    ura uraVar12 = aVar.r;
                    if (uraVar12 != null && uraVar12.getVisibility() != 8) {
                        aVar.r.setTextSize((pl.Q1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                    ura uraVar13 = aVar.s;
                    if (uraVar13 != null) {
                        uraVar13.setTextSize((pl.Q1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                } else {
                    ura uraVar14 = uraVarArr[i5];
                    if (uraVar14 != null) {
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!pl.Q1()) {
                            i6 = 18;
                        }
                        uraVar14.setTextSize(i6);
                    }
                    aVar.r.setTextSize(pl.Q1() ? 16 : 14);
                    ura uraVar15 = aVar.s;
                    if (uraVar15 != null) {
                        uraVar15.setTextSize(pl.Q1() ? 16 : 14);
                    }
                }
                uraVar3 = uraVarArr[i5];
                if (uraVar3 != null) {
                    uraVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(uraVarArr[i5].getPaddingBottom() + uraVarArr[i5].getPaddingTop() + pl.M(24.0f), TLObject.FLAG_31));
                    if (aVar.A0) {
                    }
                }
                uraVar4 = aVar.r;
                if (uraVar4 != null) {
                    aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_31));
                }
                c6Var = aVar.A1;
                if (c6Var != null) {
                }
                uraVar5 = aVar.s;
                if (uraVar5 != null) {
                    aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_31));
                }
            }
            i5++;
            i4 = i3;
        }
        int i7 = i4;
        bf0 bf0Var = aVar.f;
        if (bf0Var != null) {
            bf0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(42.0f), TLObject.FLAG_30));
        }
        int childCount = aVar.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = aVar.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != uraVarArr[0] && childAt != uraVarArr[i7] && childAt != aVar.A1 && childAt != aVar.r && childAt != aVar.F && childAt != aVar.e && childAt != aVar.s && childAt != aVar.f) {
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
            int i = ((drawable instanceof ee0) || (drawable instanceof g67)) ? 2 : 0;
            if (this.e.getLayerType() != i) {
                this.e.setLayerType(i, null);
                this.e.invalidate();
            }
        }
    }

    public final void q() {
        r6 r6Var = this.F;
        int max = Math.max(0, r6Var != null ? (r6Var.getItemsWidth() - pl.M(1.0f)) - pl.M(1.0f) : 0);
        u5 u5Var = this.G;
        int max2 = Math.max(0, u5Var != null ? (u5Var.getItemsWidth() - pl.M(1.0f)) - pl.M(1.0f) : 0);
        Typeface typeface = pl.a;
        if (this.K) {
            max = max2;
        }
        this.q1.a(max > 0, this.v1);
        ua4 ua4Var = this.p1;
        float f = max;
        if ((ua4Var.h ? ua4Var.g : ua4Var.f) != f) {
            if (this.v1) {
                ua4Var.a(f);
            } else {
                ua4Var.c(f);
            }
        }
    }

    public void r(boolean z) {
        r6 r6Var;
        if (!this.o0 || (r6Var = this.F) == null) {
            return;
        }
        r6Var.i(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public final r6 s() {
        return t(null);
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.v0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.G;
        if (u5Var != null) {
            tub tubVar = uub.a;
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
            uub.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(y3a y3aVar) {
        int i = wtb.a7;
        int i2 = wtb.s8;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = pl.Q1();
        m();
        mg2 mg2Var = new mg2(this, y3aVar, (byte) 18);
        y3aVar.M.add(mg2Var);
        if (this.B1) {
            mg2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = y3aVar.canScrollVertically(-1);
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
        if (drawable instanceof ee0) {
            ee0 ee0Var = (ee0) drawable;
            ee0Var.c(false, B() ? 1.0f : 0.0f);
            ee0Var.b(this.t0);
            ee0Var.a(this.s0);
        } else if (drawable instanceof g67) {
            g67 g67Var = (g67) drawable;
            g67Var.k = this.y;
            g67Var.j = this.s0;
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
            if (drawable instanceof g67) {
                ((g67) drawable).k = i;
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
        ura[] uraVarArr = this.n;
        int length = uraVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ura uraVar = uraVarArr[i];
            if (uraVar != null) {
                uraVar.setGravity(z ? 17 : 19);
            }
            i++;
        }
        ura uraVar2 = this.r;
        if (uraVar2 != null) {
            uraVar2.setGravity(z ? 17 : 19);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(u92 u92Var) {
        this.T0 = u92Var;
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

    public void setDrawBlurBackground(psa psaVar) {
        this.M0 = true;
        this.L0 = psaVar;
        psaVar.R.add(this);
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
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setEnabled(z);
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
        hm0 hm0Var = this.a;
        if (hm0Var == null || hm0Var.c == i) {
            return;
        }
        hm0Var.setAlpha(i);
        invalidate();
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.J0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.N = z;
    }

    @Override // n67
    public void setMenuGlassFrostedProgress(float f) {
        a35 a35Var = this.Y0;
        if (a35Var != null) {
            a35Var.k(f);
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
        ura[] uraVarArr = this.n;
        ura uraVar = uraVarArr[0];
        if (uraVar != null) {
            uraVar.setRightDrawableOnClick(onClickListener);
        }
        ura uraVar2 = uraVarArr[1];
        if (uraVar2 != null) {
            uraVar2.setRightDrawableOnClick(this.f0);
        }
    }

    public void setSearchAvatarImageView(bf0 bf0Var) {
        bf0 bf0Var2 = this.f;
        if (bf0Var2 != bf0Var) {
            if (bf0Var2 != null) {
                removeView(bf0Var2);
            }
            this.f = bf0Var;
            if (bf0Var != null) {
                addView(bf0Var);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setSearchCursorColor(i);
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

    public void setSearchFilter(kk4 kk4Var) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setFilter(kk4Var);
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
            x();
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
            x();
        }
        uub.q(this.r);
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
        ura[] uraVarArr = this.n;
        if (uraVarArr[0] == null) {
            y(0);
        }
        this.w0 = i;
        uub.q(uraVarArr[0]);
        uraVarArr[0].setTextColor(i);
        uraVarArr[0].setEmojiColor(i);
        ura uraVar = uraVarArr[1];
        if (uraVar != null) {
            uub.q(uraVar);
            uraVarArr[1].setTextColor(i);
            uraVarArr[1].setEmojiColor(i);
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

    public final r6 t(String str) {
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
        u5Var2.setTranslationX(this.Q0 ? -pl.M(10.0f) : 0.0f);
        this.G.setGlassMode(this.Q0);
        u5 u5Var3 = this.G;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.Q0) {
            uub.h(wtb.w8, this.K0, this.G);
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
        ura uraVar = new ura(getContext());
        this.s = uraVar;
        uraVar.setGravity(3);
        this.s.setVisibility(8);
        uub.W(this.s, wtb.B8, this.K0);
        addView(this.s, 0, sye.e(-2, -2, 51));
    }

    @Override // ptb
    public final void updateColors() {
        m();
        hm0 hm0Var = this.a;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        hm0 hm0Var2 = this.c;
        if (hm0Var2 != null) {
            hm0Var2.updateColors();
        }
        hm0 hm0Var3 = this.b;
        if (hm0Var3 != null) {
            hm0Var3.updateColors();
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
        this.e.setBackgroundDrawable(wtb.f0(this.q0, 1, -1));
        this.e.setPadding(pl.M(1.0f), 0, 0, 0);
        addView(this.e, sye.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(qf6.M0(2131754874, null));
    }

    public final r6 w() {
        r6 r6Var = this.F;
        if (r6Var != null) {
            return r6Var;
        }
        r6 r6Var2 = new r6(getContext(), this);
        this.F = r6Var2;
        addView(r6Var2, 0, sye.e(-2, -1, 5));
        return this.F;
    }

    public final void x() {
        if (this.r != null) {
            return;
        }
        ura uraVar = new ura(getContext());
        this.r = uraVar;
        uraVar.setGravity(3);
        this.r.setVisibility(8);
        uub.W(this.r, wtb.B8, this.K0);
        addView(this.r, 0, sye.e(-2, -2, 51));
    }

    public final void y(int i) {
        ura[] uraVarArr = this.n;
        if (uraVarArr[i] != null) {
            return;
        }
        ura uraVar = new ura(getContext());
        uraVarArr[i] = uraVar;
        uraVar.setGravity(this.I0 ? 17 : 19);
        int i2 = this.w0;
        if (i2 != 0) {
            uraVarArr[i].setTextColor(i2);
        } else {
            uub.W(uraVarArr[i], wtb.A8, this.K0);
        }
        ura uraVar2 = uraVarArr[i];
        uraVar2.setEmojiColor(uraVar2.getTextColor());
        uraVarArr[i].setTypeface(pl.o());
        uraVarArr[i].setDrawablePadding(pl.M(4.0f));
        uraVarArr[i].setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        uraVarArr[i].setRightDrawableTopPadding(-pl.M(1.0f));
        if (this.H0) {
            this.G0.addView(uraVarArr[i], 0, sye.e(-2, -2, 51));
        } else {
            addView(uraVarArr[i], 0, sye.e(-2, -2, 51));
        }
    }

    @Override // n67
    public View getMenuHostView() {
        return this;
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, wtb.a7, wtb.s8);
    }
}

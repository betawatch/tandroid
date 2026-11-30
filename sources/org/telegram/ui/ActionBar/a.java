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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class a extends FrameLayout implements b94, hqb, s37 {
    public boolean A0;
    public boolean A1;
    public CharSequence B0;
    public boolean B1;
    public boolean C0;
    public int C1;
    public boolean D0;
    public int D1;
    public boolean E;
    public boolean E0;
    public boolean E1;
    public r6 F;
    public boolean F0;
    public float F1;
    public u5 G;
    public b6 G0;
    public ValueAnimator G1;
    public String H;
    public boolean H0;
    public boolean I;
    public boolean I0;
    public boolean J;
    public View.OnTouchListener J0;
    public boolean K;
    public final kqb K0;
    public boolean L;
    public jpa L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public final Paint N0;
    public boolean O;
    public final Rect O0;
    public int P;
    public final si4 P0;
    public AnimatorSet Q;
    public boolean Q0;
    public View[] R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public jqa T;
    public l82 T0;
    public nk4 U;
    public boolean U0;
    public Paint.FontMetricsInt V;
    public ll0 V0;
    public boolean W;
    public ol0 W0;
    public ll0 X0;
    public m05 Y0;
    public int Z0;
    public jl0 a;
    public Rect a0;
    public foa a1;
    public jl0 b;
    public int b0;
    public r7 b1;
    public jl0 c;
    public boolean c0;
    public final RectF c1;
    public final ql5 d;
    public CharSequence d0;
    public boolean d1;
    public ImageView e;
    public tl e0;
    public Runnable e1;
    public de0 f;
    public View.OnClickListener f0;
    public d89 f1;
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
    public boolean k1;
    public boolean l0;
    public float l1;
    public int m0;
    public final c94 m1;
    public final qoa[] n;
    public boolean n0;
    public final fm0 n1;
    public boolean o0;
    public final c94 o1;
    public float p0;
    public final fm0 p1;
    public int q0;
    public int q1;
    public qoa r;
    public int r0;
    public int r1;
    public qoa s;
    public int s0;
    public boolean s1;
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
    private Path x1;
    public int y;
    public boolean y0;
    public int y1;
    public boolean z0;
    public c6 z1;

    public a(Context context, kqb kqbVar) {
        super(context);
        this.d = ql5.a;
        this.n = new qoa[2];
        this.J = true;
        this.L = true;
        this.N = true;
        this.h0 = new Object[3];
        this.l0 = true;
        this.m0 = ep7.d4;
        this.w0 = 0;
        this.N0 = new Paint();
        this.O0 = new Rect();
        this.P0 = new si4(this);
        this.c1 = new RectF();
        t43 t43Var = t43.h;
        this.m1 = new c94(0, this, t43Var, 380L);
        this.n1 = new fm0(0, this, t43Var, 380L, false);
        this.o1 = new c94(0, this, t43Var, 320L);
        this.p1 = new fm0(0, this, t43Var, 320L, false);
        this.w1 = true;
        this.y1 = ep7.d4;
        this.E1 = true;
        this.F1 = 1.0f;
        this.K0 = kqbVar;
        setOnClickListener(new s5(this, (byte) 0));
    }

    public static int getCurrentActionBarHeight() {
        if (gl.P1()) {
            return gl.M(58.0f);
        }
        Point point = gl.q;
        return point.x > point.y ? gl.M(48.0f) : gl.M(56.0f);
    }

    public static View x(a aVar, float f, float f2, View view) {
        for (int childCount = aVar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = aVar.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt != view && f >= childAt.getX() && f <= childAt.getX() + childAt.getWidth() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean A(String str) {
        if (this.G == null || !this.K) {
            return false;
        }
        String str2 = this.H;
        return str2 == null ? str == null : str2.equals(str);
    }

    public boolean B() {
        return false;
    }

    public void C(boolean z) {
        Property property;
        this.o0 = z;
        n();
        AnimatorSet animatorSet = this.g1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.g1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        boolean B = B();
        if (!B) {
            qoa qoaVar = this.n[0];
            if (qoaVar != null) {
                arrayList.add(qoaVar);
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
        de0 de0Var = this.f;
        if (de0Var != null) {
            de0Var.setVisibility(0);
            this.g1.playTogether(ObjectAnimator.ofFloat(this.f, (Property<de0, Float>) property, z ? 1.0f : 0.0f));
        }
        this.A0 = true;
        requestLayout();
        this.g1.addListener(new x5(this, arrayList, z, B));
        this.g1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof l37) {
                l37 l37Var = (l37) drawable;
                l37Var.h = true;
                l37Var.a(true, z ? 1.0f : 0.0f);
            }
        }
    }

    public final void D() {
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

    public final void E() {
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
                            r6Var.b.C(r7Var.T(z2));
                        }
                        r7Var.P("", false);
                        r7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void F(RecyclerView recyclerView, int i, int i2) {
        this.C1 = i;
        this.D1 = i2;
        this.B1 = gl.P1();
        ef2 ef2Var = new ef2(this, recyclerView, (byte) 19);
        recyclerView.j(new y(ef2Var, (byte) 1));
        if (this.A1) {
            ef2Var.run();
            return;
        }
        this.A1 = true;
        boolean canScrollVertically = recyclerView.canScrollVertically(-1);
        this.E1 = !canScrollVertically;
        this.F1 = !canScrollVertically ? 1.0f : 0.0f;
        j();
    }

    public final void G(int i, boolean z) {
        ImageView imageView;
        if (z) {
            this.r0 = i;
            if (this.K && (imageView = this.e) != null) {
                imageView.setBackgroundDrawable(pqb.f0(i, 1, -1));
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
            imageView2.setBackgroundDrawable(pqb.f0(i, 1, -1));
        }
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.s();
        }
    }

    public void H(int i, boolean z) {
        if (z) {
            this.t0 = i;
            u5 u5Var = this.G;
            if (u5Var != null) {
                u5Var.t();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof gd0) {
                    ((gd0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.s0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof gd0) {
                    ((gd0) drawable2).a(i);
                } else if (drawable2 instanceof l37) {
                    ((l37) drawable2).j = i;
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

    public final void I(int i, boolean z) {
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

    public final void J(int i, boolean z, boolean z2) {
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

    public final void K(int i, boolean z) {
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

    public final void L(int i, boolean z) {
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

    public final void M(CharSequence charSequence, tl tlVar) {
        qoa[] qoaVarArr = this.n;
        if (charSequence != null && qoaVarArr[0] == null) {
            w(0);
        }
        qoa qoaVar = qoaVarArr[0];
        if (qoaVar != null) {
            qoaVar.setVisibility((charSequence == null || this.o0) ? 4 : 0);
            qoa qoaVar2 = qoaVarArr[0];
            this.d0 = charSequence;
            qoaVar2.k(charSequence);
            if (this.D0) {
                tl tlVar2 = this.e0;
                if (km8.A(tlVar2)) {
                    tlVar2.l(null);
                }
            }
            qoa qoaVar3 = qoaVarArr[0];
            this.e0 = tlVar;
            qoaVar3.i(tlVar);
            if (this.D0) {
                tl tlVar3 = this.e0;
                if (km8.A(tlVar3)) {
                    tlVar3.l(qoaVarArr[0]);
                }
            }
            qoaVarArr[0].setRightDrawableOnClick(this.f0);
        }
        this.z0 = false;
    }

    public final void N(CharSequence charSequence, boolean z, long j, t43 t43Var) {
        qoa[] qoaVarArr = this.n;
        byte b = 0;
        if (qoaVarArr[0] == null || charSequence == null) {
            setTitle(charSequence);
            return;
        }
        boolean z2 = this.x0 && !TextUtils.isEmpty(this.B0);
        if (z2) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.setAlpha(0.0f);
            }
            km8.s(this.r.animate(), z ? 0.0f : 1.0f, 220L);
        }
        qoa qoaVar = qoaVarArr[1];
        if (qoaVar != null) {
            if (qoaVar.getParent() != null) {
                ((ViewGroup) qoaVarArr[1].getParent()).removeView(qoaVarArr[1]);
            }
            qoaVarArr[1] = null;
        }
        qoaVarArr[1] = qoaVarArr[0];
        qoaVarArr[0] = null;
        setTitle(charSequence);
        this.z0 = z;
        qoaVarArr[0].setAlpha(0.0f);
        if (!z2) {
            qoa qoaVar2 = qoaVarArr[0];
            int M = gl.M(20.0f);
            if (!z) {
                M = -M;
            }
            qoaVar2.setTranslationY(M);
        }
        ViewPropertyAnimator duration = qoaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
        if (t43Var != null) {
            duration.setInterpolator(t43Var);
        }
        duration.start();
        this.y0 = true;
        ViewPropertyAnimator alpha = qoaVarArr[1].animate().alpha(0.0f);
        if (!z2) {
            int M2 = gl.M(20.0f);
            if (z) {
                M2 = -M2;
            }
            alpha.translationY(M2);
        }
        if (t43Var != null) {
            alpha.setInterpolator(t43Var);
        }
        alpha.setDuration(j).setListener(new y5(this, z2, z, b)).start();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(String str, int i, Runnable runnable) {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        a42 a42Var;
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
        tl tlVar = null;
        if (this.z1 != null) {
            this.z1.a(i == 2131751762 ? gl.F2(sc6.M0(2131743758, null), true, gl.M(2.6666667f), gl.M(2.0f)) : null, true);
        }
        if (str != null) {
            charSequence = sc6.M0(i, str);
        } else {
            CharSequence charSequence3 = this.d0;
            tlVar = this.e0;
            charSequence = charSequence3;
        }
        si4 si4Var = this.P0;
        if (str == null || (indexOf = TextUtils.indexOf(charSequence, "...")) < 0) {
            z = false;
            charSequence2 = charSequence;
        } else {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            si4Var.M(valueOf, indexOf);
            z = true;
            charSequence2 = valueOf;
        }
        this.j0 = str != null;
        qoa[] qoaVarArr = this.n;
        if ((charSequence2 == null || qoaVarArr[0] != 0) && getMeasuredWidth() != 0 && ((a42Var = qoaVarArr[0]) == 0 || a42Var.getVisibility() == 0)) {
            a42 a42Var2 = qoaVarArr[0];
            if (a42Var2 != 0) {
                a42Var2.animate().cancel();
                a42 a42Var3 = qoaVarArr[1];
                if (a42Var3 != 0) {
                    a42Var3.animate().cancel();
                }
                if (qoaVarArr[1] == 0) {
                    w(1);
                }
                qoaVarArr[1].k(charSequence2);
                qoaVarArr[1].setDrawablePadding(gl.M(4.0f));
                qoaVarArr[1].i(tlVar);
                qoaVarArr[1].setRightDrawableOnClick(this.f0);
                if (km8.A(tlVar)) {
                    tlVar.l(qoaVarArr[1]);
                }
                if (z) {
                    si4Var.c(qoaVarArr[1]);
                }
                this.j1 = true;
                float alpha = qoaVarArr[0].getAlpha();
                a42 a42Var4 = qoaVarArr[1];
                qoaVarArr[1] = qoaVarArr[0];
                qoaVarArr[0] = a42Var4;
                a42Var4.setAlpha(0.0f);
                qoaVarArr[0].setTranslationY(-gl.M(20.0f));
                qoaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                ViewPropertyAnimator alpha2 = qoaVarArr[1].animate().alpha(0.0f);
                if (this.r == null) {
                    alpha2.translationY(gl.M(20.0f));
                } else {
                    alpha2.scaleY(0.7f).scaleX(0.7f);
                }
                requestLayout();
                this.A0 = true;
                alpha2.setDuration(220L).setListener(new w5(this, b)).start();
            }
        } else {
            w(0);
            if (this.S) {
                qoaVarArr[0].invalidate();
                invalidate();
            }
            qoaVarArr[0].k(charSequence2);
            qoaVarArr[0].setDrawablePadding(gl.M(4.0f));
            qoaVarArr[0].i(tlVar);
            qoaVarArr[0].setRightDrawableOnClick(this.f0);
            if (km8.A(tlVar)) {
                tlVar.l(qoaVarArr[0]);
            }
            if (z) {
                si4Var.c(qoaVarArr[0]);
            } else {
                si4Var.F(qoaVarArr[0]);
            }
        }
        if (runnable == null) {
            runnable = this.i0;
        }
        this.k0 = runnable;
    }

    public final void P(ll0 ll0Var, ol0 ol0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.Q0 = true;
        this.S0 = z;
        this.V0 = ll0Var;
        this.W0 = ol0Var;
        jl0 c = ll0Var.c(this, null, false);
        c.q(ol0Var);
        c.r(gl.M(6.0f));
        this.a = c;
        if (z) {
            c.t(gl.M(18.33f), gl.M(23.0f), gl.M(23.0f), gl.M(18.33f));
        } else {
            c.s(gl.M(23.0f));
        }
        jl0 c2 = ll0Var.c(this, null, false);
        c2.q(ol0Var);
        km8.r(c2, gl.M(23.0f), 6.0f);
        this.b = c2;
        jl0 c3 = ll0Var.c(this, null, false);
        c3.q(ol0Var);
        km8.r(c3, gl.M(23.0f), 6.0f);
        this.c = c3;
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setTranslationX(-gl.M(10.0f));
            this.F.setGlassMode(true);
        }
        u5 u5Var = this.G;
        if (u5Var != null) {
            u5Var.setTranslationX(-gl.M(10.0f));
            this.G.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(gl.M(2.0f));
        }
    }

    public boolean Q(View view) {
        if (this.M) {
            qoa[] qoaVarArr = this.n;
            if (view == qoaVarArr[0] || view == qoaVarArr[1] || view == this.r || view == this.F || view == this.e || view == this.s || view == this.G0) {
                return true;
            }
        }
        return false;
    }

    public void R(View[] viewArr, boolean[] zArr) {
        if (this.G == null || this.K) {
            return;
        }
        byte b = 1;
        this.K = true;
        n();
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
                qoa qoaVar = this.n[0];
                if (qoaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(qoaVar, (Property<qoa, Float>) property, 0.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<qoa, Float>) property, 0.0f));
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
            ep7.e().k(ep7.u4, new Object[0]);
        } else if (en2.h(i) < 0.699999988079071d) {
            gl.l3((Activity) getContext(), false);
        } else {
            gl.l3((Activity) getContext(), true);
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
            if (drawable instanceof gd0) {
                ((gd0) drawable).c(true, 1.0f);
            }
            this.e.setBackgroundDrawable(pqb.f0(this.r0, 1, -1));
        }
    }

    public final void S() {
        boolean z = this.D0 && this.E0;
        if (this.F0 != z) {
            this.F0 = z;
            si4 si4Var = this.P0;
            if (!z) {
                si4Var.a = false;
                ((AnimatorSet) si4Var.d).cancel();
                return;
            }
            si4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) si4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // s37
    public final boolean a() {
        return false;
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.D1));
        hashSet.add(Integer.valueOf(this.C1));
    }

    @Override // s37
    public final void b(foa foaVar, r7 r7Var) {
        this.a1 = foaVar;
        this.b1 = r7Var;
        invalidate();
    }

    @Override // s37
    public final boolean c(r7 r7Var, RectF rectF) {
        int M = gl.M(6.0f);
        if (r7Var.getParent() == this.F && this.c != null && !this.v1 && !this.R0 && this.l1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f = M;
            rectF.inset(f, f);
            return true;
        }
        float M2 = gl.M(46.0f) / 2.0f;
        View view = (View) r7Var.getParent();
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + (view != null ? view.getX() : 0.0f);
        float height = ((getHeight() - this.P) - ((getCurrentActionBarHeight() + r0) / 2.0f)) + M2;
        rectF.set(width - M2, height - M2, width + M2, height + M2);
        return false;
    }

    @Override // s37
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
        jl0 jl0Var;
        boolean z;
        r7 r7Var;
        qoa[] qoaVarArr;
        qoa qoaVar;
        Canvas canvas2 = canvas;
        int M = gl.M(6.0f);
        int M2 = gl.M(46.0f);
        float actionModeFactor = getActionModeFactor();
        int i2 = this.s1 ? this.q1 : (int) this.o1.f;
        if (this.t1) {
            i2 = Math.max((int) ((1.0f - this.l1) * this.r1), i2);
        }
        ImageView imageView = this.e;
        boolean z2 = imageView != null && imageView.getVisibility() == 0;
        int height = ((getHeight() - this.P) - ((getCurrentActionBarHeight() + M2) / 2)) - M;
        int i3 = M << 1;
        int i4 = height + M2 + i3;
        jl0 jl0Var2 = this.a;
        fm0 fm0Var = this.p1;
        if (jl0Var2 == null || this.R0 || !this.w1) {
            f = 1.0f;
        } else {
            if (!this.I0 || (qoaVar = (qoaVarArr = this.n)[0]) == null || qoaVar.getVisibility() != 0) {
                f = 1.0f;
                int i5 = ((this.s1 || this.t1) ? i2 > 0 ? M : 0 : (int) (M * fm0Var.e)) + i2;
                int i6 = M + M2;
                int max = Math.max(i5, i6);
                i = 2;
                l82 l82Var = this.T0;
                fm0 fm0Var2 = this.n1;
                int V1 = gl.V1(l82Var == null ? 0.0f : 1.0f - fm0Var2.e, i5, max);
                int V12 = gl.V1(this.T0 != null ? 1.0f - fm0Var2.e : 0.0f, z2 ? i6 : 0, i6);
                int width = getWidth() - V1;
                int i7 = width - V12;
                if (this.T0 != null) {
                    int V13 = gl.V1(Math.max(this.l1, actionModeFactor), Math.min(i7, ((int) this.m1.f) + i3), i7);
                    V12 = ((width + V12) - V13) / 2;
                    width = V12 + V13;
                    float M3 = gl.M(3.0f) + ((V12 - ((ViewGroup.MarginLayoutParams) this.T0.getLayoutParams()).leftMargin) - this.T0.getLeftPadding()) + M;
                    this.T0.setTranslationX(M3);
                    this.T0.setPivotX((r4.getMeasuredWidth() / 2.0f) - M3);
                }
                this.a.setBounds(V12, height, width, i4);
                if (!this.U0) {
                    this.a.draw(canvas2);
                }
                jl0Var = this.b;
                if (jl0Var != null && z2) {
                    jl0Var.setBounds(0, height, M2 + i3, i4);
                    this.b.draw(canvas2);
                }
                if (this.c != null && i2 > 0 && !this.R0 && !this.v1 && ((r7Var = this.b1) == null || r7Var.getParent() != this.F || !c(this.b1, this.c1))) {
                    this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
                    this.c.setAlpha(!this.s1 ? 255 : (int) (fm0Var.e * 255.0f));
                    this.c.draw(canvas2);
                }
                if (this.M0 && this.y != 0) {
                    this.O0.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    int i8 = this.y;
                    Paint paint = this.N0;
                    paint.setColor(i8);
                    z = this.A1;
                    jpa jpaVar = this.L0;
                    if (z) {
                        canvas2 = canvas;
                        jpaVar.H(canvas2, getY(), this.O0, paint, true);
                    } else {
                        float y = getY();
                        float f2 = f - (this.B1 ? f : this.F1);
                        jpaVar.getClass();
                        jpaVar.I(canvas2, y, this.O0, paint, true, gl.V1(f2, ep7.d4, Color.alpha(pqb.v0((jpa.E() && kha.o() == i) ? pqb.og : pqb.pg, jpaVar.getResourceProvider()))));
                        canvas2 = canvas;
                    }
                }
                this.u1 = true;
                if (this.k1) {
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
            int M4 = gl.M(48.0f) + ((int) Math.ceil(qoaVarArr[0].getTextWidth())) + i3;
            int round = Math.round(qoaVarArr[0].getTranslationX()) + ((getWidth() - M4) / 2);
            this.a.setBounds(round, height, M4 + round, i4);
            if (!this.U0) {
                this.a.draw(canvas2);
            }
        }
        i = 2;
        jl0Var = this.b;
        if (jl0Var != null) {
            jl0Var.setBounds(0, height, M2 + i3, i4);
            this.b.draw(canvas2);
        }
        if (this.c != null) {
            this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
            this.c.setAlpha(!this.s1 ? 255 : (int) (fm0Var.e * 255.0f));
            this.c.draw(canvas2);
        }
        if (this.M0) {
            this.O0.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
            int i82 = this.y;
            Paint paint2 = this.N0;
            paint2.setColor(i82);
            z = this.A1;
            jpa jpaVar2 = this.L0;
            if (z) {
            }
        }
        this.u1 = true;
        if (this.k1) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.T0 != null && this.Q0 && motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            float f = x;
            float f2 = y;
            View x2 = x(this, f, f2, this.T0);
            if (x2 == null) {
                x2 = x(this, f, f2, null);
            }
            jl0 jl0Var = this.a;
            boolean z = jl0Var != null && jl0Var.getBounds().contains(x, y);
            if (x2 != null && x2 != this.T0) {
                jl0 jl0Var2 = this.b;
                boolean z2 = z | (jl0Var2 != null && jl0Var2.getBounds().contains(x, y));
                jl0 jl0Var3 = this.c;
                z = z2 | (jl0Var3 != null && jl0Var3.getBounds().contains(x, y));
            }
            if (!z) {
                return false;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02f5  */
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
        mk4 mk4Var;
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
        boolean Q = Q(view);
        if (Q) {
            canvas.save();
            canvas.clipRect(0.0f, (-getTranslationY()) + (this.J ? gl.m : 0), getMeasuredWidth(), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.S && !this.j0 && !sc6.a0) {
            qoa[] qoaVarArr = this.n;
            if ((view == qoaVarArr[0] || view == qoaVarArr[1] || (view == this.G0 && this.H0)) && (z0 = pqb.z0()) != null) {
                qoa qoaVar = view == this.G0 ? qoaVarArr[0] : (qoa) view;
                if (qoaVar != null && qoaVar.getVisibility() == 0 && (qoaVar.getText() instanceof String)) {
                    TextPaint textPaint = qoaVar.getTextPaint();
                    textPaint.getFontMetricsInt(this.V);
                    textPaint.getTextBounds((String) qoaVar.getText(), 0, 1, this.a0);
                    int width = ((this.a0.width() - (z0.getIntrinsicWidth() + pqb.D1)) / 2) + qoaVar.getTextStartX() + pqb.D1;
                    f = 255.0f;
                    f2 = 1.0f;
                    int textStartY = qoaVar.getTextStartY() + pqb.E1 + ((int) Math.ceil((qoaVar.getTextHeight() - this.a0.height()) / 2.0f)) + ((int) ((1.0f - this.G0.getScaleY()) * gl.M(8.0f)));
                    z0.setBounds(width, textStartY - z0.getIntrinsicHeight(), z0.getIntrinsicWidth() + width, textStartY);
                    z0.setAlpha((int) (qoaVar.getAlpha() * this.G0.getAlpha() * 255.0f));
                    z0.draw(canvas);
                    if (this.j1) {
                        view.invalidate();
                        invalidate();
                    }
                } else {
                    f = 255.0f;
                    f2 = 1.0f;
                }
                if (pqb.G1) {
                    if (this.T == null) {
                        this.T = new jqa(0);
                    }
                } else if (!this.W && this.T != null) {
                    this.T = null;
                }
                jqa jqaVar = this.T;
                if (jqaVar != null) {
                    jqaVar.b(canvas, this);
                } else {
                    nk4 nk4Var = this.U;
                    if (nk4Var != null) {
                        ArrayList arrayList = (ArrayList) nk4Var.d;
                        ArrayList arrayList2 = (ArrayList) nk4Var.c;
                        if (canvas != null) {
                            int size = arrayList2.size();
                            for (int i = 0; i < size; i++) {
                                mk4 mk4Var2 = (mk4) arrayList2.get(i);
                                Paint paint = (Paint) mk4Var2.k.b;
                                paint.setColor(mk4Var2.j);
                                paint.setStrokeWidth(gl.M(1.5f) * mk4Var2.i);
                                paint.setAlpha((int) (mk4Var2.f * f));
                                canvas.drawPoint(mk4Var2.a, mk4Var2.b, paint);
                            }
                            SecureRandom secureRandom = Utilities.b;
                            if (secureRandom.nextBoolean() && arrayList2.size() + 8 < 150) {
                                int i2 = gl.m;
                                float nextFloat = secureRandom.nextFloat() * getMeasuredWidth();
                                float f3 = 20.0f;
                                float nextFloat2 = (secureRandom.nextFloat() * uv6.x(20.0f, getMeasuredHeight(), i2)) + i2;
                                int nextInt = secureRandom.nextInt(4);
                                int i3 = nextInt != 0 ? nextInt != 1 ? nextInt != 2 ? nextInt != 3 ? -5752 : -15088582 : -207021 : -843755 : -13357350;
                                int i4 = 0;
                                while (i4 < 8) {
                                    SecureRandom secureRandom2 = Utilities.b;
                                    float f4 = f3;
                                    boolean z4 = drawChild;
                                    double nextInt2 = (secureRandom2.nextInt(ep7.s4) - 225) * 0.017453292519943295d;
                                    boolean z5 = z3;
                                    int i5 = i3;
                                    float cos = (float) Math.cos(nextInt2);
                                    float sin = (float) Math.sin(nextInt2);
                                    if (arrayList.isEmpty()) {
                                        mk4Var = new mk4(nk4Var);
                                    } else {
                                        mk4Var = (mk4) arrayList.get(0);
                                        arrayList.remove(0);
                                    }
                                    mk4Var.a = nextFloat;
                                    mk4Var.b = nextFloat2;
                                    mk4Var.c = cos * 1.5f;
                                    mk4Var.d = sin;
                                    i3 = i5;
                                    mk4Var.j = i3;
                                    float f5 = f2;
                                    mk4Var.f = f5;
                                    mk4Var.h = 0.0f;
                                    mk4Var.i = Math.max(f5, secureRandom2.nextFloat() * 1.5f);
                                    mk4Var.g = secureRandom2.nextInt(1000) + 1000;
                                    mk4Var.e = (secureRandom2.nextFloat() * 4.0f) + f4;
                                    arrayList2.add(mk4Var);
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
                            long min = Math.min(17L, currentTimeMillis - nk4Var.a);
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                mk4 mk4Var3 = (mk4) arrayList2.get(i6);
                                float f6 = mk4Var3.h;
                                float f7 = mk4Var3.g;
                                if (f6 >= f7) {
                                    if (arrayList.size() < 40) {
                                        arrayList.add(mk4Var3);
                                    }
                                    arrayList2.remove(i6);
                                    i6--;
                                    size2--;
                                    z2 = z6;
                                } else {
                                    z2 = z6;
                                    mk4Var3.f = 1.0f - gl.F.getInterpolation(f6 / f7);
                                    float f8 = mk4Var3.a;
                                    float f9 = mk4Var3.c;
                                    float f10 = mk4Var3.e;
                                    float f11 = min;
                                    mk4Var3.a = uv6.d(f9 * f10, f11, 500.0f, f8);
                                    float f12 = mk4Var3.b;
                                    float f13 = mk4Var3.d;
                                    mk4Var3.b = (((f10 * f13) * f11) / 500.0f) + f12;
                                    mk4Var3.d = (f11 / 100.0f) + f13;
                                    mk4Var3.h += f11;
                                }
                                i6++;
                                z6 = z2;
                            }
                            nk4Var.a = currentTimeMillis;
                            invalidate();
                            if (Q) {
                                canvas.restore();
                            }
                            return z;
                        }
                    }
                }
            }
        }
        z = drawChild;
        if (Q) {
        }
        return z;
    }

    public final boolean e(String str) {
        if (this.G == null) {
            return false;
        }
        String str2 = this.H;
        return str2 == null ? str == null : str2.equals(str);
    }

    @Override // s37
    public final boolean f() {
        return true;
    }

    @Override // s37
    public final boolean g() {
        return false;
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
        return this.z1;
    }

    public qoa getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public ql5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override // s37
    public int getButtonsGlassBackgroundColor() {
        ol0 ol0Var = this.W0;
        if (ol0Var != null) {
            return ol0Var.a(ol0Var.e);
        }
        return 0;
    }

    @Override // s37
    public bl0 getButtonsGlassColorProvider() {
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

    @Override // s37
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // s37
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // s37
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // s37
    public bl0 getMenuGlassColorProvider() {
        return this.W0;
    }

    @Override // s37
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override // s37
    public kqb getMenuResourcesProvider() {
        return this.K0;
    }

    @Override // s37
    public int getMenuRise() {
        return this.Z0;
    }

    @Override // s37
    public View getMenuView() {
        return this.F;
    }

    public boolean getOccupyStatusBar() {
        return this.J;
    }

    @Override // s37
    public foa getOpenMenuOverlay() {
        return this.a1;
    }

    public de0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.m0;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r == null || (charSequence = this.B0) == null) {
            return null;
        }
        return charSequence.toString();
    }

    public int getSubtitleColorInternal() {
        qoa qoaVar = this.r;
        if (qoaVar != null) {
            return qoaVar.getTextColor();
        }
        return 0;
    }

    public qoa getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        qoa qoaVar = this.n[0];
        if (qoaVar == null) {
            return null;
        }
        return qoaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.w0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        qoa qoaVar = this.n[0];
        if (qoaVar != null) {
            return qoaVar.getPaint().getFontMetricsInt();
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(gl.M((gl.P1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        return textPaint.getFontMetricsInt();
    }

    public qoa getTitleTextView() {
        return this.n[0];
    }

    public qoa getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.G0;
    }

    @Override // s37
    public final boolean h() {
        return false;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // s37
    public final jl0 i(foa foaVar) {
        ll0 ll0Var = this.X0;
        if (ll0Var == null) {
            ll0Var = this.V0;
        }
        if (ll0Var == null) {
            return null;
        }
        jl0 c = ll0Var.c(foaVar, null, false);
        c.q(this.W0);
        km8.r(c, gl.M(23.0f), 6.0f);
        return c;
    }

    public final void j() {
        if (this.A1) {
            float f = this.B1 ? 1.0f : this.F1;
            int i = this.D1;
            kqb kqbVar = this.K0;
            int v0 = i == -1 ? 0 : pqb.v0(i, kqbVar);
            int i2 = this.C1;
            int v02 = i2 == -1 ? 0 : pqb.v0(i2, kqbVar);
            if (v02 == 0) {
                v02 = en2.o(v0, 0);
            }
            if (v0 == 0) {
                v0 = en2.o(v02, 0);
            }
            setBackgroundColor(en2.f(f, v0, v02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.M0) {
                invalidate();
            }
        }
    }

    public final void k() {
        if (sc6.a0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new Fade());
        transitionSet.addTransition(new a6((byte) 0));
        this.A0 = false;
        transitionSet.setDuration(220L);
        transitionSet.setInterpolator((TimeInterpolator) t43.f);
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void l(boolean z) {
        l82 l82Var = this.T0;
        if (l82Var == null) {
            return;
        }
        h82 h82Var = l82Var.e;
        boolean z2 = h82Var != null && h82Var.getVisibility() == 0;
        int min = Math.min(getMeasuredWidth() - gl.M(116.0f), this.T0.getVisualWidth());
        c94 c94Var = this.m1;
        if (z) {
            float f = min;
            if ((c94Var.h ? c94Var.g : c94Var.f) != f) {
                c94Var.a(f);
            }
        } else {
            c94Var.c(min);
        }
        this.n1.a(z2, z);
    }

    public final void m() {
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            int i = ((drawable instanceof gd0) || (drawable instanceof l37)) ? 2 : 0;
            if (this.e.getLayerType() != i) {
                this.e.setLayerType(i, null);
                this.e.invalidate();
            }
        }
    }

    public final void n() {
        r6 r6Var = this.F;
        int max = Math.max(0, r6Var != null ? (r6Var.getItemsWidth() - gl.M(1.0f)) - gl.M(1.0f) : 0);
        u5 u5Var = this.G;
        int max2 = Math.max(0, u5Var != null ? (u5Var.getItemsWidth() - gl.M(1.0f)) - gl.M(1.0f) : 0);
        Typeface typeface = gl.a;
        if (this.K) {
            max = max2;
        }
        this.p1.a(max > 0, this.u1);
        c94 c94Var = this.o1;
        float f = max;
        if ((c94Var.h ? c94Var.g : c94Var.f) != f) {
            if (this.u1) {
                c94Var.a(f);
            } else {
                c94Var.c(f);
            }
        }
    }

    public void o(boolean z) {
        r6 r6Var;
        if (!this.o0 || (r6Var = this.F) == null) {
            return;
        }
        r6Var.i(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.D0 = true;
        S();
        if (this.K) {
            int i = this.x;
            if (i == 0) {
                i = this.y;
            }
            if (i == 0 || this.Q0) {
                ep7.e().k(ep7.u4, new Object[0]);
            } else if (en2.h(i) < 0.699999988079071d) {
                gl.l3((Activity) getContext(), false);
            } else {
                gl.l3((Activity) getContext(), true);
            }
        }
        tl tlVar = this.e0;
        if (km8.A(tlVar)) {
            tlVar.l(this.n[0]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.D0 = false;
        S();
        if (this.K) {
            int i = this.y;
            if (i == 0 || this.x == 0 || this.Q0) {
                ep7.e().k(ep7.u4, new Object[0]);
            } else if (en2.h(i) < 0.699999988079071d) {
                gl.l3((Activity) getContext(), false);
            } else {
                gl.l3((Activity) getContext(), true);
            }
        }
        tl tlVar = this.e0;
        if (km8.A(tlVar)) {
            tlVar.l(null);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.S && !this.j0 && !sc6.a0 && motionEvent.getAction() == 0 && (z0 = pqb.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.W = true;
            jqa jqaVar = this.T;
            qoa[] qoaVarArr = this.n;
            if (jqaVar == null) {
                this.U = null;
                this.T = new jqa(0);
                qoaVarArr[0].invalidate();
                invalidate();
            } else {
                this.T = null;
                nk4 nk4Var = new nk4();
                nk4Var.c = new ArrayList();
                nk4Var.d = new ArrayList();
                Paint paint = new Paint(1);
                nk4Var.b = paint;
                paint.setStrokeWidth(gl.M(1.5f));
                paint.setColor(pqb.w0(null, pqb.A8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) nk4Var.d).add(new mk4(nk4Var));
                }
                this.U = nk4Var;
                qoaVarArr[0].invalidate();
                invalidate();
            }
        }
        View.OnTouchListener onTouchListener = this.J0;
        return (onTouchListener != null && onTouchListener.onTouch(this, motionEvent)) || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cd, code lost:
    
        if (r13.x0 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d1, code lost:
    
        if (r13.y0 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d3, code lost:
    
        r4 = (getCurrentActionBarHeight() - r6[r3].getTextHeight()) / 2;
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c6  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        qoa[] qoaVarArr;
        int measuredWidth;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int currentActionBarHeight;
        int i10 = this.J ? gl.m : 0;
        if (this.i1 != getMeasuredWidth()) {
            this.i1 = getMeasuredWidth();
            l(this.m1.h);
        }
        ImageView imageView = this.e;
        if (imageView == null || imageView.getVisibility() == 8) {
            M = gl.M(this.Q0 ? 24.0f : gl.P1() ? 26.0f : 18.0f);
        } else {
            ImageView imageView2 = this.e;
            imageView2.layout(0, i10, imageView2.getMeasuredWidth(), this.e.getMeasuredHeight() + i10);
            M = gl.M(this.Q0 ? 76.0f : gl.P1() ? 80.0f : 72.0f);
        }
        int i11 = M + this.h1;
        r6 r6Var = this.F;
        if (r6Var != null && r6Var.getVisibility() != 8) {
            int M2 = this.F.p() ? gl.M(this.n0 ? 0.0f : gl.P1() ? 74.0f : 66.0f) : getMeasuredWidth() - this.F.getMeasuredWidth();
            r6 r6Var2 = this.F;
            r6Var2.layout(M2, i10, r6Var2.getMeasuredWidth() + M2, this.F.getMeasuredHeight() + i10);
        }
        int i12 = 0;
        while (true) {
            qoaVarArr = this.n;
            if (i12 >= 2) {
                break;
            }
            qoa qoaVar = qoaVarArr[i12];
            if (qoaVar != null && qoaVar.getVisibility() != 8) {
                if (this.z0) {
                    qoa qoaVar2 = this.r;
                    currentActionBarHeight = (qoaVar2 != null || qoaVar2.getVisibility() == 8) ? (getCurrentActionBarHeight() - qoaVarArr[i12].getTextHeight()) / 2 : gl.M((gl.P1() || getResources().getConfiguration().orientation != 2) ? 3.0f : 2.0f) + gl.M(2.0f) + (((getCurrentActionBarHeight() / 2) - qoaVarArr[i12].getTextHeight()) / 2);
                } else {
                    qoa qoaVar22 = this.r;
                    if (qoaVar22 != null) {
                    }
                }
                int measuredWidth2 = this.I0 ? (getMeasuredWidth() - qoaVarArr[i12].getMeasuredWidth()) / 2 : i11;
                qoa qoaVar3 = qoaVarArr[i12];
                int i13 = currentActionBarHeight + i10;
                qoaVar3.layout(measuredWidth2, i13 - qoaVar3.getPaddingTop(), qoaVarArr[i12].getMeasuredWidth() + measuredWidth2, qoaVarArr[i12].getPaddingBottom() + ((qoaVarArr[i12].getTextHeight() + i13) - qoaVarArr[i12].getPaddingTop()));
            }
            i12++;
        }
        if (this.z1 != null) {
            int currentActionBarHeight2 = ((((getCurrentActionBarHeight() / 2) - this.z1.getMeasuredHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - gl.M(2.0f);
            c6 c6Var = this.z1;
            int i14 = currentActionBarHeight2 + i10;
            c6Var.layout(i11, i14, c6Var.getMeasuredWidth() + i11, this.z1.getMeasuredHeight() + i14);
        }
        qoa qoaVar4 = this.r;
        if (qoaVar4 != null && qoaVar4.getVisibility() != 8) {
            int currentActionBarHeight3 = ((((getCurrentActionBarHeight() / 2) - this.r.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - gl.M(2.0f);
            int measuredWidth3 = this.I0 ? (getMeasuredWidth() - this.r.getMeasuredWidth()) / 2 : i11;
            qoa qoaVar5 = this.r;
            int i15 = currentActionBarHeight3 + i10;
            qoaVar5.layout(measuredWidth3, i15, qoaVar5.getMeasuredWidth() + measuredWidth3, this.r.getTextHeight() + i15);
        }
        qoa qoaVar6 = this.s;
        if (qoaVar6 != null && qoaVar6.getVisibility() != 8) {
            int currentActionBarHeight4 = (((getCurrentActionBarHeight() / 2) - this.s.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2);
            if (!gl.P1()) {
                int i16 = getResources().getConfiguration().orientation;
            }
            int M3 = currentActionBarHeight4 - gl.M(1.0f);
            qoa qoaVar7 = this.s;
            int i17 = M3 + i10;
            qoaVar7.layout(i11, i17, qoaVar7.getMeasuredWidth() + i11, this.s.getTextHeight() + i17);
        }
        de0 de0Var = this.f;
        if (de0Var != null) {
            de0Var.layout(gl.M(64.0f), ((getCurrentActionBarHeight() - this.f.getMeasuredHeight()) / 2) + i10, this.f.getMeasuredWidth() + gl.M(64.0f), ((this.f.getMeasuredHeight() + getCurrentActionBarHeight()) / 2) + i10);
        }
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getVisibility() != 8 && childAt != qoaVarArr[0] && childAt != qoaVarArr[1] && childAt != this.z1 && childAt != this.r && childAt != this.F && childAt != this.e && childAt != this.s && childAt != this.f) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth4 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i19 = layoutParams.gravity;
                if (i19 == -1) {
                    i19 = 51;
                }
                int i20 = i19 & ep7.w1;
                int i21 = i19 & 7;
                if (i21 == 1) {
                    measuredWidth = ((getMeasuredWidth() - measuredWidth4) / 2) + layoutParams.leftMargin;
                    i5 = layoutParams.rightMargin;
                } else if (i21 != 5) {
                    i6 = layoutParams.leftMargin;
                    if (i20 != 16) {
                        i7 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i8 = layoutParams.bottomMargin;
                    } else if (i20 != 80) {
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
                if (i20 != 16) {
                }
                i9 = i7 - i8;
                childAt.layout(i6, i9, measuredWidth4 + i6, measuredHeight + i9);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02ce  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int M;
        qoa[] qoaVarArr;
        qoa qoaVar;
        int i3;
        qoa qoaVar2;
        qoa qoaVar3;
        qoa qoaVar4;
        c6 c6Var;
        qoa qoaVar5;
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
            ((FrameLayout.LayoutParams) view.getLayoutParams()).height = gl.m;
        }
        u5 u5Var = aVar.G;
        if (u5Var != null) {
            u5Var.setPadding(0, aVar.J ? gl.m : 0, 0, 0);
        }
        aVar.I = false;
        aVar.setMeasuredDimension(size, currentActionBarHeight + (aVar.J ? gl.m : 0) + aVar.P);
        ImageView imageView = aVar.e;
        if (imageView == null || imageView.getVisibility() == 8) {
            M = gl.M(gl.P1() ? 26.0f : 18.0f);
        } else {
            aVar.e.measure(View.MeasureSpec.makeMeasureSpec(gl.M(54.0f), TLObject.FLAG_30), makeMeasureSpec2);
            M = gl.M(gl.P1() ? 80.0f : 72.0f);
        }
        r6 r6Var = aVar.F;
        if (r6Var != null && r6Var.getVisibility() != 8) {
            float f = 66.0f;
            if (aVar.F.p() && !aVar.o0) {
                aVar.F.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), makeMeasureSpec2);
                int k = aVar.F.k();
                if (aVar.n0) {
                    f = 0.0f;
                } else if (gl.P1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(aVar.F.k() + (size - gl.M(f)), TLObject.FLAG_30);
                if (!aVar.E) {
                    aVar.F.r(-k);
                }
            } else if (aVar.o0) {
                if (aVar.n0) {
                    f = 0.0f;
                } else if (gl.P1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = km8.f(f, size, TLObject.FLAG_30);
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
            qoaVarArr = aVar.n;
            if (i5 >= 2) {
                break;
            }
            qoa qoaVar6 = qoaVarArr[0];
            if ((qoaVar6 == null || qoaVar6.getVisibility() == 8) && ((qoaVar = aVar.r) == null || qoaVar.getVisibility() == 8)) {
                i3 = i4;
            } else {
                r6 r6Var2 = aVar.F;
                int measuredWidth = r6Var2 != null ? r6Var2.getMeasuredWidth() : 0;
                int max = Math.max(aVar.I0 ? size - (Math.max(M, (gl.M(16.0f) + measuredWidth) + aVar.b0) << i4) : uv6.x(16.0f, size - measuredWidth, M) - aVar.b0, 0);
                int i6 = 20;
                if (!aVar.z0 ? i5 == i4 : i5 == 0) {
                    if (aVar.x0 && aVar.y0) {
                        qoa qoaVar7 = qoaVarArr[i5];
                        i3 = i4;
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!gl.P1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        qoaVar7.setTextSize(i6);
                        qoaVar3 = qoaVarArr[i5];
                        if (qoaVar3 != null && qoaVar3.getVisibility() != 8) {
                            qoaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(qoaVarArr[i5].getPaddingBottom() + qoaVarArr[i5].getPaddingTop() + gl.M(24.0f), TLObject.FLAG_31));
                            if (aVar.A0) {
                                qoaVarArr[i5].setPivotX(0.0f);
                                qoaVarArr[i5].setPivotY(0.0f);
                            } else {
                                CharSequence text = qoaVarArr[i5].getText();
                                qoa qoaVar8 = qoaVarArr[i5];
                                qoaVar8.setPivotX(qoaVar8.getTextPaint().measureText(text, 0, text.length()) / 2.0f);
                                qoaVarArr[i5].setPivotY(gl.M(24.0f) >> 1);
                            }
                        }
                        qoaVar4 = aVar.r;
                        if (qoaVar4 != null && qoaVar4.getVisibility() != 8) {
                            aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
                        }
                        c6Var = aVar.z1;
                        if (c6Var != null) {
                            c6Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                        }
                        qoaVar5 = aVar.s;
                        if (qoaVar5 != null && qoaVar5.getVisibility() != 8) {
                            aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
                        }
                    }
                }
                i3 = i4;
                qoa qoaVar9 = qoaVarArr[0];
                if (qoaVar9 == null || qoaVar9.getVisibility() == 8 || (qoaVar2 = aVar.r) == null || qoaVar2.getVisibility() == 8) {
                    qoa qoaVar10 = qoaVarArr[i5];
                    if (qoaVar10 != null && qoaVar10.getVisibility() != 8) {
                        qoa qoaVar11 = qoaVarArr[i5];
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!gl.P1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        qoaVar11.setTextSize(i6);
                    }
                    qoa qoaVar12 = aVar.r;
                    if (qoaVar12 != null && qoaVar12.getVisibility() != 8) {
                        aVar.r.setTextSize((gl.P1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                    qoa qoaVar13 = aVar.s;
                    if (qoaVar13 != null) {
                        qoaVar13.setTextSize((gl.P1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                } else {
                    qoa qoaVar14 = qoaVarArr[i5];
                    if (qoaVar14 != null) {
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!gl.P1()) {
                            i6 = 18;
                        }
                        qoaVar14.setTextSize(i6);
                    }
                    aVar.r.setTextSize(gl.P1() ? 16 : 14);
                    qoa qoaVar15 = aVar.s;
                    if (qoaVar15 != null) {
                        qoaVar15.setTextSize(gl.P1() ? 16 : 14);
                    }
                }
                qoaVar3 = qoaVarArr[i5];
                if (qoaVar3 != null) {
                    qoaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(qoaVarArr[i5].getPaddingBottom() + qoaVarArr[i5].getPaddingTop() + gl.M(24.0f), TLObject.FLAG_31));
                    if (aVar.A0) {
                    }
                }
                qoaVar4 = aVar.r;
                if (qoaVar4 != null) {
                    aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
                }
                c6Var = aVar.z1;
                if (c6Var != null) {
                }
                qoaVar5 = aVar.s;
                if (qoaVar5 != null) {
                    aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
                }
            }
            i5++;
            i4 = i3;
        }
        int i7 = i4;
        de0 de0Var = aVar.f;
        if (de0Var != null) {
            de0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30));
        }
        int childCount = aVar.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = aVar.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != qoaVarArr[0] && childAt != qoaVarArr[i7] && childAt != aVar.z1 && childAt != aVar.r && childAt != aVar.F && childAt != aVar.e && childAt != aVar.s && childAt != aVar.f) {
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

    public final r6 p() {
        return q(null);
    }

    public final r6 q(String str) {
        boolean e = e(str);
        u5 u5Var = this.G;
        if (e) {
            return u5Var;
        }
        if (u5Var != null) {
            removeView(u5Var);
            this.G = null;
        }
        this.H = str;
        u5 u5Var2 = new u5(this, getContext(), this);
        this.G = u5Var2;
        u5Var2.setTranslationX(this.Q0 ? -gl.M(10.0f) : 0.0f);
        this.G.setGlassMode(this.Q0);
        u5 u5Var3 = this.G;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.Q0) {
            nrb.h(pqb.w8, this.K0, this.G);
        }
        addView(this.G, indexOfChild(this.e));
        this.G.setPadding(0, this.J ? gl.m : 0, 0, 0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.G.getLayoutParams();
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.bottomMargin = this.P;
        layoutParams.gravity = 5;
        this.G.setLayoutParams(layoutParams);
        this.G.setVisibility(4);
        return this.G;
    }

    public final void r() {
        if (this.s != null) {
            return;
        }
        qoa qoaVar = new qoa(getContext());
        this.s = qoaVar;
        qoaVar.setGravity(3);
        this.s.setVisibility(8);
        nrb.W(this.s, pqb.B8, this.K0);
        addView(this.s, 0, que.e(-2, -2, 51));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.I) {
            return;
        }
        super.requestLayout();
    }

    public final void s() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(pqb.f0(this.q0, 1, -1));
        this.e.setPadding(gl.M(1.0f), 0, 0, 0);
        addView(this.e, que.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(sc6.M0(2131754874, null));
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.v0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.G;
        if (u5Var != null) {
            mrb mrbVar = nrb.a;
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
            nrb.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(y0a y0aVar) {
        int i = pqb.a7;
        int i2 = pqb.s8;
        this.C1 = i;
        this.D1 = i2;
        this.B1 = gl.P1();
        j();
        ef2 ef2Var = new ef2(this, y0aVar, (byte) 18);
        y0aVar.M.add(ef2Var);
        if (this.A1) {
            ef2Var.run();
            return;
        }
        this.A1 = true;
        boolean canScrollVertically = y0aVar.canScrollVertically(-1);
        this.E1 = !canScrollVertically;
        this.F1 = !canScrollVertically ? 1.0f : 0.0f;
        j();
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
            s();
        }
        this.e.setVisibility(drawable == null ? 8 : 0);
        ImageView imageView = this.e;
        this.h = drawable;
        imageView.setImageDrawable(drawable);
        if (drawable instanceof gd0) {
            gd0 gd0Var = (gd0) drawable;
            gd0Var.c(false, z() ? 1.0f : 0.0f);
            gd0Var.b(this.t0);
            gd0Var.a(this.s0);
        } else if (drawable instanceof l37) {
            l37 l37Var = (l37) drawable;
            l37Var.k = this.y;
            l37Var.j = this.s0;
        } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
        }
        if (this.d1) {
            this.e.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
        }
        m();
    }

    public void setBackButtonImage(int i) {
        if (this.e == null) {
            s();
        }
        this.e.setVisibility(i == 0 ? 8 : 0);
        this.e.setImageResource(i);
        this.e.setColorFilter(new PorterDuffColorFilter(this.s0, PorterDuff.Mode.SRC_IN));
        m();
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
            if (drawable instanceof l37) {
                ((l37) drawable).k = i;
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
        qoa[] qoaVarArr = this.n;
        int length = qoaVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            qoa qoaVar = qoaVarArr[i];
            if (qoaVar != null) {
                qoaVar.setGravity(z ? 17 : 19);
            }
            i++;
        }
        qoa qoaVar2 = this.r;
        if (qoaVar2 != null) {
            qoaVar2.setGravity(z ? 17 : 19);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(l82 l82Var) {
        this.T0 = l82Var;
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

    public void setDrawBlurBackground(jpa jpaVar) {
        this.M0 = true;
        this.L0 = jpaVar;
        jpaVar.P.add(this);
        setBackground(null);
    }

    public void setDrawGlassTitle(boolean z) {
        if (this.w1 != z) {
            this.w1 = z;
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
        this.t1 = true;
        if (this.r1 != i) {
            this.r1 = i;
            invalidate();
        }
    }

    public void setForcedMenuWidth(int i) {
        this.s1 = true;
        if (this.q1 != i) {
            this.q1 = i;
            invalidate();
        }
    }

    public void setGlassCenterAlpha(int i) {
        if (this.y1 != i) {
            this.y1 = i;
            invalidate();
        }
        jl0 jl0Var = this.a;
        if (jl0Var == null || jl0Var.c == i) {
            return;
        }
        jl0Var.setAlpha(i);
        invalidate();
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.J0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.N = z;
    }

    @Override // s37
    public void setMenuGlassFrostedProgress(float f) {
        m05 m05Var = this.Y0;
        if (m05Var != null) {
            m05Var.k(f);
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
            u5Var.setPadding(0, z ? gl.m : 0, 0, 0);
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
        qoa[] qoaVarArr = this.n;
        qoa qoaVar = qoaVarArr[0];
        if (qoaVar != null) {
            qoaVar.setRightDrawableOnClick(onClickListener);
        }
        qoa qoaVar2 = qoaVarArr[1];
        if (qoaVar2 != null) {
            qoaVar2.setRightDrawableOnClick(this.f0);
        }
    }

    public void setSearchAvatarImageView(de0 de0Var) {
        de0 de0Var2 = this.f;
        if (de0Var2 != de0Var) {
            if (de0Var2 != null) {
                removeView(de0Var2);
            }
            this.f = de0Var;
            if (de0Var != null) {
                addView(de0Var);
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
        if (this.l1 != f) {
            this.l1 = f;
            invalidate();
        }
    }

    public void setSearchFieldText(String str) {
        this.F.setSearchFieldText(str);
    }

    public void setSearchFilter(mi4 mi4Var) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setFilter(mi4Var);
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
        if (this.k1 != z) {
            this.k1 = z;
            invalidate();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (charSequence != null && this.r == null) {
            v();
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
            v();
        }
        nrb.q(this.r);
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
        M(charSequence, null);
    }

    public void setTitleActionRunnable(Runnable runnable) {
        this.k0 = runnable;
        this.i0 = runnable;
    }

    public void setTitleColor(int i) {
        qoa[] qoaVarArr = this.n;
        if (qoaVarArr[0] == null) {
            w(0);
        }
        this.w0 = i;
        nrb.q(qoaVarArr[0]);
        qoaVarArr[0].setTextColor(i);
        qoaVarArr[0].setEmojiColor(i);
        qoa qoaVar = qoaVarArr[1];
        if (qoaVar != null) {
            nrb.q(qoaVar);
            qoaVarArr[1].setTextColor(i);
            qoaVarArr[1].setEmojiColor(i);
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

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        invalidate();
    }

    public final r6 u() {
        r6 r6Var = this.F;
        if (r6Var != null) {
            return r6Var;
        }
        r6 r6Var2 = new r6(getContext(), this);
        this.F = r6Var2;
        addView(r6Var2, 0, que.e(-2, -1, 5));
        return this.F;
    }

    @Override // hqb
    public final void updateColors() {
        j();
        jl0 jl0Var = this.a;
        if (jl0Var != null) {
            jl0Var.updateColors();
        }
        jl0 jl0Var2 = this.c;
        if (jl0Var2 != null) {
            jl0Var2.updateColors();
        }
        jl0 jl0Var3 = this.b;
        if (jl0Var3 != null) {
            jl0Var3.updateColors();
        }
        c6 c6Var = this.z1;
        if (c6Var != null) {
            c6Var.b();
        }
    }

    public final void v() {
        if (this.r != null) {
            return;
        }
        qoa qoaVar = new qoa(getContext());
        this.r = qoaVar;
        qoaVar.setGravity(3);
        this.r.setVisibility(8);
        nrb.W(this.r, pqb.B8, this.K0);
        addView(this.r, 0, que.e(-2, -2, 51));
    }

    public final void w(int i) {
        qoa[] qoaVarArr = this.n;
        if (qoaVarArr[i] != null) {
            return;
        }
        qoa qoaVar = new qoa(getContext());
        qoaVarArr[i] = qoaVar;
        qoaVar.setGravity(this.I0 ? 17 : 19);
        int i2 = this.w0;
        if (i2 != 0) {
            qoaVarArr[i].setTextColor(i2);
        } else {
            nrb.W(qoaVarArr[i], pqb.A8, this.K0);
        }
        qoa qoaVar2 = qoaVarArr[i];
        qoaVar2.setEmojiColor(qoaVar2.getTextColor());
        qoaVarArr[i].setTypeface(gl.o());
        qoaVarArr[i].setDrawablePadding(gl.M(4.0f));
        qoaVarArr[i].setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        qoaVarArr[i].setRightDrawableTopPadding(-gl.M(1.0f));
        if (this.H0) {
            this.G0.addView(qoaVarArr[i], 0, que.e(-2, -2, 51));
        } else {
            addView(qoaVarArr[i], 0, que.e(-2, -2, 51));
        }
    }

    public void y() {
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
        n();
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
        qoa[] qoaVarArr = this.n;
        if (!z) {
            qoa qoaVar = qoaVarArr[0];
            if (qoaVar != null) {
                arrayList.add(ObjectAnimator.ofFloat(qoaVar, (Property<qoa, Float>) property, 1.0f));
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<qoa, Float>) property, 1.0f));
            }
        }
        r6 r6Var = this.F;
        if (r6Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(r6Var, (Property<r6, Float>) property, 1.0f));
        }
        int i3 = this.y;
        if (i3 == 0 || this.Q0) {
            ep7.e().k(ep7.u4, new Object[0]);
        } else if (en2.h(i3) < 0.699999988079071d) {
            gl.l3((Activity) getContext(), false);
        } else {
            gl.l3((Activity) getContext(), true);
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
            qoa qoaVar2 = qoaVarArr[0];
            if (qoaVar2 != null) {
                qoaVar2.setVisibility(0);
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
            if (drawable instanceof gd0) {
                ((gd0) drawable).c(true, 0.0f);
            }
            this.e.setBackgroundDrawable(pqb.f0(this.q0, 1, -1));
        }
    }

    public final boolean z() {
        return this.G != null && this.K;
    }

    @Override // s37
    public View getMenuHostView() {
        return this;
    }

    @Override // b94
    public final void v0(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        F(recyclerView, pqb.a7, pqb.s8);
    }
}

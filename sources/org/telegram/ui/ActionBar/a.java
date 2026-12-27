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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class a extends FrameLayout implements ag4, hrd, qf7 {
    public boolean A0;
    public boolean A1;
    public boolean B0;
    private Path B1;
    public boolean C0;
    public int C1;
    public boolean D0;
    public c6 D1;
    public CharSequence E0;
    public boolean E1;
    public boolean F0;
    public boolean F1;
    public boolean G0;
    public int G1;
    public boolean H;
    public boolean H0;
    public int H1;
    public s6 I;
    public boolean I0;
    public boolean I1;
    public u5 J;
    public b6 J0;
    public float J1;
    public String K;
    public boolean K0;
    public ValueAnimator K1;
    public boolean L;
    public boolean L0;
    public boolean M;
    public View.OnTouchListener M0;
    public boolean N;
    public final krd N0;
    public boolean O;
    public e6 O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public final Paint Q0;
    public boolean R;
    public final Rect R0;
    public int S;
    public final mq4 S0;
    public AnimatorSet T;
    public boolean T0;
    public View[] U;
    public boolean U0;
    public boolean V;
    public boolean V0;
    public a7b W;
    public wb2 W0;
    public boolean X0;
    public go0 Y0;
    public jo0 Z0;
    public eo0 a;
    public fs4 a0;
    public go0 a1;
    public eo0 b;
    public Paint.FontMetricsInt b0;
    public cb5 b1;
    public eo0 c;
    public boolean c0;
    public int c1;
    public final tw5 d;
    public Rect d0;
    public w4b d1;
    public ImageView e;
    public int e0;
    public t7 e1;
    public vg0 f;
    public boolean f0;
    public final RectF f1;
    public CharSequence g0;
    public boolean g1;
    public Drawable h;
    public nn h0;
    public Runnable h1;
    public View.OnClickListener i0;
    public ay9 i1;
    public String j0;
    public AnimatorSet j1;
    public final Object[] k0;
    public int k1;
    public Runnable l0;
    public int l1;
    public boolean m0;
    public boolean m1;
    public final i5b[] n;
    public Runnable n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public int p0;
    public float p1;
    public boolean q0;
    public final bg4 q1;
    public i5b r;
    public boolean r0;
    public final bp0 r1;
    public i5b s;
    public float s0;
    public final bg4 s1;
    public int t0;
    public final bp0 t1;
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
    public d6 y0;
    public boolean y1;
    public int z0;
    public boolean z1;

    public a(Context context, krd krdVar) {
        super(context);
        this.d = tw5.a;
        this.n = new i5b[2];
        this.M = true;
        this.O = true;
        this.Q = true;
        this.k0 = new Object[3];
        this.o0 = true;
        this.p0 = e38.d4;
        this.z0 = 0;
        this.Q0 = new Paint();
        this.R0 = new Rect();
        this.S0 = new mq4(this);
        this.f1 = new RectF();
        this.n1 = -1;
        d93 d93Var = d93.h;
        this.q1 = new bg4(0, this, d93Var, 380L);
        this.r1 = new bp0(0, this, d93Var, 380L, false);
        this.s1 = new bg4(0, this, d93Var, 320L);
        this.t1 = new bp0(0, this, d93Var, 320L, false);
        this.A1 = true;
        this.C1 = e38.d4;
        this.I1 = true;
        this.J1 = 1.0f;
        this.N0 = krdVar;
        setOnClickListener(new s5(this, (byte) 0));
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
        if (an.S1()) {
            return an.M(58.0f);
        }
        Point point = an.q;
        return point.x > point.y ? an.M(48.0f) : an.M(56.0f);
    }

    public final void A(int i) {
        i5b[] i5bVarArr = this.n;
        if (i5bVarArr[i] != null) {
            return;
        }
        i5b i5bVar = new i5b(getContext());
        i5bVarArr[i] = i5bVar;
        i5bVar.setGravity(this.L0 ? 17 : 19);
        int i2 = this.z0;
        if (i2 != 0) {
            i5bVarArr[i].setTextColor(i2);
        } else {
            qsd.W(i5bVarArr[i], ord.u8, this.N0);
        }
        i5b i5bVar2 = i5bVarArr[i];
        i5bVar2.setEmojiColor(i5bVar2.getTextColor());
        i5bVarArr[i].setTypeface(an.o());
        i5bVarArr[i].setDrawablePadding(an.M(4.0f));
        i5bVarArr[i].setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        i5bVarArr[i].setRightDrawableTopPadding(-an.M(1.0f));
        if (this.K0) {
            this.J0.addView(i5bVarArr[i], 0, tzg.e(-2, -2, 51));
        } else {
            addView(i5bVarArr[i], 0, tzg.e(-2, -2, 51));
        }
    }

    public void C() {
        u5 u5Var = this.J;
        if (u5Var == null || !this.N) {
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
        this.N = false;
        s();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(this.J, (Property<u5, Float>) property, 0.0f));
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
        i5b[] i5bVarArr = this.n;
        if (!z) {
            i5b i5bVar = i5bVarArr[0];
            if (i5bVar != null) {
                arrayList.add(ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property, 1.0f));
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<i5b, Float>) property, 1.0f));
            }
        }
        s6 s6Var = this.I;
        if (s6Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(s6Var, (Property<s6, Float>) property, 1.0f));
        }
        int i3 = this.y;
        if (i3 == 0 || this.T0) {
            e38.e().k(e38.A4, new Object[0]);
        } else if (gr2.h(i3) < 0.699999988079071d) {
            an.p3((Activity) getContext(), false);
        } else {
            an.p3((Activity) getContext(), true);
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
            ofFloat.addUpdateListener(new r5(this, b));
            this.T.playTogether(ofFloat);
        }
        this.T.setDuration(200L);
        this.T.addListener(new w5(this, b));
        this.T.start();
        if (!this.r0) {
            i5b i5bVar2 = i5bVarArr[0];
            if (i5bVar2 != null) {
                i5bVar2.setVisibility(0);
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                this.r.setVisibility(0);
            }
        }
        s6 s6Var2 = this.I;
        if (s6Var2 != null) {
            s6Var2.setVisibility(0);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof yf0) {
                ((yf0) drawable).c(true, 0.0f);
            }
            this.e.setBackgroundDrawable(ord.d0(this.t0, 1, -1));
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
            i5b i5bVar = this.n[0];
            if (i5bVar != null) {
                arrayList.add(i5bVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(this.r);
                this.r.setVisibility(z ? 4 : 0);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s0, z ? 1.0f : 0.0f);
        ofFloat.addUpdateListener(new r5(this, (byte) 2));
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
        vg0 vg0Var = this.f;
        if (vg0Var != null) {
            vg0Var.setVisibility(0);
            this.j1.playTogether(ObjectAnimator.ofFloat(this.f, (Property<vg0, Float>) property, z ? 1.0f : 0.0f));
        }
        this.D0 = true;
        requestLayout();
        this.j1.addListener(new x5(this, arrayList, z, F));
        this.j1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof jf7) {
                jf7 jf7Var = (jf7) drawable;
                jf7Var.h = true;
                jf7Var.a(true, z ? 1.0f : 0.0f);
            }
        }
    }

    public final void H() {
        s6 s6Var = this.I;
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
        s6 s6Var = this.I;
        if (s6Var != null) {
            boolean z = this.r0;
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
        this.G1 = i;
        this.H1 = i2;
        this.F1 = an.S1();
        aj2 aj2Var = new aj2(this, recyclerView, (byte) 19);
        recyclerView.l(new x(aj2Var, (byte) 1));
        if (this.E1) {
            aj2Var.run();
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
                imageView.setBackgroundDrawable(ord.d0(i, 1, -1));
            }
            u5 u5Var = this.J;
            if (u5Var != null) {
                u5Var.r();
                return;
            }
            return;
        }
        this.t0 = i;
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(ord.d0(i, 1, -1));
        }
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.r();
        }
    }

    public void L(int i, boolean z) {
        if (z) {
            this.w0 = i;
            u5 u5Var = this.J;
            if (u5Var != null) {
                u5Var.s();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof yf0) {
                    ((yf0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.v0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof yf0) {
                    ((yf0) drawable2).a(i);
                } else if (drawable2 instanceof jf7) {
                    ((jf7) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            s6 s6Var = this.I;
            if (s6Var != null) {
                s6Var.s();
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
            u5 u5Var = this.J;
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
        s6 s6Var = this.I;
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
            u5 u5Var = this.J;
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
        s6 s6Var = this.I;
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
            u5 u5Var = this.J;
            if (u5Var != null) {
                u5Var.setPopupItemsSelectorColor(i);
                return;
            }
            return;
        }
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setPopupItemsSelectorColor(i);
        }
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        invalidate();
    }

    public final void Q(int i, boolean z) {
        s6 s6Var = this.I;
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

    public final void R(CharSequence charSequence, nn nnVar) {
        i5b[] i5bVarArr = this.n;
        if (charSequence != null && i5bVarArr[0] == null) {
            A(0);
        }
        i5b i5bVar = i5bVarArr[0];
        if (i5bVar != null) {
            i5bVar.setVisibility((charSequence == null || this.r0) ? 4 : 0);
            i5b i5bVar2 = i5bVarArr[0];
            this.g0 = charSequence;
            i5bVar2.k(charSequence);
            if (this.G0) {
                nn nnVar2 = this.h0;
                if (g19.B(nnVar2)) {
                    nnVar2.l(null);
                }
            }
            i5b i5bVar3 = i5bVarArr[0];
            this.h0 = nnVar;
            i5bVar3.i(nnVar);
            if (this.G0) {
                nn nnVar3 = this.h0;
                if (g19.B(nnVar3)) {
                    nnVar3.l(i5bVarArr[0]);
                }
            }
            i5bVarArr[0].setRightDrawableOnClick(this.i0);
        }
        this.C0 = false;
    }

    public final void S(CharSequence charSequence, boolean z, long j, d93 d93Var) {
        i5b[] i5bVarArr = this.n;
        byte b = 0;
        if (i5bVarArr[0] == null || charSequence == null) {
            setTitle(charSequence);
            return;
        }
        boolean z2 = this.A0 && !TextUtils.isEmpty(this.E0);
        if (z2) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.setAlpha(0.0f);
            }
            g19.t(this.r.animate(), z ? 0.0f : 1.0f, 220L);
        }
        i5b i5bVar = i5bVarArr[1];
        if (i5bVar != null) {
            if (i5bVar.getParent() != null) {
                ((ViewGroup) i5bVarArr[1].getParent()).removeView(i5bVarArr[1]);
            }
            i5bVarArr[1] = null;
        }
        i5bVarArr[1] = i5bVarArr[0];
        i5bVarArr[0] = null;
        setTitle(charSequence);
        this.C0 = z;
        i5bVarArr[0].setAlpha(0.0f);
        if (!z2) {
            i5b i5bVar2 = i5bVarArr[0];
            int M = an.M(20.0f);
            if (!z) {
                M = -M;
            }
            i5bVar2.setTranslationY(M);
        }
        ViewPropertyAnimator duration = i5bVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
        if (d93Var != null) {
            duration.setInterpolator(d93Var);
        }
        duration.start();
        this.B0 = true;
        ViewPropertyAnimator alpha = i5bVarArr[1].animate().alpha(0.0f);
        if (!z2) {
            int M2 = an.M(20.0f);
            if (z) {
                M2 = -M2;
            }
            alpha.translationY(M2);
        }
        if (d93Var != null) {
            alpha.setInterpolator(d93Var);
        }
        alpha.setDuration(j).setListener(new y5(this, z2, z, b)).start();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(String str, int i, Runnable runnable) {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        a54 a54Var;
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
        nn nnVar = null;
        if (this.D1 != null) {
            this.D1.b(i == 2131751728 ? an.J2(qo6.M0(2131743560, null), true, an.M(2.6666667f), an.M(2.0f)) : null, true);
        }
        if (str != null) {
            charSequence = qo6.M0(i, str);
        } else {
            CharSequence charSequence3 = this.g0;
            nnVar = this.h0;
            charSequence = charSequence3;
        }
        mq4 mq4Var = this.S0;
        if (str == null || (indexOf = TextUtils.indexOf(charSequence, "...")) < 0) {
            z = false;
            charSequence2 = charSequence;
        } else {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            mq4Var.K(valueOf, indexOf);
            z = true;
            charSequence2 = valueOf;
        }
        this.m0 = str != null;
        i5b[] i5bVarArr = this.n;
        if ((charSequence2 == null || i5bVarArr[0] != 0) && getMeasuredWidth() != 0 && ((a54Var = i5bVarArr[0]) == 0 || a54Var.getVisibility() == 0)) {
            a54 a54Var2 = i5bVarArr[0];
            if (a54Var2 != 0) {
                a54Var2.animate().cancel();
                a54 a54Var3 = i5bVarArr[1];
                if (a54Var3 != 0) {
                    a54Var3.animate().cancel();
                }
                if (i5bVarArr[1] == 0) {
                    A(1);
                }
                i5bVarArr[1].k(charSequence2);
                i5bVarArr[1].setDrawablePadding(an.M(4.0f));
                i5bVarArr[1].i(nnVar);
                i5bVarArr[1].setRightDrawableOnClick(this.i0);
                if (g19.B(nnVar)) {
                    nnVar.l(i5bVarArr[1]);
                }
                if (z) {
                    mq4Var.c(i5bVarArr[1]);
                }
                this.m1 = true;
                float alpha = i5bVarArr[0].getAlpha();
                a54 a54Var4 = i5bVarArr[1];
                i5bVarArr[1] = i5bVarArr[0];
                i5bVarArr[0] = a54Var4;
                a54Var4.setAlpha(0.0f);
                i5bVarArr[0].setTranslationY(-an.M(20.0f));
                i5bVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                ViewPropertyAnimator alpha2 = i5bVarArr[1].animate().alpha(0.0f);
                if (this.r == null) {
                    alpha2.translationY(an.M(20.0f));
                } else {
                    alpha2.scaleY(0.7f).scaleX(0.7f);
                }
                requestLayout();
                this.D0 = true;
                alpha2.setDuration(220L).setListener(new w5(this, b)).start();
            }
        } else {
            A(0);
            if (this.V) {
                i5bVarArr[0].invalidate();
                invalidate();
            }
            i5bVarArr[0].k(charSequence2);
            i5bVarArr[0].setDrawablePadding(an.M(4.0f));
            i5bVarArr[0].i(nnVar);
            i5bVarArr[0].setRightDrawableOnClick(this.i0);
            if (g19.B(nnVar)) {
                nnVar.l(i5bVarArr[0]);
            }
            if (z) {
                mq4Var.c(i5bVarArr[0]);
            } else {
                mq4Var.D(i5bVarArr[0]);
            }
        }
        if (runnable == null) {
            runnable = this.l0;
        }
        this.n0 = runnable;
    }

    public final void U(go0 go0Var, jo0 jo0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.T0 = true;
        this.V0 = z;
        this.Y0 = go0Var;
        this.Z0 = jo0Var;
        eo0 c = go0Var.c(this, null, false);
        c.q(jo0Var);
        c.r(an.M(6.0f));
        this.a = c;
        if (z) {
            c.t(an.M(18.33f), an.M(23.0f), an.M(23.0f), an.M(18.33f));
        } else {
            c.s(an.M(23.0f));
        }
        eo0 c2 = go0Var.c(this, null, false);
        c2.q(jo0Var);
        g19.s(c2, an.M(23.0f), 6.0f);
        this.b = c2;
        eo0 c3 = go0Var.c(this, null, false);
        c3.q(jo0Var);
        g19.s(c3, an.M(23.0f), 6.0f);
        this.c = c3;
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setTranslationX(-an.M(10.0f));
            this.I.setGlassMode(true);
        }
        u5 u5Var = this.J;
        if (u5Var != null) {
            u5Var.setTranslationX(-an.M(10.0f));
            this.J.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(an.M(2.0f));
        }
    }

    public boolean V(View view) {
        if (this.P) {
            i5b[] i5bVarArr = this.n;
            if (view == i5bVarArr[0] || view == i5bVarArr[1] || view == this.r || view == this.I || view == this.e || view == this.s || view == this.J0) {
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
        arrayList.add(ObjectAnimator.ofFloat(this.J, (Property<u5, Float>) property, 0.0f, 1.0f));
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
                i5b i5bVar = this.n[0];
                if (i5bVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(i5bVar, (Property<i5b, Float>) property, 0.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<i5b, Float>) property, 0.0f));
                }
            }
            s6 s6Var = this.I;
            if (s6Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(s6Var, (Property<s6, Float>) property, 0.0f));
            }
        }
        int i = this.x;
        if (i == 0) {
            i = this.y;
        }
        if (i == 0 || this.T0) {
            e38.e().k(e38.A4, new Object[0]);
        } else if (gr2.h(i) < 0.699999988079071d) {
            an.p3((Activity) getContext(), false);
        } else {
            an.p3((Activity) getContext(), true);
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
            ofFloat.addUpdateListener(new r5(this, b));
            this.T.playTogether(ofFloat);
        }
        this.T.setDuration(200L);
        this.T.addListener(new v5(this, zArr, b2));
        this.T.start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof yf0) {
                ((yf0) drawable).c(true, 1.0f);
            }
            this.e.setBackgroundDrawable(ord.d0(this.u0, 1, -1));
        }
    }

    public final void X() {
        boolean z = this.G0 && this.H0;
        if (this.I0 != z) {
            this.I0 = z;
            mq4 mq4Var = this.S0;
            if (!z) {
                mq4Var.a = false;
                ((AnimatorSet) mq4Var.d).cancel();
                return;
            }
            mq4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) mq4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // qf7
    public final boolean a() {
        return false;
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.H1));
        hashSet.add(Integer.valueOf(this.G1));
    }

    @Override // qf7
    public final void b(w4b w4bVar, t7 t7Var) {
        this.d1 = w4bVar;
        this.e1 = t7Var;
        invalidate();
    }

    @Override // qf7
    public final boolean c(t7 t7Var, RectF rectF) {
        int M = an.M(6.0f);
        if (t7Var.getParent() == this.I && this.c != null && !this.z1 && !this.U0 && this.p1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f = M;
            rectF.inset(f, f);
            return true;
        }
        float M2 = an.M(46.0f) / 2.0f;
        View view = (View) t7Var.getParent();
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + (view != null ? view.getX() : 0.0f);
        float height = ((getHeight() - this.S) - ((getCurrentActionBarHeight() + r0) / 2.0f)) + M2;
        rectF.set(width - M2, height - M2, width + M2, height + M2);
        return false;
    }

    @Override // qf7
    public final boolean d() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i;
        t7 t7Var;
        i5b[] i5bVarArr;
        i5b i5bVar;
        int M = an.M(6.0f);
        int M2 = an.M(46.0f);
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
        eo0 eo0Var = this.a;
        bp0 bp0Var = this.t1;
        if (eo0Var == null || this.U0 || !this.A1) {
            i = 0;
        } else if (this.L0 && (i5bVar = (i5bVarArr = this.n)[0]) != null && i5bVar.getVisibility() == 0) {
            i = 0;
            int M3 = an.M(48.0f) + ((int) Math.ceil(i5bVarArr[0].getTextWidth())) + i3;
            int round = Math.round(i5bVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
            this.a.setBounds(round, height, M3 + round, i4);
            if (!this.X0) {
                this.a.draw(canvas);
            }
        } else {
            i = 0;
            int i5 = ((this.w1 || this.x1) ? i2 > 0 ? M : 0 : (int) (M * bp0Var.e)) + i2;
            int i6 = M + M2;
            int max = Math.max(i5, i6);
            wb2 wb2Var = this.W0;
            bp0 bp0Var2 = this.r1;
            int Y1 = an.Y1(wb2Var == null ? 0.0f : 1.0f - bp0Var2.e, i5, max);
            int Y12 = an.Y1(this.W0 != null ? 1.0f - bp0Var2.e : 0.0f, z ? i6 : 0, i6);
            int width = getWidth() - Y1;
            int i7 = width - Y12;
            if (this.W0 != null) {
                int Y13 = an.Y1(Math.max(this.p1, actionModeFactor), Math.min(i7, ((int) this.q1.f) + i3), i7);
                Y12 = ((width + Y12) - Y13) / 2;
                width = Y12 + Y13;
                float M4 = an.M(3.0f) + ((Y12 - ((ViewGroup.MarginLayoutParams) this.W0.getLayoutParams()).leftMargin) - this.W0.getLeftPadding()) + M;
                this.W0.setTranslationX(M4);
                this.W0.setPivotX((r4.getMeasuredWidth() / 2.0f) - M4);
            }
            this.a.setBounds(Y12, height, width, i4);
            if (!this.X0) {
                this.a.draw(canvas);
            }
        }
        eo0 eo0Var2 = this.b;
        if (eo0Var2 != null && z) {
            eo0Var2.setBounds(i, height, M2 + i3, i4);
            this.b.draw(canvas);
        }
        if (this.c != null && i2 > 0 && !this.U0 && !this.z1 && ((t7Var = this.e1) == null || t7Var.getParent() != this.I || !c(this.e1, this.f1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
            this.c.setAlpha(this.w1 ? e38.d4 : (int) (bp0Var.e * 255.0f));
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
            this.O0.i(canvas, getY(), rect, paint);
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
            eo0 eo0Var = this.a;
            boolean z = eo0Var != null && eo0Var.getBounds().contains(x, y);
            if (B != null && B != this.W0) {
                eo0 eo0Var2 = this.b;
                boolean z2 = z | (eo0Var2 != null && eo0Var2.getBounds().contains(x, y));
                eo0 eo0Var3 = this.c;
                z = z2 | (eo0Var3 != null && eo0Var3.getBounds().contains(x, y));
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
        es4 es4Var;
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
        if (this.V && !this.m0 && !qo6.a0) {
            i5b[] i5bVarArr = this.n;
            if ((view == i5bVarArr[0] || view == i5bVarArr[1] || (view == this.J0 && this.K0)) && (z0 = ord.z0()) != null) {
                i5b i5bVar = view == this.J0 ? i5bVarArr[0] : (i5b) view;
                if (i5bVar != null && i5bVar.getVisibility() == 0 && (i5bVar.getText() instanceof String)) {
                    TextPaint textPaint = i5bVar.getTextPaint();
                    textPaint.getFontMetricsInt(this.b0);
                    textPaint.getTextBounds((String) i5bVar.getText(), 0, 1, this.d0);
                    int width = ((this.d0.width() - (z0.getIntrinsicWidth() + ord.B1)) / 2) + i5bVar.getTextStartX() + ord.B1;
                    f = 255.0f;
                    f2 = 1.0f;
                    int textStartY = i5bVar.getTextStartY() + ord.C1 + ((int) Math.ceil((i5bVar.getTextHeight() - this.d0.height()) / 2.0f)) + ((int) ((1.0f - this.J0.getScaleY()) * an.M(8.0f)));
                    z0.setBounds(width, textStartY - z0.getIntrinsicHeight(), z0.getIntrinsicWidth() + width, textStartY);
                    z0.setAlpha((int) (i5bVar.getAlpha() * this.J0.getAlpha() * 255.0f));
                    z0.draw(canvas);
                    if (this.m1) {
                        view.invalidate();
                        invalidate();
                    }
                } else {
                    f = 255.0f;
                    f2 = 1.0f;
                }
                if (ord.E1) {
                    if (this.W == null) {
                        this.W = new a7b(0);
                    }
                } else if (!this.c0 && this.W != null) {
                    this.W = null;
                }
                a7b a7bVar = this.W;
                if (a7bVar != null) {
                    a7bVar.b(canvas, this);
                } else {
                    fs4 fs4Var = this.a0;
                    if (fs4Var != null) {
                        ArrayList arrayList = (ArrayList) fs4Var.d;
                        ArrayList arrayList2 = (ArrayList) fs4Var.c;
                        if (canvas != null) {
                            int size = arrayList2.size();
                            for (int i = 0; i < size; i++) {
                                es4 es4Var2 = (es4) arrayList2.get(i);
                                Paint paint = (Paint) es4Var2.k.b;
                                paint.setColor(es4Var2.j);
                                paint.setStrokeWidth(an.M(1.5f) * es4Var2.i);
                                paint.setAlpha((int) (es4Var2.f * f));
                                canvas.drawPoint(es4Var2.a, es4Var2.b, paint);
                            }
                            SecureRandom secureRandom = Utilities.b;
                            if (secureRandom.nextBoolean() && arrayList2.size() + 8 < 150) {
                                int i2 = an.m;
                                float nextFloat = secureRandom.nextFloat() * getMeasuredWidth();
                                float f3 = 20.0f;
                                float nextFloat2 = (secureRandom.nextFloat() * qz6.z(20.0f, getMeasuredHeight(), i2)) + i2;
                                int nextInt = secureRandom.nextInt(4);
                                int i3 = nextInt != 0 ? nextInt != 1 ? nextInt != 2 ? nextInt != 3 ? -5752 : -15088582 : -207021 : -843755 : -13357350;
                                int i4 = 0;
                                while (i4 < 8) {
                                    SecureRandom secureRandom2 = Utilities.b;
                                    float f4 = f3;
                                    boolean z4 = drawChild;
                                    double nextInt2 = (secureRandom2.nextInt(e38.s4) - 225) * 0.017453292519943295d;
                                    boolean z5 = z3;
                                    int i5 = i3;
                                    float cos = (float) Math.cos(nextInt2);
                                    float sin = (float) Math.sin(nextInt2);
                                    if (arrayList.isEmpty()) {
                                        es4Var = new es4(fs4Var);
                                    } else {
                                        es4Var = (es4) arrayList.get(0);
                                        arrayList.remove(0);
                                    }
                                    es4Var.a = nextFloat;
                                    es4Var.b = nextFloat2;
                                    es4Var.c = cos * 1.5f;
                                    es4Var.d = sin;
                                    i3 = i5;
                                    es4Var.j = i3;
                                    float f5 = f2;
                                    es4Var.f = f5;
                                    es4Var.h = 0.0f;
                                    es4Var.i = Math.max(f5, secureRandom2.nextFloat() * 1.5f);
                                    es4Var.g = secureRandom2.nextInt(1000) + 1000;
                                    es4Var.e = (secureRandom2.nextFloat() * 4.0f) + f4;
                                    arrayList2.add(es4Var);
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
                            long min = Math.min(17L, currentTimeMillis - fs4Var.a);
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                es4 es4Var3 = (es4) arrayList2.get(i6);
                                float f6 = es4Var3.h;
                                float f7 = es4Var3.g;
                                if (f6 >= f7) {
                                    if (arrayList.size() < 40) {
                                        arrayList.add(es4Var3);
                                    }
                                    arrayList2.remove(i6);
                                    i6--;
                                    size2--;
                                    z2 = z6;
                                } else {
                                    z2 = z6;
                                    es4Var3.f = 1.0f - an.F.getInterpolation(f6 / f7);
                                    float f8 = es4Var3.a;
                                    float f9 = es4Var3.c;
                                    float f10 = es4Var3.e;
                                    float f11 = min;
                                    es4Var3.a = qz6.c(f9 * f10, f11, 500.0f, f8);
                                    float f12 = es4Var3.b;
                                    float f13 = es4Var3.d;
                                    es4Var3.b = (((f10 * f13) * f11) / 500.0f) + f12;
                                    es4Var3.d = (f11 / 100.0f) + f13;
                                    es4Var3.h += f11;
                                }
                                i6++;
                                z6 = z2;
                            }
                            fs4Var.a = currentTimeMillis;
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

    @Override // qf7
    public final boolean f() {
        return true;
    }

    @Override // qf7
    public final boolean g(t7 t7Var) {
        return false;
    }

    public d6 getActionBarMenuOnItemClick() {
        return this.y0;
    }

    public s6 getActionMode() {
        return this.J;
    }

    public float getActionModeFactor() {
        u5 u5Var = this.J;
        if (u5Var != null) {
            return u5Var.getAlpha();
        }
        return 0.0f;
    }

    public FrameLayout getAdditionalSubTitleOverlayContainer() {
        return this.D1;
    }

    public i5b getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public tw5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override // qf7
    public int getButtonsGlassBackgroundColor() {
        jo0 jo0Var = this.Z0;
        if (jo0Var != null) {
            return jo0Var.a(jo0Var.e);
        }
        return 0;
    }

    @Override // qf7
    public wn0 getButtonsGlassColorProvider() {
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

    @Override // qf7
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // qf7
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // qf7
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // qf7
    public wn0 getMenuGlassColorProvider() {
        return this.Z0;
    }

    @Override // qf7
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // qf7
    public View getMenuLiftedView() {
        return null;
    }

    @Override // qf7
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override // qf7
    public krd getMenuResourcesProvider() {
        return this.N0;
    }

    @Override // qf7
    public int getMenuRise() {
        return this.c1;
    }

    @Override // qf7
    public int getMenuShiftX() {
        return 0;
    }

    @Override // qf7
    public int getMenuShiftY() {
        return 0;
    }

    @Override // qf7
    public View getMenuView() {
        return this.I;
    }

    public boolean getOccupyStatusBar() {
        return this.M;
    }

    @Override // qf7
    public w4b getOpenMenuOverlay() {
        return this.d1;
    }

    public vg0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.p0;
    }

    public int getStatusBarInset() {
        int i = this.n1;
        return i >= 0 ? i : an.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r == null || (charSequence = this.E0) == null) {
            return null;
        }
        return charSequence.toString();
    }

    public int getSubtitleColorInternal() {
        i5b i5bVar = this.r;
        if (i5bVar != null) {
            return i5bVar.getTextColor();
        }
        return 0;
    }

    public i5b getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        i5b i5bVar = this.n[0];
        if (i5bVar == null) {
            return null;
        }
        return i5bVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.z0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        i5b i5bVar = this.n[0];
        if (i5bVar != null) {
            return i5bVar.getPaint().getFontMetricsInt();
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(an.M((an.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        return textPaint.getFontMetricsInt();
    }

    public i5b getTitleTextView() {
        return this.n[0];
    }

    public i5b getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.J0;
    }

    @Override // qf7
    public final boolean h() {
        return true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // qf7
    public final boolean i() {
        return false;
    }

    @Override // qf7
    public final /* synthetic */ float j(RectF rectF) {
        qz6.a(this, rectF);
        return 0.0f;
    }

    @Override // qf7
    public final boolean k() {
        return false;
    }

    @Override // qf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // qf7
    public final eo0 m(w4b w4bVar) {
        go0 go0Var = this.a1;
        if (go0Var == null) {
            go0Var = this.Y0;
        }
        if (go0Var == null) {
            return null;
        }
        eo0 c = go0Var.c(w4bVar, null, false);
        c.q(this.Z0);
        g19.s(c, an.M(23.0f), 6.0f);
        return c;
    }

    @Override // qf7
    public final boolean n() {
        return false;
    }

    public final void o() {
        if (this.E1) {
            float f = this.F1 ? 1.0f : this.J1;
            int i = this.H1;
            krd krdVar = this.N0;
            int u0 = i == -1 ? 0 : ord.u0(i, krdVar);
            int i2 = this.G1;
            int u02 = i2 == -1 ? 0 : ord.u0(i2, krdVar);
            if (u02 == 0) {
                u02 = gr2.p(u0, 0);
            }
            if (u0 == 0) {
                u0 = gr2.p(u02, 0);
            }
            setBackgroundColor(gr2.f(f, u0, u02));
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
                e38.e().k(e38.A4, new Object[0]);
            } else if (gr2.h(i) < 0.699999988079071d) {
                an.p3((Activity) getContext(), false);
            } else {
                an.p3((Activity) getContext(), true);
            }
        }
        nn nnVar = this.h0;
        if (g19.B(nnVar)) {
            nnVar.l(this.n[0]);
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
                e38.e().k(e38.A4, new Object[0]);
            } else if (gr2.h(i) < 0.699999988079071d) {
                an.p3((Activity) getContext(), false);
            } else {
                an.p3((Activity) getContext(), true);
            }
        }
        nn nnVar = this.h0;
        if (g19.B(nnVar)) {
            nnVar.l(null);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.V && !this.m0 && !qo6.a0 && motionEvent.getAction() == 0 && (z0 = ord.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.c0 = true;
            a7b a7bVar = this.W;
            i5b[] i5bVarArr = this.n;
            if (a7bVar == null) {
                this.a0 = null;
                this.W = new a7b(0);
                i5bVarArr[0].invalidate();
                invalidate();
            } else {
                this.W = null;
                fs4 fs4Var = new fs4();
                fs4Var.c = new ArrayList();
                fs4Var.d = new ArrayList();
                Paint paint = new Paint(1);
                fs4Var.b = paint;
                paint.setStrokeWidth(an.M(1.5f));
                paint.setColor(ord.v0(null, ord.u8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) fs4Var.d).add(new es4(fs4Var));
                }
                this.a0 = fs4Var;
                i5bVarArr[0].invalidate();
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
        i5b[] i5bVarArr;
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
            M = an.M(this.T0 ? 24.0f : an.S1() ? 26.0f : 18.0f);
        } else {
            ImageView imageView2 = this.e;
            imageView2.layout(0, statusBarInset, imageView2.getMeasuredWidth(), this.e.getMeasuredHeight() + statusBarInset);
            M = an.M(this.T0 ? 76.0f : an.S1() ? 80.0f : 72.0f);
        }
        int i10 = M + this.k1;
        s6 s6Var = this.I;
        if (s6Var != null && s6Var.getVisibility() != 8) {
            int M2 = this.I.o() ? an.M(this.q0 ? 0.0f : an.S1() ? 74.0f : 66.0f) : getMeasuredWidth() - this.I.getMeasuredWidth();
            s6 s6Var2 = this.I;
            s6Var2.layout(M2, statusBarInset, s6Var2.getMeasuredWidth() + M2, this.I.getMeasuredHeight() + statusBarInset);
        }
        int i11 = 0;
        while (true) {
            i5bVarArr = this.n;
            if (i11 >= 2) {
                break;
            }
            i5b i5bVar = i5bVarArr[i11];
            if (i5bVar != null && i5bVar.getVisibility() != 8) {
                if (this.C0) {
                    i5b i5bVar2 = this.r;
                    currentActionBarHeight = (i5bVar2 != null || i5bVar2.getVisibility() == 8) ? (getCurrentActionBarHeight() - i5bVarArr[i11].getTextHeight()) / 2 : an.M((an.S1() || getResources().getConfiguration().orientation != 2) ? 3.0f : 2.0f) + an.M(2.0f) + (((getCurrentActionBarHeight() / 2) - i5bVarArr[i11].getTextHeight()) / 2);
                } else {
                    i5b i5bVar22 = this.r;
                    if (i5bVar22 != null) {
                    }
                }
                int measuredWidth2 = this.L0 ? (getMeasuredWidth() - i5bVarArr[i11].getMeasuredWidth()) / 2 : i10;
                i5b i5bVar3 = i5bVarArr[i11];
                int i12 = currentActionBarHeight + statusBarInset;
                i5bVar3.layout(measuredWidth2, i12 - i5bVar3.getPaddingTop(), i5bVarArr[i11].getMeasuredWidth() + measuredWidth2, i5bVarArr[i11].getPaddingBottom() + ((i5bVarArr[i11].getTextHeight() + i12) - i5bVarArr[i11].getPaddingTop()));
            }
            i11++;
        }
        if (this.D1 != null) {
            int currentActionBarHeight2 = ((((getCurrentActionBarHeight() / 2) - this.D1.getMeasuredHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - an.M(2.0f);
            c6 c6Var = this.D1;
            int i13 = currentActionBarHeight2 + statusBarInset;
            c6Var.layout(i10, i13, c6Var.getMeasuredWidth() + i10, this.D1.getMeasuredHeight() + i13);
        }
        i5b i5bVar4 = this.r;
        if (i5bVar4 != null && i5bVar4.getVisibility() != 8) {
            int currentActionBarHeight3 = ((((getCurrentActionBarHeight() / 2) - this.r.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - an.M(2.0f);
            int measuredWidth3 = this.L0 ? (getMeasuredWidth() - this.r.getMeasuredWidth()) / 2 : i10;
            i5b i5bVar5 = this.r;
            int i14 = currentActionBarHeight3 + statusBarInset;
            i5bVar5.layout(measuredWidth3, i14, i5bVar5.getMeasuredWidth() + measuredWidth3, this.r.getTextHeight() + i14);
        }
        i5b i5bVar6 = this.s;
        if (i5bVar6 != null && i5bVar6.getVisibility() != 8) {
            int currentActionBarHeight4 = (((getCurrentActionBarHeight() / 2) - this.s.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2);
            if (!an.S1()) {
                int i15 = getResources().getConfiguration().orientation;
            }
            int M3 = currentActionBarHeight4 - an.M(1.0f);
            i5b i5bVar7 = this.s;
            int i16 = M3 + statusBarInset;
            i5bVar7.layout(i10, i16, i5bVar7.getMeasuredWidth() + i10, this.s.getTextHeight() + i16);
        }
        vg0 vg0Var = this.f;
        if (vg0Var != null) {
            vg0Var.layout(an.M(64.0f), ((getCurrentActionBarHeight() - this.f.getMeasuredHeight()) / 2) + statusBarInset, this.f.getMeasuredWidth() + an.M(64.0f), ((this.f.getMeasuredHeight() + getCurrentActionBarHeight()) / 2) + statusBarInset);
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && childAt != i5bVarArr[0] && childAt != i5bVarArr[1] && childAt != this.D1 && childAt != this.r && childAt != this.I && childAt != this.e && childAt != this.s && childAt != this.f) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth4 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i18 = layoutParams.gravity;
                if (i18 == -1) {
                    i18 = 51;
                }
                int i19 = i18 & e38.w1;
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
        i5b[] i5bVarArr;
        i5b i5bVar;
        int i3;
        i5b i5bVar2;
        i5b i5bVar3;
        i5b i5bVar4;
        c6 c6Var;
        i5b i5bVar5;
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
        u5 u5Var = aVar.J;
        if (u5Var != null) {
            u5Var.setPadding(0, aVar.M ? aVar.getStatusBarInset() : 0, 0, 0);
        }
        aVar.L = false;
        aVar.setMeasuredDimension(size, currentActionBarHeight + (aVar.M ? aVar.getStatusBarInset() : 0) + aVar.S);
        ImageView imageView = aVar.e;
        if (imageView == null || imageView.getVisibility() == 8) {
            M = an.M(an.S1() ? 26.0f : 18.0f);
        } else {
            aVar.e.measure(View.MeasureSpec.makeMeasureSpec(an.M(54.0f), TLObject.FLAG_30), makeMeasureSpec2);
            M = an.M(an.S1() ? 80.0f : 72.0f);
        }
        s6 s6Var = aVar.I;
        if (s6Var != null && s6Var.getVisibility() != 8) {
            float f = 66.0f;
            if (aVar.I.o() && !aVar.r0) {
                aVar.I.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), makeMeasureSpec2);
                int j = aVar.I.j();
                if (aVar.q0) {
                    f = 0.0f;
                } else if (an.S1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(aVar.I.j() + (size - an.M(f)), TLObject.FLAG_30);
                if (!aVar.H) {
                    aVar.I.q(-j);
                }
            } else if (aVar.r0) {
                if (aVar.q0) {
                    f = 0.0f;
                } else if (an.S1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = g19.g(f, size, TLObject.FLAG_30);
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
            i5bVarArr = aVar.n;
            if (i5 >= 2) {
                break;
            }
            i5b i5bVar6 = i5bVarArr[0];
            if ((i5bVar6 == null || i5bVar6.getVisibility() == 8) && ((i5bVar = aVar.r) == null || i5bVar.getVisibility() == 8)) {
                i3 = i4;
            } else {
                s6 s6Var2 = aVar.I;
                int measuredWidth = s6Var2 != null ? s6Var2.getMeasuredWidth() : 0;
                int max = Math.max(aVar.L0 ? size - (Math.max(M, (an.M(16.0f) + measuredWidth) + aVar.e0) << i4) : qz6.z(16.0f, size - measuredWidth, M) - aVar.e0, 0);
                int i6 = 20;
                if (!aVar.C0 ? i5 == i4 : i5 == 0) {
                    if (aVar.A0 && aVar.B0) {
                        i5b i5bVar7 = i5bVarArr[i5];
                        i3 = i4;
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!an.S1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        i5bVar7.setTextSize(i6);
                        i5bVar3 = i5bVarArr[i5];
                        if (i5bVar3 != null && i5bVar3.getVisibility() != 8) {
                            i5bVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(i5bVarArr[i5].getPaddingBottom() + i5bVarArr[i5].getPaddingTop() + an.M(24.0f), TLObject.FLAG_31));
                            if (aVar.D0) {
                                i5bVarArr[i5].setPivotX(0.0f);
                                i5bVarArr[i5].setPivotY(0.0f);
                            } else {
                                CharSequence text = i5bVarArr[i5].getText();
                                i5b i5bVar8 = i5bVarArr[i5];
                                i5bVar8.setPivotX(i5bVar8.getTextPaint().measureText(text, 0, text.length()) / 2.0f);
                                i5bVarArr[i5].setPivotY(an.M(24.0f) >> 1);
                            }
                        }
                        i5bVar4 = aVar.r;
                        if (i5bVar4 != null && i5bVar4.getVisibility() != 8) {
                            aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_31));
                        }
                        c6Var = aVar.D1;
                        if (c6Var != null) {
                            c6Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                        }
                        i5bVar5 = aVar.s;
                        if (i5bVar5 != null && i5bVar5.getVisibility() != 8) {
                            aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_31));
                        }
                    }
                }
                i3 = i4;
                i5b i5bVar9 = i5bVarArr[0];
                if (i5bVar9 == null || i5bVar9.getVisibility() == 8 || (i5bVar2 = aVar.r) == null || i5bVar2.getVisibility() == 8) {
                    i5b i5bVar10 = i5bVarArr[i5];
                    if (i5bVar10 != null && i5bVar10.getVisibility() != 8) {
                        i5b i5bVar11 = i5bVarArr[i5];
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!an.S1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        i5bVar11.setTextSize(i6);
                    }
                    i5b i5bVar12 = aVar.r;
                    if (i5bVar12 != null && i5bVar12.getVisibility() != 8) {
                        aVar.r.setTextSize((an.S1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                    i5b i5bVar13 = aVar.s;
                    if (i5bVar13 != null) {
                        i5bVar13.setTextSize((an.S1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                } else {
                    i5b i5bVar14 = i5bVarArr[i5];
                    if (i5bVar14 != null) {
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!an.S1()) {
                            i6 = 18;
                        }
                        i5bVar14.setTextSize(i6);
                    }
                    aVar.r.setTextSize(an.S1() ? 16 : 14);
                    i5b i5bVar15 = aVar.s;
                    if (i5bVar15 != null) {
                        i5bVar15.setTextSize(an.S1() ? 16 : 14);
                    }
                }
                i5bVar3 = i5bVarArr[i5];
                if (i5bVar3 != null) {
                    i5bVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(i5bVarArr[i5].getPaddingBottom() + i5bVarArr[i5].getPaddingTop() + an.M(24.0f), TLObject.FLAG_31));
                    if (aVar.D0) {
                    }
                }
                i5bVar4 = aVar.r;
                if (i5bVar4 != null) {
                    aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_31));
                }
                c6Var = aVar.D1;
                if (c6Var != null) {
                }
                i5bVar5 = aVar.s;
                if (i5bVar5 != null) {
                    aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_31));
                }
            }
            i5++;
            i4 = i3;
        }
        int i7 = i4;
        vg0 vg0Var = aVar.f;
        if (vg0Var != null) {
            vg0Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(42.0f), TLObject.FLAG_30));
        }
        int childCount = aVar.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = aVar.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != i5bVarArr[0] && childAt != i5bVarArr[i7] && childAt != aVar.D1 && childAt != aVar.r && childAt != aVar.I && childAt != aVar.e && childAt != aVar.s && childAt != aVar.f) {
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
        if (qo6.a0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new Fade());
        transitionSet.addTransition(new a6((byte) 0));
        this.D0 = false;
        transitionSet.setDuration(220L);
        transitionSet.setInterpolator((TimeInterpolator) d93.f);
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void q(boolean z) {
        wb2 wb2Var = this.W0;
        if (wb2Var == null) {
            return;
        }
        sb2 sb2Var = wb2Var.e;
        boolean z2 = sb2Var != null && sb2Var.getVisibility() == 0;
        int min = Math.min(getMeasuredWidth() - an.M(116.0f), this.W0.getVisualWidth());
        bg4 bg4Var = this.q1;
        if (z) {
            float f = min;
            if ((bg4Var.h ? bg4Var.g : bg4Var.f) != f) {
                bg4Var.a(f);
            }
        } else {
            bg4Var.c(min);
        }
        this.r1.a(z2, z);
    }

    public final void r() {
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            int i = ((drawable instanceof yf0) || (drawable instanceof jf7)) ? 2 : 0;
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
        s6 s6Var = this.I;
        int max = Math.max(0, s6Var != null ? (s6Var.getItemsWidth() - an.M(1.0f)) - an.M(1.0f) : 0);
        u5 u5Var = this.J;
        int max2 = Math.max(0, u5Var != null ? (u5Var.getItemsWidth() - an.M(1.0f)) - an.M(1.0f) : 0);
        Typeface typeface = an.a;
        if (this.N) {
            max = max2;
        }
        this.t1.a(max > 0, this.y1);
        bg4 bg4Var = this.s1;
        float f = max;
        if ((bg4Var.h ? bg4Var.g : bg4Var.f) != f) {
            if (this.y1) {
                bg4Var.a(f);
            } else {
                bg4Var.c(f);
            }
        }
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.y0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.J;
        if (u5Var != null) {
            psd psdVar = qsd.a;
            u5Var.setTag(R.id.theme_bind, null);
            this.J.setBackgroundColor(i);
        }
    }

    public void setActionModeOverrideColor(int i) {
        this.x = i;
    }

    public void setActionModeTopColor(int i) {
        View view = this.w;
        if (view != null) {
            qsd.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(lga lgaVar) {
        int i = ord.U6;
        int i2 = ord.m8;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = an.S1();
        o();
        aj2 aj2Var = new aj2(this, lgaVar, (byte) 18);
        lgaVar.P.add(aj2Var);
        if (this.E1) {
            aj2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = lgaVar.canScrollVertically(-1);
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
        if (drawable instanceof yf0) {
            yf0 yf0Var = (yf0) drawable;
            yf0Var.c(false, D() ? 1.0f : 0.0f);
            yf0Var.b(this.w0);
            yf0Var.a(this.v0);
        } else if (drawable instanceof jf7) {
            jf7 jf7Var = (jf7) drawable;
            jf7Var.k = this.y;
            jf7Var.j = this.v0;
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
            if (drawable instanceof jf7) {
                ((jf7) drawable).k = i;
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
        i5b[] i5bVarArr = this.n;
        int length = i5bVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            i5b i5bVar = i5bVarArr[i];
            if (i5bVar != null) {
                i5bVar.setGravity(z ? 17 : 19);
            }
            i++;
        }
        i5b i5bVar2 = this.r;
        if (i5bVar2 != null) {
            i5bVar2.setGravity(z ? 17 : 19);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(wb2 wb2Var) {
        this.W0 = wb2Var;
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

    public void setDrawBlurBackground(e6 e6Var) {
        this.P0 = true;
        this.O0 = e6Var;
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
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setEnabled(z);
        }
        u5 u5Var = this.J;
        if (u5Var != null) {
            u5Var.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        this.S = i;
        u5 u5Var = this.J;
        if (u5Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u5Var.getLayoutParams();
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
        eo0 eo0Var = this.a;
        if (eo0Var == null || eo0Var.c == i) {
            return;
        }
        eo0Var.setAlpha(i);
        invalidate();
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.M0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.Q = z;
    }

    @Override // qf7
    public void setMenuGlassFrostedProgress(float f) {
        cb5 cb5Var = this.b1;
        if (cb5Var != null) {
            cb5Var.l(f);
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
        u5 u5Var = this.J;
        if (u5Var != null) {
            u5Var.setPadding(0, z ? getStatusBarInset() : 0, 0, 0);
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
        i5b[] i5bVarArr = this.n;
        i5b i5bVar = i5bVarArr[0];
        if (i5bVar != null) {
            i5bVar.setRightDrawableOnClick(onClickListener);
        }
        i5b i5bVar2 = i5bVarArr[1];
        if (i5bVar2 != null) {
            i5bVar2.setRightDrawableOnClick(this.i0);
        }
    }

    public void setSearchAvatarImageView(vg0 vg0Var) {
        vg0 vg0Var2 = this.f;
        if (vg0Var2 != vg0Var) {
            if (vg0Var2 != null) {
                removeView(vg0Var2);
            }
            this.f = vg0Var;
            if (vg0Var != null) {
                addView(vg0Var);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setSearchCursorColor(i);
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

    public void setSearchFilter(eq4 eq4Var) {
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setFilter(eq4Var);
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
            u5 u5Var = this.J;
            if (u5Var != null) {
                u5Var.setPadding(0, this.M ? getStatusBarInset() : 0, 0, 0);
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
        qsd.q(this.r);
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
        i5b[] i5bVarArr = this.n;
        if (i5bVarArr[0] == null) {
            A(0);
        }
        this.z0 = i;
        qsd.q(i5bVarArr[0]);
        i5bVarArr[0].setTextColor(i);
        i5bVarArr[0].setEmojiColor(i);
        i5b i5bVar = i5bVarArr[1];
        if (i5bVar != null) {
            qsd.q(i5bVar);
            i5bVarArr[1].setTextColor(i);
            i5bVarArr[1].setEmojiColor(i);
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
        s6 s6Var;
        if (!this.r0 || (s6Var = this.I) == null) {
            return;
        }
        s6Var.h(z);
    }

    public final s6 u() {
        return v(null);
    }

    @Override // hrd
    public final void updateColors() {
        o();
        eo0 eo0Var = this.a;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        eo0 eo0Var2 = this.c;
        if (eo0Var2 != null) {
            eo0Var2.updateColors();
        }
        eo0 eo0Var3 = this.b;
        if (eo0Var3 != null) {
            eo0Var3.updateColors();
        }
        c6 c6Var = this.D1;
        if (c6Var != null) {
            c6Var.c();
        }
    }

    public final s6 v(String str) {
        boolean e = e(str);
        u5 u5Var = this.J;
        if (e) {
            return u5Var;
        }
        if (u5Var != null) {
            removeView(u5Var);
            this.J = null;
        }
        this.K = str;
        u5 u5Var2 = new u5(this, getContext(), this);
        this.J = u5Var2;
        u5Var2.setTranslationX(this.T0 ? -an.M(10.0f) : 0.0f);
        this.J.setGlassMode(this.T0);
        u5 u5Var3 = this.J;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.T0) {
            qsd.h(ord.q8, this.N0, this.J);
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
        i5b i5bVar = new i5b(getContext());
        this.s = i5bVar;
        i5bVar.setGravity(3);
        this.s.setVisibility(8);
        qsd.W(this.s, ord.v8, this.N0);
        addView(this.s, 0, tzg.e(-2, -2, 51));
    }

    public final void x() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(ord.d0(this.t0, 1, -1));
        this.e.setPadding(an.M(1.0f), 0, 0, 0);
        addView(this.e, tzg.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(qo6.M0(2131754874, null));
    }

    public final s6 y() {
        s6 s6Var = this.I;
        if (s6Var != null) {
            return s6Var;
        }
        s6 s6Var2 = new s6(getContext(), this);
        this.I = s6Var2;
        addView(s6Var2, 0, tzg.e(-2, -1, 5));
        return this.I;
    }

    public final void z() {
        if (this.r != null) {
            return;
        }
        i5b i5bVar = new i5b(getContext());
        this.r = i5bVar;
        i5bVar.setGravity(3);
        this.r.setVisibility(8);
        qsd.W(this.r, ord.v8, this.N0);
        addView(this.r, 0, tzg.e(-2, -2, 51));
    }

    @Override // qf7
    public View getMenuHostView() {
        return this;
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, ord.U6, ord.m8);
    }
}

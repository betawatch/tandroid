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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class a extends FrameLayout implements kc4, tie, s87 {
    public boolean A0;
    public boolean A1;
    public boolean B0;
    private Path B1;
    public boolean C0;
    public int C1;
    public boolean D0;
    public b6 D1;
    public CharSequence E0;
    public boolean E1;
    public boolean F0;
    public boolean F1;
    public boolean G0;
    public int G1;
    public boolean H;
    public boolean H0;
    public int H1;
    public r6 I;
    public boolean I0;
    public boolean I1;
    public t5 J;
    public a6 J0;
    public float J1;
    public String K;
    public boolean K0;
    public ValueAnimator K1;
    public boolean L;
    public boolean L0;
    public boolean M;
    public View.OnTouchListener M0;
    public boolean N;
    public final wie N0;
    public boolean O;
    public d6 O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public final Paint Q0;
    public boolean R;
    public final Rect R0;
    public int S;
    public final sm4 S0;
    public AnimatorSet T;
    public boolean T0;
    public View[] U;
    public boolean U0;
    public boolean V;
    public boolean V0;
    public yva W;
    public u92 W0;
    public boolean X0;
    public kn0 Y0;
    public nn0 Z0;
    public in0 a;
    public jo4 a0;
    public kn0 a1;
    public in0 b;
    public Paint.FontMetricsInt b0;
    public a75 b1;
    public in0 c;
    public boolean c0;
    public int c1;
    public final er5 d;
    public Rect d0;
    public vta d1;
    public ImageView e;
    public int e0;
    public r7 e1;
    public cg0 f;
    public boolean f0;
    public final RectF f1;
    public CharSequence g0;
    public boolean g1;
    public Drawable h;
    public an h0;
    public Runnable h1;
    public View.OnClickListener i0;
    public vm9 i1;
    public String j0;
    public AnimatorSet j1;
    public final Object[] k0;
    public int k1;
    public Runnable l0;
    public int l1;
    public boolean m0;
    public boolean m1;
    public final hua[] n;
    public Runnable n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public int p0;
    public float p1;
    public boolean q0;
    public final lc4 q1;
    public hua r;
    public boolean r0;
    public final fo0 r1;
    public hua s;
    public float s0;
    public final lc4 s1;
    public int t0;
    public final fo0 t1;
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
    public c6 y0;
    public boolean y1;
    public int z0;
    public boolean z1;

    public a(Context context, wie wieVar) {
        super(context);
        this.d = er5.a;
        this.n = new hua[2];
        this.M = true;
        this.O = true;
        this.Q = true;
        this.k0 = new Object[3];
        this.o0 = true;
        this.p0 = yv7.d4;
        this.z0 = 0;
        this.Q0 = new Paint();
        this.R0 = new Rect();
        this.S0 = new sm4(this);
        this.f1 = new RectF();
        this.n1 = -1;
        h63 h63Var = h63.h;
        this.q1 = new lc4(0, this, h63Var, 380L);
        this.r1 = new fo0(0, this, h63Var, 380L, false);
        this.s1 = new lc4(0, this, h63Var, 320L);
        this.t1 = new fo0(0, this, h63Var, 320L, false);
        this.A1 = true;
        this.C1 = yv7.d4;
        this.I1 = true;
        this.J1 = 1.0f;
        this.N0 = wieVar;
        setOnClickListener(new r5(this, (byte) 0));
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
        if (nm.S1()) {
            return nm.M(58.0f);
        }
        Point point = nm.q;
        return point.x > point.y ? nm.M(48.0f) : nm.M(56.0f);
    }

    public final void A(int i) {
        hua[] huaVarArr = this.n;
        if (huaVarArr[i] != null) {
            return;
        }
        hua huaVar = new hua(getContext());
        huaVarArr[i] = huaVar;
        huaVar.setGravity(this.L0 ? 17 : 19);
        int i2 = this.z0;
        if (i2 != 0) {
            huaVarArr[i].setTextColor(i2);
        } else {
            cke.W(huaVarArr[i], aje.u8, this.N0);
        }
        hua huaVar2 = huaVarArr[i];
        huaVar2.setEmojiColor(huaVar2.getTextColor());
        huaVarArr[i].setTypeface(nm.o());
        huaVarArr[i].setDrawablePadding(nm.M(4.0f));
        huaVarArr[i].setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        huaVarArr[i].setRightDrawableTopPadding(-nm.M(1.0f));
        if (this.K0) {
            this.J0.addView(huaVarArr[i], 0, nqh.e(-2, -2, 51));
        } else {
            addView(huaVarArr[i], 0, nqh.e(-2, -2, 51));
        }
    }

    public void C() {
        t5 t5Var = this.J;
        if (t5Var == null || !this.N) {
            return;
        }
        int childCount = t5Var.getChildCount();
        byte b = 0;
        for (int i = 0; i < childCount; i++) {
            View childAt = t5Var.getChildAt(i);
            if (childAt instanceof r7) {
                ((r7) childAt).p();
            }
        }
        this.N = false;
        s();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(this.J, (Property<t5, Float>) property, 0.0f));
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
        hua[] huaVarArr = this.n;
        if (!z) {
            hua huaVar = huaVarArr[0];
            if (huaVar != null) {
                arrayList.add(ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property, 1.0f));
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<hua, Float>) property, 1.0f));
            }
        }
        r6 r6Var = this.I;
        if (r6Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(r6Var, (Property<r6, Float>) property, 1.0f));
        }
        int i3 = this.y;
        if (i3 == 0 || this.T0) {
            yv7.e().k(yv7.A4, new Object[0]);
        } else if (ro2.h(i3) < 0.699999988079071d) {
            nm.p3((Activity) getContext(), false);
        } else {
            nm.p3((Activity) getContext(), true);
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
            ofFloat.addUpdateListener(new q5(this, b));
            this.T.playTogether(ofFloat);
        }
        this.T.setDuration(200L);
        this.T.addListener(new v5(this, b));
        this.T.start();
        if (!this.r0) {
            hua huaVar2 = huaVarArr[0];
            if (huaVar2 != null) {
                huaVar2.setVisibility(0);
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                this.r.setVisibility(0);
            }
        }
        r6 r6Var2 = this.I;
        if (r6Var2 != null) {
            r6Var2.setVisibility(0);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof ff0) {
                ((ff0) drawable).c(true, 0.0f);
            }
            this.e.setBackgroundDrawable(aje.d0(this.t0, 1, -1));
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

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        invalidate();
    }

    public void H(boolean z) {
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
            hua huaVar = this.n[0];
            if (huaVar != null) {
                arrayList.add(huaVar);
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(this.r);
                this.r.setVisibility(z ? 4 : 0);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s0, z ? 1.0f : 0.0f);
        ofFloat.addUpdateListener(new q5(this, (byte) 2));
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
        cg0 cg0Var = this.f;
        if (cg0Var != null) {
            cg0Var.setVisibility(0);
            this.j1.playTogether(ObjectAnimator.ofFloat(this.f, (Property<cg0, Float>) property, z ? 1.0f : 0.0f));
        }
        this.D0 = true;
        requestLayout();
        this.j1.addListener(new w5(this, arrayList, z, F));
        this.j1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof l87) {
                l87 l87Var = (l87) drawable;
                l87Var.h = true;
                l87Var.a(true, z ? 1.0f : 0.0f);
            }
        }
    }

    public final void I() {
        r6 r6Var = this.I;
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

    public void J(String str) {
        r6 r6Var = this.I;
        if (r6Var != null) {
            boolean z = this.r0;
            boolean z2 = !z;
            int childCount = r6Var.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = r6Var.getChildAt(i);
                if (childAt instanceof r7) {
                    r7 r7Var = (r7) childAt;
                    if (r7Var.v()) {
                        if (!z) {
                            r6Var.b.H(r7Var.T(z2));
                        }
                        r7Var.P("", false);
                        r7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void K(RecyclerView recyclerView, int i, int i2) {
        this.G1 = i;
        this.H1 = i2;
        this.F1 = nm.S1();
        og2 og2Var = new og2(this, recyclerView, (byte) 19);
        recyclerView.l(new x(og2Var, (byte) 1));
        if (this.E1) {
            og2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = recyclerView.canScrollVertically(-1);
        this.I1 = !canScrollVertically;
        this.J1 = !canScrollVertically ? 1.0f : 0.0f;
        o();
    }

    public final void L(int i, boolean z) {
        ImageView imageView;
        if (z) {
            this.u0 = i;
            if (this.N && (imageView = this.e) != null) {
                imageView.setBackgroundDrawable(aje.d0(i, 1, -1));
            }
            t5 t5Var = this.J;
            if (t5Var != null) {
                t5Var.r();
                return;
            }
            return;
        }
        this.t0 = i;
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(aje.d0(i, 1, -1));
        }
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.r();
        }
    }

    public void M(int i, boolean z) {
        if (z) {
            this.w0 = i;
            t5 t5Var = this.J;
            if (t5Var != null) {
                t5Var.s();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ff0) {
                    ((ff0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.v0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof ff0) {
                    ((ff0) drawable2).a(i);
                } else if (drawable2 instanceof l87) {
                    ((l87) drawable2).j = i;
                } else if ((drawable2 instanceof BitmapDrawable) || (drawable2 instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
            r6 r6Var = this.I;
            if (r6Var != null) {
                r6Var.s();
            }
        }
        ImageView imageView3 = this.e;
        if (imageView3 == null || !this.g1) {
            return;
        }
        imageView3.setColorFilter(new PorterDuffColorFilter(this.v0, PorterDuff.Mode.SRC_IN));
    }

    public final void N(int i, boolean z) {
        int i2 = 0;
        if (z) {
            t5 t5Var = this.J;
            if (t5Var != null) {
                int childCount = t5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = t5Var.getChildAt(i2);
                    if (childAt instanceof r7) {
                        ((r7) childAt).I(i);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        r6 r6Var = this.I;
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

    public final void O(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (z2) {
            t5 t5Var = this.J;
            if (t5Var != null) {
                int childCount = t5Var.getChildCount();
                while (i2 < childCount) {
                    View childAt = t5Var.getChildAt(i2);
                    if (childAt instanceof r7) {
                        ((r7) childAt).O(i, z);
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        r6 r6Var = this.I;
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

    public final void P(int i, boolean z) {
        if (z) {
            t5 t5Var = this.J;
            if (t5Var != null) {
                t5Var.setPopupItemsSelectorColor(i);
                return;
            }
            return;
        }
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.setPopupItemsSelectorColor(i);
        }
    }

    public final void Q(int i, boolean z) {
        r6 r6Var = this.I;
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

    public final void R(CharSequence charSequence, an anVar) {
        hua[] huaVarArr = this.n;
        if (charSequence != null && huaVarArr[0] == null) {
            A(0);
        }
        hua huaVar = huaVarArr[0];
        if (huaVar != null) {
            huaVar.setVisibility((charSequence == null || this.r0) ? 4 : 0);
            hua huaVar2 = huaVarArr[0];
            this.g0 = charSequence;
            huaVar2.k(charSequence);
            if (this.G0) {
                an anVar2 = this.h0;
                if (vs8.B(anVar2)) {
                    anVar2.l(null);
                }
            }
            hua huaVar3 = huaVarArr[0];
            this.h0 = anVar;
            huaVar3.i(anVar);
            if (this.G0) {
                an anVar3 = this.h0;
                if (vs8.B(anVar3)) {
                    anVar3.l(huaVarArr[0]);
                }
            }
            huaVarArr[0].setRightDrawableOnClick(this.i0);
        }
        this.C0 = false;
    }

    public final void S(CharSequence charSequence, boolean z, long j, h63 h63Var) {
        hua[] huaVarArr = this.n;
        byte b = 0;
        if (huaVarArr[0] == null || charSequence == null) {
            setTitle(charSequence);
            return;
        }
        boolean z2 = this.A0 && !TextUtils.isEmpty(this.E0);
        if (z2) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.setAlpha(0.0f);
            }
            vs8.t(this.r.animate(), z ? 0.0f : 1.0f, 220L);
        }
        hua huaVar = huaVarArr[1];
        if (huaVar != null) {
            if (huaVar.getParent() != null) {
                ((ViewGroup) huaVarArr[1].getParent()).removeView(huaVarArr[1]);
            }
            huaVarArr[1] = null;
        }
        huaVarArr[1] = huaVarArr[0];
        huaVarArr[0] = null;
        setTitle(charSequence);
        this.C0 = z;
        huaVarArr[0].setAlpha(0.0f);
        if (!z2) {
            hua huaVar2 = huaVarArr[0];
            int M = nm.M(20.0f);
            if (!z) {
                M = -M;
            }
            huaVar2.setTranslationY(M);
        }
        ViewPropertyAnimator duration = huaVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
        if (h63Var != null) {
            duration.setInterpolator(h63Var);
        }
        duration.start();
        this.B0 = true;
        ViewPropertyAnimator alpha = huaVarArr[1].animate().alpha(0.0f);
        if (!z2) {
            int M2 = nm.M(20.0f);
            if (z) {
                M2 = -M2;
            }
            alpha.translationY(M2);
        }
        if (h63Var != null) {
            alpha.setInterpolator(h63Var);
        }
        alpha.setDuration(j).setListener(new x5(this, z2, z, b)).start();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(String str, int i, Runnable runnable) {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        a39 a39Var;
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
        an anVar = null;
        if (this.D1 != null) {
            this.D1.a(i == 2131751728 ? nm.J2(ki6.M0(2131743560, null), true, nm.M(2.6666667f), nm.M(2.0f)) : null, true);
        }
        if (str != null) {
            charSequence = ki6.M0(i, str);
        } else {
            CharSequence charSequence3 = this.g0;
            anVar = this.h0;
            charSequence = charSequence3;
        }
        sm4 sm4Var = this.S0;
        if (str == null || (indexOf = TextUtils.indexOf(charSequence, "...")) < 0) {
            z = false;
            charSequence2 = charSequence;
        } else {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            sm4Var.S(valueOf, indexOf);
            z = true;
            charSequence2 = valueOf;
        }
        this.m0 = str != null;
        hua[] huaVarArr = this.n;
        if ((charSequence2 == null || huaVarArr[0] != 0) && getMeasuredWidth() != 0 && ((a39Var = huaVarArr[0]) == 0 || a39Var.getVisibility() == 0)) {
            a39 a39Var2 = huaVarArr[0];
            if (a39Var2 != 0) {
                a39Var2.animate().cancel();
                a39 a39Var3 = huaVarArr[1];
                if (a39Var3 != 0) {
                    a39Var3.animate().cancel();
                }
                if (huaVarArr[1] == 0) {
                    A(1);
                }
                huaVarArr[1].k(charSequence2);
                huaVarArr[1].setDrawablePadding(nm.M(4.0f));
                huaVarArr[1].i(anVar);
                huaVarArr[1].setRightDrawableOnClick(this.i0);
                if (vs8.B(anVar)) {
                    anVar.l(huaVarArr[1]);
                }
                if (z) {
                    sm4Var.c(huaVarArr[1]);
                }
                this.m1 = true;
                float alpha = huaVarArr[0].getAlpha();
                a39 a39Var4 = huaVarArr[1];
                huaVarArr[1] = huaVarArr[0];
                huaVarArr[0] = a39Var4;
                a39Var4.setAlpha(0.0f);
                huaVarArr[0].setTranslationY(-nm.M(20.0f));
                huaVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                ViewPropertyAnimator alpha2 = huaVarArr[1].animate().alpha(0.0f);
                if (this.r == null) {
                    alpha2.translationY(nm.M(20.0f));
                } else {
                    alpha2.scaleY(0.7f).scaleX(0.7f);
                }
                requestLayout();
                this.D0 = true;
                alpha2.setDuration(220L).setListener(new v5(this, b)).start();
            }
        } else {
            A(0);
            if (this.V) {
                huaVarArr[0].invalidate();
                invalidate();
            }
            huaVarArr[0].k(charSequence2);
            huaVarArr[0].setDrawablePadding(nm.M(4.0f));
            huaVarArr[0].i(anVar);
            huaVarArr[0].setRightDrawableOnClick(this.i0);
            if (vs8.B(anVar)) {
                anVar.l(huaVarArr[0]);
            }
            if (z) {
                sm4Var.c(huaVarArr[0]);
            } else {
                sm4Var.J(huaVarArr[0]);
            }
        }
        if (runnable == null) {
            runnable = this.l0;
        }
        this.n0 = runnable;
    }

    public final void U(kn0 kn0Var, nn0 nn0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.T0 = true;
        this.V0 = z;
        this.Y0 = kn0Var;
        this.Z0 = nn0Var;
        in0 c = kn0Var.c(this, null, false);
        c.q(nn0Var);
        c.r(nm.M(6.0f));
        this.a = c;
        if (z) {
            c.t(nm.M(18.33f), nm.M(23.0f), nm.M(23.0f), nm.M(18.33f));
        } else {
            c.s(nm.M(23.0f));
        }
        in0 c2 = kn0Var.c(this, null, false);
        c2.q(nn0Var);
        vs8.s(c2, nm.M(23.0f), 6.0f);
        this.b = c2;
        in0 c3 = kn0Var.c(this, null, false);
        c3.q(nn0Var);
        vs8.s(c3, nm.M(23.0f), 6.0f);
        this.c = c3;
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.setTranslationX(-nm.M(10.0f));
            this.I.setGlassMode(true);
        }
        t5 t5Var = this.J;
        if (t5Var != null) {
            t5Var.setTranslationX(-nm.M(10.0f));
            this.J.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(nm.M(2.0f));
        }
    }

    public boolean V(View view) {
        if (this.P) {
            hua[] huaVarArr = this.n;
            if (view == huaVarArr[0] || view == huaVarArr[1] || view == this.r || view == this.I || view == this.e || view == this.s || view == this.J0) {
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
        arrayList.add(ObjectAnimator.ofFloat(this.J, (Property<t5, Float>) property, 0.0f, 1.0f));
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
                hua huaVar = this.n[0];
                if (huaVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property, 0.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<hua, Float>) property, 0.0f));
                }
            }
            r6 r6Var = this.I;
            if (r6Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(r6Var, (Property<r6, Float>) property, 0.0f));
            }
        }
        int i = this.x;
        if (i == 0) {
            i = this.y;
        }
        if (i == 0 || this.T0) {
            yv7.e().k(yv7.A4, new Object[0]);
        } else if (ro2.h(i) < 0.699999988079071d) {
            nm.p3((Activity) getContext(), false);
        } else {
            nm.p3((Activity) getContext(), true);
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
            ofFloat.addUpdateListener(new q5(this, b));
            this.T.playTogether(ofFloat);
        }
        this.T.setDuration(200L);
        this.T.addListener(new u5(this, zArr, b2));
        this.T.start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof ff0) {
                ((ff0) drawable).c(true, 1.0f);
            }
            this.e.setBackgroundDrawable(aje.d0(this.u0, 1, -1));
        }
    }

    public final void X() {
        boolean z = this.G0 && this.H0;
        if (this.I0 != z) {
            this.I0 = z;
            sm4 sm4Var = this.S0;
            if (!z) {
                sm4Var.b = false;
                ((AnimatorSet) sm4Var.e).cancel();
                return;
            }
            sm4Var.b = true;
            AnimatorSet animatorSet = (AnimatorSet) sm4Var.e;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // s87
    public final boolean a() {
        return false;
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.H1));
        hashSet.add(Integer.valueOf(this.G1));
    }

    @Override // s87
    public final void b(vta vtaVar, r7 r7Var) {
        this.d1 = vtaVar;
        this.e1 = r7Var;
        invalidate();
    }

    @Override // s87
    public final boolean c(r7 r7Var, RectF rectF) {
        int M = nm.M(6.0f);
        if (r7Var.getParent() == this.I && this.c != null && !this.z1 && !this.U0 && this.p1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f = M;
            rectF.inset(f, f);
            return true;
        }
        float M2 = nm.M(46.0f) / 2.0f;
        View view = (View) r7Var.getParent();
        float width = (r7Var.getWidth() / 2.0f) + r7Var.getX() + (view != null ? view.getX() : 0.0f);
        float height = ((getHeight() - this.S) - ((getCurrentActionBarHeight() + r0) / 2.0f)) + M2;
        rectF.set(width - M2, height - M2, width + M2, height + M2);
        return false;
    }

    @Override // s87
    public final boolean d() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i;
        r7 r7Var;
        hua[] huaVarArr;
        hua huaVar;
        int M = nm.M(6.0f);
        int M2 = nm.M(46.0f);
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
        in0 in0Var = this.a;
        fo0 fo0Var = this.t1;
        if (in0Var == null || this.U0 || !this.A1) {
            i = 0;
        } else if (this.L0 && (huaVar = (huaVarArr = this.n)[0]) != null && huaVar.getVisibility() == 0) {
            i = 0;
            int M3 = nm.M(48.0f) + ((int) Math.ceil(huaVarArr[0].getTextWidth())) + i3;
            int round = Math.round(huaVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
            this.a.setBounds(round, height, M3 + round, i4);
            if (!this.X0) {
                this.a.draw(canvas);
            }
        } else {
            i = 0;
            int i5 = ((this.w1 || this.x1) ? i2 > 0 ? M : 0 : (int) (M * fo0Var.e)) + i2;
            int i6 = M + M2;
            int max = Math.max(i5, i6);
            u92 u92Var = this.W0;
            fo0 fo0Var2 = this.r1;
            int Y1 = nm.Y1(u92Var == null ? 0.0f : 1.0f - fo0Var2.e, i5, max);
            int Y12 = nm.Y1(this.W0 != null ? 1.0f - fo0Var2.e : 0.0f, z ? i6 : 0, i6);
            int width = getWidth() - Y1;
            int i7 = width - Y12;
            if (this.W0 != null) {
                int Y13 = nm.Y1(Math.max(this.p1, actionModeFactor), Math.min(i7, ((int) this.q1.f) + i3), i7);
                Y12 = ((width + Y12) - Y13) / 2;
                width = Y12 + Y13;
                float M4 = nm.M(3.0f) + ((Y12 - ((ViewGroup.MarginLayoutParams) this.W0.getLayoutParams()).leftMargin) - this.W0.getLeftPadding()) + M;
                this.W0.setTranslationX(M4);
                this.W0.setPivotX((r4.getMeasuredWidth() / 2.0f) - M4);
            }
            this.a.setBounds(Y12, height, width, i4);
            if (!this.X0) {
                this.a.draw(canvas);
            }
        }
        in0 in0Var2 = this.b;
        if (in0Var2 != null && z) {
            in0Var2.setBounds(i, height, M2 + i3, i4);
            this.b.draw(canvas);
        }
        if (this.c != null && i2 > 0 && !this.U0 && !this.z1 && ((r7Var = this.e1) == null || r7Var.getParent() != this.I || !c(this.e1, this.f1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
            this.c.setAlpha(this.w1 ? yv7.d4 : (int) (fo0Var.e * 255.0f));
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
            this.O0.l(canvas, getY(), rect, paint);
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
            in0 in0Var = this.a;
            boolean z = in0Var != null && in0Var.getBounds().contains(x, y);
            if (B != null && B != this.W0) {
                in0 in0Var2 = this.b;
                boolean z2 = z | (in0Var2 != null && in0Var2.getBounds().contains(x, y));
                in0 in0Var3 = this.c;
                z = z2 | (in0Var3 != null && in0Var3.getBounds().contains(x, y));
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
        io4 io4Var;
        r7 r7Var;
        e eVar = this.x0;
        if (eVar != null && eVar.getParentLayout() != null) {
            this.x0.getParentLayout().getClass();
        }
        boolean z3 = true;
        if (this.F0 && view == this.e) {
            return true;
        }
        if (view == this.I && (r7Var = this.e1) != null && r7Var != null && r7Var.getParent() == this.I && c(this.e1, this.f1)) {
            return true;
        }
        boolean V = V(view);
        if (V) {
            canvas.save();
            canvas.clipRect(0.0f, (-getTranslationY()) + (this.M ? getStatusBarInset() : 0), getMeasuredWidth(), getMeasuredHeight());
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.V && !this.m0 && !ki6.a0) {
            hua[] huaVarArr = this.n;
            if ((view == huaVarArr[0] || view == huaVarArr[1] || (view == this.J0 && this.K0)) && (z0 = aje.z0()) != null) {
                hua huaVar = view == this.J0 ? huaVarArr[0] : (hua) view;
                if (huaVar != null && huaVar.getVisibility() == 0 && (huaVar.getText() instanceof String)) {
                    TextPaint textPaint = huaVar.getTextPaint();
                    textPaint.getFontMetricsInt(this.b0);
                    textPaint.getTextBounds((String) huaVar.getText(), 0, 1, this.d0);
                    int width = ((this.d0.width() - (z0.getIntrinsicWidth() + aje.B1)) / 2) + huaVar.getTextStartX() + aje.B1;
                    f = 255.0f;
                    f2 = 1.0f;
                    int textStartY = huaVar.getTextStartY() + aje.C1 + ((int) Math.ceil((huaVar.getTextHeight() - this.d0.height()) / 2.0f)) + ((int) ((1.0f - this.J0.getScaleY()) * nm.M(8.0f)));
                    z0.setBounds(width, textStartY - z0.getIntrinsicHeight(), z0.getIntrinsicWidth() + width, textStartY);
                    z0.setAlpha((int) (huaVar.getAlpha() * this.J0.getAlpha() * 255.0f));
                    z0.draw(canvas);
                    if (this.m1) {
                        view.invalidate();
                        invalidate();
                    }
                } else {
                    f = 255.0f;
                    f2 = 1.0f;
                }
                if (aje.E1) {
                    if (this.W == null) {
                        this.W = new yva(0);
                    }
                } else if (!this.c0 && this.W != null) {
                    this.W = null;
                }
                yva yvaVar = this.W;
                if (yvaVar != null) {
                    yvaVar.b(canvas, this);
                } else {
                    jo4 jo4Var = this.a0;
                    if (jo4Var != null) {
                        ArrayList arrayList = (ArrayList) jo4Var.d;
                        ArrayList arrayList2 = (ArrayList) jo4Var.c;
                        if (canvas != null) {
                            int size = arrayList2.size();
                            for (int i = 0; i < size; i++) {
                                io4 io4Var2 = (io4) arrayList2.get(i);
                                Paint paint = (Paint) io4Var2.k.b;
                                paint.setColor(io4Var2.j);
                                paint.setStrokeWidth(nm.M(1.5f) * io4Var2.i);
                                paint.setAlpha((int) (io4Var2.f * f));
                                canvas.drawPoint(io4Var2.a, io4Var2.b, paint);
                            }
                            SecureRandom secureRandom = Utilities.b;
                            if (secureRandom.nextBoolean() && arrayList2.size() + 8 < 150) {
                                int i2 = nm.m;
                                float nextFloat = secureRandom.nextFloat() * getMeasuredWidth();
                                float f3 = 20.0f;
                                float nextFloat2 = (secureRandom.nextFloat() * ss6.A(20.0f, getMeasuredHeight(), i2)) + i2;
                                int nextInt = secureRandom.nextInt(4);
                                int i3 = nextInt != 0 ? nextInt != 1 ? nextInt != 2 ? nextInt != 3 ? -5752 : -15088582 : -207021 : -843755 : -13357350;
                                int i4 = 0;
                                while (i4 < 8) {
                                    SecureRandom secureRandom2 = Utilities.b;
                                    float f4 = f3;
                                    boolean z4 = drawChild;
                                    double nextInt2 = (secureRandom2.nextInt(yv7.s4) - 225) * 0.017453292519943295d;
                                    boolean z5 = z3;
                                    int i5 = i3;
                                    float cos = (float) Math.cos(nextInt2);
                                    float sin = (float) Math.sin(nextInt2);
                                    if (arrayList.isEmpty()) {
                                        io4Var = new io4(jo4Var);
                                    } else {
                                        io4Var = (io4) arrayList.get(0);
                                        arrayList.remove(0);
                                    }
                                    io4Var.a = nextFloat;
                                    io4Var.b = nextFloat2;
                                    io4Var.c = cos * 1.5f;
                                    io4Var.d = sin;
                                    i3 = i5;
                                    io4Var.j = i3;
                                    float f5 = f2;
                                    io4Var.f = f5;
                                    io4Var.h = 0.0f;
                                    io4Var.i = Math.max(f5, secureRandom2.nextFloat() * 1.5f);
                                    io4Var.g = secureRandom2.nextInt(1000) + 1000;
                                    io4Var.e = (secureRandom2.nextFloat() * 4.0f) + f4;
                                    arrayList2.add(io4Var);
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
                            long min = Math.min(17L, currentTimeMillis - jo4Var.a);
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                io4 io4Var3 = (io4) arrayList2.get(i6);
                                float f6 = io4Var3.h;
                                float f7 = io4Var3.g;
                                if (f6 >= f7) {
                                    if (arrayList.size() < 40) {
                                        arrayList.add(io4Var3);
                                    }
                                    arrayList2.remove(i6);
                                    i6--;
                                    size2--;
                                    z2 = z6;
                                } else {
                                    z2 = z6;
                                    io4Var3.f = 1.0f - nm.F.getInterpolation(f6 / f7);
                                    float f8 = io4Var3.a;
                                    float f9 = io4Var3.c;
                                    float f10 = io4Var3.e;
                                    float f11 = min;
                                    io4Var3.a = ss6.d(f9 * f10, f11, 500.0f, f8);
                                    float f12 = io4Var3.b;
                                    float f13 = io4Var3.d;
                                    io4Var3.b = (((f10 * f13) * f11) / 500.0f) + f12;
                                    io4Var3.d = (f11 / 100.0f) + f13;
                                    io4Var3.h += f11;
                                }
                                i6++;
                                z6 = z2;
                            }
                            jo4Var.a = currentTimeMillis;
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

    @Override // s87
    public final boolean f() {
        return true;
    }

    @Override // s87
    public final boolean g(r7 r7Var) {
        return false;
    }

    public c6 getActionBarMenuOnItemClick() {
        return this.y0;
    }

    public r6 getActionMode() {
        return this.J;
    }

    public float getActionModeFactor() {
        t5 t5Var = this.J;
        if (t5Var != null) {
            return t5Var.getAlpha();
        }
        return 0.0f;
    }

    public FrameLayout getAdditionalSubTitleOverlayContainer() {
        return this.D1;
    }

    public hua getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public er5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override // s87
    public int getButtonsGlassBackgroundColor() {
        nn0 nn0Var = this.Z0;
        if (nn0Var != null) {
            return nn0Var.a(nn0Var.e);
        }
        return 0;
    }

    @Override // s87
    public an0 getButtonsGlassColorProvider() {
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

    @Override // s87
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // s87
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // s87
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // s87
    public an0 getMenuGlassColorProvider() {
        return this.Z0;
    }

    @Override // s87
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // s87
    public View getMenuLiftedView() {
        return null;
    }

    @Override // s87
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override // s87
    public wie getMenuResourcesProvider() {
        return this.N0;
    }

    @Override // s87
    public int getMenuRise() {
        return this.c1;
    }

    @Override // s87
    public int getMenuShiftX() {
        return 0;
    }

    @Override // s87
    public int getMenuShiftY() {
        return 0;
    }

    @Override // s87
    public View getMenuView() {
        return this.I;
    }

    public boolean getOccupyStatusBar() {
        return this.M;
    }

    @Override // s87
    public vta getOpenMenuOverlay() {
        return this.d1;
    }

    public cg0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.p0;
    }

    public int getStatusBarInset() {
        int i = this.n1;
        return i >= 0 ? i : nm.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r == null || (charSequence = this.E0) == null) {
            return null;
        }
        return charSequence.toString();
    }

    public int getSubtitleColorInternal() {
        hua huaVar = this.r;
        if (huaVar != null) {
            return huaVar.getTextColor();
        }
        return 0;
    }

    public hua getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        hua huaVar = this.n[0];
        if (huaVar == null) {
            return null;
        }
        return huaVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.z0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        hua huaVar = this.n[0];
        if (huaVar != null) {
            return huaVar.getPaint().getFontMetricsInt();
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(nm.M((nm.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        return textPaint.getFontMetricsInt();
    }

    public hua getTitleTextView() {
        return this.n[0];
    }

    public hua getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.J0;
    }

    @Override // s87
    public final boolean h() {
        return true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // s87
    public final boolean i() {
        return false;
    }

    @Override // s87
    public final /* synthetic */ float j(RectF rectF) {
        ss6.a(this, rectF);
        return 0.0f;
    }

    @Override // s87
    public final boolean k() {
        return false;
    }

    @Override // s87
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override // s87
    public final in0 m(vta vtaVar) {
        kn0 kn0Var = this.a1;
        if (kn0Var == null) {
            kn0Var = this.Y0;
        }
        if (kn0Var == null) {
            return null;
        }
        in0 c = kn0Var.c(vtaVar, null, false);
        c.q(this.Z0);
        vs8.s(c, nm.M(23.0f), 6.0f);
        return c;
    }

    @Override // s87
    public final boolean n() {
        return false;
    }

    public final void o() {
        if (this.E1) {
            float f = this.F1 ? 1.0f : this.J1;
            int i = this.H1;
            wie wieVar = this.N0;
            int u0 = i == -1 ? 0 : aje.u0(i, wieVar);
            int i2 = this.G1;
            int u02 = i2 == -1 ? 0 : aje.u0(i2, wieVar);
            if (u02 == 0) {
                u02 = ro2.p(u0, 0);
            }
            if (u0 == 0) {
                u0 = ro2.p(u02, 0);
            }
            setBackgroundColor(ro2.f(f, u0, u02));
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
                yv7.e().k(yv7.A4, new Object[0]);
            } else if (ro2.h(i) < 0.699999988079071d) {
                nm.p3((Activity) getContext(), false);
            } else {
                nm.p3((Activity) getContext(), true);
            }
        }
        an anVar = this.h0;
        if (vs8.B(anVar)) {
            anVar.l(this.n[0]);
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
                yv7.e().k(yv7.A4, new Object[0]);
            } else if (ro2.h(i) < 0.699999988079071d) {
                nm.p3((Activity) getContext(), false);
            } else {
                nm.p3((Activity) getContext(), true);
            }
        }
        an anVar = this.h0;
        if (vs8.B(anVar)) {
            anVar.l(null);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.V && !this.m0 && !ki6.a0 && motionEvent.getAction() == 0 && (z0 = aje.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.c0 = true;
            yva yvaVar = this.W;
            hua[] huaVarArr = this.n;
            if (yvaVar == null) {
                this.a0 = null;
                this.W = new yva(0);
                huaVarArr[0].invalidate();
                invalidate();
            } else {
                this.W = null;
                jo4 jo4Var = new jo4();
                jo4Var.c = new ArrayList();
                jo4Var.d = new ArrayList();
                Paint paint = new Paint(1);
                jo4Var.b = paint;
                paint.setStrokeWidth(nm.M(1.5f));
                paint.setColor(aje.v0(null, aje.u8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) jo4Var.d).add(new io4(jo4Var));
                }
                this.a0 = jo4Var;
                huaVarArr[0].invalidate();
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
        hua[] huaVarArr;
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
            M = nm.M(this.T0 ? 24.0f : nm.S1() ? 26.0f : 18.0f);
        } else {
            ImageView imageView2 = this.e;
            imageView2.layout(0, statusBarInset, imageView2.getMeasuredWidth(), this.e.getMeasuredHeight() + statusBarInset);
            M = nm.M(this.T0 ? 76.0f : nm.S1() ? 80.0f : 72.0f);
        }
        int i10 = M + this.k1;
        r6 r6Var = this.I;
        if (r6Var != null && r6Var.getVisibility() != 8) {
            int M2 = this.I.o() ? nm.M(this.q0 ? 0.0f : nm.S1() ? 74.0f : 66.0f) : getMeasuredWidth() - this.I.getMeasuredWidth();
            r6 r6Var2 = this.I;
            r6Var2.layout(M2, statusBarInset, r6Var2.getMeasuredWidth() + M2, this.I.getMeasuredHeight() + statusBarInset);
        }
        int i11 = 0;
        while (true) {
            huaVarArr = this.n;
            if (i11 >= 2) {
                break;
            }
            hua huaVar = huaVarArr[i11];
            if (huaVar != null && huaVar.getVisibility() != 8) {
                if (this.C0) {
                    hua huaVar2 = this.r;
                    currentActionBarHeight = (huaVar2 != null || huaVar2.getVisibility() == 8) ? (getCurrentActionBarHeight() - huaVarArr[i11].getTextHeight()) / 2 : nm.M((nm.S1() || getResources().getConfiguration().orientation != 2) ? 3.0f : 2.0f) + nm.M(2.0f) + (((getCurrentActionBarHeight() / 2) - huaVarArr[i11].getTextHeight()) / 2);
                } else {
                    hua huaVar22 = this.r;
                    if (huaVar22 != null) {
                    }
                }
                int measuredWidth2 = this.L0 ? (getMeasuredWidth() - huaVarArr[i11].getMeasuredWidth()) / 2 : i10;
                hua huaVar3 = huaVarArr[i11];
                int i12 = currentActionBarHeight + statusBarInset;
                huaVar3.layout(measuredWidth2, i12 - huaVar3.getPaddingTop(), huaVarArr[i11].getMeasuredWidth() + measuredWidth2, huaVarArr[i11].getPaddingBottom() + ((huaVarArr[i11].getTextHeight() + i12) - huaVarArr[i11].getPaddingTop()));
            }
            i11++;
        }
        if (this.D1 != null) {
            int currentActionBarHeight2 = ((((getCurrentActionBarHeight() / 2) - this.D1.getMeasuredHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - nm.M(2.0f);
            b6 b6Var = this.D1;
            int i13 = currentActionBarHeight2 + statusBarInset;
            b6Var.layout(i10, i13, b6Var.getMeasuredWidth() + i10, this.D1.getMeasuredHeight() + i13);
        }
        hua huaVar4 = this.r;
        if (huaVar4 != null && huaVar4.getVisibility() != 8) {
            int currentActionBarHeight3 = ((((getCurrentActionBarHeight() / 2) - this.r.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - nm.M(2.0f);
            int measuredWidth3 = this.L0 ? (getMeasuredWidth() - this.r.getMeasuredWidth()) / 2 : i10;
            hua huaVar5 = this.r;
            int i14 = currentActionBarHeight3 + statusBarInset;
            huaVar5.layout(measuredWidth3, i14, huaVar5.getMeasuredWidth() + measuredWidth3, this.r.getTextHeight() + i14);
        }
        hua huaVar6 = this.s;
        if (huaVar6 != null && huaVar6.getVisibility() != 8) {
            int currentActionBarHeight4 = (((getCurrentActionBarHeight() / 2) - this.s.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2);
            if (!nm.S1()) {
                int i15 = getResources().getConfiguration().orientation;
            }
            int M3 = currentActionBarHeight4 - nm.M(1.0f);
            hua huaVar7 = this.s;
            int i16 = M3 + statusBarInset;
            huaVar7.layout(i10, i16, huaVar7.getMeasuredWidth() + i10, this.s.getTextHeight() + i16);
        }
        cg0 cg0Var = this.f;
        if (cg0Var != null) {
            cg0Var.layout(nm.M(64.0f), ((getCurrentActionBarHeight() - this.f.getMeasuredHeight()) / 2) + statusBarInset, this.f.getMeasuredWidth() + nm.M(64.0f), ((this.f.getMeasuredHeight() + getCurrentActionBarHeight()) / 2) + statusBarInset);
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && childAt != huaVarArr[0] && childAt != huaVarArr[1] && childAt != this.D1 && childAt != this.r && childAt != this.I && childAt != this.e && childAt != this.s && childAt != this.f) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth4 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i18 = layoutParams.gravity;
                if (i18 == -1) {
                    i18 = 51;
                }
                int i19 = i18 & yv7.w1;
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
        hua[] huaVarArr;
        hua huaVar;
        int i3;
        hua huaVar2;
        hua huaVar3;
        hua huaVar4;
        b6 b6Var;
        hua huaVar5;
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
        t5 t5Var = aVar.J;
        if (t5Var != null) {
            t5Var.setPadding(0, aVar.M ? aVar.getStatusBarInset() : 0, 0, 0);
        }
        aVar.L = false;
        aVar.setMeasuredDimension(size, currentActionBarHeight + (aVar.M ? aVar.getStatusBarInset() : 0) + aVar.S);
        ImageView imageView = aVar.e;
        if (imageView == null || imageView.getVisibility() == 8) {
            M = nm.M(nm.S1() ? 26.0f : 18.0f);
        } else {
            aVar.e.measure(View.MeasureSpec.makeMeasureSpec(nm.M(54.0f), TLObject.FLAG_30), makeMeasureSpec2);
            M = nm.M(nm.S1() ? 80.0f : 72.0f);
        }
        r6 r6Var = aVar.I;
        if (r6Var != null && r6Var.getVisibility() != 8) {
            float f = 66.0f;
            if (aVar.I.o() && !aVar.r0) {
                aVar.I.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), makeMeasureSpec2);
                int j = aVar.I.j();
                if (aVar.q0) {
                    f = 0.0f;
                } else if (nm.S1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(aVar.I.j() + (size - nm.M(f)), TLObject.FLAG_30);
                if (!aVar.H) {
                    aVar.I.q(-j);
                }
            } else if (aVar.r0) {
                if (aVar.q0) {
                    f = 0.0f;
                } else if (nm.S1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = vs8.g(f, size, TLObject.FLAG_30);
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
            huaVarArr = aVar.n;
            if (i5 >= 2) {
                break;
            }
            hua huaVar6 = huaVarArr[0];
            if ((huaVar6 == null || huaVar6.getVisibility() == 8) && ((huaVar = aVar.r) == null || huaVar.getVisibility() == 8)) {
                i3 = i4;
            } else {
                r6 r6Var2 = aVar.I;
                int measuredWidth = r6Var2 != null ? r6Var2.getMeasuredWidth() : 0;
                int max = Math.max(aVar.L0 ? size - (Math.max(M, (nm.M(16.0f) + measuredWidth) + aVar.e0) << i4) : ss6.A(16.0f, size - measuredWidth, M) - aVar.e0, 0);
                int i6 = 20;
                if (!aVar.C0 ? i5 == i4 : i5 == 0) {
                    if (aVar.A0 && aVar.B0) {
                        hua huaVar7 = huaVarArr[i5];
                        i3 = i4;
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!nm.S1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        huaVar7.setTextSize(i6);
                        huaVar3 = huaVarArr[i5];
                        if (huaVar3 != null && huaVar3.getVisibility() != 8) {
                            huaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(huaVarArr[i5].getPaddingBottom() + huaVarArr[i5].getPaddingTop() + nm.M(24.0f), TLObject.FLAG_31));
                            if (aVar.D0) {
                                huaVarArr[i5].setPivotX(0.0f);
                                huaVarArr[i5].setPivotY(0.0f);
                            } else {
                                CharSequence text = huaVarArr[i5].getText();
                                hua huaVar8 = huaVarArr[i5];
                                huaVar8.setPivotX(huaVar8.getTextPaint().measureText(text, 0, text.length()) / 2.0f);
                                huaVarArr[i5].setPivotY(nm.M(24.0f) >> 1);
                            }
                        }
                        huaVar4 = aVar.r;
                        if (huaVar4 != null && huaVar4.getVisibility() != 8) {
                            aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_31));
                        }
                        b6Var = aVar.D1;
                        if (b6Var != null) {
                            b6Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                        }
                        huaVar5 = aVar.s;
                        if (huaVar5 != null && huaVar5.getVisibility() != 8) {
                            aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_31));
                        }
                    }
                }
                i3 = i4;
                hua huaVar9 = huaVarArr[0];
                if (huaVar9 == null || huaVar9.getVisibility() == 8 || (huaVar2 = aVar.r) == null || huaVar2.getVisibility() == 8) {
                    hua huaVar10 = huaVarArr[i5];
                    if (huaVar10 != null && huaVar10.getVisibility() != 8) {
                        hua huaVar11 = huaVarArr[i5];
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!nm.S1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        huaVar11.setTextSize(i6);
                    }
                    hua huaVar12 = aVar.r;
                    if (huaVar12 != null && huaVar12.getVisibility() != 8) {
                        aVar.r.setTextSize((nm.S1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                    hua huaVar13 = aVar.s;
                    if (huaVar13 != null) {
                        huaVar13.setTextSize((nm.S1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                } else {
                    hua huaVar14 = huaVarArr[i5];
                    if (huaVar14 != null) {
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!nm.S1()) {
                            i6 = 18;
                        }
                        huaVar14.setTextSize(i6);
                    }
                    aVar.r.setTextSize(nm.S1() ? 16 : 14);
                    hua huaVar15 = aVar.s;
                    if (huaVar15 != null) {
                        huaVar15.setTextSize(nm.S1() ? 16 : 14);
                    }
                }
                huaVar3 = huaVarArr[i5];
                if (huaVar3 != null) {
                    huaVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(huaVarArr[i5].getPaddingBottom() + huaVarArr[i5].getPaddingTop() + nm.M(24.0f), TLObject.FLAG_31));
                    if (aVar.D0) {
                    }
                }
                huaVar4 = aVar.r;
                if (huaVar4 != null) {
                    aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_31));
                }
                b6Var = aVar.D1;
                if (b6Var != null) {
                }
                huaVar5 = aVar.s;
                if (huaVar5 != null) {
                    aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_31));
                }
            }
            i5++;
            i4 = i3;
        }
        int i7 = i4;
        cg0 cg0Var = aVar.f;
        if (cg0Var != null) {
            cg0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(42.0f), TLObject.FLAG_30));
        }
        int childCount = aVar.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = aVar.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != huaVarArr[0] && childAt != huaVarArr[i7] && childAt != aVar.D1 && childAt != aVar.r && childAt != aVar.I && childAt != aVar.e && childAt != aVar.s && childAt != aVar.f) {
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
        if (ki6.a0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new Fade());
        transitionSet.addTransition(new z5((byte) 0));
        this.D0 = false;
        transitionSet.setDuration(220L);
        transitionSet.setInterpolator((TimeInterpolator) h63.f);
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void q(boolean z) {
        u92 u92Var = this.W0;
        if (u92Var == null) {
            return;
        }
        r92 r92Var = u92Var.e;
        boolean z2 = r92Var != null && r92Var.getVisibility() == 0;
        int min = Math.min(getMeasuredWidth() - nm.M(116.0f), this.W0.getVisualWidth());
        lc4 lc4Var = this.q1;
        if (z) {
            float f = min;
            if ((lc4Var.h ? lc4Var.g : lc4Var.f) != f) {
                lc4Var.a(f);
            }
        } else {
            lc4Var.c(min);
        }
        this.r1.a(z2, z);
    }

    public final void r() {
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            int i = ((drawable instanceof ff0) || (drawable instanceof l87)) ? 2 : 0;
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
        r6 r6Var = this.I;
        int max = Math.max(0, r6Var != null ? (r6Var.getItemsWidth() - nm.M(1.0f)) - nm.M(1.0f) : 0);
        t5 t5Var = this.J;
        int max2 = Math.max(0, t5Var != null ? (t5Var.getItemsWidth() - nm.M(1.0f)) - nm.M(1.0f) : 0);
        Typeface typeface = nm.a;
        if (this.N) {
            max = max2;
        }
        this.t1.a(max > 0, this.y1);
        lc4 lc4Var = this.s1;
        float f = max;
        if ((lc4Var.h ? lc4Var.g : lc4Var.f) != f) {
            if (this.y1) {
                lc4Var.a(f);
            } else {
                lc4Var.c(f);
            }
        }
    }

    public void setActionBarMenuOnItemClick(c6 c6Var) {
        this.y0 = c6Var;
    }

    public void setActionModeColor(int i) {
        t5 t5Var = this.J;
        if (t5Var != null) {
            bke bkeVar = cke.a;
            t5Var.setTag(R.id.theme_bind, null);
            this.J.setBackgroundColor(i);
        }
    }

    public void setActionModeOverrideColor(int i) {
        this.x = i;
    }

    public void setActionModeTopColor(int i) {
        View view = this.w;
        if (view != null) {
            cke.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(q6a q6aVar) {
        int i = aje.U6;
        int i2 = aje.m8;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = nm.S1();
        o();
        og2 og2Var = new og2(this, q6aVar, (byte) 18);
        q6aVar.P.add(og2Var);
        if (this.E1) {
            og2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = q6aVar.canScrollVertically(-1);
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
        if (drawable instanceof ff0) {
            ff0 ff0Var = (ff0) drawable;
            ff0Var.c(false, D() ? 1.0f : 0.0f);
            ff0Var.b(this.w0);
            ff0Var.a(this.v0);
        } else if (drawable instanceof l87) {
            l87 l87Var = (l87) drawable;
            l87Var.k = this.y;
            l87Var.j = this.v0;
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
            if (drawable instanceof l87) {
                ((l87) drawable).k = i;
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
        hua[] huaVarArr = this.n;
        int length = huaVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            hua huaVar = huaVarArr[i];
            if (huaVar != null) {
                huaVar.setGravity(z ? 17 : 19);
            }
            i++;
        }
        hua huaVar2 = this.r;
        if (huaVar2 != null) {
            huaVar2.setGravity(z ? 17 : 19);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(u92 u92Var) {
        this.W0 = u92Var;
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

    public void setDrawBlurBackground(d6 d6Var) {
        this.P0 = true;
        this.O0 = d6Var;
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
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.setEnabled(z);
        }
        t5 t5Var = this.J;
        if (t5Var != null) {
            t5Var.setEnabled(z);
        }
    }

    public void setExtraHeight(int i) {
        this.S = i;
        t5 t5Var = this.J;
        if (t5Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t5Var.getLayoutParams();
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
        in0 in0Var = this.a;
        if (in0Var == null || in0Var.c == i) {
            return;
        }
        in0Var.setAlpha(i);
        invalidate();
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.M0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.Q = z;
    }

    @Override // s87
    public void setMenuGlassFrostedProgress(float f) {
        a75 a75Var = this.b1;
        if (a75Var != null) {
            a75Var.k(f);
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
        t5 t5Var = this.J;
        if (t5Var != null) {
            t5Var.setPadding(0, z ? getStatusBarInset() : 0, 0, 0);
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
        hua[] huaVarArr = this.n;
        hua huaVar = huaVarArr[0];
        if (huaVar != null) {
            huaVar.setRightDrawableOnClick(onClickListener);
        }
        hua huaVar2 = huaVarArr[1];
        if (huaVar2 != null) {
            huaVar2.setRightDrawableOnClick(this.i0);
        }
    }

    public void setSearchAvatarImageView(cg0 cg0Var) {
        cg0 cg0Var2 = this.f;
        if (cg0Var2 != cg0Var) {
            if (cg0Var2 != null) {
                removeView(cg0Var2);
            }
            this.f = cg0Var;
            if (cg0Var != null) {
                addView(cg0Var);
            }
        }
    }

    public void setSearchCursorColor(int i) {
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.setSearchCursorColor(i);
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

    public void setSearchFilter(km4 km4Var) {
        r6 r6Var = this.I;
        if (r6Var != null) {
            r6Var.setFilter(km4Var);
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
            t5 t5Var = this.J;
            if (t5Var != null) {
                t5Var.setPadding(0, this.M ? getStatusBarInset() : 0, 0, 0);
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
        cke.q(this.r);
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
        hua[] huaVarArr = this.n;
        if (huaVarArr[0] == null) {
            A(0);
        }
        this.z0 = i;
        cke.q(huaVarArr[0]);
        huaVarArr[0].setTextColor(i);
        huaVarArr[0].setEmojiColor(i);
        hua huaVar = huaVarArr[1];
        if (huaVar != null) {
            cke.q(huaVar);
            huaVarArr[1].setTextColor(i);
            huaVarArr[1].setEmojiColor(i);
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
        r6 r6Var;
        if (!this.r0 || (r6Var = this.I) == null) {
            return;
        }
        r6Var.h(z);
    }

    public final r6 u() {
        return v(null);
    }

    @Override // tie
    public final void updateColors() {
        o();
        in0 in0Var = this.a;
        if (in0Var != null) {
            in0Var.updateColors();
        }
        in0 in0Var2 = this.c;
        if (in0Var2 != null) {
            in0Var2.updateColors();
        }
        in0 in0Var3 = this.b;
        if (in0Var3 != null) {
            in0Var3.updateColors();
        }
        b6 b6Var = this.D1;
        if (b6Var != null) {
            b6Var.c();
        }
    }

    public final r6 v(String str) {
        boolean e = e(str);
        t5 t5Var = this.J;
        if (e) {
            return t5Var;
        }
        if (t5Var != null) {
            removeView(t5Var);
            this.J = null;
        }
        this.K = str;
        t5 t5Var2 = new t5(this, getContext(), this);
        this.J = t5Var2;
        t5Var2.setTranslationX(this.T0 ? -nm.M(10.0f) : 0.0f);
        this.J.setGlassMode(this.T0);
        t5 t5Var3 = this.J;
        t5Var3.c = true;
        t5Var3.setClickable(true);
        if (!this.T0) {
            cke.h(aje.q8, this.N0, this.J);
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
        hua huaVar = new hua(getContext());
        this.s = huaVar;
        huaVar.setGravity(3);
        this.s.setVisibility(8);
        cke.W(this.s, aje.v8, this.N0);
        addView(this.s, 0, nqh.e(-2, -2, 51));
    }

    public final void x() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(aje.d0(this.t0, 1, -1));
        this.e.setPadding(nm.M(1.0f), 0, 0, 0);
        addView(this.e, nqh.e(54, 54, 51));
        this.e.setOnClickListener(new r5(this, (byte) 1));
        this.e.setContentDescription(ki6.M0(2131754874, null));
    }

    public final r6 y() {
        r6 r6Var = this.I;
        if (r6Var != null) {
            return r6Var;
        }
        r6 r6Var2 = new r6(getContext(), this);
        this.I = r6Var2;
        addView(r6Var2, 0, nqh.e(-2, -1, 5));
        return this.I;
    }

    public final void z() {
        if (this.r != null) {
            return;
        }
        hua huaVar = new hua(getContext());
        this.r = huaVar;
        huaVar.setGravity(3);
        this.r.setVisibility(8);
        cke.W(this.r, aje.v8, this.N0);
        addView(this.r, 0, nqh.e(-2, -2, 51));
    }

    @Override // s87
    public View getMenuHostView() {
        return this;
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        K(recyclerView, aje.U6, aje.m8);
    }
}

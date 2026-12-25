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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class a extends FrameLayout implements fg4, w6c, kf7 {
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
    public final z6c N0;
    public boolean O;
    public e6 O0;
    public boolean P;
    public boolean P0;
    public boolean Q;
    public final Paint Q0;
    public boolean R;
    public final Rect R0;
    public int S;
    public final tq4 S0;
    public AnimatorSet T;
    public boolean T0;
    public View[] U;
    public boolean U0;
    public boolean V;
    public boolean V0;
    public i6b W;
    public cc2 W0;
    public boolean X0;
    public jo0 Y0;
    public mo0 Z0;
    public ho0 a;
    public ls4 a0;
    public jo0 a1;
    public ho0 b;
    public Paint.FontMetricsInt b0;
    public gb5 b1;
    public ho0 c;
    public boolean c0;
    public int c1;
    public final yw5 d;
    public Rect d0;
    public e4b d1;
    public ImageView e;
    public int e0;
    public t7 e1;
    public yg0 f;
    public boolean f0;
    public final RectF f1;
    public CharSequence g0;
    public boolean g1;
    public Drawable h;
    public pn h0;
    public Runnable h1;
    public View.OnClickListener i0;
    public ov9 i1;
    public String j0;
    public AnimatorSet j1;
    public final Object[] k0;
    public int k1;
    public Runnable l0;
    public int l1;
    public boolean m0;
    public boolean m1;
    public final q4b[] n;
    public Runnable n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public int p0;
    public float p1;
    public boolean q0;
    public final gg4 q1;
    public q4b r;
    public boolean r0;
    public final ep0 r1;
    public q4b s;
    public float s0;
    public final gg4 s1;
    public int t0;
    public final ep0 t1;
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

    public a(Context context, z6c z6cVar) {
        super(context);
        this.d = yw5.a;
        this.n = new q4b[2];
        this.M = true;
        this.O = true;
        this.Q = true;
        this.k0 = new Object[3];
        this.o0 = true;
        this.p0 = v28.d4;
        this.z0 = 0;
        this.Q0 = new Paint();
        this.R0 = new Rect();
        this.S0 = new tq4(this);
        this.f1 = new RectF();
        this.n1 = -1;
        k93 k93Var = k93.h;
        this.q1 = new gg4(0, this, k93Var, 380L);
        this.r1 = new ep0(0, this, k93Var, 380L, false);
        this.s1 = new gg4(0, this, k93Var, 320L);
        this.t1 = new ep0(0, this, k93Var, 320L, false);
        this.A1 = true;
        this.C1 = v28.d4;
        this.I1 = true;
        this.J1 = 1.0f;
        this.N0 = z6cVar;
        setOnClickListener(new s5(this, (byte) 0));
    }

    public static View C(a aVar, float f, float f2, View view) {
        for (int childCount = aVar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = aVar.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt != view && f >= childAt.getX() && f <= childAt.getX() + childAt.getWidth() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public static int getCurrentActionBarHeight() {
        if (cn.S1()) {
            return cn.M(58.0f);
        }
        Point point = cn.q;
        return point.x > point.y ? cn.M(48.0f) : cn.M(56.0f);
    }

    public final void A() {
        if (this.r != null) {
            return;
        }
        q4b q4bVar = new q4b(getContext());
        this.r = q4bVar;
        q4bVar.setGravity(3);
        this.r.setVisibility(8);
        f8c.W(this.r, d7c.v8, this.N0);
        addView(this.r, 0, eff.e(-2, -2, 51));
    }

    public final void B(int i) {
        q4b[] q4bVarArr = this.n;
        if (q4bVarArr[i] != null) {
            return;
        }
        q4b q4bVar = new q4b(getContext());
        q4bVarArr[i] = q4bVar;
        q4bVar.setGravity(this.L0 ? 17 : 19);
        int i2 = this.z0;
        if (i2 != 0) {
            q4bVarArr[i].setTextColor(i2);
        } else {
            f8c.W(q4bVarArr[i], d7c.u8, this.N0);
        }
        q4b q4bVar2 = q4bVarArr[i];
        q4bVar2.setEmojiColor(q4bVar2.getTextColor());
        q4bVarArr[i].setTypeface(cn.o());
        q4bVarArr[i].setDrawablePadding(cn.M(4.0f));
        q4bVarArr[i].setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        q4bVarArr[i].setRightDrawableTopPadding(-cn.M(1.0f));
        if (this.K0) {
            this.J0.addView(q4bVarArr[i], 0, eff.e(-2, -2, 51));
        } else {
            addView(q4bVarArr[i], 0, eff.e(-2, -2, 51));
        }
    }

    public void D() {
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
        q4b[] q4bVarArr = this.n;
        if (!z) {
            q4b q4bVar = q4bVarArr[0];
            if (q4bVar != null) {
                arrayList.add(ObjectAnimator.ofFloat(q4bVar, (Property<q4b, Float>) property, 1.0f));
            }
            if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<q4b, Float>) property, 1.0f));
            }
        }
        s6 s6Var = this.I;
        if (s6Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(s6Var, (Property<s6, Float>) property, 1.0f));
        }
        int i3 = this.y;
        if (i3 == 0 || this.T0) {
            v28.e().k(v28.A4, new Object[0]);
        } else if (mr2.h(i3) < 0.699999988079071d) {
            cn.o3((Activity) getContext(), false);
        } else {
            cn.o3((Activity) getContext(), true);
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
            q4b q4bVar2 = q4bVarArr[0];
            if (q4bVar2 != null) {
                q4bVar2.setVisibility(0);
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
            if (drawable instanceof ag0) {
                ((ag0) drawable).c(true, 0.0f);
            }
            this.e.setBackgroundDrawable(d7c.d0(this.t0, 1, -1));
        }
    }

    public final boolean E() {
        return this.J != null && this.N;
    }

    public final boolean F(String str) {
        if (this.J == null || !this.N) {
            return false;
        }
        String str2 = this.K;
        return str2 == null ? str == null : str2.equals(str);
    }

    public boolean G() {
        return false;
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
        boolean G = G();
        if (!G) {
            q4b q4bVar = this.n[0];
            if (q4bVar != null) {
                arrayList.add(q4bVar);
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
        yg0 yg0Var = this.f;
        if (yg0Var != null) {
            yg0Var.setVisibility(0);
            this.j1.playTogether(ObjectAnimator.ofFloat(this.f, (Property<yg0, Float>) property, z ? 1.0f : 0.0f));
        }
        this.D0 = true;
        requestLayout();
        this.j1.addListener(new x5(this, arrayList, z, G));
        this.j1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof df7) {
                df7 df7Var = (df7) drawable;
                df7Var.h = true;
                df7Var.a(true, z ? 1.0f : 0.0f);
            }
        }
    }

    public final void I() {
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

    public void J(String str) {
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
                            s6Var.b.H(t7Var.T(z2));
                        }
                        t7Var.P("", false);
                        t7Var.getSearchField().setSelection(0);
                        return;
                    }
                }
            }
        }
    }

    public final void K(RecyclerView recyclerView, int i, int i2) {
        this.G1 = i;
        this.H1 = i2;
        this.F1 = cn.S1();
        hj2 hj2Var = new hj2(this, recyclerView, (byte) 19);
        recyclerView.l(new x(hj2Var, (byte) 1));
        if (this.E1) {
            hj2Var.run();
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
                imageView.setBackgroundDrawable(d7c.d0(i, 1, -1));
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
            imageView2.setBackgroundDrawable(d7c.d0(i, 1, -1));
        }
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.r();
        }
    }

    public void M(int i, boolean z) {
        if (z) {
            this.w0 = i;
            u5 u5Var = this.J;
            if (u5Var != null) {
                u5Var.s();
            }
            ImageView imageView = this.e;
            if (imageView != null) {
                Drawable drawable = imageView.getDrawable();
                if (drawable instanceof ag0) {
                    ((ag0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.v0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof ag0) {
                    ((ag0) drawable2).a(i);
                } else if (drawable2 instanceof df7) {
                    ((df7) drawable2).j = i;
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

    public final void N(int i, boolean z) {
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

    public final void O(int i, boolean z, boolean z2) {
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

    public final void P(int i, boolean z) {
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

    public final void R(CharSequence charSequence, pn pnVar) {
        q4b[] q4bVarArr = this.n;
        if (charSequence != null && q4bVarArr[0] == null) {
            B(0);
        }
        q4b q4bVar = q4bVarArr[0];
        if (q4bVar != null) {
            q4bVar.setVisibility((charSequence == null || this.r0) ? 4 : 0);
            q4b q4bVar2 = q4bVarArr[0];
            this.g0 = charSequence;
            q4bVar2.k(charSequence);
            if (this.G0) {
                pn pnVar2 = this.h0;
                if (k09.B(pnVar2)) {
                    pnVar2.l(null);
                }
            }
            q4b q4bVar3 = q4bVarArr[0];
            this.h0 = pnVar;
            q4bVar3.i(pnVar);
            if (this.G0) {
                pn pnVar3 = this.h0;
                if (k09.B(pnVar3)) {
                    pnVar3.l(q4bVarArr[0]);
                }
            }
            q4bVarArr[0].setRightDrawableOnClick(this.i0);
        }
        this.C0 = false;
    }

    public final void S(CharSequence charSequence, boolean z, long j, k93 k93Var) {
        q4b[] q4bVarArr = this.n;
        byte b = 0;
        if (q4bVarArr[0] == null || charSequence == null) {
            setTitle(charSequence);
            return;
        }
        boolean z2 = this.A0 && !TextUtils.isEmpty(this.E0);
        if (z2) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.setAlpha(0.0f);
            }
            k09.t(this.r.animate(), z ? 0.0f : 1.0f, 220L);
        }
        q4b q4bVar = q4bVarArr[1];
        if (q4bVar != null) {
            if (q4bVar.getParent() != null) {
                ((ViewGroup) q4bVarArr[1].getParent()).removeView(q4bVarArr[1]);
            }
            q4bVarArr[1] = null;
        }
        q4bVarArr[1] = q4bVarArr[0];
        q4bVarArr[0] = null;
        setTitle(charSequence);
        this.C0 = z;
        q4bVarArr[0].setAlpha(0.0f);
        if (!z2) {
            q4b q4bVar2 = q4bVarArr[0];
            int M = cn.M(20.0f);
            if (!z) {
                M = -M;
            }
            q4bVar2.setTranslationY(M);
        }
        ViewPropertyAnimator duration = q4bVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
        if (k93Var != null) {
            duration.setInterpolator(k93Var);
        }
        duration.start();
        this.B0 = true;
        ViewPropertyAnimator alpha = q4bVarArr[1].animate().alpha(0.0f);
        if (!z2) {
            int M2 = cn.M(20.0f);
            if (z) {
                M2 = -M2;
            }
            alpha.translationY(M2);
        }
        if (k93Var != null) {
            alpha.setInterpolator(k93Var);
        }
        alpha.setDuration(j).setListener(new y5(this, z2, z, b)).start();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(String str, int i, Runnable runnable) {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        a4d a4dVar;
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
        pn pnVar = null;
        if (this.D1 != null) {
            this.D1.a(i == 2131751728 ? cn.I2(uo6.M0(2131743560, null), true, cn.M(2.6666667f), cn.M(2.0f)) : null, true);
        }
        if (str != null) {
            charSequence = uo6.M0(i, str);
        } else {
            CharSequence charSequence3 = this.g0;
            pnVar = this.h0;
            charSequence = charSequence3;
        }
        tq4 tq4Var = this.S0;
        if (str == null || (indexOf = TextUtils.indexOf(charSequence, "...")) < 0) {
            z = false;
            charSequence2 = charSequence;
        } else {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            tq4Var.K(valueOf, indexOf);
            z = true;
            charSequence2 = valueOf;
        }
        this.m0 = str != null;
        q4b[] q4bVarArr = this.n;
        if ((charSequence2 == null || q4bVarArr[0] != 0) && getMeasuredWidth() != 0 && ((a4dVar = q4bVarArr[0]) == 0 || a4dVar.getVisibility() == 0)) {
            a4d a4dVar2 = q4bVarArr[0];
            if (a4dVar2 != 0) {
                a4dVar2.animate().cancel();
                a4d a4dVar3 = q4bVarArr[1];
                if (a4dVar3 != 0) {
                    a4dVar3.animate().cancel();
                }
                if (q4bVarArr[1] == 0) {
                    B(1);
                }
                q4bVarArr[1].k(charSequence2);
                q4bVarArr[1].setDrawablePadding(cn.M(4.0f));
                q4bVarArr[1].i(pnVar);
                q4bVarArr[1].setRightDrawableOnClick(this.i0);
                if (k09.B(pnVar)) {
                    pnVar.l(q4bVarArr[1]);
                }
                if (z) {
                    tq4Var.c(q4bVarArr[1]);
                }
                this.m1 = true;
                float alpha = q4bVarArr[0].getAlpha();
                a4d a4dVar4 = q4bVarArr[1];
                q4bVarArr[1] = q4bVarArr[0];
                q4bVarArr[0] = a4dVar4;
                a4dVar4.setAlpha(0.0f);
                q4bVarArr[0].setTranslationY(-cn.M(20.0f));
                q4bVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                ViewPropertyAnimator alpha2 = q4bVarArr[1].animate().alpha(0.0f);
                if (this.r == null) {
                    alpha2.translationY(cn.M(20.0f));
                } else {
                    alpha2.scaleY(0.7f).scaleX(0.7f);
                }
                requestLayout();
                this.D0 = true;
                alpha2.setDuration(220L).setListener(new w5(this, b)).start();
            }
        } else {
            B(0);
            if (this.V) {
                q4bVarArr[0].invalidate();
                invalidate();
            }
            q4bVarArr[0].k(charSequence2);
            q4bVarArr[0].setDrawablePadding(cn.M(4.0f));
            q4bVarArr[0].i(pnVar);
            q4bVarArr[0].setRightDrawableOnClick(this.i0);
            if (k09.B(pnVar)) {
                pnVar.l(q4bVarArr[0]);
            }
            if (z) {
                tq4Var.c(q4bVarArr[0]);
            } else {
                tq4Var.C(q4bVarArr[0]);
            }
        }
        if (runnable == null) {
            runnable = this.l0;
        }
        this.n0 = runnable;
    }

    public final void U(jo0 jo0Var, mo0 mo0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.T0 = true;
        this.V0 = z;
        this.Y0 = jo0Var;
        this.Z0 = mo0Var;
        ho0 c = jo0Var.c(this, null, false);
        c.q(mo0Var);
        c.r(cn.M(6.0f));
        this.a = c;
        if (z) {
            c.t(cn.M(18.33f), cn.M(23.0f), cn.M(23.0f), cn.M(18.33f));
        } else {
            c.s(cn.M(23.0f));
        }
        ho0 c2 = jo0Var.c(this, null, false);
        c2.q(mo0Var);
        k09.s(c2, cn.M(23.0f), 6.0f);
        this.b = c2;
        ho0 c3 = jo0Var.c(this, null, false);
        c3.q(mo0Var);
        k09.s(c3, cn.M(23.0f), 6.0f);
        this.c = c3;
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setTranslationX(-cn.M(10.0f));
            this.I.setGlassMode(true);
        }
        u5 u5Var = this.J;
        if (u5Var != null) {
            u5Var.setTranslationX(-cn.M(10.0f));
            this.J.setGlassMode(true);
        }
        ImageView imageView = this.e;
        if (imageView != null) {
            imageView.setTranslationX(cn.M(2.0f));
        }
    }

    public boolean V(View view) {
        if (this.P) {
            q4b[] q4bVarArr = this.n;
            if (view == q4bVarArr[0] || view == q4bVarArr[1] || view == this.r || view == this.I || view == this.e || view == this.s || view == this.J0) {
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
                q4b q4bVar = this.n[0];
                if (q4bVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(q4bVar, (Property<q4b, Float>) property, 0.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.E0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<q4b, Float>) property, 0.0f));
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
            v28.e().k(v28.A4, new Object[0]);
        } else if (mr2.h(i) < 0.699999988079071d) {
            cn.o3((Activity) getContext(), false);
        } else {
            cn.o3((Activity) getContext(), true);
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
            if (drawable instanceof ag0) {
                ((ag0) drawable).c(true, 1.0f);
            }
            this.e.setBackgroundDrawable(d7c.d0(this.u0, 1, -1));
        }
    }

    public final void X() {
        boolean z = this.G0 && this.H0;
        if (this.I0 != z) {
            this.I0 = z;
            tq4 tq4Var = this.S0;
            if (!z) {
                tq4Var.a = false;
                ((AnimatorSet) tq4Var.d).cancel();
                return;
            }
            tq4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) tq4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // kf7
    public final boolean a() {
        return false;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.H1));
        hashSet.add(Integer.valueOf(this.G1));
    }

    @Override // kf7
    public final void b(e4b e4bVar, t7 t7Var) {
        this.d1 = e4bVar;
        this.e1 = t7Var;
        invalidate();
    }

    @Override // kf7
    public final boolean c(t7 t7Var, RectF rectF) {
        int M = cn.M(6.0f);
        if (t7Var.getParent() == this.I && this.c != null && !this.z1 && !this.U0 && this.p1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
            rectF.set(this.c.getBounds());
            float f = M;
            rectF.inset(f, f);
            return true;
        }
        float M2 = cn.M(46.0f) / 2.0f;
        View view = (View) t7Var.getParent();
        float width = (t7Var.getWidth() / 2.0f) + t7Var.getX() + (view != null ? view.getX() : 0.0f);
        float height = ((getHeight() - this.S) - ((getCurrentActionBarHeight() + r0) / 2.0f)) + M2;
        rectF.set(width - M2, height - M2, width + M2, height + M2);
        return false;
    }

    @Override // kf7
    public final boolean d() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int i;
        t7 t7Var;
        q4b[] q4bVarArr;
        q4b q4bVar;
        int M = cn.M(6.0f);
        int M2 = cn.M(46.0f);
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
        ho0 ho0Var = this.a;
        ep0 ep0Var = this.t1;
        if (ho0Var == null || this.U0 || !this.A1) {
            i = 0;
        } else if (this.L0 && (q4bVar = (q4bVarArr = this.n)[0]) != null && q4bVar.getVisibility() == 0) {
            i = 0;
            int M3 = cn.M(48.0f) + ((int) Math.ceil(q4bVarArr[0].getTextWidth())) + i3;
            int round = Math.round(q4bVarArr[0].getTranslationX()) + ((getWidth() - M3) / 2);
            this.a.setBounds(round, height, M3 + round, i4);
            if (!this.X0) {
                this.a.draw(canvas);
            }
        } else {
            i = 0;
            int i5 = ((this.w1 || this.x1) ? i2 > 0 ? M : 0 : (int) (M * ep0Var.e)) + i2;
            int i6 = M + M2;
            int max = Math.max(i5, i6);
            cc2 cc2Var = this.W0;
            ep0 ep0Var2 = this.r1;
            int Y1 = cn.Y1(cc2Var == null ? 0.0f : 1.0f - ep0Var2.e, i5, max);
            int Y12 = cn.Y1(this.W0 != null ? 1.0f - ep0Var2.e : 0.0f, z ? i6 : 0, i6);
            int width = getWidth() - Y1;
            int i7 = width - Y12;
            if (this.W0 != null) {
                int Y13 = cn.Y1(Math.max(this.p1, actionModeFactor), Math.min(i7, ((int) this.q1.f) + i3), i7);
                Y12 = ((width + Y12) - Y13) / 2;
                width = Y12 + Y13;
                float M4 = cn.M(3.0f) + ((Y12 - ((ViewGroup.MarginLayoutParams) this.W0.getLayoutParams()).leftMargin) - this.W0.getLeftPadding()) + M;
                this.W0.setTranslationX(M4);
                this.W0.setPivotX((r4.getMeasuredWidth() / 2.0f) - M4);
            }
            this.a.setBounds(Y12, height, width, i4);
            if (!this.X0) {
                this.a.draw(canvas);
            }
        }
        ho0 ho0Var2 = this.b;
        if (ho0Var2 != null && z) {
            ho0Var2.setBounds(i, height, M2 + i3, i4);
            this.b.draw(canvas);
        }
        if (this.c != null && i2 > 0 && !this.U0 && !this.z1 && ((t7Var = this.e1) == null || t7Var.getParent() != this.I || !c(this.e1, this.f1))) {
            this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
            this.c.setAlpha(this.w1 ? v28.d4 : (int) (ep0Var.e * 255.0f));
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
            View C = C(this, f, f2, this.W0);
            if (C == null) {
                C = C(this, f, f2, null);
            }
            ho0 ho0Var = this.a;
            boolean z = ho0Var != null && ho0Var.getBounds().contains(x, y);
            if (C != null && C != this.W0) {
                ho0 ho0Var2 = this.b;
                boolean z2 = z | (ho0Var2 != null && ho0Var2.getBounds().contains(x, y));
                ho0 ho0Var3 = this.c;
                z = z2 | (ho0Var3 != null && ho0Var3.getBounds().contains(x, y));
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
        ks4 ks4Var;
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
        if (this.V && !this.m0 && !uo6.a0) {
            q4b[] q4bVarArr = this.n;
            if ((view == q4bVarArr[0] || view == q4bVarArr[1] || (view == this.J0 && this.K0)) && (z0 = d7c.z0()) != null) {
                q4b q4bVar = view == this.J0 ? q4bVarArr[0] : (q4b) view;
                if (q4bVar != null && q4bVar.getVisibility() == 0 && (q4bVar.getText() instanceof String)) {
                    TextPaint textPaint = q4bVar.getTextPaint();
                    textPaint.getFontMetricsInt(this.b0);
                    textPaint.getTextBounds((String) q4bVar.getText(), 0, 1, this.d0);
                    int width = ((this.d0.width() - (z0.getIntrinsicWidth() + d7c.B1)) / 2) + q4bVar.getTextStartX() + d7c.B1;
                    f = 255.0f;
                    f2 = 1.0f;
                    int textStartY = q4bVar.getTextStartY() + d7c.C1 + ((int) Math.ceil((q4bVar.getTextHeight() - this.d0.height()) / 2.0f)) + ((int) ((1.0f - this.J0.getScaleY()) * cn.M(8.0f)));
                    z0.setBounds(width, textStartY - z0.getIntrinsicHeight(), z0.getIntrinsicWidth() + width, textStartY);
                    z0.setAlpha((int) (q4bVar.getAlpha() * this.J0.getAlpha() * 255.0f));
                    z0.draw(canvas);
                    if (this.m1) {
                        view.invalidate();
                        invalidate();
                    }
                } else {
                    f = 255.0f;
                    f2 = 1.0f;
                }
                if (d7c.E1) {
                    if (this.W == null) {
                        this.W = new i6b(0);
                    }
                } else if (!this.c0 && this.W != null) {
                    this.W = null;
                }
                i6b i6bVar = this.W;
                if (i6bVar != null) {
                    i6bVar.b(canvas, this);
                } else {
                    ls4 ls4Var = this.a0;
                    if (ls4Var != null) {
                        ArrayList arrayList = (ArrayList) ls4Var.d;
                        ArrayList arrayList2 = (ArrayList) ls4Var.c;
                        if (canvas != null) {
                            int size = arrayList2.size();
                            for (int i = 0; i < size; i++) {
                                ks4 ks4Var2 = (ks4) arrayList2.get(i);
                                Paint paint = (Paint) ks4Var2.k.b;
                                paint.setColor(ks4Var2.j);
                                paint.setStrokeWidth(cn.M(1.5f) * ks4Var2.i);
                                paint.setAlpha((int) (ks4Var2.f * f));
                                canvas.drawPoint(ks4Var2.a, ks4Var2.b, paint);
                            }
                            SecureRandom secureRandom = Utilities.b;
                            if (secureRandom.nextBoolean() && arrayList2.size() + 8 < 150) {
                                int i2 = cn.m;
                                float nextFloat = secureRandom.nextFloat() * getMeasuredWidth();
                                float f3 = 20.0f;
                                float nextFloat2 = (secureRandom.nextFloat() * jz6.z(20.0f, getMeasuredHeight(), i2)) + i2;
                                int nextInt = secureRandom.nextInt(4);
                                int i3 = nextInt != 0 ? nextInt != 1 ? nextInt != 2 ? nextInt != 3 ? -5752 : -15088582 : -207021 : -843755 : -13357350;
                                int i4 = 0;
                                while (i4 < 8) {
                                    SecureRandom secureRandom2 = Utilities.b;
                                    float f4 = f3;
                                    boolean z4 = drawChild;
                                    double nextInt2 = (secureRandom2.nextInt(v28.s4) - 225) * 0.017453292519943295d;
                                    boolean z5 = z3;
                                    int i5 = i3;
                                    float cos = (float) Math.cos(nextInt2);
                                    float sin = (float) Math.sin(nextInt2);
                                    if (arrayList.isEmpty()) {
                                        ks4Var = new ks4(ls4Var);
                                    } else {
                                        ks4Var = (ks4) arrayList.get(0);
                                        arrayList.remove(0);
                                    }
                                    ks4Var.a = nextFloat;
                                    ks4Var.b = nextFloat2;
                                    ks4Var.c = cos * 1.5f;
                                    ks4Var.d = sin;
                                    i3 = i5;
                                    ks4Var.j = i3;
                                    float f5 = f2;
                                    ks4Var.f = f5;
                                    ks4Var.h = 0.0f;
                                    ks4Var.i = Math.max(f5, secureRandom2.nextFloat() * 1.5f);
                                    ks4Var.g = secureRandom2.nextInt(1000) + 1000;
                                    ks4Var.e = (secureRandom2.nextFloat() * 4.0f) + f4;
                                    arrayList2.add(ks4Var);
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
                            long min = Math.min(17L, currentTimeMillis - ls4Var.a);
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                ks4 ks4Var3 = (ks4) arrayList2.get(i6);
                                float f6 = ks4Var3.h;
                                float f7 = ks4Var3.g;
                                if (f6 >= f7) {
                                    if (arrayList.size() < 40) {
                                        arrayList.add(ks4Var3);
                                    }
                                    arrayList2.remove(i6);
                                    i6--;
                                    size2--;
                                    z2 = z6;
                                } else {
                                    z2 = z6;
                                    ks4Var3.f = 1.0f - cn.F.getInterpolation(f6 / f7);
                                    float f8 = ks4Var3.a;
                                    float f9 = ks4Var3.c;
                                    float f10 = ks4Var3.e;
                                    float f11 = min;
                                    ks4Var3.a = jz6.c(f9 * f10, f11, 500.0f, f8);
                                    float f12 = ks4Var3.b;
                                    float f13 = ks4Var3.d;
                                    ks4Var3.b = (((f10 * f13) * f11) / 500.0f) + f12;
                                    ks4Var3.d = (f11 / 100.0f) + f13;
                                    ks4Var3.h += f11;
                                }
                                i6++;
                                z6 = z2;
                            }
                            ls4Var.a = currentTimeMillis;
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

    @Override // kf7
    public final boolean f() {
        return true;
    }

    @Override // kf7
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

    public q4b getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public yw5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override // kf7
    public int getButtonsGlassBackgroundColor() {
        mo0 mo0Var = this.Z0;
        if (mo0Var != null) {
            return mo0Var.a(mo0Var.e);
        }
        return 0;
    }

    @Override // kf7
    public zn0 getButtonsGlassColorProvider() {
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

    @Override // kf7
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // kf7
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // kf7
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // kf7
    public zn0 getMenuGlassColorProvider() {
        return this.Z0;
    }

    @Override // kf7
    public int getMenuLiftedClipTop() {
        return 0;
    }

    @Override // kf7
    public View getMenuLiftedView() {
        return null;
    }

    @Override // kf7
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override // kf7
    public z6c getMenuResourcesProvider() {
        return this.N0;
    }

    @Override // kf7
    public int getMenuRise() {
        return this.c1;
    }

    @Override // kf7
    public int getMenuShiftX() {
        return 0;
    }

    @Override // kf7
    public int getMenuShiftY() {
        return 0;
    }

    @Override // kf7
    public View getMenuView() {
        return this.I;
    }

    public boolean getOccupyStatusBar() {
        return this.M;
    }

    @Override // kf7
    public e4b getOpenMenuOverlay() {
        return this.d1;
    }

    public yg0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.p0;
    }

    public int getStatusBarInset() {
        int i = this.n1;
        return i >= 0 ? i : cn.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r == null || (charSequence = this.E0) == null) {
            return null;
        }
        return charSequence.toString();
    }

    public int getSubtitleColorInternal() {
        q4b q4bVar = this.r;
        if (q4bVar != null) {
            return q4bVar.getTextColor();
        }
        return 0;
    }

    public q4b getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        q4b q4bVar = this.n[0];
        if (q4bVar == null) {
            return null;
        }
        return q4bVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.z0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        q4b q4bVar = this.n[0];
        if (q4bVar != null) {
            return q4bVar.getPaint().getFontMetricsInt();
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(cn.M((cn.S1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        return textPaint.getFontMetricsInt();
    }

    public q4b getTitleTextView() {
        return this.n[0];
    }

    public q4b getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.J0;
    }

    @Override // kf7
    public final boolean h() {
        return true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // kf7
    public final boolean i() {
        return false;
    }

    @Override // kf7
    public final /* synthetic */ float j(RectF rectF) {
        jz6.a(this, rectF);
        return 0.0f;
    }

    @Override // kf7
    public final boolean k() {
        return false;
    }

    @Override // kf7
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override // kf7
    public final ho0 m(e4b e4bVar) {
        jo0 jo0Var = this.a1;
        if (jo0Var == null) {
            jo0Var = this.Y0;
        }
        if (jo0Var == null) {
            return null;
        }
        ho0 c = jo0Var.c(e4bVar, null, false);
        c.q(this.Z0);
        k09.s(c, cn.M(23.0f), 6.0f);
        return c;
    }

    @Override // kf7
    public final boolean n() {
        return false;
    }

    public final void o() {
        if (this.E1) {
            float f = this.F1 ? 1.0f : this.J1;
            int i = this.H1;
            z6c z6cVar = this.N0;
            int u0 = i == -1 ? 0 : d7c.u0(i, z6cVar);
            int i2 = this.G1;
            int u02 = i2 == -1 ? 0 : d7c.u0(i2, z6cVar);
            if (u02 == 0) {
                u02 = mr2.p(u0, 0);
            }
            if (u0 == 0) {
                u0 = mr2.p(u02, 0);
            }
            setBackgroundColor(mr2.f(f, u0, u02));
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
                v28.e().k(v28.A4, new Object[0]);
            } else if (mr2.h(i) < 0.699999988079071d) {
                cn.o3((Activity) getContext(), false);
            } else {
                cn.o3((Activity) getContext(), true);
            }
        }
        pn pnVar = this.h0;
        if (k09.B(pnVar)) {
            pnVar.l(this.n[0]);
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
                v28.e().k(v28.A4, new Object[0]);
            } else if (mr2.h(i) < 0.699999988079071d) {
                cn.o3((Activity) getContext(), false);
            } else {
                cn.o3((Activity) getContext(), true);
            }
        }
        pn pnVar = this.h0;
        if (k09.B(pnVar)) {
            pnVar.l(null);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.V && !this.m0 && !uo6.a0 && motionEvent.getAction() == 0 && (z0 = d7c.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.c0 = true;
            i6b i6bVar = this.W;
            q4b[] q4bVarArr = this.n;
            if (i6bVar == null) {
                this.a0 = null;
                this.W = new i6b(0);
                q4bVarArr[0].invalidate();
                invalidate();
            } else {
                this.W = null;
                ls4 ls4Var = new ls4();
                ls4Var.c = new ArrayList();
                ls4Var.d = new ArrayList();
                Paint paint = new Paint(1);
                ls4Var.b = paint;
                paint.setStrokeWidth(cn.M(1.5f));
                paint.setColor(d7c.v0(null, d7c.u8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) ls4Var.d).add(new ks4(ls4Var));
                }
                this.a0 = ls4Var;
                q4bVarArr[0].invalidate();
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
        q4b[] q4bVarArr;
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
            M = cn.M(this.T0 ? 24.0f : cn.S1() ? 26.0f : 18.0f);
        } else {
            ImageView imageView2 = this.e;
            imageView2.layout(0, statusBarInset, imageView2.getMeasuredWidth(), this.e.getMeasuredHeight() + statusBarInset);
            M = cn.M(this.T0 ? 76.0f : cn.S1() ? 80.0f : 72.0f);
        }
        int i10 = M + this.k1;
        s6 s6Var = this.I;
        if (s6Var != null && s6Var.getVisibility() != 8) {
            int M2 = this.I.o() ? cn.M(this.q0 ? 0.0f : cn.S1() ? 74.0f : 66.0f) : getMeasuredWidth() - this.I.getMeasuredWidth();
            s6 s6Var2 = this.I;
            s6Var2.layout(M2, statusBarInset, s6Var2.getMeasuredWidth() + M2, this.I.getMeasuredHeight() + statusBarInset);
        }
        int i11 = 0;
        while (true) {
            q4bVarArr = this.n;
            if (i11 >= 2) {
                break;
            }
            q4b q4bVar = q4bVarArr[i11];
            if (q4bVar != null && q4bVar.getVisibility() != 8) {
                if (this.C0) {
                    q4b q4bVar2 = this.r;
                    currentActionBarHeight = (q4bVar2 != null || q4bVar2.getVisibility() == 8) ? (getCurrentActionBarHeight() - q4bVarArr[i11].getTextHeight()) / 2 : cn.M((cn.S1() || getResources().getConfiguration().orientation != 2) ? 3.0f : 2.0f) + cn.M(2.0f) + (((getCurrentActionBarHeight() / 2) - q4bVarArr[i11].getTextHeight()) / 2);
                } else {
                    q4b q4bVar22 = this.r;
                    if (q4bVar22 != null) {
                    }
                }
                int measuredWidth2 = this.L0 ? (getMeasuredWidth() - q4bVarArr[i11].getMeasuredWidth()) / 2 : i10;
                q4b q4bVar3 = q4bVarArr[i11];
                int i12 = currentActionBarHeight + statusBarInset;
                q4bVar3.layout(measuredWidth2, i12 - q4bVar3.getPaddingTop(), q4bVarArr[i11].getMeasuredWidth() + measuredWidth2, q4bVarArr[i11].getPaddingBottom() + ((q4bVarArr[i11].getTextHeight() + i12) - q4bVarArr[i11].getPaddingTop()));
            }
            i11++;
        }
        if (this.D1 != null) {
            int currentActionBarHeight2 = ((((getCurrentActionBarHeight() / 2) - this.D1.getMeasuredHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - cn.M(2.0f);
            c6 c6Var = this.D1;
            int i13 = currentActionBarHeight2 + statusBarInset;
            c6Var.layout(i10, i13, c6Var.getMeasuredWidth() + i10, this.D1.getMeasuredHeight() + i13);
        }
        q4b q4bVar4 = this.r;
        if (q4bVar4 != null && q4bVar4.getVisibility() != 8) {
            int currentActionBarHeight3 = ((((getCurrentActionBarHeight() / 2) - this.r.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - cn.M(2.0f);
            int measuredWidth3 = this.L0 ? (getMeasuredWidth() - this.r.getMeasuredWidth()) / 2 : i10;
            q4b q4bVar5 = this.r;
            int i14 = currentActionBarHeight3 + statusBarInset;
            q4bVar5.layout(measuredWidth3, i14, q4bVar5.getMeasuredWidth() + measuredWidth3, this.r.getTextHeight() + i14);
        }
        q4b q4bVar6 = this.s;
        if (q4bVar6 != null && q4bVar6.getVisibility() != 8) {
            int currentActionBarHeight4 = (((getCurrentActionBarHeight() / 2) - this.s.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2);
            if (!cn.S1()) {
                int i15 = getResources().getConfiguration().orientation;
            }
            int M3 = currentActionBarHeight4 - cn.M(1.0f);
            q4b q4bVar7 = this.s;
            int i16 = M3 + statusBarInset;
            q4bVar7.layout(i10, i16, q4bVar7.getMeasuredWidth() + i10, this.s.getTextHeight() + i16);
        }
        yg0 yg0Var = this.f;
        if (yg0Var != null) {
            yg0Var.layout(cn.M(64.0f), ((getCurrentActionBarHeight() - this.f.getMeasuredHeight()) / 2) + statusBarInset, this.f.getMeasuredWidth() + cn.M(64.0f), ((this.f.getMeasuredHeight() + getCurrentActionBarHeight()) / 2) + statusBarInset);
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && childAt != q4bVarArr[0] && childAt != q4bVarArr[1] && childAt != this.D1 && childAt != this.r && childAt != this.I && childAt != this.e && childAt != this.s && childAt != this.f) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth4 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i18 = layoutParams.gravity;
                if (i18 == -1) {
                    i18 = 51;
                }
                int i19 = i18 & v28.w1;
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
        q4b[] q4bVarArr;
        q4b q4bVar;
        int i3;
        q4b q4bVar2;
        q4b q4bVar3;
        q4b q4bVar4;
        c6 c6Var;
        q4b q4bVar5;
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
            M = cn.M(cn.S1() ? 26.0f : 18.0f);
        } else {
            aVar.e.measure(View.MeasureSpec.makeMeasureSpec(cn.M(54.0f), TLObject.FLAG_30), makeMeasureSpec2);
            M = cn.M(cn.S1() ? 80.0f : 72.0f);
        }
        s6 s6Var = aVar.I;
        if (s6Var != null && s6Var.getVisibility() != 8) {
            float f = 66.0f;
            if (aVar.I.o() && !aVar.r0) {
                aVar.I.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), makeMeasureSpec2);
                int j = aVar.I.j();
                if (aVar.q0) {
                    f = 0.0f;
                } else if (cn.S1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(aVar.I.j() + (size - cn.M(f)), TLObject.FLAG_30);
                if (!aVar.H) {
                    aVar.I.q(-j);
                }
            } else if (aVar.r0) {
                if (aVar.q0) {
                    f = 0.0f;
                } else if (cn.S1()) {
                    f = 74.0f;
                }
                makeMeasureSpec = k09.g(f, size, TLObject.FLAG_30);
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
            q4bVarArr = aVar.n;
            if (i5 >= 2) {
                break;
            }
            q4b q4bVar6 = q4bVarArr[0];
            if ((q4bVar6 == null || q4bVar6.getVisibility() == 8) && ((q4bVar = aVar.r) == null || q4bVar.getVisibility() == 8)) {
                i3 = i4;
            } else {
                s6 s6Var2 = aVar.I;
                int measuredWidth = s6Var2 != null ? s6Var2.getMeasuredWidth() : 0;
                int max = Math.max(aVar.L0 ? size - (Math.max(M, (cn.M(16.0f) + measuredWidth) + aVar.e0) << i4) : jz6.z(16.0f, size - measuredWidth, M) - aVar.e0, 0);
                int i6 = 20;
                if (!aVar.C0 ? i5 == i4 : i5 == 0) {
                    if (aVar.A0 && aVar.B0) {
                        q4b q4bVar7 = q4bVarArr[i5];
                        i3 = i4;
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!cn.S1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        q4bVar7.setTextSize(i6);
                        q4bVar3 = q4bVarArr[i5];
                        if (q4bVar3 != null && q4bVar3.getVisibility() != 8) {
                            q4bVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(q4bVarArr[i5].getPaddingBottom() + q4bVarArr[i5].getPaddingTop() + cn.M(24.0f), TLObject.FLAG_31));
                            if (aVar.D0) {
                                q4bVarArr[i5].setPivotX(0.0f);
                                q4bVarArr[i5].setPivotY(0.0f);
                            } else {
                                CharSequence text = q4bVarArr[i5].getText();
                                q4b q4bVar8 = q4bVarArr[i5];
                                q4bVar8.setPivotX(q4bVar8.getTextPaint().measureText(text, 0, text.length()) / 2.0f);
                                q4bVarArr[i5].setPivotY(cn.M(24.0f) >> 1);
                            }
                        }
                        q4bVar4 = aVar.r;
                        if (q4bVar4 != null && q4bVar4.getVisibility() != 8) {
                            aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_31));
                        }
                        c6Var = aVar.D1;
                        if (c6Var != null) {
                            c6Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                        }
                        q4bVar5 = aVar.s;
                        if (q4bVar5 != null && q4bVar5.getVisibility() != 8) {
                            aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_31));
                        }
                    }
                }
                i3 = i4;
                q4b q4bVar9 = q4bVarArr[0];
                if (q4bVar9 == null || q4bVar9.getVisibility() == 8 || (q4bVar2 = aVar.r) == null || q4bVar2.getVisibility() == 8) {
                    q4b q4bVar10 = q4bVarArr[i5];
                    if (q4bVar10 != null && q4bVar10.getVisibility() != 8) {
                        q4b q4bVar11 = q4bVarArr[i5];
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!cn.S1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        q4bVar11.setTextSize(i6);
                    }
                    q4b q4bVar12 = aVar.r;
                    if (q4bVar12 != null && q4bVar12.getVisibility() != 8) {
                        aVar.r.setTextSize((cn.S1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                    q4b q4bVar13 = aVar.s;
                    if (q4bVar13 != null) {
                        q4bVar13.setTextSize((cn.S1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                } else {
                    q4b q4bVar14 = q4bVarArr[i5];
                    if (q4bVar14 != null) {
                        if (aVar.T0) {
                            i6 = 17;
                        } else if (!cn.S1()) {
                            i6 = 18;
                        }
                        q4bVar14.setTextSize(i6);
                    }
                    aVar.r.setTextSize(cn.S1() ? 16 : 14);
                    q4b q4bVar15 = aVar.s;
                    if (q4bVar15 != null) {
                        q4bVar15.setTextSize(cn.S1() ? 16 : 14);
                    }
                }
                q4bVar3 = q4bVarArr[i5];
                if (q4bVar3 != null) {
                    q4bVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(q4bVarArr[i5].getPaddingBottom() + q4bVarArr[i5].getPaddingTop() + cn.M(24.0f), TLObject.FLAG_31));
                    if (aVar.D0) {
                    }
                }
                q4bVar4 = aVar.r;
                if (q4bVar4 != null) {
                    aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_31));
                }
                c6Var = aVar.D1;
                if (c6Var != null) {
                }
                q4bVar5 = aVar.s;
                if (q4bVar5 != null) {
                    aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), TLObject.FLAG_31));
                }
            }
            i5++;
            i4 = i3;
        }
        int i7 = i4;
        yg0 yg0Var = aVar.f;
        if (yg0Var != null) {
            yg0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(42.0f), TLObject.FLAG_30));
        }
        int childCount = aVar.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = aVar.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != q4bVarArr[0] && childAt != q4bVarArr[i7] && childAt != aVar.D1 && childAt != aVar.r && childAt != aVar.I && childAt != aVar.e && childAt != aVar.s && childAt != aVar.f) {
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
        if (uo6.a0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new Fade());
        transitionSet.addTransition(new a6((byte) 0));
        this.D0 = false;
        transitionSet.setDuration(220L);
        transitionSet.setInterpolator((TimeInterpolator) k93.f);
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void q(boolean z) {
        cc2 cc2Var = this.W0;
        if (cc2Var == null) {
            return;
        }
        yb2 yb2Var = cc2Var.e;
        boolean z2 = yb2Var != null && yb2Var.getVisibility() == 0;
        int min = Math.min(getMeasuredWidth() - cn.M(116.0f), this.W0.getVisualWidth());
        gg4 gg4Var = this.q1;
        if (z) {
            float f = min;
            if ((gg4Var.h ? gg4Var.g : gg4Var.f) != f) {
                gg4Var.a(f);
            }
        } else {
            gg4Var.c(min);
        }
        this.r1.a(z2, z);
    }

    public final void r() {
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            int i = ((drawable instanceof ag0) || (drawable instanceof df7)) ? 2 : 0;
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
        int max = Math.max(0, s6Var != null ? (s6Var.getItemsWidth() - cn.M(1.0f)) - cn.M(1.0f) : 0);
        u5 u5Var = this.J;
        int max2 = Math.max(0, u5Var != null ? (u5Var.getItemsWidth() - cn.M(1.0f)) - cn.M(1.0f) : 0);
        Typeface typeface = cn.a;
        if (this.N) {
            max = max2;
        }
        this.t1.a(max > 0, this.y1);
        gg4 gg4Var = this.s1;
        float f = max;
        if ((gg4Var.h ? gg4Var.g : gg4Var.f) != f) {
            if (this.y1) {
                gg4Var.a(f);
            } else {
                gg4Var.c(f);
            }
        }
    }

    public void setActionBarMenuOnItemClick(d6 d6Var) {
        this.y0 = d6Var;
    }

    public void setActionModeColor(int i) {
        u5 u5Var = this.J;
        if (u5Var != null) {
            e8c e8cVar = f8c.a;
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
            f8c.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(tfa tfaVar) {
        int i = d7c.U6;
        int i2 = d7c.m8;
        this.G1 = i;
        this.H1 = i2;
        this.F1 = cn.S1();
        o();
        hj2 hj2Var = new hj2(this, tfaVar, (byte) 18);
        tfaVar.P.add(hj2Var);
        if (this.E1) {
            hj2Var.run();
            return;
        }
        this.E1 = true;
        boolean canScrollVertically = tfaVar.canScrollVertically(-1);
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
            y();
        }
        this.e.setVisibility(drawable == null ? 8 : 0);
        ImageView imageView = this.e;
        this.h = drawable;
        imageView.setImageDrawable(drawable);
        if (drawable instanceof ag0) {
            ag0 ag0Var = (ag0) drawable;
            ag0Var.c(false, E() ? 1.0f : 0.0f);
            ag0Var.b(this.w0);
            ag0Var.a(this.v0);
        } else if (drawable instanceof df7) {
            df7 df7Var = (df7) drawable;
            df7Var.k = this.y;
            df7Var.j = this.v0;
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
            y();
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
            if (drawable instanceof df7) {
                ((df7) drawable).k = i;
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
        q4b[] q4bVarArr = this.n;
        int length = q4bVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            q4b q4bVar = q4bVarArr[i];
            if (q4bVar != null) {
                q4bVar.setGravity(z ? 17 : 19);
            }
            i++;
        }
        q4b q4bVar2 = this.r;
        if (q4bVar2 != null) {
            q4bVar2.setGravity(z ? 17 : 19);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(cc2 cc2Var) {
        this.W0 = cc2Var;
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
        ho0 ho0Var = this.a;
        if (ho0Var == null || ho0Var.c == i) {
            return;
        }
        ho0Var.setAlpha(i);
        invalidate();
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.M0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.Q = z;
    }

    @Override // kf7
    public void setMenuGlassFrostedProgress(float f) {
        gb5 gb5Var = this.b1;
        if (gb5Var != null) {
            gb5Var.l(f);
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
        q4b[] q4bVarArr = this.n;
        q4b q4bVar = q4bVarArr[0];
        if (q4bVar != null) {
            q4bVar.setRightDrawableOnClick(onClickListener);
        }
        q4b q4bVar2 = q4bVarArr[1];
        if (q4bVar2 != null) {
            q4bVar2.setRightDrawableOnClick(this.i0);
        }
    }

    public void setSearchAvatarImageView(yg0 yg0Var) {
        yg0 yg0Var2 = this.f;
        if (yg0Var2 != yg0Var) {
            if (yg0Var2 != null) {
                removeView(yg0Var2);
            }
            this.f = yg0Var;
            if (yg0Var != null) {
                addView(yg0Var);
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

    public void setSearchFilter(lq4 lq4Var) {
        s6 s6Var = this.I;
        if (s6Var != null) {
            s6Var.setFilter(lq4Var);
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
            A();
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
            A();
        }
        f8c.q(this.r);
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
        q4b[] q4bVarArr = this.n;
        if (q4bVarArr[0] == null) {
            B(0);
        }
        this.z0 = i;
        f8c.q(q4bVarArr[0]);
        q4bVarArr[0].setTextColor(i);
        q4bVarArr[0].setEmojiColor(i);
        q4b q4bVar = q4bVarArr[1];
        if (q4bVar != null) {
            f8c.q(q4bVar);
            q4bVarArr[1].setTextColor(i);
            q4bVarArr[1].setEmojiColor(i);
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

    @Override // w6c
    public final void updateColors() {
        o();
        ho0 ho0Var = this.a;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
        ho0 ho0Var2 = this.c;
        if (ho0Var2 != null) {
            ho0Var2.updateColors();
        }
        ho0 ho0Var3 = this.b;
        if (ho0Var3 != null) {
            ho0Var3.updateColors();
        }
        c6 c6Var = this.D1;
        if (c6Var != null) {
            c6Var.b();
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
        u5Var2.setTranslationX(this.T0 ? -cn.M(10.0f) : 0.0f);
        this.J.setGlassMode(this.T0);
        u5 u5Var3 = this.J;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.T0) {
            f8c.h(d7c.q8, this.N0, this.J);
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

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        invalidate();
    }

    public final void x() {
        if (this.s != null) {
            return;
        }
        q4b q4bVar = new q4b(getContext());
        this.s = q4bVar;
        q4bVar.setGravity(3);
        this.s.setVisibility(8);
        f8c.W(this.s, d7c.v8, this.N0);
        addView(this.s, 0, eff.e(-2, -2, 51));
    }

    public final void y() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(d7c.d0(this.t0, 1, -1));
        this.e.setPadding(cn.M(1.0f), 0, 0, 0);
        addView(this.e, eff.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(uo6.M0(2131754874, null));
    }

    public final s6 z() {
        s6 s6Var = this.I;
        if (s6Var != null) {
            return s6Var;
        }
        s6 s6Var2 = new s6(getContext(), this);
        this.I = s6Var2;
        addView(s6Var2, 0, eff.e(-2, -1, 5));
        return this.I;
    }

    @Override // kf7
    public View getMenuHostView() {
        return this;
    }

    @Override // fg4
    public final void u0(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        K(recyclerView, d7c.U6, d7c.m8);
    }
}

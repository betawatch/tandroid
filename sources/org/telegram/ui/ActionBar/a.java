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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class a extends FrameLayout implements y94, xsb, s57 {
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
    public final atb K0;
    public boolean L;
    public wra L0;
    public boolean M;
    public boolean M0;
    public boolean N;
    public final Paint N0;
    public boolean O;
    public final Rect O0;
    public int P;
    public final wj4 P0;
    public AnimatorSet Q;
    public boolean Q0;
    public View[] R;
    public boolean R0;
    public boolean S;
    public boolean S0;
    public wsa T;
    public g92 T0;
    public pl4 U;
    public boolean U0;
    public Paint.FontMetricsInt V;
    public wl0 V0;
    public boolean W;
    public zl0 W0;
    public wl0 X0;
    public e25 Y0;
    public int Z0;
    public ul0 a;
    public Rect a0;
    public uqa a1;
    public ul0 b;
    public int b0;
    public r7 b1;
    public ul0 c;
    public boolean c0;
    public final RectF c1;
    public final rn5 d;
    public CharSequence d0;
    public boolean d1;
    public ImageView e;
    public tl e0;
    public Runnable e1;
    public ne0 f;
    public View.OnClickListener f0;
    public v89 f1;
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
    public final era[] n;
    public boolean n0;
    public final z94 n1;
    public boolean o0;
    public final qm0 o1;
    public float p0;
    public final z94 p1;
    public int q0;
    public final qm0 q1;
    public era r;
    public int r0;
    public int r1;
    public era s;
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

    public a(Context context, atb atbVar) {
        super(context);
        this.d = rn5.a;
        this.n = new era[2];
        this.J = true;
        this.L = true;
        this.N = true;
        this.h0 = new Object[3];
        this.l0 = true;
        this.m0 = or7.d4;
        this.w0 = 0;
        this.N0 = new Paint();
        this.O0 = new Rect();
        this.P0 = new wj4(this);
        this.c1 = new RectF();
        this.k1 = -1;
        q53 q53Var = q53.h;
        this.n1 = new z94(0, this, q53Var, 380L);
        this.o1 = new qm0(0, this, q53Var, 380L, false);
        this.p1 = new z94(0, this, q53Var, 320L);
        this.q1 = new qm0(0, this, q53Var, 320L, false);
        this.x1 = true;
        this.z1 = or7.d4;
        this.F1 = true;
        this.G1 = 1.0f;
        this.K0 = atbVar;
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
        if (gl.P1()) {
            return gl.M(58.0f);
        }
        Point point = gl.q;
        return point.x > point.y ? gl.M(48.0f) : gl.M(56.0f);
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
        era[] eraVarArr = this.n;
        if (!z) {
            era eraVar = eraVarArr[0];
            if (eraVar != null) {
                arrayList.add(ObjectAnimator.ofFloat(eraVar, (Property<era, Float>) property, 1.0f));
            }
            if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<era, Float>) property, 1.0f));
            }
        }
        r6 r6Var = this.F;
        if (r6Var != null) {
            arrayList.add(ObjectAnimator.ofFloat(r6Var, (Property<r6, Float>) property, 1.0f));
        }
        int i3 = this.y;
        if (i3 == 0 || this.Q0) {
            or7.e().k(or7.u4, new Object[0]);
        } else if (yn2.h(i3) < 0.699999988079071d) {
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
            era eraVar2 = eraVarArr[0];
            if (eraVar2 != null) {
                eraVar2.setVisibility(0);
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
            if (drawable instanceof qd0) {
                ((qd0) drawable).c(true, 0.0f);
            }
            this.e.setBackgroundDrawable(etb.f0(this.q0, 1, -1));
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
            era eraVar = this.n[0];
            if (eraVar != null) {
                arrayList.add(eraVar);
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
        ne0 ne0Var = this.f;
        if (ne0Var != null) {
            ne0Var.setVisibility(0);
            this.g1.playTogether(ObjectAnimator.ofFloat(this.f, (Property<ne0, Float>) property, z ? 1.0f : 0.0f));
        }
        this.A0 = true;
        requestLayout();
        this.g1.addListener(new x5(this, arrayList, z, F));
        this.g1.setDuration(150L).start();
        ImageView imageView = this.e;
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof l57) {
                l57 l57Var = (l57) drawable;
                l57Var.h = true;
                l57Var.a(true, z ? 1.0f : 0.0f);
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

    public final void I() {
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
                            r6Var.b.G(r7Var.T(z2));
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
        this.C1 = gl.P1();
        yf2 yf2Var = new yf2(this, recyclerView, (byte) 19);
        recyclerView.j(new y(yf2Var, (byte) 1));
        if (this.B1) {
            yf2Var.run();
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
                imageView.setBackgroundDrawable(etb.f0(i, 1, -1));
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
            imageView2.setBackgroundDrawable(etb.f0(i, 1, -1));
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
                if (drawable instanceof qd0) {
                    ((qd0) drawable).b(i);
                } else if ((drawable instanceof BitmapDrawable) || (drawable instanceof VectorDrawable)) {
                    this.e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
                }
            }
        } else {
            this.s0 = i;
            ImageView imageView2 = this.e;
            if (imageView2 != null && i != 0) {
                Drawable drawable2 = imageView2.getDrawable();
                if (drawable2 instanceof qd0) {
                    ((qd0) drawable2).a(i);
                } else if (drawable2 instanceof l57) {
                    ((l57) drawable2).j = i;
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

    public final void Q(CharSequence charSequence, tl tlVar) {
        era[] eraVarArr = this.n;
        if (charSequence != null && eraVarArr[0] == null) {
            z(0);
        }
        era eraVar = eraVarArr[0];
        if (eraVar != null) {
            eraVar.setVisibility((charSequence == null || this.o0) ? 4 : 0);
            era eraVar2 = eraVarArr[0];
            this.d0 = charSequence;
            eraVar2.k(charSequence);
            if (this.D0) {
                tl tlVar2 = this.e0;
                if (zo8.A(tlVar2)) {
                    tlVar2.l(null);
                }
            }
            era eraVar3 = eraVarArr[0];
            this.e0 = tlVar;
            eraVar3.i(tlVar);
            if (this.D0) {
                tl tlVar3 = this.e0;
                if (zo8.A(tlVar3)) {
                    tlVar3.l(eraVarArr[0]);
                }
            }
            eraVarArr[0].setRightDrawableOnClick(this.f0);
        }
        this.z0 = false;
    }

    public final void R(CharSequence charSequence, boolean z, long j, q53 q53Var) {
        era[] eraVarArr = this.n;
        byte b = 0;
        if (eraVarArr[0] == null || charSequence == null) {
            setTitle(charSequence);
            return;
        }
        boolean z2 = this.x0 && !TextUtils.isEmpty(this.B0);
        if (z2) {
            if (this.r.getVisibility() != 0) {
                this.r.setVisibility(0);
                this.r.setAlpha(0.0f);
            }
            zo8.s(this.r.animate(), z ? 0.0f : 1.0f, 220L);
        }
        era eraVar = eraVarArr[1];
        if (eraVar != null) {
            if (eraVar.getParent() != null) {
                ((ViewGroup) eraVarArr[1].getParent()).removeView(eraVarArr[1]);
            }
            eraVarArr[1] = null;
        }
        eraVarArr[1] = eraVarArr[0];
        eraVarArr[0] = null;
        setTitle(charSequence);
        this.z0 = z;
        eraVarArr[0].setAlpha(0.0f);
        if (!z2) {
            era eraVar2 = eraVarArr[0];
            int M = gl.M(20.0f);
            if (!z) {
                M = -M;
            }
            eraVar2.setTranslationY(M);
        }
        ViewPropertyAnimator duration = eraVarArr[0].animate().alpha(1.0f).translationY(0.0f).setDuration(j);
        if (q53Var != null) {
            duration.setInterpolator(q53Var);
        }
        duration.start();
        this.y0 = true;
        ViewPropertyAnimator alpha = eraVarArr[1].animate().alpha(0.0f);
        if (!z2) {
            int M2 = gl.M(20.0f);
            if (z) {
                M2 = -M2;
            }
            alpha.translationY(M2);
        }
        if (q53Var != null) {
            alpha.setInterpolator(q53Var);
        }
        alpha.setDuration(j).setListener(new y5(this, z2, z, b)).start();
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(String str, int i, Runnable runnable) {
        CharSequence charSequence;
        boolean z;
        CharSequence charSequence2;
        a3d a3dVar;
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
        if (this.A1 != null) {
            this.A1.a(i == 2131751762 ? gl.F2(ue6.M0(2131743753, null), true, gl.M(2.6666667f), gl.M(2.0f)) : null, true);
        }
        if (str != null) {
            charSequence = ue6.M0(i, str);
        } else {
            CharSequence charSequence3 = this.d0;
            tlVar = this.e0;
            charSequence = charSequence3;
        }
        wj4 wj4Var = this.P0;
        if (str == null || (indexOf = TextUtils.indexOf(charSequence, "...")) < 0) {
            z = false;
            charSequence2 = charSequence;
        } else {
            SpannableString valueOf = SpannableString.valueOf(charSequence);
            wj4Var.M(valueOf, indexOf);
            z = true;
            charSequence2 = valueOf;
        }
        this.j0 = str != null;
        era[] eraVarArr = this.n;
        if ((charSequence2 == null || eraVarArr[0] != 0) && getMeasuredWidth() != 0 && ((a3dVar = eraVarArr[0]) == 0 || a3dVar.getVisibility() == 0)) {
            a3d a3dVar2 = eraVarArr[0];
            if (a3dVar2 != 0) {
                a3dVar2.animate().cancel();
                a3d a3dVar3 = eraVarArr[1];
                if (a3dVar3 != 0) {
                    a3dVar3.animate().cancel();
                }
                if (eraVarArr[1] == 0) {
                    z(1);
                }
                eraVarArr[1].k(charSequence2);
                eraVarArr[1].setDrawablePadding(gl.M(4.0f));
                eraVarArr[1].i(tlVar);
                eraVarArr[1].setRightDrawableOnClick(this.f0);
                if (zo8.A(tlVar)) {
                    tlVar.l(eraVarArr[1]);
                }
                if (z) {
                    wj4Var.e(eraVarArr[1]);
                }
                this.j1 = true;
                float alpha = eraVarArr[0].getAlpha();
                a3d a3dVar4 = eraVarArr[1];
                eraVarArr[1] = eraVarArr[0];
                eraVarArr[0] = a3dVar4;
                a3dVar4.setAlpha(0.0f);
                eraVarArr[0].setTranslationY(-gl.M(20.0f));
                eraVarArr[0].animate().alpha(alpha).translationY(0.0f).setDuration(220L).start();
                ViewPropertyAnimator alpha2 = eraVarArr[1].animate().alpha(0.0f);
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
            z(0);
            if (this.S) {
                eraVarArr[0].invalidate();
                invalidate();
            }
            eraVarArr[0].k(charSequence2);
            eraVarArr[0].setDrawablePadding(gl.M(4.0f));
            eraVarArr[0].i(tlVar);
            eraVarArr[0].setRightDrawableOnClick(this.f0);
            if (zo8.A(tlVar)) {
                tlVar.l(eraVarArr[0]);
            }
            if (z) {
                wj4Var.e(eraVarArr[0]);
            } else {
                wj4Var.F(eraVarArr[0]);
            }
        }
        if (runnable == null) {
            runnable = this.i0;
        }
        this.k0 = runnable;
    }

    public final void T(wl0 wl0Var, zl0 zl0Var, boolean z) {
        setBackground(null);
        setClipChildren(false);
        this.Q0 = true;
        this.S0 = z;
        this.V0 = wl0Var;
        this.W0 = zl0Var;
        ul0 c = wl0Var.c(this, null, false);
        c.q(zl0Var);
        c.r(gl.M(6.0f));
        this.a = c;
        if (z) {
            c.t(gl.M(18.33f), gl.M(23.0f), gl.M(23.0f), gl.M(18.33f));
        } else {
            c.s(gl.M(23.0f));
        }
        ul0 c2 = wl0Var.c(this, null, false);
        c2.q(zl0Var);
        zo8.r(c2, gl.M(23.0f), 6.0f);
        this.b = c2;
        ul0 c3 = wl0Var.c(this, null, false);
        c3.q(zl0Var);
        zo8.r(c3, gl.M(23.0f), 6.0f);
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

    public boolean U(View view) {
        if (this.M) {
            era[] eraVarArr = this.n;
            if (view == eraVarArr[0] || view == eraVarArr[1] || view == this.r || view == this.F || view == this.e || view == this.s || view == this.G0) {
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
                era eraVar = this.n[0];
                if (eraVar != null) {
                    arrayList.add(ObjectAnimator.ofFloat(eraVar, (Property<era, Float>) property, 0.0f));
                }
                if (this.r != null && !TextUtils.isEmpty(this.B0)) {
                    arrayList.add(ObjectAnimator.ofFloat(this.r, (Property<era, Float>) property, 0.0f));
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
            or7.e().k(or7.u4, new Object[0]);
        } else if (yn2.h(i) < 0.699999988079071d) {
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
            if (drawable instanceof qd0) {
                ((qd0) drawable).c(true, 1.0f);
            }
            this.e.setBackgroundDrawable(etb.f0(this.r0, 1, -1));
        }
    }

    public final void W() {
        boolean z = this.D0 && this.E0;
        if (this.F0 != z) {
            this.F0 = z;
            wj4 wj4Var = this.P0;
            if (!z) {
                wj4Var.a = false;
                ((AnimatorSet) wj4Var.d).cancel();
                return;
            }
            wj4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) wj4Var.d;
            if (animatorSet.isRunning()) {
                return;
            }
            animatorSet.start();
        }
    }

    @Override // s57
    public final boolean a() {
        return false;
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(this.E1));
        hashSet.add(Integer.valueOf(this.D1));
    }

    @Override // s57
    public final void b(uqa uqaVar, r7 r7Var) {
        this.a1 = uqaVar;
        this.b1 = r7Var;
        invalidate();
    }

    @Override // s57
    public final boolean c(r7 r7Var, RectF rectF) {
        int M = gl.M(6.0f);
        if (r7Var.getParent() == this.F && this.c != null && !this.w1 && !this.R0 && this.m1 == 0.0f && getActionModeFactor() == 0.0f && !this.c.getBounds().isEmpty()) {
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

    @Override // s57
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
        ul0 ul0Var;
        boolean z;
        r7 r7Var;
        era[] eraVarArr;
        era eraVar;
        Canvas canvas2 = canvas;
        int M = gl.M(6.0f);
        int M2 = gl.M(46.0f);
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
        ul0 ul0Var2 = this.a;
        qm0 qm0Var = this.q1;
        if (ul0Var2 == null || this.R0 || !this.x1) {
            f = 1.0f;
        } else {
            if (!this.I0 || (eraVar = (eraVarArr = this.n)[0]) == null || eraVar.getVisibility() != 0) {
                f = 1.0f;
                int i5 = ((this.t1 || this.u1) ? i2 > 0 ? M : 0 : (int) (M * qm0Var.e)) + i2;
                int i6 = M + M2;
                int max = Math.max(i5, i6);
                i = 2;
                g92 g92Var = this.T0;
                qm0 qm0Var2 = this.o1;
                int V1 = gl.V1(g92Var == null ? 0.0f : 1.0f - qm0Var2.e, i5, max);
                int V12 = gl.V1(this.T0 != null ? 1.0f - qm0Var2.e : 0.0f, z2 ? i6 : 0, i6);
                int width = getWidth() - V1;
                int i7 = width - V12;
                if (this.T0 != null) {
                    int V13 = gl.V1(Math.max(this.m1, actionModeFactor), Math.min(i7, ((int) this.n1.f) + i3), i7);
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
                ul0Var = this.b;
                if (ul0Var != null && z2) {
                    ul0Var.setBounds(0, height, M2 + i3, i4);
                    this.b.draw(canvas2);
                }
                if (this.c != null && i2 > 0 && !this.R0 && !this.w1 && ((r7Var = this.b1) == null || r7Var.getParent() != this.F || !c(this.b1, this.c1))) {
                    this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
                    this.c.setAlpha(!this.t1 ? 255 : (int) (qm0Var.e * 255.0f));
                    this.c.draw(canvas2);
                }
                if (this.M0 && this.y != 0) {
                    this.O0.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                    int i8 = this.y;
                    Paint paint = this.N0;
                    paint.setColor(i8);
                    z = this.B1;
                    wra wraVar = this.L0;
                    if (z) {
                        canvas2 = canvas;
                        wraVar.H(canvas2, getY(), this.O0, paint, true);
                    } else {
                        float y = getY();
                        float f2 = f - (this.C1 ? f : this.G1);
                        wraVar.getClass();
                        wraVar.I(canvas2, y, this.O0, paint, true, gl.V1(f2, or7.d4, Color.alpha(etb.v0((wra.E() && wja.o() == i) ? etb.og : etb.pg, wraVar.getResourceProvider()))));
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
            int M4 = gl.M(48.0f) + ((int) Math.ceil(eraVarArr[0].getTextWidth())) + i3;
            int round = Math.round(eraVarArr[0].getTranslationX()) + ((getWidth() - M4) / 2);
            this.a.setBounds(round, height, M4 + round, i4);
            if (!this.U0) {
                this.a.draw(canvas2);
            }
        }
        i = 2;
        ul0Var = this.b;
        if (ul0Var != null) {
            ul0Var.setBounds(0, height, M2 + i3, i4);
            this.b.draw(canvas2);
        }
        if (this.c != null) {
            this.c.setBounds((getWidth() - Math.max(M2, i2)) - i3, height, getWidth(), i4);
            this.c.setAlpha(!this.t1 ? 255 : (int) (qm0Var.e * 255.0f));
            this.c.draw(canvas2);
        }
        if (this.M0) {
            this.O0.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
            int i82 = this.y;
            Paint paint2 = this.N0;
            paint2.setColor(i82);
            z = this.B1;
            wra wraVar2 = this.L0;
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
            View A = A(this, f, f2, this.T0);
            if (A == null) {
                A = A(this, f, f2, null);
            }
            ul0 ul0Var = this.a;
            boolean z = ul0Var != null && ul0Var.getBounds().contains(x, y);
            if (A != null && A != this.T0) {
                ul0 ul0Var2 = this.b;
                boolean z2 = z | (ul0Var2 != null && ul0Var2.getBounds().contains(x, y));
                ul0 ul0Var3 = this.c;
                z = z2 | (ul0Var3 != null && ul0Var3.getBounds().contains(x, y));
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
        ol4 ol4Var;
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
        if (this.S && !this.j0 && !ue6.a0) {
            era[] eraVarArr = this.n;
            if ((view == eraVarArr[0] || view == eraVarArr[1] || (view == this.G0 && this.H0)) && (z0 = etb.z0()) != null) {
                era eraVar = view == this.G0 ? eraVarArr[0] : (era) view;
                if (eraVar != null && eraVar.getVisibility() == 0 && (eraVar.getText() instanceof String)) {
                    TextPaint textPaint = eraVar.getTextPaint();
                    textPaint.getFontMetricsInt(this.V);
                    textPaint.getTextBounds((String) eraVar.getText(), 0, 1, this.a0);
                    int width = ((this.a0.width() - (z0.getIntrinsicWidth() + etb.D1)) / 2) + eraVar.getTextStartX() + etb.D1;
                    f = 255.0f;
                    f2 = 1.0f;
                    int textStartY = eraVar.getTextStartY() + etb.E1 + ((int) Math.ceil((eraVar.getTextHeight() - this.a0.height()) / 2.0f)) + ((int) ((1.0f - this.G0.getScaleY()) * gl.M(8.0f)));
                    z0.setBounds(width, textStartY - z0.getIntrinsicHeight(), z0.getIntrinsicWidth() + width, textStartY);
                    z0.setAlpha((int) (eraVar.getAlpha() * this.G0.getAlpha() * 255.0f));
                    z0.draw(canvas);
                    if (this.j1) {
                        view.invalidate();
                        invalidate();
                    }
                } else {
                    f = 255.0f;
                    f2 = 1.0f;
                }
                if (etb.G1) {
                    if (this.T == null) {
                        this.T = new wsa(0);
                    }
                } else if (!this.W && this.T != null) {
                    this.T = null;
                }
                wsa wsaVar = this.T;
                if (wsaVar != null) {
                    wsaVar.b(canvas, this);
                } else {
                    pl4 pl4Var = this.U;
                    if (pl4Var != null) {
                        ArrayList arrayList = (ArrayList) pl4Var.d;
                        ArrayList arrayList2 = (ArrayList) pl4Var.c;
                        if (canvas != null) {
                            int size = arrayList2.size();
                            for (int i = 0; i < size; i++) {
                                ol4 ol4Var2 = (ol4) arrayList2.get(i);
                                Paint paint = (Paint) ol4Var2.k.b;
                                paint.setColor(ol4Var2.j);
                                paint.setStrokeWidth(gl.M(1.5f) * ol4Var2.i);
                                paint.setAlpha((int) (ol4Var2.f * f));
                                canvas.drawPoint(ol4Var2.a, ol4Var2.b, paint);
                            }
                            SecureRandom secureRandom = Utilities.b;
                            if (secureRandom.nextBoolean() && arrayList2.size() + 8 < 150) {
                                int i2 = gl.m;
                                float nextFloat = secureRandom.nextFloat() * getMeasuredWidth();
                                float f3 = 20.0f;
                                float nextFloat2 = (secureRandom.nextFloat() * rw6.y(20.0f, getMeasuredHeight(), i2)) + i2;
                                int nextInt = secureRandom.nextInt(4);
                                int i3 = nextInt != 0 ? nextInt != 1 ? nextInt != 2 ? nextInt != 3 ? -5752 : -15088582 : -207021 : -843755 : -13357350;
                                int i4 = 0;
                                while (i4 < 8) {
                                    SecureRandom secureRandom2 = Utilities.b;
                                    float f4 = f3;
                                    boolean z4 = drawChild;
                                    double nextInt2 = (secureRandom2.nextInt(or7.s4) - 225) * 0.017453292519943295d;
                                    boolean z5 = z3;
                                    int i5 = i3;
                                    float cos = (float) Math.cos(nextInt2);
                                    float sin = (float) Math.sin(nextInt2);
                                    if (arrayList.isEmpty()) {
                                        ol4Var = new ol4(pl4Var);
                                    } else {
                                        ol4Var = (ol4) arrayList.get(0);
                                        arrayList.remove(0);
                                    }
                                    ol4Var.a = nextFloat;
                                    ol4Var.b = nextFloat2;
                                    ol4Var.c = cos * 1.5f;
                                    ol4Var.d = sin;
                                    i3 = i5;
                                    ol4Var.j = i3;
                                    float f5 = f2;
                                    ol4Var.f = f5;
                                    ol4Var.h = 0.0f;
                                    ol4Var.i = Math.max(f5, secureRandom2.nextFloat() * 1.5f);
                                    ol4Var.g = secureRandom2.nextInt(1000) + 1000;
                                    ol4Var.e = (secureRandom2.nextFloat() * 4.0f) + f4;
                                    arrayList2.add(ol4Var);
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
                            long min = Math.min(17L, currentTimeMillis - pl4Var.a);
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                ol4 ol4Var3 = (ol4) arrayList2.get(i6);
                                float f6 = ol4Var3.h;
                                float f7 = ol4Var3.g;
                                if (f6 >= f7) {
                                    if (arrayList.size() < 40) {
                                        arrayList.add(ol4Var3);
                                    }
                                    arrayList2.remove(i6);
                                    i6--;
                                    size2--;
                                    z2 = z6;
                                } else {
                                    z2 = z6;
                                    ol4Var3.f = 1.0f - gl.F.getInterpolation(f6 / f7);
                                    float f8 = ol4Var3.a;
                                    float f9 = ol4Var3.c;
                                    float f10 = ol4Var3.e;
                                    float f11 = min;
                                    ol4Var3.a = rw6.d(f9 * f10, f11, 500.0f, f8);
                                    float f12 = ol4Var3.b;
                                    float f13 = ol4Var3.d;
                                    ol4Var3.b = (((f10 * f13) * f11) / 500.0f) + f12;
                                    ol4Var3.d = (f11 / 100.0f) + f13;
                                    ol4Var3.h += f11;
                                }
                                i6++;
                                z6 = z2;
                            }
                            pl4Var.a = currentTimeMillis;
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

    @Override // s57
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

    @Override // s57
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

    public era getAdditionalSubtitleTextView() {
        return this.s;
    }

    public ImageView getBackButton() {
        return this.e;
    }

    public Drawable getBackButtonDrawable() {
        return this.h;
    }

    public rn5 getBackButtonState() {
        return this.d;
    }

    public int getBackgroundColor() {
        return this.y;
    }

    @Override // s57
    public int getButtonsGlassBackgroundColor() {
        zl0 zl0Var = this.W0;
        if (zl0Var != null) {
            return zl0Var.a(zl0Var.e);
        }
        return 0;
    }

    @Override // s57
    public ml0 getButtonsGlassColorProvider() {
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

    @Override // s57
    public int getMenuAnchorTint() {
        return 0;
    }

    @Override // s57
    public int getMenuDimAlpha() {
        return -1;
    }

    @Override // s57
    public int getMenuExtraBelow() {
        return 0;
    }

    @Override // s57
    public ml0 getMenuGlassColorProvider() {
        return this.W0;
    }

    @Override // s57
    public int getMenuMaxHeight() {
        return 0;
    }

    @Override // s57
    public atb getMenuResourcesProvider() {
        return this.K0;
    }

    @Override // s57
    public int getMenuRise() {
        return this.Z0;
    }

    @Override // s57
    public View getMenuView() {
        return this.F;
    }

    public boolean getOccupyStatusBar() {
        return this.J;
    }

    @Override // s57
    public uqa getOpenMenuOverlay() {
        return this.a1;
    }

    public ne0 getSearchAvatarImageView() {
        return this.f;
    }

    public int getShadowAlpha() {
        return this.m0;
    }

    public int getStatusBarInset() {
        int i = this.k1;
        return i >= 0 ? i : gl.m;
    }

    public String getSubtitle() {
        CharSequence charSequence;
        if (this.r == null || (charSequence = this.B0) == null) {
            return null;
        }
        return charSequence.toString();
    }

    public int getSubtitleColorInternal() {
        era eraVar = this.r;
        if (eraVar != null) {
            return eraVar.getTextColor();
        }
        return 0;
    }

    public era getSubtitleTextView() {
        return this.r;
    }

    public String getTitle() {
        era eraVar = this.n[0];
        if (eraVar == null) {
            return null;
        }
        return eraVar.getText().toString();
    }

    public int getTitleColorToSet() {
        return this.w0;
    }

    public Paint.FontMetricsInt getTitleFontMetricsInt() {
        era eraVar = this.n[0];
        if (eraVar != null) {
            return eraVar.getPaint().getFontMetricsInt();
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(gl.M((gl.P1() || getResources().getConfiguration().orientation != 2) ? 20.0f : 18.0f));
        return textPaint.getFontMetricsInt();
    }

    public era getTitleTextView() {
        return this.n[0];
    }

    public era getTitleTextView2() {
        return this.n[1];
    }

    public FrameLayout getTitlesContainer() {
        return this.G0;
    }

    @Override // s57
    public final boolean h() {
        return false;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // s57
    public final boolean i() {
        return false;
    }

    @Override // s57
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override // s57
    public final ul0 k(uqa uqaVar) {
        wl0 wl0Var = this.X0;
        if (wl0Var == null) {
            wl0Var = this.V0;
        }
        if (wl0Var == null) {
            return null;
        }
        ul0 c = wl0Var.c(uqaVar, null, false);
        c.q(this.W0);
        zo8.r(c, gl.M(23.0f), 6.0f);
        return c;
    }

    @Override // s57
    public final boolean l() {
        return false;
    }

    public final void m() {
        if (this.B1) {
            float f = this.C1 ? 1.0f : this.G1;
            int i = this.E1;
            atb atbVar = this.K0;
            int v0 = i == -1 ? 0 : etb.v0(i, atbVar);
            int i2 = this.D1;
            int v02 = i2 == -1 ? 0 : etb.v0(i2, atbVar);
            if (v02 == 0) {
                v02 = yn2.o(v0, 0);
            }
            if (v0 == 0) {
                v0 = yn2.o(v02, 0);
            }
            setBackgroundColor(yn2.f(f, v0, v02));
            setShadowAlpha((int) ((1.0f - f) * 255.0f));
            if (this.M0) {
                invalidate();
            }
        }
    }

    public final void n() {
        if (ue6.a0) {
            return;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new Fade());
        transitionSet.addTransition(new a6((byte) 0));
        this.A0 = false;
        transitionSet.setDuration(220L);
        transitionSet.setInterpolator((TimeInterpolator) q53.f);
        TransitionManager.beginDelayedTransition(this, transitionSet);
    }

    public final void o(boolean z) {
        g92 g92Var = this.T0;
        if (g92Var == null) {
            return;
        }
        c92 c92Var = g92Var.e;
        boolean z2 = c92Var != null && c92Var.getVisibility() == 0;
        int min = Math.min(getMeasuredWidth() - gl.M(116.0f), this.T0.getVisualWidth());
        z94 z94Var = this.n1;
        if (z) {
            float f = min;
            if ((z94Var.h ? z94Var.g : z94Var.f) != f) {
                z94Var.a(f);
            }
        } else {
            z94Var.c(min);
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
                or7.e().k(or7.u4, new Object[0]);
            } else if (yn2.h(i) < 0.699999988079071d) {
                gl.l3((Activity) getContext(), false);
            } else {
                gl.l3((Activity) getContext(), true);
            }
        }
        tl tlVar = this.e0;
        if (zo8.A(tlVar)) {
            tlVar.l(this.n[0]);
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
                or7.e().k(or7.u4, new Object[0]);
            } else if (yn2.h(i) < 0.699999988079071d) {
                gl.l3((Activity) getContext(), false);
            } else {
                gl.l3((Activity) getContext(), true);
            }
        }
        tl tlVar = this.e0;
        if (zo8.A(tlVar)) {
            tlVar.l(null);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Drawable z0;
        if (this.S && !this.j0 && !ue6.a0 && motionEvent.getAction() == 0 && (z0 = etb.z0()) != null && z0.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            this.W = true;
            wsa wsaVar = this.T;
            era[] eraVarArr = this.n;
            if (wsaVar == null) {
                this.U = null;
                this.T = new wsa(0);
                eraVarArr[0].invalidate();
                invalidate();
            } else {
                this.T = null;
                pl4 pl4Var = new pl4();
                pl4Var.c = new ArrayList();
                pl4Var.d = new ArrayList();
                Paint paint = new Paint(1);
                pl4Var.b = paint;
                paint.setStrokeWidth(gl.M(1.5f));
                paint.setColor(etb.w0(null, etb.A8, false) & (-1644826));
                paint.setStrokeCap(Paint.Cap.ROUND);
                paint.setStyle(Paint.Style.STROKE);
                for (int i = 0; i < 20; i++) {
                    ((ArrayList) pl4Var.d).add(new ol4(pl4Var));
                }
                this.U = pl4Var;
                eraVarArr[0].invalidate();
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
        era[] eraVarArr;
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
            M = gl.M(this.Q0 ? 24.0f : gl.P1() ? 26.0f : 18.0f);
        } else {
            ImageView imageView2 = this.e;
            imageView2.layout(0, statusBarInset, imageView2.getMeasuredWidth(), this.e.getMeasuredHeight() + statusBarInset);
            M = gl.M(this.Q0 ? 76.0f : gl.P1() ? 80.0f : 72.0f);
        }
        int i10 = M + this.h1;
        r6 r6Var = this.F;
        if (r6Var != null && r6Var.getVisibility() != 8) {
            int M2 = this.F.p() ? gl.M(this.n0 ? 0.0f : gl.P1() ? 74.0f : 66.0f) : getMeasuredWidth() - this.F.getMeasuredWidth();
            r6 r6Var2 = this.F;
            r6Var2.layout(M2, statusBarInset, r6Var2.getMeasuredWidth() + M2, this.F.getMeasuredHeight() + statusBarInset);
        }
        int i11 = 0;
        while (true) {
            eraVarArr = this.n;
            if (i11 >= 2) {
                break;
            }
            era eraVar = eraVarArr[i11];
            if (eraVar != null && eraVar.getVisibility() != 8) {
                if (this.z0) {
                    era eraVar2 = this.r;
                    currentActionBarHeight = (eraVar2 != null || eraVar2.getVisibility() == 8) ? (getCurrentActionBarHeight() - eraVarArr[i11].getTextHeight()) / 2 : gl.M((gl.P1() || getResources().getConfiguration().orientation != 2) ? 3.0f : 2.0f) + gl.M(2.0f) + (((getCurrentActionBarHeight() / 2) - eraVarArr[i11].getTextHeight()) / 2);
                } else {
                    era eraVar22 = this.r;
                    if (eraVar22 != null) {
                    }
                }
                int measuredWidth2 = this.I0 ? (getMeasuredWidth() - eraVarArr[i11].getMeasuredWidth()) / 2 : i10;
                era eraVar3 = eraVarArr[i11];
                int i12 = currentActionBarHeight + statusBarInset;
                eraVar3.layout(measuredWidth2, i12 - eraVar3.getPaddingTop(), eraVarArr[i11].getMeasuredWidth() + measuredWidth2, eraVarArr[i11].getPaddingBottom() + ((eraVarArr[i11].getTextHeight() + i12) - eraVarArr[i11].getPaddingTop()));
            }
            i11++;
        }
        if (this.A1 != null) {
            int currentActionBarHeight2 = ((((getCurrentActionBarHeight() / 2) - this.A1.getMeasuredHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - gl.M(2.0f);
            c6 c6Var = this.A1;
            int i13 = currentActionBarHeight2 + statusBarInset;
            c6Var.layout(i10, i13, c6Var.getMeasuredWidth() + i10, this.A1.getMeasuredHeight() + i13);
        }
        era eraVar4 = this.r;
        if (eraVar4 != null && eraVar4.getVisibility() != 8) {
            int currentActionBarHeight3 = ((((getCurrentActionBarHeight() / 2) - this.r.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2)) - gl.M(2.0f);
            int measuredWidth3 = this.I0 ? (getMeasuredWidth() - this.r.getMeasuredWidth()) / 2 : i10;
            era eraVar5 = this.r;
            int i14 = currentActionBarHeight3 + statusBarInset;
            eraVar5.layout(measuredWidth3, i14, eraVar5.getMeasuredWidth() + measuredWidth3, this.r.getTextHeight() + i14);
        }
        era eraVar6 = this.s;
        if (eraVar6 != null && eraVar6.getVisibility() != 8) {
            int currentActionBarHeight4 = (((getCurrentActionBarHeight() / 2) - this.s.getTextHeight()) / 2) + (getCurrentActionBarHeight() / 2);
            if (!gl.P1()) {
                int i15 = getResources().getConfiguration().orientation;
            }
            int M3 = currentActionBarHeight4 - gl.M(1.0f);
            era eraVar7 = this.s;
            int i16 = M3 + statusBarInset;
            eraVar7.layout(i10, i16, eraVar7.getMeasuredWidth() + i10, this.s.getTextHeight() + i16);
        }
        ne0 ne0Var = this.f;
        if (ne0Var != null) {
            ne0Var.layout(gl.M(64.0f), ((getCurrentActionBarHeight() - this.f.getMeasuredHeight()) / 2) + statusBarInset, this.f.getMeasuredWidth() + gl.M(64.0f), ((this.f.getMeasuredHeight() + getCurrentActionBarHeight()) / 2) + statusBarInset);
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && childAt != eraVarArr[0] && childAt != eraVarArr[1] && childAt != this.A1 && childAt != this.r && childAt != this.F && childAt != this.e && childAt != this.s && childAt != this.f) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth4 = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i18 = layoutParams.gravity;
                if (i18 == -1) {
                    i18 = 51;
                }
                int i19 = i18 & or7.w1;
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
        era[] eraVarArr;
        era eraVar;
        int i3;
        era eraVar2;
        era eraVar3;
        era eraVar4;
        c6 c6Var;
        era eraVar5;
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
                makeMeasureSpec = zo8.f(f, size, TLObject.FLAG_30);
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
            eraVarArr = aVar.n;
            if (i5 >= 2) {
                break;
            }
            era eraVar6 = eraVarArr[0];
            if ((eraVar6 == null || eraVar6.getVisibility() == 8) && ((eraVar = aVar.r) == null || eraVar.getVisibility() == 8)) {
                i3 = i4;
            } else {
                r6 r6Var2 = aVar.F;
                int measuredWidth = r6Var2 != null ? r6Var2.getMeasuredWidth() : 0;
                int max = Math.max(aVar.I0 ? size - (Math.max(M, (gl.M(16.0f) + measuredWidth) + aVar.b0) << i4) : rw6.y(16.0f, size - measuredWidth, M) - aVar.b0, 0);
                int i6 = 20;
                if (!aVar.z0 ? i5 == i4 : i5 == 0) {
                    if (aVar.x0 && aVar.y0) {
                        era eraVar7 = eraVarArr[i5];
                        i3 = i4;
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!gl.P1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        eraVar7.setTextSize(i6);
                        eraVar3 = eraVarArr[i5];
                        if (eraVar3 != null && eraVar3.getVisibility() != 8) {
                            eraVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(eraVarArr[i5].getPaddingBottom() + eraVarArr[i5].getPaddingTop() + gl.M(24.0f), TLObject.FLAG_31));
                            if (aVar.A0) {
                                eraVarArr[i5].setPivotX(0.0f);
                                eraVarArr[i5].setPivotY(0.0f);
                            } else {
                                CharSequence text = eraVarArr[i5].getText();
                                era eraVar8 = eraVarArr[i5];
                                eraVar8.setPivotX(eraVar8.getTextPaint().measureText(text, 0, text.length()) / 2.0f);
                                eraVarArr[i5].setPivotY(gl.M(24.0f) >> 1);
                            }
                        }
                        eraVar4 = aVar.r;
                        if (eraVar4 != null && eraVar4.getVisibility() != 8) {
                            aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
                        }
                        c6Var = aVar.A1;
                        if (c6Var != null) {
                            c6Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                        }
                        eraVar5 = aVar.s;
                        if (eraVar5 != null && eraVar5.getVisibility() != 8) {
                            aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
                        }
                    }
                }
                i3 = i4;
                era eraVar9 = eraVarArr[0];
                if (eraVar9 == null || eraVar9.getVisibility() == 8 || (eraVar2 = aVar.r) == null || eraVar2.getVisibility() == 8) {
                    era eraVar10 = eraVarArr[i5];
                    if (eraVar10 != null && eraVar10.getVisibility() != 8) {
                        era eraVar11 = eraVarArr[i5];
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!gl.P1() && aVar.getResources().getConfiguration().orientation == 2) {
                            i6 = 18;
                        }
                        eraVar11.setTextSize(i6);
                    }
                    era eraVar12 = aVar.r;
                    if (eraVar12 != null && eraVar12.getVisibility() != 8) {
                        aVar.r.setTextSize((gl.P1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                    era eraVar13 = aVar.s;
                    if (eraVar13 != null) {
                        eraVar13.setTextSize((gl.P1() || aVar.getResources().getConfiguration().orientation != 2) ? 16 : 14);
                    }
                } else {
                    era eraVar14 = eraVarArr[i5];
                    if (eraVar14 != null) {
                        if (aVar.Q0) {
                            i6 = 17;
                        } else if (!gl.P1()) {
                            i6 = 18;
                        }
                        eraVar14.setTextSize(i6);
                    }
                    aVar.r.setTextSize(gl.P1() ? 16 : 14);
                    era eraVar15 = aVar.s;
                    if (eraVar15 != null) {
                        eraVar15.setTextSize(gl.P1() ? 16 : 14);
                    }
                }
                eraVar3 = eraVarArr[i5];
                if (eraVar3 != null) {
                    eraVarArr[i5].measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(eraVarArr[i5].getPaddingBottom() + eraVarArr[i5].getPaddingTop() + gl.M(24.0f), TLObject.FLAG_31));
                    if (aVar.A0) {
                    }
                }
                eraVar4 = aVar.r;
                if (eraVar4 != null) {
                    aVar.r.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
                }
                c6Var = aVar.A1;
                if (c6Var != null) {
                }
                eraVar5 = aVar.s;
                if (eraVar5 != null) {
                    aVar.s.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_31));
                }
            }
            i5++;
            i4 = i3;
        }
        int i7 = i4;
        ne0 ne0Var = aVar.f;
        if (ne0Var != null) {
            ne0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(42.0f), TLObject.FLAG_30));
        }
        int childCount = aVar.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = aVar.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt != eraVarArr[0] && childAt != eraVarArr[i7] && childAt != aVar.A1 && childAt != aVar.r && childAt != aVar.F && childAt != aVar.e && childAt != aVar.s && childAt != aVar.f) {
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
            int i = ((drawable instanceof qd0) || (drawable instanceof l57)) ? 2 : 0;
            if (this.e.getLayerType() != i) {
                this.e.setLayerType(i, null);
                this.e.invalidate();
            }
        }
    }

    public final void q() {
        r6 r6Var = this.F;
        int max = Math.max(0, r6Var != null ? (r6Var.getItemsWidth() - gl.M(1.0f)) - gl.M(1.0f) : 0);
        u5 u5Var = this.G;
        int max2 = Math.max(0, u5Var != null ? (u5Var.getItemsWidth() - gl.M(1.0f)) - gl.M(1.0f) : 0);
        Typeface typeface = gl.a;
        if (this.K) {
            max = max2;
        }
        this.q1.a(max > 0, this.v1);
        z94 z94Var = this.p1;
        float f = max;
        if ((z94Var.h ? z94Var.g : z94Var.f) != f) {
            if (this.v1) {
                z94Var.a(f);
            } else {
                z94Var.c(f);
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
            bub bubVar = cub.a;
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
            cub.q(view);
            this.w.setBackgroundColor(i);
        }
    }

    public void setAdaptiveBackground(i3a i3aVar) {
        int i = etb.a7;
        int i2 = etb.s8;
        this.D1 = i;
        this.E1 = i2;
        this.C1 = gl.P1();
        m();
        yf2 yf2Var = new yf2(this, i3aVar, (byte) 18);
        i3aVar.M.add(yf2Var);
        if (this.B1) {
            yf2Var.run();
            return;
        }
        this.B1 = true;
        boolean canScrollVertically = i3aVar.canScrollVertically(-1);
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
        if (drawable instanceof qd0) {
            qd0 qd0Var = (qd0) drawable;
            qd0Var.c(false, C() ? 1.0f : 0.0f);
            qd0Var.b(this.t0);
            qd0Var.a(this.s0);
        } else if (drawable instanceof l57) {
            l57 l57Var = (l57) drawable;
            l57Var.k = this.y;
            l57Var.j = this.s0;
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
            if (drawable instanceof l57) {
                ((l57) drawable).k = i;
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
        era[] eraVarArr = this.n;
        int length = eraVarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            era eraVar = eraVarArr[i];
            if (eraVar != null) {
                eraVar.setGravity(z ? 17 : 19);
            }
            i++;
        }
        era eraVar2 = this.r;
        if (eraVar2 != null) {
            eraVar2.setGravity(z ? 17 : 19);
        }
        requestLayout();
        invalidate();
    }

    public void setChatAvatarContainer(g92 g92Var) {
        this.T0 = g92Var;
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

    public void setDrawBlurBackground(wra wraVar) {
        this.M0 = true;
        this.L0 = wraVar;
        wraVar.P.add(this);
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
        ul0 ul0Var = this.a;
        if (ul0Var == null || ul0Var.c == i) {
            return;
        }
        ul0Var.setAlpha(i);
        invalidate();
    }

    public void setInterceptTouchEventListener(View.OnTouchListener onTouchListener) {
        this.J0 = onTouchListener;
    }

    public void setInterceptTouches(boolean z) {
        this.N = z;
    }

    @Override // s57
    public void setMenuGlassFrostedProgress(float f) {
        e25 e25Var = this.Y0;
        if (e25Var != null) {
            e25Var.k(f);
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
        era[] eraVarArr = this.n;
        era eraVar = eraVarArr[0];
        if (eraVar != null) {
            eraVar.setRightDrawableOnClick(onClickListener);
        }
        era eraVar2 = eraVarArr[1];
        if (eraVar2 != null) {
            eraVar2.setRightDrawableOnClick(this.f0);
        }
    }

    public void setSearchAvatarImageView(ne0 ne0Var) {
        ne0 ne0Var2 = this.f;
        if (ne0Var2 != ne0Var) {
            if (ne0Var2 != null) {
                removeView(ne0Var2);
            }
            this.f = ne0Var;
            if (ne0Var != null) {
                addView(ne0Var);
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

    public void setSearchFilter(qj4 qj4Var) {
        r6 r6Var = this.F;
        if (r6Var != null) {
            r6Var.setFilter(qj4Var);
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
        cub.q(this.r);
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
        era[] eraVarArr = this.n;
        if (eraVarArr[0] == null) {
            z(0);
        }
        this.w0 = i;
        cub.q(eraVarArr[0]);
        eraVarArr[0].setTextColor(i);
        eraVarArr[0].setEmojiColor(i);
        era eraVar = eraVarArr[1];
        if (eraVar != null) {
            cub.q(eraVar);
            eraVarArr[1].setTextColor(i);
            eraVarArr[1].setEmojiColor(i);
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
        u5Var2.setTranslationX(this.Q0 ? -gl.M(10.0f) : 0.0f);
        this.G.setGlassMode(this.Q0);
        u5 u5Var3 = this.G;
        u5Var3.c = true;
        u5Var3.setClickable(true);
        if (!this.Q0) {
            cub.h(etb.w8, this.K0, this.G);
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
        era eraVar = new era(getContext());
        this.s = eraVar;
        eraVar.setGravity(3);
        this.s.setVisibility(8);
        cub.W(this.s, etb.B8, this.K0);
        addView(this.s, 0, vxe.e(-2, -2, 51));
    }

    @Override // xsb
    public final void updateColors() {
        m();
        ul0 ul0Var = this.a;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        ul0 ul0Var2 = this.c;
        if (ul0Var2 != null) {
            ul0Var2.updateColors();
        }
        ul0 ul0Var3 = this.b;
        if (ul0Var3 != null) {
            ul0Var3.updateColors();
        }
        c6 c6Var = this.A1;
        if (c6Var != null) {
            c6Var.b();
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        invalidate();
    }

    public final void w() {
        if (this.e != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setBackgroundDrawable(etb.f0(this.q0, 1, -1));
        this.e.setPadding(gl.M(1.0f), 0, 0, 0);
        addView(this.e, vxe.e(54, 54, 51));
        this.e.setOnClickListener(new s5(this, (byte) 1));
        this.e.setContentDescription(ue6.M0(2131754874, null));
    }

    public final r6 x() {
        r6 r6Var = this.F;
        if (r6Var != null) {
            return r6Var;
        }
        r6 r6Var2 = new r6(getContext(), this);
        this.F = r6Var2;
        addView(r6Var2, 0, vxe.e(-2, -1, 5));
        return this.F;
    }

    public final void y() {
        if (this.r != null) {
            return;
        }
        era eraVar = new era(getContext());
        this.r = eraVar;
        eraVar.setGravity(3);
        this.r.setVisibility(8);
        cub.W(this.r, etb.B8, this.K0);
        addView(this.r, 0, vxe.e(-2, -2, 51));
    }

    public final void z(int i) {
        era[] eraVarArr = this.n;
        if (eraVarArr[i] != null) {
            return;
        }
        era eraVar = new era(getContext());
        eraVarArr[i] = eraVar;
        eraVar.setGravity(this.I0 ? 17 : 19);
        int i2 = this.w0;
        if (i2 != 0) {
            eraVarArr[i].setTextColor(i2);
        } else {
            cub.W(eraVarArr[i], etb.A8, this.K0);
        }
        era eraVar2 = eraVarArr[i];
        eraVar2.setEmojiColor(eraVar2.getTextColor());
        eraVarArr[i].setTypeface(gl.o());
        eraVarArr[i].setDrawablePadding(gl.M(4.0f));
        eraVarArr[i].setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        eraVarArr[i].setRightDrawableTopPadding(-gl.M(1.0f));
        if (this.H0) {
            this.G0.addView(eraVarArr[i], 0, vxe.e(-2, -2, 51));
        } else {
            addView(eraVarArr[i], 0, vxe.e(-2, -2, 51));
        }
    }

    @Override // s57
    public View getMenuHostView() {
        return this;
    }

    @Override // y94
    public final void D(float f, int i) {
    }

    public void setAdaptiveBackground(RecyclerView recyclerView) {
        J(recyclerView, etb.a7, etb.s8);
    }
}

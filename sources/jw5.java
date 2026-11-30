// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jw5 {
    public int A;
    public View A0;
    public float B;
    public final int[] B0;
    public fw5 C;
    public gs1 D;
    public final Rect E;
    public ViewGroup F;
    public final LinearLayout G;
    public int H;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout I;
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public byte R;
    public int S;
    public int T;
    public int U;
    public int V;
    public ArrayList W;
    public ArrayList X;
    public boolean Y;
    public float Z;
    public final ViewGroup a;
    public boolean a0;
    public ViewGroup b;
    public boolean b0;
    public final e c;
    public boolean c0;
    public final trb d;
    public int d0;
    public final Context e;
    public short e0;
    public final View f;
    public boolean f0;
    public Drawable g;
    public boolean g0;
    public int h;
    public boolean h0;
    public byte i;
    public int i0;
    public boolean j;
    public boolean j0;
    public int k;
    public boolean k0;
    public int l;
    public float l0;
    public dw5 m;
    public float m0;
    public f15 n;
    public boolean n0;
    public final float[] o;
    public boolean o0;
    public Runnable p;
    public View p0;
    public float q;
    public cd q0;
    public float r;
    public rk1 r0;
    public short s;
    public final int[] s0;
    public boolean t;
    public Integer t0;
    public boolean u;
    public Integer u0;
    public boolean v;
    public Integer v0;
    public boolean w;
    public Integer w0;
    public boolean x;
    public ValueAnimator x0;
    public boolean y;
    public boolean y0;
    public boolean z;
    public a7 z0;

    public jw5(e eVar, View view, boolean z, boolean z2) {
        zm5 parentLayout;
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.B = -1.0f;
        this.E = new Rect();
        this.O = true;
        this.P = -4;
        this.Z = 1.0f;
        this.s0 = new int[2];
        this.B0 = new int[2];
        if (eVar.getContext() == null) {
            return;
        }
        if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).J0) || (((eVar instanceof gk3) && ((gk3) eVar).X) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).H) || ((eVar instanceof mfa) && ((mfa) eVar).O)))) && (parentLayout = eVar.getParentLayout()) != null) {
            e safeLastFragment = parentLayout.getSafeLastFragment();
            if (safeLastFragment instanceof ol6) {
                eVar = safeLastFragment;
            }
        }
        this.c = eVar;
        trb resourceProvider = eVar.getResourceProvider();
        this.d = resourceProvider;
        this.e = eVar.getContext();
        this.f = view;
        this.s = ((double) hl.B(xrb.v0(xrb.d6, resourceProvider))) > 0.705d ? (short) 102 : (short) 51;
        this.J = z;
        this.L = z2;
        this.K = false;
        E();
    }

    public static void D(View view, ViewGroup viewGroup, float[] fArr) {
        if (view == null || viewGroup == null) {
            return;
        }
        float f = 0.0f;
        float f2 = 0.0f;
        while (view != viewGroup) {
            float y = view.getY() + f;
            float x = view.getX() + f2;
            if ((view instanceof ScrollView) || (view instanceof HorizontalScrollView)) {
                x -= view.getScrollX();
                y -= view.getScrollY();
            }
            f2 = x;
            f = y;
            if (!(view.getParent() instanceof View)) {
                break;
            }
            view = (View) view.getParent();
            if (!(view instanceof ViewGroup)) {
                return;
            }
        }
        fArr[0] = f2 - viewGroup.getPaddingLeft();
        fArr[1] = f - viewGroup.getPaddingTop();
    }

    public static jw5 I(ViewGroup viewGroup, trb trbVar, View view) {
        return new jw5(viewGroup, trbVar, view, false, false, false);
    }

    public static jw5 J(ViewGroup viewGroup, trb trbVar, View view, boolean z) {
        return new jw5(viewGroup, trbVar, view, z, false, false);
    }

    public static jw5 K(e eVar, View view) {
        return new jw5(eVar, view, false, true);
    }

    public static jw5 L(e eVar, View view) {
        return new jw5(eVar, view, true, true);
    }

    public static void X(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof j8) {
                    ((j8) childAt).setColor(i);
                } else if (childAt instanceof ViewGroup) {
                    X((ViewGroup) childAt, i);
                }
            }
        }
    }

    public static void e(jw5 jw5Var, o9b o9bVar, final HashSet hashSet, boolean z, Runnable runnable, final ngc ngcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = jw5Var.e;
        fj3 fj3Var = new fj3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        fj3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        jw5Var.r(fj3Var, rwe.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            a8 a8Var = new a8(2, jw5Var.d, jw5Var.e, false, false);
            a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
            int i = xrb.E8;
            a8Var.c(i, xrb.F8);
            a8Var.h(0.12f, i);
            a8Var.j(xd6.M0(2131744434, null), R.drawable.menu_album_add, null);
            a8Var.setOnClickListener(new ql3(runnable, (byte) 3));
            linearLayout.addView(a8Var, rwe.o(-1, -2));
        }
        ArrayList arrayList2 = o9bVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final t9b t9bVar = (t9b) obj;
            final int i3 = t9bVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            a8 a8Var2 = new a8(2, jw5Var.d, jw5Var.e, false, false);
            a8Var2.setChecked(contains);
            a8Var2.setPadding(hl.M(f3), 0, hl.M(f3), 0);
            int i4 = xrb.E8;
            a8Var2.c(i4, xrb.F8);
            a8Var2.h(f, i4);
            TLRPC.Photo photo = t9bVar.c;
            if (photo == null || (arrayList = photo.sizes) == null) {
                a8Var2.j(t9bVar.b, R.drawable.msg_folders, null);
            } else {
                a8Var2.k(t9bVar.b, mp5.f(zc4.x(t9bVar.c.sizes, hl.M(24.0f), false, zc4.x(arrayList, 50, false, null, false), true), t9bVar.c), "50_50", null, null);
            }
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: aw5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z2 = contains;
                    HashSet hashSet2 = hashSet;
                    int i5 = i3;
                    if (z2) {
                        hashSet2.remove(Integer.valueOf(i5));
                    } else {
                        hashSet2.add(Integer.valueOf(i5));
                    }
                    ngcVar.a(t9bVar);
                }
            });
            linearLayout.addView(a8Var2, rwe.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof gw5) {
                arrayList.add(view);
            }
            if (view instanceof hw5) {
                arrayList2.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    t(viewGroup.getChildAt(i), arrayList, arrayList2);
                }
            }
        }
    }

    public static View x(View view, int i, int i2) {
        if (view != null && view.getVisibility() == 0) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            int i4 = iArr[1];
            int width = view.getWidth() + i3;
            int height = view.getHeight() + i4;
            if (i >= i3 && i < width && i2 >= i4 && i2 < height) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View x = x(viewGroup.getChildAt(childCount), i, i2);
                        if (x != null) {
                            return x;
                        }
                    }
                }
                if (view.isClickable() && view.isEnabled() && !(view instanceof j8)) {
                    return view;
                }
            }
        }
        return null;
    }

    public final int A() {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
        int i = 0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.F == null) {
            return 0;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.F) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        }
        int i2 = 0;
        while (i < this.F.getChildCount() - 1) {
            View childAt = i == this.F.getChildCount() + (-1) ? this.I : this.F.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                i2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt).getItemsCount() + i2;
            }
            i++;
        }
        return i2;
    }

    public final a8 B() {
        LinearLayout linearLayout = this.G;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() <= 0) {
                return null;
            }
            View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            if (childAt instanceof a8) {
                return (a8) childAt;
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        View childAt2 = this.I.M.getChildAt(r1.getItemsCount() - 1);
        if (childAt2 instanceof a8) {
            return (a8) childAt2;
        }
        return null;
    }

    public final View C() {
        LinearLayout linearLayout = this.G;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        return this.I.M.getChildAt(r1.getItemsCount() - 1);
    }

    public final void E() {
        cw5 cw5Var = new cw5(this, this.e, this.d, (this.J ? 1 : 0) | (this.K ? 2 : 0) | (this.L ? 0 : 4));
        this.I = cw5Var;
        cw5Var.setDispatchKeyEventListener(new yv5(this, (byte) 0));
        this.F = this.I;
    }

    public final void F() {
        Q();
        View view = this.f;
        if (view == null) {
            return;
        }
        this.p0 = view;
        view.getLocationOnScreen(this.s0);
        this.q0 = new cd(this, (byte) 2);
        this.p0.getViewTreeObserver().addOnScrollChangedListener(this.q0);
        rk1 rk1Var = new rk1(this, (byte) 3);
        this.r0 = rk1Var;
        this.p0.addOnLayoutChangeListener(rk1Var);
    }

    public final boolean G() {
        dw5 dw5Var = this.m;
        return dw5Var != null && dw5Var.isShowing();
    }

    public final void H() {
        if (this.e == null || this.I.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.I.M.getChildAt(r1.getItemsCount() - 1);
        if (childAt instanceof a8) {
            ((a8) childAt).setMultiline(false);
        }
    }

    public final jw5 M() {
        jw5 jw5Var = new jw5(this.I, this.d);
        jw5Var.H = this.I.b(jw5Var.G);
        return jw5Var;
    }

    public final void N(jw5 jw5Var) {
        this.y0 = true;
        this.I.getSwipeBack().e(jw5Var.H);
    }

    public final void O() {
        if (this.e == null || this.I.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.I.M.getChildAt(r3.getItemsCount() - 1);
        if (childAt instanceof a8) {
            a8 a8Var = (a8) childAt;
            a8Var.setRightIcon(R.drawable.msg_text_check);
            a8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            a8Var.getRightIcon().setScaleX(0.85f);
            a8Var.getRightIcon().setScaleY(0.85f);
        }
    }

    public final void P(Runnable runnable) {
        if (runnable == null || this.e == null || this.I.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.I.M.getChildAt(r0.getItemsCount() - 1);
        if (childAt instanceof a8) {
            a8 a8Var = (a8) childAt;
            a8Var.setRightIcon(R.drawable.msg_mini_lock3);
            a8Var.getRightIcon().setAlpha(0.4f);
            a8Var.setOnClickListener(new zv5(this, runnable, (byte) 2));
        }
    }

    public final void Q() {
        View view = this.p0;
        if (view != null) {
            if (this.q0 != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this.q0);
                }
            }
            rk1 rk1Var = this.r0;
            if (rk1Var != null) {
                this.p0.removeOnLayoutChangeListener(rk1Var);
            }
        }
        this.q0 = null;
        this.r0 = null;
        this.p0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R() {
        View view;
        ViewGroup viewGroup;
        int i;
        int x;
        float width;
        float f;
        int y;
        dw5 dw5Var = this.m;
        if (dw5Var == null || !dw5Var.isShowing() || (view = this.f) == 0 || (viewGroup = this.b) == null || this.F == null || this.I == null) {
            return;
        }
        float[] fArr = this.o;
        D(view, viewGroup, fArr);
        float f2 = fArr[1];
        float f3 = fArr[0];
        if (this.n0) {
            viewGroup.getLocationOnScreen(new int[2]);
            f3 += r7[0];
            f2 += r7[1];
        }
        RectF rectF = new RectF();
        if (view instanceof iw5) {
            ((iw5) view).e(rectF);
        } else {
            int i2 = this.S;
            if (i2 == 0 || (i = this.T) == 0) {
                rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
            } else {
                rectF.set(0.0f, 0.0f, i2, i);
            }
        }
        float f4 = f3 + rectF.left;
        float f5 = f2 + rectF.top;
        if (this.j) {
            fArr[0] = 0.0f;
            f4 = 0.0f;
        }
        this.F.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.I.getPadding();
        rectF2.set(padding.left, padding.top, this.F.getMeasuredWidth() - padding.right, this.F.getMeasuredHeight() - padding.bottom);
        if (hl.P1()) {
            f5 += viewGroup.getPaddingTop();
            f4 -= viewGroup.getPaddingLeft();
        }
        byte b = this.i;
        if (b == 3) {
            x = (int) (viewGroup.getX() + f4);
        } else {
            if (b == 5) {
                width = rectF.width() + viewGroup.getX() + f4;
                f = rectF2.right;
            } else if (b == 1) {
                width = (rectF.width() / 2.0f) + viewGroup.getX() + f4;
                f = this.F.getMeasuredWidth() / 2.0f;
            } else if (rectF2.width() + f4 > viewGroup.getWidth()) {
                width = rectF.width() + viewGroup.getX() + f4;
                f = rectF2.right;
            } else {
                x = (int) ((viewGroup.getX() + f4) - rectF2.left);
            }
            x = (int) (width - f);
        }
        float height = this.j0 ? 0.0f : rectF.height();
        if (this.h0) {
            y = (int) (viewGroup.getY() + (Math.min(f5 + height, hl.q.y) - this.F.getMeasuredHeight()));
        } else {
            if (this.f0 || f5 + height + this.F.getMeasuredHeight() + hl.M(16.0f) > hl.q.y - hl.n) {
                f5 = (f5 - height) - this.F.getMeasuredHeight();
                if (this.g0 && Math.max(0.0f, f5 + height) + this.F.getMeasuredHeight() > fArr[1] + rectF.top && rectF.height() == view.getHeight()) {
                    f5 = (((viewGroup.getHeight() - this.F.getMeasuredHeight()) / 2.0f) - height) - viewGroup.getY();
                }
            }
            y = (int) (viewGroup.getY() + f5 + height);
        }
        float f6 = x + this.q;
        this.l0 = f6;
        float f7 = y + this.r;
        this.m0 = f7;
        this.m.update((int) f6, (int) f7, -1, -1);
    }

    public final void S(int i) {
        int i2 = 0;
        while (i2 < this.F.getChildCount()) {
            View childAt = i2 == this.F.getChildCount() + (-1) ? this.I : this.F.getChildAt(i2);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackgroundColor(i);
            }
            i2++;
        }
    }

    public final void T(ll0 ll0Var, ol0 ol0Var, boolean z) {
        ViewGroup viewGroup = this.F;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            jl0 c = ll0Var.c(viewGroup, null, z);
            c.q(ol0Var);
            c.r(hl.M(8.0f));
            c.S.e = true;
            c.s(hl.M(12.0f));
            viewGroup.setBackground(c);
        }
    }

    public final void U(tl0 tl0Var, float f, float f2) {
        Drawable e = b00.e(this.e, R.drawable.popup_fixed_alert4);
        ViewGroup viewGroup = this.F;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new wl0(new xl0(tl0Var, viewGroup, 5, false), this.F.getX() + this.l0 + f, this.F.getY() + this.m0 + f2, e, hl.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.F.getChildCount(); i++) {
            View childAt = this.F.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new wl0(new xl0(tl0Var, childAt, 5, false), this.F.getX() + this.l0 + f + childAt.getX(), this.F.getY() + this.m0 + f2 + childAt.getY(), e, hl.M(12.0f)));
            }
        }
    }

    public final void V(int i, int i2) {
        this.u0 = Integer.valueOf(i);
        this.v0 = Integer.valueOf(i2);
        int i3 = 0;
        while (i3 < this.F.getChildCount()) {
            View childAt = i3 == this.F.getChildCount() + (-1) ? this.I : this.F.getChildAt(i3);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                for (int i4 = 0; i4 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i4++) {
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i4);
                    if (childAt2 instanceof a8) {
                        ((a8) childAt2).d(i, i2);
                    }
                }
            } else if (childAt instanceof a8) {
                ((a8) childAt).d(i, i2);
            }
            i3++;
        }
    }

    public final void W(int i) {
        this.t0 = Integer.valueOf(i);
        if (this.F != null) {
            int i2 = 0;
            while (i2 < this.F.getChildCount()) {
                View childAt = i2 == this.F.getChildCount() + (-1) ? this.I : this.F.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                        if (childAt2 instanceof j8) {
                            ((j8) childAt2).setColor(i);
                        }
                    }
                } else if (childAt instanceof j8) {
                    ((j8) childAt).setColor(i);
                }
                i2++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(int i) {
        this.i = i;
        if (i == 5 && this.J) {
            ViewGroup viewGroup = this.F;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).c = true;
            }
        }
    }

    public final void Z(Drawable drawable) {
        this.g = drawable;
        this.h = 0;
        if (!(drawable instanceof ShapeDrawable) || Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.h = ((ShapeDrawable) drawable).getPaint().getShadowLayerColor();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i, Drawable drawable, CharSequence charSequence, String str, int i2, int i3, Runnable runnable) {
        int intValue;
        Integer num;
        int i4;
        if (this.e == null) {
            return;
        }
        a8 a8Var = new a8(0, this.d, this.e, false, false);
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        if (i == 0 && drawable == null) {
            a8Var.setText(charSequence);
        } else {
            a8Var.j(charSequence, i, drawable);
        }
        if (!TextUtils.isEmpty(str)) {
            a8Var.setSubtext(str);
        }
        Integer num2 = this.u0;
        trb trbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.v0 == null) {
                a8Var.c(i3, i2);
                num = this.w0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, i3);
                }
                a8Var.setOnClickListener(new zv5(this, runnable, (byte) 4));
                i4 = this.d0;
                if (i4 > 0) {
                    r(a8Var, rwe.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(hl.M(i4));
                    r(a8Var, rwe.o(this.d0, -2));
                    return;
                }
            }
            intValue = xrb.v0(i3, trbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : xrb.v0(i2, trbVar));
        num = this.w0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new zv5(this, runnable, (byte) 4));
        i4 = this.d0;
        if (i4 > 0) {
        }
    }

    public final void a0(float f) {
        dw5 dw5Var = this.m;
        if (dw5Var != null) {
            dw5Var.update((int) this.l0, (int) (this.m0 + f), -1, -1);
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = xrb.p7;
            i3 = i2;
        } else {
            i2 = xrb.F8;
            i3 = xrb.E8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0() {
        if (this.F != null) {
            int i = this.A;
            int round = i > 0 ? Math.round(i / hl.p) : 12;
            int i2 = 0;
            while (i2 < this.F.getChildCount()) {
                View childAt = i2 == this.F.getChildCount() - 1 ? this.I : this.F.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    lsb lsbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = lsbVar.getChildAt(0);
                        View childAt3 = lsbVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z = childAt2 instanceof a8;
                        trb trbVar = this.d;
                        if (z) {
                            ((a8) childAt2).m(round, true, childAt2 == childAt3);
                        } else if ((childAt2 instanceof a87) || (childAt2 instanceof FrameLayout)) {
                            int i3 = xrb.I5;
                            vsb.R(childAt2, xrb.Y(xrb.v0(i3, trbVar), round, childAt2 == childAt3 ? round : 0), null, vsb.M(i3), trbVar);
                        } else if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                            int i4 = xrb.I5;
                            hf0 Y = xrb.Y(xrb.v0(i4, trbVar), round, childAt2 == childAt3 ? round : 0);
                            rsb M = vsb.M(i4);
                            childAt2.setBackground(Y);
                            vsb.j(childAt2, Y, null, M, trbVar);
                        }
                        if (childAt3 instanceof a8) {
                            ((a8) childAt3).m(round, childAt3 == childAt2, true);
                        } else if ((childAt3 instanceof a87) || (childAt3 instanceof FrameLayout)) {
                            int i5 = xrb.I5;
                            vsb.R(childAt3, xrb.Y(xrb.v0(i5, trbVar), childAt2 == childAt3 ? round : 0, round), null, vsb.M(i5), trbVar);
                        } else if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                            int i6 = xrb.I5;
                            hf0 Y2 = xrb.Y(xrb.v0(i6, trbVar), childAt2 == childAt3 ? round : 0, round);
                            rsb M2 = vsb.M(i6);
                            childAt3.setBackground(Y2);
                            vsb.j(childAt3, Y2, null, M2, trbVar);
                        }
                    }
                }
                i2++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(a8 a8Var) {
        int intValue;
        Integer num;
        int i;
        hl.C2(a8Var);
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        Integer num2 = this.u0;
        trb trbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.v0 == null) {
                a8Var.c(xrb.E8, xrb.F8);
                num = this.w0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, xrb.E8);
                }
                i = this.d0;
                if (i > 0) {
                    r(a8Var, rwe.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(hl.M(i));
                    r(a8Var, rwe.o(this.d0, -2));
                    return;
                }
            }
            intValue = xrb.v0(xrb.E8, trbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : xrb.v0(xrb.F8, trbVar));
        num = this.w0;
        if (num == null) {
        }
        i = this.d0;
        if (i > 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x044e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        float f;
        float f2;
        int i;
        ?? r17;
        float f3;
        float f4;
        int width;
        int i2;
        int height;
        boolean z;
        boolean z2;
        jl0 c;
        int i3;
        float f5;
        ViewGroup viewGroup;
        float f6;
        fw5 fw5Var;
        boolean z3;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        float x;
        float f7;
        float width2;
        float f8;
        fw5 fw5Var2;
        if (this.m != null || this.G != null || A() <= 0) {
            return;
        }
        b0();
        if (this.e0 > 0) {
            int i4 = 0;
            while (i4 < this.F.getChildCount() - 1) {
                View childAt = i4 == this.F.getChildCount() - 1 ? this.I : this.F.getChildAt(i4);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i5 = 0; i5 < actionBarPopupWindow$ActionBarPopupWindowLayout3.getItemsCount(); i5++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.M.getChildAt(i5).getLayoutParams().width = hl.M(this.e0);
                    }
                }
                i4++;
            }
        } else if (this.d0 > 0) {
            int i6 = 0;
            while (i6 < this.F.getChildCount() - 1) {
                View childAt2 = i6 == this.F.getChildCount() - 1 ? this.I : this.F.getChildAt(i6);
                if (childAt2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt2;
                    for (int i7 = 0; i7 < actionBarPopupWindow$ActionBarPopupWindowLayout4.getItemsCount(); i7++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout4.M.getChildAt(i7).setMinimumWidth(hl.M(this.d0));
                    }
                }
                i6++;
            }
        }
        if ((this.u || this.v) && this.n == null) {
            this.n = new f15();
        }
        ViewGroup viewGroup2 = this.a;
        e eVar = this.c;
        ViewGroup overlayContainerView = viewGroup2 == null ? eVar.getParentLayout().getOverlayContainerView() : viewGroup2;
        this.b = overlayContainerView;
        Context context = this.e;
        if (context == null || overlayContainerView == null) {
            return;
        }
        Point point = hl.q;
        float f9 = point.y / 2.0f;
        float[] fArr = this.o;
        ?? r12 = this.f;
        if (r12 != 0) {
            D(r12, overlayContainerView, fArr);
            f9 = fArr[1];
            f2 = fArr[0];
            if (this.n0) {
                overlayContainerView.getLocationOnScreen(new int[2]);
                f = 2.0f;
                f2 += r15[0];
                f9 += r15[1];
            } else {
                f = 2.0f;
            }
        } else {
            f = 2.0f;
            f2 = 0.0f;
        }
        RectF rectF = new RectF();
        if (r12 instanceof iw5) {
            ((iw5) r12).e(rectF);
            r17 = 0;
        } else {
            int i8 = this.S;
            char c2 = 0;
            if (i8 == 0 || (i = this.T) == 0) {
                rectF.set(0.0f, 0.0f, r12.getMeasuredWidth(), r12.getMeasuredHeight());
                r17 = c2;
            } else {
                rectF.set(0.0f, 0.0f, i8, i);
                r17 = c2;
            }
        }
        float f10 = f2 + rectF.left;
        float f11 = f9 + rectF.top;
        if (this.j) {
            fArr[r17] = 0.0f;
            f10 = 0.0f;
        }
        this.W = null;
        this.X = null;
        if (eVar != null && eVar.clipsScrimUnderOccluders() && overlayContainerView.getRootView() != null) {
            this.W = new ArrayList();
            this.X = new ArrayList();
            t(overlayContainerView.getRootView(), this.W, this.X);
        }
        byte b = 3;
        if (this.s > 0 || this.u || this.v) {
            fw5 fw5Var3 = new fw5(this, context);
            this.C = fw5Var3;
            this.D = new gs1(fw5Var3, b);
            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(this.D);
            overlayContainerView.addView(this.C, rwe.c(-1.0f, -1));
            this.C.setProgress(0.0f);
            if (this.a0) {
                if (r12 instanceof iw5) {
                    ((iw5) r12).setScrimHidden(true);
                } else {
                    r12.setVisibility(4);
                }
            }
            ValueAnimator valueAnimator = this.x0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.x0 = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x0 = ofFloat;
            ofFloat.addUpdateListener(new gi4(this, rectF));
            this.x0.addListener(new cf5(this, rectF));
            boolean z4 = this.Q;
            ValueAnimator valueAnimator2 = this.x0;
            f3 = f10;
            if (z4) {
                valueAnimator2.setDuration(380L);
                this.x0.setInterpolator(v43.h);
            } else {
                valueAnimator2.setDuration(150L);
            }
            this.x0.start();
        } else {
            f3 = f10;
        }
        if (!this.Q || (fw5Var2 = this.C) == null || this.S == 0) {
            f4 = f3;
        } else {
            fw5Var2.s = (overlayContainerView.getWidth() - this.S) / f;
            if (this.R == 3) {
                this.C.s = hl.M(36.0f);
            }
            f4 = (-fArr[r17]) + this.C.s + f3;
        }
        this.F.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.I.getPadding();
        rectF2.set(padding.left, padding.top, this.F.getMeasuredWidth() - padding.right, this.F.getMeasuredHeight() - padding.bottom);
        dw5 dw5Var = new dw5(this, this.F, overlayContainerView);
        this.m = dw5Var;
        dw5Var.setOnDismissListener(new bq(this, overlayContainerView, (byte) 1));
        this.m.setOutsideTouchable(true);
        this.m.setFocusable(!this.b0);
        boolean z5 = r17;
        this.m.setBackgroundDrawable(new ColorDrawable(z5 ? 1 : 0));
        this.m.setAnimationStyle(R.style.PopupContextAnimation);
        if (this.x && this.Q) {
            this.m.setAnimationStyle(z5 ? 1 : 0);
            this.m.b = z5;
        }
        if (this.k0) {
            this.m.setInputMethodMode(2);
            this.m.setSoftInputMode(z5 ? 1 : 0);
        } else if (this.b0) {
            this.m.setInputMethodMode(1);
            this.m.setSoftInputMode(32);
        } else {
            boolean z6 = this.c0;
            dw5 dw5Var2 = this.m;
            if (z6) {
                dw5Var2.setInputMethodMode(1);
                this.m.setSoftInputMode(32);
            } else {
                dw5Var2.setInputMethodMode(2);
                this.m.setSoftInputMode(0);
            }
        }
        if (hl.P1()) {
            f11 += overlayContainerView.getPaddingTop();
            f4 -= overlayContainerView.getPaddingLeft();
        }
        if (r12 != 0) {
            byte b2 = this.i;
            if (b2 == 3) {
                width = (int) (overlayContainerView.getX() + f4);
            } else {
                if (b2 == 5) {
                    width2 = rectF.width() + overlayContainerView.getX() + f4;
                    f8 = rectF2.right;
                } else {
                    if (b2 == 1) {
                        x = (rectF.width() / f) + overlayContainerView.getX() + f4;
                        f7 = this.F.getMeasuredWidth() / f;
                    } else if (rectF2.width() + f4 > overlayContainerView.getWidth()) {
                        width2 = rectF.width() + overlayContainerView.getX() + f4;
                        f8 = rectF2.right;
                    } else {
                        x = overlayContainerView.getX() + f4;
                        f7 = rectF2.left;
                    }
                    width = (int) (x - f7);
                }
                width = (int) (width2 - f8);
            }
        } else {
            width = (overlayContainerView.getWidth() - this.F.getMeasuredWidth()) / 2;
        }
        int i9 = width;
        if (this.k0) {
            i2 = 0;
        } else {
            Rect rect = new Rect();
            View rootView = overlayContainerView.getRootView();
            overlayContainerView.getWindowVisibleDisplayFrame(rect);
            i2 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? hl.m : 0)) - hl.p1(rootView)) - (rect.bottom - rect.top));
        }
        int i10 = (point.y - hl.n) - i2;
        float height2 = this.j0 ? 0.0f : rectF.height();
        if (this.h0) {
            float f12 = f11 + height2;
            height = this.Q ? (int) f12 : (int) (overlayContainerView.getY() + (Math.min(f12, i10) - this.F.getMeasuredHeight()));
        } else if (r12 != 0) {
            if (this.f0 || f11 + height2 + this.F.getMeasuredHeight() + hl.M(16.0f) > i10) {
                f11 = (f11 - height2) - this.F.getMeasuredHeight();
                if (!this.g0 || Math.max(0.0f, f11 + height2) + this.F.getMeasuredHeight() <= fArr[1] + rectF.top || rectF.height() != r12.getHeight()) {
                    z = true;
                    height = (int) (overlayContainerView.getY() + f11 + height2);
                    z2 = this.J;
                    if (z2 && z && !this.M && (actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.I) != null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
                    }
                    if (this.Q && (fw5Var = this.C) != null) {
                        float f13 = rectF.bottom;
                        float f14 = this.Z;
                        float f15 = f13 * f14;
                        float f16 = ((f14 + 1.0f) * rectF.right) / f;
                        fw5Var.w = ((((overlayContainerView.getHeight() - this.U) - this.V) - (this.F.getMeasuredHeight() + f15)) / f) + this.U;
                        this.z = false;
                        if (this.y) {
                            float measuredHeight = this.F.getMeasuredHeight();
                            float f17 = this.U;
                            float height3 = overlayContainerView.getHeight() - this.V;
                            float f18 = fArr[1];
                            float f19 = f18 + f15;
                            if (f18 >= f17 && f19 <= height3) {
                                if (f19 + measuredHeight <= height3) {
                                    this.C.w = f18;
                                } else if (f18 - measuredHeight >= f17) {
                                    this.C.w = f18;
                                    this.z = true;
                                }
                            }
                            float f20 = height3 - (measuredHeight + f15);
                            if (f20 >= f17) {
                                this.C.w = Math.max(f17, Math.min(f20, f18));
                            }
                        }
                        z3 = this.z;
                        if (z3 && z2 && !this.M && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.I) != null) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                        }
                        fw5 fw5Var4 = this.C;
                        int measuredHeight2 = (int) (!z3 ? fw5Var4.w - this.F.getMeasuredHeight() : f15 + fw5Var4.w);
                        int measuredWidth = (int) (((this.C.s + f16) - this.F.getMeasuredWidth()) + hl.M(4.0f));
                        if (this.R == 3) {
                            measuredWidth = (int) (this.C.s - hl.M(8.0f));
                        }
                        int i11 = measuredWidth;
                        height = measuredHeight2;
                        i9 = i11;
                    }
                    if (!this.w) {
                        if (eVar != null && eVar.getFragmentView() != null) {
                            eVar.getFragmentView().getRootView().dispatchTouchEvent(hl.S());
                        } else if (viewGroup2 != null) {
                            overlayContainerView.dispatchTouchEvent(hl.S());
                        }
                    }
                    if (this.v && this.n != null) {
                        int i12 = xrb.E8;
                        trb trbVar = this.d;
                        W(xrb.p1(0.06f, xrb.v0(i12, trbVar)));
                        rsb K = vsb.K(0.06f, i12);
                        if (this.F != null) {
                            int i13 = 0;
                            while (i13 < this.F.getChildCount()) {
                                View childAt3 = i13 == this.F.getChildCount() + (-1) ? this.I : this.F.getChildAt(i13);
                                if (childAt3 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt3;
                                    for (int i14 = 0; i14 < actionBarPopupWindow$ActionBarPopupWindowLayout5.getItemsCount(); i14++) {
                                        View childAt4 = actionBarPopupWindow$ActionBarPopupWindowLayout5.M.getChildAt(i14);
                                        if (childAt4 instanceof j8) {
                                            vsb.i(childAt4, K, trbVar);
                                        }
                                    }
                                } else if (childAt3 instanceof j8) {
                                    vsb.i(childAt3, K, trbVar);
                                }
                                i13++;
                            }
                        }
                        f15 f15Var = this.n;
                        c = new ll0(f15Var, f15Var, f15Var).c(this.F, null, true);
                        c.q(cyd.k(trbVar));
                        c.r(hl.M(8.0f));
                        c.S.e = true;
                        i3 = this.A;
                        float f21 = 12.0f;
                        if (i3 <= 0) {
                            i3 = hl.M(12.0f);
                        }
                        c.s(i3);
                        f5 = this.B;
                        if (f5 >= 0.0f) {
                            c.X = f5;
                        }
                        float f22 = i9;
                        float f23 = height;
                        c.i(this.q + f22, this.r + f23);
                        viewGroup = this.F;
                        if (viewGroup == this.I && (viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getChildCount() > 1) {
                            final float f24 = f22 + this.q;
                            final float f25 = f23 + this.r;
                            int i15 = 0;
                            while (i15 < this.F.getChildCount()) {
                                View childAt5 = this.F.getChildAt(i15);
                                if (childAt5 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    f15 f15Var2 = this.n;
                                    final jl0 c3 = new ll0(f15Var2, f15Var2, f15Var2).c(childAt5, null, true);
                                    f6 = f21;
                                    c3.q(cyd.k(trbVar));
                                    c3.r(hl.M(8.0f));
                                    c3.S.e = true;
                                    int i16 = this.A;
                                    if (i16 <= 0) {
                                        i16 = hl.M(f6);
                                    }
                                    c3.s(i16);
                                    float f26 = this.B;
                                    if (f26 >= 0.0f) {
                                        c3.X = f26;
                                    }
                                    c3.i(childAt5.getLeft() + f24, childAt5.getTop() + f25);
                                    childAt5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: bw5
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View view, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24) {
                                            jl0.this.i(f24 + i17, f25 + i18);
                                        }
                                    });
                                    childAt5.setBackground(c3);
                                } else {
                                    f6 = f21;
                                }
                                i15++;
                                f21 = f6;
                            }
                        } else {
                            this.F.setBackground(c);
                        }
                    }
                    dw5 dw5Var3 = this.m;
                    dw5Var3.g = this.N;
                    float f27 = i9 + this.q;
                    this.l0 = f27;
                    float f28 = height + this.r;
                    this.m0 = f28;
                    dw5Var3.showAtLocation(overlayContainerView, 0, (int) f27, (int) f28);
                    ValueAnimator valueAnimator3 = this.x0;
                    y(valueAnimator3 != null ? ((Float) valueAnimator3.getAnimatedValue()).floatValue() : 1.0f);
                    if (this.x && this.Q) {
                        dw5 dw5Var4 = this.m;
                        dw5Var4.b = true;
                        dw5Var4.c = (short) 120;
                    }
                    if (this.w && r12 != 0) {
                        if (r12.getParent() != null) {
                            r12.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        a7 a7Var = new a7(new WeakReference(this), (byte) 7);
                        this.z0 = a7Var;
                        r12.setOnTouchListener(a7Var);
                    }
                    if (this.o0) {
                        F();
                        return;
                    }
                    return;
                }
                f11 = (((overlayContainerView.getHeight() - this.F.getMeasuredHeight()) / f) - height2) - overlayContainerView.getY();
            }
            z = false;
            height = (int) (overlayContainerView.getY() + f11 + height2);
            z2 = this.J;
            if (z2) {
                actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
            }
            if (this.Q) {
                float f132 = rectF.bottom;
                float f142 = this.Z;
                float f152 = f132 * f142;
                float f162 = ((f142 + 1.0f) * rectF.right) / f;
                fw5Var.w = ((((overlayContainerView.getHeight() - this.U) - this.V) - (this.F.getMeasuredHeight() + f152)) / f) + this.U;
                this.z = false;
                if (this.y) {
                }
                z3 = this.z;
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                }
                fw5 fw5Var42 = this.C;
                int measuredHeight22 = (int) (!z3 ? fw5Var42.w - this.F.getMeasuredHeight() : f152 + fw5Var42.w);
                int measuredWidth2 = (int) (((this.C.s + f162) - this.F.getMeasuredWidth()) + hl.M(4.0f));
                if (this.R == 3) {
                }
                int i112 = measuredWidth2;
                height = measuredHeight22;
                i9 = i112;
            }
            if (!this.w) {
            }
            if (this.v) {
                int i122 = xrb.E8;
                trb trbVar2 = this.d;
                W(xrb.p1(0.06f, xrb.v0(i122, trbVar2)));
                rsb K2 = vsb.K(0.06f, i122);
                if (this.F != null) {
                }
                f15 f15Var3 = this.n;
                c = new ll0(f15Var3, f15Var3, f15Var3).c(this.F, null, true);
                c.q(cyd.k(trbVar2));
                c.r(hl.M(8.0f));
                c.S.e = true;
                i3 = this.A;
                float f212 = 12.0f;
                if (i3 <= 0) {
                }
                c.s(i3);
                f5 = this.B;
                if (f5 >= 0.0f) {
                }
                float f222 = i9;
                float f232 = height;
                c.i(this.q + f222, this.r + f232);
                viewGroup = this.F;
                if (viewGroup == this.I) {
                }
                this.F.setBackground(c);
            }
            dw5 dw5Var32 = this.m;
            dw5Var32.g = this.N;
            float f272 = i9 + this.q;
            this.l0 = f272;
            float f282 = height + this.r;
            this.m0 = f282;
            dw5Var32.showAtLocation(overlayContainerView, 0, (int) f272, (int) f282);
            ValueAnimator valueAnimator32 = this.x0;
            y(valueAnimator32 != null ? ((Float) valueAnimator32.getAnimatedValue()).floatValue() : 1.0f);
            if (this.x) {
                dw5 dw5Var42 = this.m;
                dw5Var42.b = true;
                dw5Var42.c = (short) 120;
            }
            if (this.w) {
                if (r12.getParent() != null) {
                }
                a7 a7Var2 = new a7(new WeakReference(this), (byte) 7);
                this.z0 = a7Var2;
                r12.setOnTouchListener(a7Var2);
            }
            if (this.o0) {
            }
        } else {
            height = (overlayContainerView.getHeight() - this.F.getMeasuredHeight()) / 2;
        }
        z = false;
        z2 = this.J;
        if (z2) {
        }
        if (this.Q) {
        }
        if (!this.w) {
        }
        if (this.v) {
        }
        dw5 dw5Var322 = this.m;
        dw5Var322.g = this.N;
        float f2722 = i9 + this.q;
        this.l0 = f2722;
        float f2822 = height + this.r;
        this.m0 = f2822;
        dw5Var322.showAtLocation(overlayContainerView, 0, (int) f2722, (int) f2822);
        ValueAnimator valueAnimator322 = this.x0;
        y(valueAnimator322 != null ? ((Float) valueAnimator322.getAnimatedValue()).floatValue() : 1.0f);
        if (this.x) {
        }
        if (this.w) {
        }
        if (this.o0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, boolean z, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        Context context = this.e;
        if (context == null) {
            return;
        }
        int i3 = xrb.E8;
        int i4 = xrb.F8;
        TLRPC.User f = wec.h(i).f();
        a8 a8Var = new a8(0, this.d, this.e, false, false);
        byte b = 0;
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        a8Var.setText(jfc.r(f));
        a8Var.setClipToPadding(false);
        a8Var.a.setPadding((a8Var.d && a8Var.e == null) ? 0 : hl.M(43.0f), 0, (a8Var.d || a8Var.e != null) ? hl.M(43.0f) : 0, 0);
        de0 de0Var = new de0(context);
        de0Var.getImageReceiver().d = i;
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.q(f);
        de0Var.setRoundRadius(hl.M(34.0f));
        de0Var.g(f, rb0Var);
        de0Var.setScaleX(z ? 0.84f : 1.0f);
        de0Var.setScaleY(z ? 0.84f : 1.0f);
        a8Var.addView(de0Var, rwe.d(34, 34.0f, (xd6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        trb trbVar = this.d;
        if (z) {
            View view = new View(context);
            int M = hl.M(34.0f);
            int i5 = xrb.Fi;
            nrb nrbVar = new nrb(hl.M(2.0f), xrb.v0(i5, trbVar), M);
            view.setBackground(nrbVar);
            vsb.x(view, nrbVar, i5, trbVar, PorterDuff.Mode.SRC_IN);
            a8Var.addView(view, rwe.b(36.0f, 36.0f, (xd6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.u0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.v0 == null) {
                a8Var.c(i3, i4);
                num = this.w0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, i3);
                }
                a8Var.setOnClickListener(new zv5(this, runnable, b));
                i2 = this.d0;
                if (i2 > 0) {
                    r(a8Var, rwe.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(hl.M(i2));
                    r(a8Var, rwe.o(this.d0, -2));
                    return;
                }
            }
            intValue = xrb.v0(i3, trbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : xrb.v0(i4, trbVar));
        num = this.w0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new zv5(this, runnable, b));
        i2 = this.d0;
        if (i2 > 0) {
        }
    }

    public final void d0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void e0(int i, int i2) {
        View x = x(this.F, i, i2);
        View view = this.A0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.A0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.A0;
        if (view2 != null) {
            view2.getLocationOnScreen(this.B0);
            this.A0.drawableHotspotChanged(i - r1[0], i2 - r1[1]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(TLObject tLObject, boolean z, Runnable runnable) {
        int intValue;
        Integer num;
        int i;
        Context context = this.e;
        if (context == null) {
            return;
        }
        int i2 = xrb.E8;
        int i3 = xrb.F8;
        a8 a8Var = new a8(0, this.d, this.e, false, false);
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            a8Var.setText(chat.title);
            a8Var.setSubtext(gd2.V(chat) ? xd6.M0(2131751347, null) : xd6.M0(2131754872, null).toLowerCase());
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            a8Var.setText(jfc.r(user));
            if (user.id == wec.h(wec.t0).e()) {
                a8Var.setSubtext(xd6.M0(2131742993, null));
            } else if (jfc.v(user)) {
                a8Var.setSubtext(xd6.M0(2131753141, null));
            }
        }
        a8Var.setClipToPadding(false);
        a8Var.a.setPadding((a8Var.d && a8Var.e == null) ? 0 : hl.M(43.0f), 0, (a8Var.d || a8Var.e != null) ? hl.M(43.0f) : 0, 0);
        de0 de0Var = new de0(context);
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(tLObject);
        de0Var.setRoundRadius(hl.M(34.0f));
        de0Var.g(tLObject, rb0Var);
        de0Var.setScaleX(z ? 0.84f : 1.0f);
        de0Var.setScaleY(z ? 0.84f : 1.0f);
        byte b = 3;
        a8Var.addView(de0Var, rwe.d(34, 34.0f, (xd6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        trb trbVar = this.d;
        if (z) {
            View view = new View(context);
            int M = hl.M(34.0f);
            int i4 = xrb.Fi;
            nrb nrbVar = new nrb(hl.M(2.0f), xrb.v0(i4, trbVar), M);
            view.setBackground(nrbVar);
            vsb.x(view, nrbVar, i4, trbVar, PorterDuff.Mode.SRC_IN);
            a8Var.addView(view, rwe.b(36.0f, 36.0f, (xd6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.u0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.v0 == null) {
                a8Var.c(i2, i3);
                num = this.w0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, i2);
                }
                a8Var.setOnClickListener(new zv5(this, runnable, b));
                i = this.d0;
                if (i > 0) {
                    r(a8Var, rwe.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(hl.M(i));
                    r(a8Var, rwe.o(this.d0, -2));
                    return;
                }
            }
            intValue = xrb.v0(i2, trbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : xrb.v0(i3, trbVar));
        num = this.w0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new zv5(this, runnable, b));
        i = this.d0;
        if (i > 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a8 g() {
        int intValue;
        Integer num;
        int i;
        int i2 = xrb.E8;
        int i3 = xrb.F8;
        a8 a8Var = new a8(1, this.d, this.e, false, false);
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        Integer num2 = this.u0;
        trb trbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.v0 == null) {
                a8Var.c(i2, i3);
                num = this.w0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, i2);
                }
                i = this.d0;
                if (i > 0) {
                    r(a8Var, rwe.o(-1, -2));
                    return a8Var;
                }
                a8Var.setMinimumWidth(hl.M(i));
                r(a8Var, rwe.o(this.d0, -2));
                return a8Var;
            }
            intValue = xrb.v0(i2, trbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : xrb.v0(i3, trbVar));
        num = this.w0;
        if (num == null) {
        }
        i = this.d0;
        if (i > 0) {
        }
    }

    public final void h(Runnable runnable, String str, boolean z) {
        i(z, 0, null, str, runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(boolean z, int i, lk9 lk9Var, String str, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        if (this.e == null) {
            return;
        }
        int i3 = xrb.E8;
        int i4 = xrb.F8;
        a8 a8Var = new a8((i == 0 && lk9Var == null) ? 1 : 2, this.d, this.e, false, false);
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        if (lk9Var != null) {
            a8Var.j(str, 0, lk9Var);
        } else if (i != 0) {
            a8Var.j(str, i, null);
        } else {
            a8Var.setText(str);
        }
        a8Var.setChecked(z);
        Integer num2 = this.u0;
        trb trbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.v0 == null) {
                a8Var.c(i3, i4);
                num = this.w0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, i3);
                }
                a8Var.setOnClickListener(new zv5(this, runnable, (byte) 5));
                i2 = this.d0;
                if (i2 > 0) {
                    r(a8Var, rwe.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(hl.M(i2));
                    r(a8Var, rwe.o(this.d0, -2));
                    return;
                }
            }
            intValue = xrb.v0(i3, trbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : xrb.v0(i4, trbVar));
        num = this.w0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new zv5(this, runnable, (byte) 5));
        i2 = this.d0;
        if (i2 > 0) {
        }
    }

    public final void j(int i, long j, Runnable runnable) {
        TLObject b2 = ef7.s1(i).b2(j);
        n(b2, xd6.M0(b2 instanceof TLRPC.User ? 2131743190 : (b2 instanceof TLRPC.Chat) && gd2.V((TLRPC.Chat) b2) ? 2131743204 : 2131743197, null), runnable);
    }

    public final void k() {
        j8 j8Var = new j8(this.e, this.d);
        j8Var.setTag(R.id.fit_width_tag, 1);
        Integer num = this.t0;
        if (num != null) {
            j8Var.setColor(num.intValue());
        }
        r(j8Var, rwe.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (z) {
            a(i, null, charSequence, null, xrb.F8, xrb.E8, runnable);
        }
    }

    public final void m(int i, Runnable runnable, String str, boolean z, boolean z2) {
        if (z) {
            b(i, str, runnable, z2);
        }
    }

    public final void n(TLObject tLObject, String str, Runnable runnable) {
        Context context = this.e;
        FrameLayout frameLayout = new FrameLayout(context);
        int i = xrb.i6;
        trb trbVar = this.d;
        hf0 Y = xrb.Y(xrb.v0(i, trbVar), 0, 12);
        rsb M = vsb.M(i);
        frameLayout.setBackground(Y);
        vsb.j(frameLayout, Y, null, M, trbVar);
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(hl.M(17.0f));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(tLObject);
        de0Var.g(tLObject, rb0Var);
        frameLayout.addView(de0Var, rwe.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        vsb.X(textView, xrb.j5, trbVar);
        byte b = 1;
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(jfc.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView l = tn8.l(frameLayout, textView, rwe.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        vsb.X(l, xrb.q5, trbVar);
        l.setTextSize(1, 13.0f);
        l.setText(hl.F2(str, false, hl.M(1.0f), hl.M(0.66f)));
        frameLayout.addView(l, rwe.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new zv5(this, runnable, b));
        r(frameLayout, rwe.o(-1, 52));
    }

    public final void o(boolean z) {
        int i;
        int i2;
        boolean z2 = this.F instanceof LinearLayout;
        Context context = this.e;
        if (!z2) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.F = linearLayout;
            linearLayout.setOrientation(z ? 1 : 0);
            ViewGroup viewGroup = this.F;
            View view = this.I;
            int i3 = this.i0;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(rwe.z(-1.0f), rwe.z(i3 > 0 ? i3 / hl.p : -2.0f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, !z ? 4 : 0, this.d, context);
        this.I = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new yv5(this, (byte) 1));
        ViewGroup viewGroup2 = this.F;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.I;
        if (z) {
            i = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, rwe.t(-1, -2, 48, i2, i, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        xb xbVar = new xb(this.e, (byte) 22);
        xbVar.setTextSize(1, i);
        vsb.X(xbVar, xrb.j5, this.d);
        xbVar.setPadding(hl.M(13.0f), hl.M(8.0f), hl.M(13.0f), hl.M(8.0f));
        xbVar.setText(bw3.m(charSequence, xbVar.getPaint().getFontMetricsInt(), false, null, 0));
        xbVar.setTag(R.id.fit_width_tag, 1);
        xbVar.setTypeface(null);
        lq7.i(xbVar);
        if (i2 > 0) {
            xbVar.setMaxWidth(i2);
        }
        r(xbVar, rwe.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.fit_width_tag, 1);
        r(view, rwe.o(-1, -2));
    }

    public final void r(View view, LinearLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = this.G;
        if (linearLayout != null) {
            linearLayout.addView(view, layoutParams);
        } else {
            this.I.a(view, layoutParams);
        }
    }

    public final void s() {
        this.y0 = true;
        this.I.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e == null || this.I.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.I.M.getChildAt(r2.getItemsCount() - 1);
        if (childAt instanceof a8) {
            gm textView = ((a8) childAt).getTextView();
            textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + ni5.a(textView.getText(), textView.getPaint()));
        }
    }

    public final void v() {
        if (this.y0) {
            this.y0 = false;
            return;
        }
        dw5 dw5Var = this.m;
        if (dw5Var != null) {
            dw5Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        fw5 fw5Var = this.C;
        if (fw5Var == null) {
            return;
        }
        this.C = null;
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fw5Var.x, 0.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new gi4((Object) fw5Var, (byte) 16));
        this.x0.addListener(new i8(this, fw5Var, viewGroup, (byte) 8));
        boolean z = this.Q;
        if (z && this.x) {
            this.x0.setDuration(250L);
            this.x0.setInterpolator(v43.g);
        } else {
            ValueAnimator valueAnimator2 = this.x0;
            if (z) {
                valueAnimator2.setDuration(380L);
                this.x0.setInterpolator(v43.h);
            } else {
                valueAnimator2.setDuration(150L);
            }
        }
        this.x0.start();
    }

    public final void y(float f) {
        dw5 dw5Var;
        View contentView;
        if (!this.x || !this.Q || (dw5Var = this.m) == null || (contentView = dw5Var.getContentView()) == null) {
            return;
        }
        float max = Math.max(0.0f, Math.min(1.0f, (f - 0.35f) / 0.45f));
        contentView.setPivotX(0.0f);
        contentView.setPivotY(this.z ? contentView.getHeight() : 0.0f);
        contentView.setAlpha(max);
        float S1 = hl.S1(0.94f, 1.0f, max);
        contentView.setScaleX(S1);
        contentView.setScaleY(S1);
    }

    public final View z(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.I;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.F == null) {
            return null;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.F) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
        }
        int i2 = 0;
        while (i2 < this.F.getChildCount() - 1) {
            View childAt = i2 == this.F.getChildCount() + (-1) ? this.I : this.F.getChildAt(i2);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(i);
                if (childAt2 != null) {
                    return childAt2;
                }
                i -= actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount();
            }
            i2++;
        }
        return null;
    }

    public jw5(ViewGroup viewGroup, trb trbVar, View view, boolean z, boolean z2, boolean z3) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.B = -1.0f;
        this.E = new Rect();
        this.O = true;
        this.P = -4;
        this.Z = 1.0f;
        this.s0 = new int[2];
        this.B0 = new int[2];
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = trbVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) hl.B(xrb.v0(xrb.d6, trbVar))) > 0.705d ? (short) 102 : (short) 51;
        this.J = z;
        this.K = z2;
        this.L = z3;
        E();
    }

    public jw5(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, trb trbVar) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.B = -1.0f;
        this.E = new Rect();
        this.O = true;
        this.P = -4;
        this.Z = 1.0f;
        this.s0 = new int[2];
        this.B0 = new int[2];
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.G = linearLayout;
        linearLayout.setOrientation(1);
        this.d = trbVar;
    }
}

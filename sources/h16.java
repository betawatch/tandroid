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
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h16 {
    public boolean A;
    public final int[] A0;
    public boolean B;
    public Integer B0;
    public int C;
    public Integer C0;
    public float D;
    public Integer D0;
    public d16 E;
    public Integer E0;
    public ec F;
    public ValueAnimator F0;
    public final Rect G;
    public pva G0;
    public ViewGroup H;
    public tva H0;
    public final LinearLayout I;
    public boolean I0;
    public int J;
    public boolean J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public b7 K0;
    public final boolean L;
    public View L0;
    public final boolean M;
    public final int[] M0;
    public final boolean N;
    public in0 N0;
    public boolean O;
    public final RectF O0;
    public boolean P;
    public boolean Q;
    public int R;
    public boolean S;
    public byte T;
    public int U;
    public int V;
    public int W;
    public int X;
    public ArrayList Y;
    public ArrayList Z;
    public final ViewGroup a;
    public boolean a0;
    public ViewGroup b;
    public float b0;
    public final e c;
    public boolean c0;
    public final ule d;
    public float d0;
    public final Context e;
    public float e0;
    public final View f;
    public float f0;
    public Drawable g;
    public boolean g0;
    public int h;
    public boolean h0;
    public byte i;
    public boolean i0;
    public boolean j;
    public int j0;
    public int k;
    public short k0;
    public int l;
    public boolean l0;
    public a16 m;
    public boolean m0;
    public z65 n;
    public boolean n0;
    public final float[] o;
    public boolean o0;
    public Runnable p;
    public int p0;
    public float q;
    public boolean q0;
    public float r;
    public boolean r0;
    public short s;
    public float s0;
    public boolean t;
    public float t0;
    public boolean u;
    public boolean u0;
    public boolean v;
    public in0 v0;
    public boolean w;
    public boolean w0;
    public an0 x;
    public View x0;
    public boolean y;
    public le y0;
    public boolean z;
    public fm1 z0;

    public h16(e eVar, View view, boolean z) {
        lr5 parentLayout;
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.M0 = new int[2];
        this.O0 = new RectF();
        if (eVar.getContext() != null) {
            an0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
            if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).M0) || (((eVar instanceof an3) && ((an3) eVar).a0) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).K) || ((eVar instanceof ula) && ((ula) eVar).R)))) && (parentLayout = eVar.getParentLayout()) != null) {
                e safeLastFragment = parentLayout.getSafeLastFragment();
                if (safeLastFragment instanceof yq6) {
                    eVar = safeLastFragment;
                }
            }
            this.c = eVar;
            ule resourceProvider = eVar.getResourceProvider();
            this.d = resourceProvider;
            this.e = eVar.getContext();
            this.f = view;
            this.s = ((double) nm.B(yle.u0(yle.X5, resourceProvider))) > 0.705d ? (short) 102 : (short) 51;
            this.L = z;
            this.N = true;
            this.M = false;
            E();
            if (itemOptionsGlassColors != null) {
                this.x = itemOptionsGlassColors;
                this.v = true;
                this.s = (short) 26;
            }
        }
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

    public static h16 I(ViewGroup viewGroup, ule uleVar, View view) {
        return new h16(viewGroup, uleVar, view, false, false, false);
    }

    public static h16 J(ViewGroup viewGroup, ule uleVar, View view, boolean z) {
        return new h16(viewGroup, uleVar, view, z, false, false);
    }

    public static h16 K(e eVar, View view) {
        return new h16(eVar, view, false);
    }

    public static h16 L(e eVar, View view) {
        return new h16(eVar, view, true);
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

    public static void e(h16 h16Var, lfb lfbVar, final HashSet hashSet, boolean z, Runnable runnable, final ubf ubfVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = h16Var.e;
        cm3 cm3Var = new cm3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        cm3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        h16Var.r(cm3Var, euh.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            a8 a8Var = new a8(2, h16Var.d, h16Var.e, false, false);
            a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
            int i = yle.y8;
            a8Var.c(i, yle.z8);
            a8Var.i(0.12f, i);
            a8Var.k(fj6.M0(2131744205, null), R.drawable.menu_album_add, null);
            a8Var.setOnClickListener(new ko3(runnable, (byte) 5));
            linearLayout.addView(a8Var, euh.o(-1, -2));
        }
        ArrayList arrayList2 = lfbVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final qfb qfbVar = (qfb) obj;
            final int i3 = qfbVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            a8 a8Var2 = new a8(2, h16Var.d, h16Var.e, false, false);
            a8Var2.setChecked(contains);
            a8Var2.setPadding(nm.M(f3), 0, nm.M(f3), 0);
            int i4 = yle.y8;
            a8Var2.c(i4, yle.z8);
            a8Var2.i(f, i4);
            TLRPC.Photo photo = qfbVar.c;
            if (photo == null || (arrayList = photo.sizes) == null) {
                a8Var2.k(qfbVar.b, R.drawable.msg_folders, null);
            } else {
                a8Var2.l(qfbVar.b, au5.f(pg4.y(qfbVar.c.sizes, nm.M(24.0f), false, pg4.y(arrayList, 50, false, null, false), true), qfbVar.c), "50_50", null, null);
            }
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: x06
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
                    ubfVar.a(qfbVar);
                }
            });
            linearLayout.addView(a8Var2, euh.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof e16) {
                arrayList.add(view);
            }
            if (view instanceof f16) {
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        int i = 0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.H == null) {
            return 0;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.H) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        }
        int i2 = 0;
        while (i < this.H.getChildCount() - 1) {
            View childAt = i == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                i2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt).getItemsCount() + i2;
            }
            i++;
        }
        return i2;
    }

    public final a8 B() {
        LinearLayout linearLayout = this.I;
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        View childAt2 = this.K.P.getChildAt(r1.getItemsCount() - 1);
        if (childAt2 instanceof a8) {
            return (a8) childAt2;
        }
        return null;
    }

    public final View C() {
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        return this.K.P.getChildAt(r1.getItemsCount() - 1);
    }

    public final void E() {
        z06 z06Var = new z06(this, this.e, this.d, (this.L ? 1 : 0) | (this.M ? 2 : 0) | (this.N ? 0 : 4));
        this.K = z06Var;
        z06Var.setDispatchKeyEventListener(new v06(this, (byte) 0));
        this.H = this.K;
    }

    public final void F() {
        Q();
        View view = this.f;
        if (view == null) {
            return;
        }
        this.x0 = view;
        view.getLocationOnScreen(this.A0);
        this.y0 = new le(this, (byte) 2);
        this.x0.getViewTreeObserver().addOnScrollChangedListener(this.y0);
        fm1 fm1Var = new fm1(this, (byte) 6);
        this.z0 = fm1Var;
        this.x0.addOnLayoutChangeListener(fm1Var);
    }

    public final boolean G() {
        a16 a16Var = this.m;
        return (a16Var != null && a16Var.isShowing()) || this.I0;
    }

    public final void H() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.P.getChildAt(r1.getItemsCount() - 1);
        if (childAt instanceof a8) {
            ((a8) childAt).setMultiline(false);
        }
    }

    public final h16 M() {
        h16 h16Var = new h16(this.K, this.d);
        h16Var.J = this.K.b(h16Var.I);
        return h16Var;
    }

    public final void N(h16 h16Var) {
        this.J0 = true;
        this.K.getSwipeBack().e(h16Var.J);
    }

    public final void O() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.P.getChildAt(r3.getItemsCount() - 1);
        if (childAt instanceof a8) {
            a8 a8Var = (a8) childAt;
            a8Var.setRightIcon(R.drawable.msg_text_check);
            a8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            a8Var.getRightIcon().setScaleX(0.85f);
            a8Var.getRightIcon().setScaleY(0.85f);
        }
    }

    public final void P(Runnable runnable) {
        if (runnable == null || this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.P.getChildAt(r0.getItemsCount() - 1);
        if (childAt instanceof a8) {
            a8 a8Var = (a8) childAt;
            a8Var.setRightIcon(R.drawable.msg_mini_lock3);
            a8Var.getRightIcon().setAlpha(0.4f);
            a8Var.setOnClickListener(new w06(this, runnable, (byte) 2));
        }
    }

    public final void Q() {
        View view = this.x0;
        if (view != null) {
            if (this.y0 != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this.y0);
                }
            }
            fm1 fm1Var = this.z0;
            if (fm1Var != null) {
                this.x0.removeOnLayoutChangeListener(fm1Var);
            }
        }
        this.y0 = null;
        this.z0 = null;
        this.x0 = null;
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
        a16 a16Var = this.m;
        if (a16Var == null || !a16Var.isShowing() || (view = this.f) == 0 || (viewGroup = this.b) == null || this.H == null || this.K == null) {
            return;
        }
        float[] fArr = this.o;
        D(view, viewGroup, fArr);
        float f2 = fArr[1];
        float f3 = fArr[0];
        if (this.u0) {
            viewGroup.getLocationOnScreen(new int[2]);
            f3 += r7[0];
            f2 += r7[1];
        }
        RectF rectF = new RectF();
        if (view instanceof g16) {
            ((g16) view).d(rectF);
        } else {
            int i2 = this.U;
            if (i2 == 0 || (i = this.V) == 0) {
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
        this.H.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.K.getPadding();
        rectF2.set(padding.left, padding.top, this.H.getMeasuredWidth() - padding.right, this.H.getMeasuredHeight() - padding.bottom);
        if (nm.S1()) {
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
                f = this.H.getMeasuredWidth() / 2.0f;
            } else if (rectF2.width() + f4 > viewGroup.getWidth()) {
                width = rectF.width() + viewGroup.getX() + f4;
                f = rectF2.right;
            } else {
                x = (int) ((viewGroup.getX() + f4) - rectF2.left);
            }
            x = (int) (width - f);
        }
        float height = this.q0 ? 0.0f : rectF.height();
        if (this.o0) {
            y = (int) (viewGroup.getY() + (Math.min(f5 + height, nm.q.y) - this.H.getMeasuredHeight()));
        } else {
            if (this.l0 || f5 + height + this.H.getMeasuredHeight() + nm.M(16.0f) > nm.q.y - nm.n) {
                f5 = (f5 - height) - this.H.getMeasuredHeight();
                if (this.m0 && Math.max(0.0f, f5 + height) + this.H.getMeasuredHeight() > fArr[1] + rectF.top && rectF.height() == view.getHeight()) {
                    f5 = (((viewGroup.getHeight() - this.H.getMeasuredHeight()) / 2.0f) - height) - viewGroup.getY();
                }
            }
            y = (int) (viewGroup.getY() + f5 + height);
        }
        float f6 = x + this.q;
        this.s0 = f6;
        float f7 = y + this.r;
        this.t0 = f7;
        this.m.update((int) f6, (int) f7, -1, -1);
    }

    public final void S(int i) {
        int i2 = 0;
        while (i2 < this.H.getChildCount()) {
            View childAt = i2 == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i2);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackgroundColor(i);
            }
            i2++;
        }
    }

    public final void T(kn0 kn0Var, nn0 nn0Var, boolean z) {
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            in0 c = kn0Var.c(viewGroup, null, z);
            c.q(nn0Var);
            c.r(nm.M(8.0f));
            c.V.e = true;
            c.s(nm.M(12.0f));
            viewGroup.setBackground(c);
        }
    }

    public final void U(tn0 tn0Var, float f, float f2) {
        Drawable e = h50.e(this.e, R.drawable.popup_fixed_alert4);
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new wn0(new xn0(tn0Var, viewGroup, 5, false), this.H.getX() + this.s0 + f, this.H.getY() + this.t0 + f2, e, nm.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.H.getChildCount(); i++) {
            View childAt = this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new wn0(new xn0(tn0Var, childAt, 5, false), this.H.getX() + this.s0 + f + childAt.getX(), this.H.getY() + this.t0 + f2 + childAt.getY(), e, nm.M(12.0f)));
            }
        }
    }

    public final void V(int i, int i2) {
        this.C0 = Integer.valueOf(i);
        this.D0 = Integer.valueOf(i2);
        int i3 = 0;
        while (i3 < this.H.getChildCount()) {
            View childAt = i3 == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i3);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                for (int i4 = 0; i4 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i4++) {
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i4);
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
        this.B0 = Integer.valueOf(i);
        if (this.H != null) {
            int i2 = 0;
            while (i2 < this.H.getChildCount()) {
                View childAt = i2 == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i3);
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
        if (i == 5 && this.L) {
            ViewGroup viewGroup = this.H;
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
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        if (i == 0 && drawable == null) {
            a8Var.setText(charSequence);
        } else {
            a8Var.k(charSequence, i, drawable);
        }
        if (!TextUtils.isEmpty(str)) {
            a8Var.setSubtext(str);
        }
        Integer num2 = this.C0;
        ule uleVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                a8Var.c(i3, i2);
                num = this.E0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.i(0.12f, i3);
                }
                a8Var.setOnClickListener(new w06(this, runnable, (byte) 3));
                i4 = this.j0;
                if (i4 > 0) {
                    r(a8Var, euh.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(nm.M(i4));
                    r(a8Var, euh.o(this.j0, -2));
                    return;
                }
            }
            intValue = yle.u0(i3, uleVar);
        }
        Integer num3 = this.D0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : yle.u0(i2, uleVar));
        num = this.E0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new w06(this, runnable, (byte) 3));
        i4 = this.j0;
        if (i4 > 0) {
        }
    }

    public final void a0(float f) {
        a16 a16Var = this.m;
        if (a16Var != null) {
            a16Var.update((int) this.s0, (int) (this.t0 + f), -1, -1);
            in0 in0Var = this.v0;
            if (in0Var != null) {
                in0Var.i(this.s0, this.t0 + f);
                this.v0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = yle.j7;
            i3 = i2;
        } else {
            i2 = yle.z8;
            i3 = yle.y8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0() {
        if (this.H != null) {
            int i = this.C;
            int round = i > 0 ? Math.round(i / nm.p) : 12;
            int i2 = 0;
            while (i2 < this.H.getChildCount()) {
                View childAt = i2 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    mme mmeVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = mmeVar.getChildAt(0);
                        View childAt3 = mmeVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z = childAt2 instanceof a8;
                        ule uleVar = this.d;
                        if (z) {
                            ((a8) childAt2).n(round, true, childAt2 == childAt3);
                        } else if ((childAt2 instanceof bd7) || (childAt2 instanceof FrameLayout)) {
                            int i3 = yle.C5;
                            ane.R(childAt2, yle.W(yle.u0(i3, uleVar), round, childAt2 == childAt3 ? round : 0), null, ane.M(i3), uleVar);
                        } else if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                            int i4 = yle.C5;
                            qw9 W = yle.W(yle.u0(i4, uleVar), round, childAt2 == childAt3 ? round : 0);
                            wme M = ane.M(i4);
                            childAt2.setBackground(W);
                            ane.j(childAt2, W, null, M, uleVar);
                        }
                        if (childAt3 instanceof a8) {
                            ((a8) childAt3).n(round, childAt3 == childAt2, true);
                        } else if ((childAt3 instanceof bd7) || (childAt3 instanceof FrameLayout)) {
                            int i5 = yle.C5;
                            ane.R(childAt3, yle.W(yle.u0(i5, uleVar), childAt2 == childAt3 ? round : 0, round), null, ane.M(i5), uleVar);
                        } else if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                            int i6 = yle.C5;
                            qw9 W2 = yle.W(yle.u0(i6, uleVar), childAt2 == childAt3 ? round : 0, round);
                            wme M2 = ane.M(i6);
                            childAt3.setBackground(W2);
                            ane.j(childAt3, W2, null, M2, uleVar);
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
        nm.F2(a8Var);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        Integer num2 = this.C0;
        ule uleVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                a8Var.c(yle.y8, yle.z8);
                num = this.E0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.i(0.12f, yle.y8);
                }
                i = this.j0;
                if (i > 0) {
                    r(a8Var, euh.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(nm.M(i));
                    r(a8Var, euh.o(this.j0, -2));
                    return;
                }
            }
            intValue = yle.u0(yle.y8, uleVar);
        }
        Integer num3 = this.D0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : yle.u0(yle.z8, uleVar));
        num = this.E0;
        if (num == null) {
        }
        i = this.j0;
        if (i > 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0781 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x07dc  */
    /* JADX WARN: Removed duplicated region for block: B:276:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0767  */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        ?? r18;
        float f;
        float f2;
        int i;
        boolean z;
        int width;
        int i2;
        int height;
        boolean z2;
        float f3;
        an0 an0Var;
        int i3;
        in0 c;
        float f4;
        ViewGroup viewGroup;
        d16 d16Var;
        float measuredHeight;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        float x;
        float f5;
        float width2;
        float f6;
        d16 d16Var2;
        if (this.m != null || this.I != null || this.I0 || A() <= 0) {
            return;
        }
        b0();
        if (this.x != null) {
            ViewGroup viewGroup2 = this.H;
            if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setEdgeRowsInset(nm.M(5.0f));
            } else if (viewGroup2 != null) {
                for (int i4 = 0; i4 < this.H.getChildCount(); i4++) {
                    if (this.H.getChildAt(i4) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.H.getChildAt(i4)).setEdgeRowsInset(nm.M(5.0f));
                    }
                }
            }
        }
        if (this.k0 > 0) {
            int i5 = 0;
            while (i5 < this.H.getChildCount() - 1) {
                View childAt = i5 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i5);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i6 = 0; i6 < actionBarPopupWindow$ActionBarPopupWindowLayout3.getItemsCount(); i6++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.P.getChildAt(i6).getLayoutParams().width = nm.M(this.k0);
                    }
                }
                i5++;
            }
        } else if (this.j0 > 0) {
            int i7 = 0;
            while (i7 < this.H.getChildCount() - 1) {
                View childAt2 = i7 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i7);
                if (childAt2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt2;
                    for (int i8 = 0; i8 < actionBarPopupWindow$ActionBarPopupWindowLayout4.getItemsCount(); i8++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout4.P.getChildAt(i8).setMinimumWidth(nm.M(this.j0));
                    }
                }
                i7++;
            }
        }
        pva pvaVar = this.G0;
        boolean z3 = this.L;
        byte b = 2;
        if (pvaVar != null && this.H0 != null && this.H == this.K && !z3) {
            pvaVar.setOnClosed(new hp1(this, b));
            this.I0 = true;
            this.G0.h(this.H0, null, this.K);
            return;
        }
        if ((this.u || this.v) && this.n == null) {
            this.n = new z65();
        }
        ViewGroup viewGroup3 = this.a;
        e eVar = this.c;
        ViewGroup overlayContainerView = viewGroup3 == null ? eVar.getParentLayout().getOverlayContainerView() : viewGroup3;
        this.b = overlayContainerView;
        Context context = this.e;
        if (context == null || overlayContainerView == null) {
            return;
        }
        Point point = nm.q;
        float f7 = point.y / 2.0f;
        float[] fArr = this.o;
        ?? r14 = this.f;
        if (r14 != 0) {
            D(r14, overlayContainerView, fArr);
            f7 = fArr[1];
            f2 = fArr[0];
            f = 2.0f;
            if (this.u0) {
                overlayContainerView.getLocationOnScreen(new int[2]);
                r18 = 0;
                f2 += r12[0];
                f7 += r12[1];
            } else {
                r18 = 0;
            }
        } else {
            r18 = 0;
            f = 2.0f;
            f2 = 0.0f;
        }
        RectF rectF = new RectF();
        if (r14 instanceof g16) {
            ((g16) r14).d(rectF);
        } else {
            int i9 = this.U;
            if (i9 == 0 || (i = this.V) == 0) {
                rectF.set(0.0f, 0.0f, r14.getMeasuredWidth(), r14.getMeasuredHeight());
            } else {
                rectF.set(0.0f, 0.0f, i9, i);
            }
        }
        float f8 = f2 + rectF.left;
        float f9 = f7 + rectF.top;
        if (this.j) {
            fArr[r18] = 0.0f;
            f8 = 0.0f;
        }
        this.Y = null;
        this.Z = null;
        if (eVar != null && eVar.clipsScrimUnderOccluders() && overlayContainerView.getRootView() != null) {
            this.Y = new ArrayList();
            this.Z = new ArrayList();
            t(overlayContainerView.getRootView(), this.Y, this.Z);
        }
        if (this.s > 0 || this.u || this.v) {
            d16 d16Var3 = new d16(this, context);
            this.E = d16Var3;
            this.F = new ec(d16Var3, (byte) 8);
            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(this.F);
            overlayContainerView.addView(this.E, euh.c(-1.0f, -1));
            this.E.setProgress(0.0f);
            if (this.g0) {
                if (r14 instanceof g16) {
                    ((g16) r14).setScrimHidden(true);
                } else {
                    r14.setVisibility(4);
                }
            }
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.F0 = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.F0 = ofFloat;
            ofFloat.addUpdateListener(new od4(this, rectF));
            this.F0.addListener(new ui4(this, rectF));
            boolean z4 = this.S;
            ValueAnimator valueAnimator2 = this.F0;
            if (z4) {
                z = z3;
                valueAnimator2.setDuration(380L);
                this.F0.setInterpolator(i63.h);
            } else {
                z = z3;
                valueAnimator2.setDuration(150L);
            }
            this.F0.start();
        } else {
            z = z3;
        }
        if (this.S && (d16Var2 = this.E) != null && this.U != 0) {
            d16Var2.w = (overlayContainerView.getWidth() - this.U) / f;
            if (this.T == 3) {
                this.E.w = nm.M(36.0f);
            }
            f8 = (-fArr[r18]) + this.E.w + f8;
        }
        this.H.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.K.getPadding();
        rectF2.set(padding.left, padding.top, this.H.getMeasuredWidth() - padding.right, this.H.getMeasuredHeight() - padding.bottom);
        a16 a16Var = new a16(this, this.H, overlayContainerView);
        this.m = a16Var;
        a16Var.setOnDismissListener(new nr(this, overlayContainerView, (byte) 1));
        this.m.setOutsideTouchable(true);
        this.m.setFocusable(!this.h0);
        boolean z5 = r18;
        this.m.setBackgroundDrawable(new ColorDrawable(z5 ? 1 : 0));
        this.m.setAnimationStyle(R.style.PopupContextAnimation);
        if (this.y && this.S) {
            this.m.setAnimationStyle(z5 ? 1 : 0);
            this.m.b = z5;
        }
        if (this.r0) {
            this.m.setInputMethodMode(2);
            this.m.setSoftInputMode(z5 ? 1 : 0);
        } else if (this.h0) {
            this.m.setInputMethodMode(1);
            this.m.setSoftInputMode(32);
        } else {
            boolean z6 = this.i0;
            a16 a16Var2 = this.m;
            if (z6) {
                a16Var2.setInputMethodMode(1);
                this.m.setSoftInputMode(32);
            } else {
                a16Var2.setInputMethodMode(2);
                this.m.setSoftInputMode(0);
            }
        }
        if (nm.S1()) {
            f9 += overlayContainerView.getPaddingTop();
            f8 -= overlayContainerView.getPaddingLeft();
        }
        byte b2 = 5;
        if (r14 != 0) {
            byte b3 = this.i;
            if (b3 == 3) {
                width = (int) (overlayContainerView.getX() + f8);
            } else {
                if (b3 == 5) {
                    width2 = rectF.width() + overlayContainerView.getX() + f8;
                    f6 = rectF2.right;
                } else {
                    if (b3 == 1) {
                        x = (rectF.width() / f) + overlayContainerView.getX() + f8;
                        f5 = this.H.getMeasuredWidth() / f;
                    } else if (rectF2.width() + f8 > overlayContainerView.getWidth()) {
                        width2 = rectF.width() + overlayContainerView.getX() + f8;
                        f6 = rectF2.right;
                    } else {
                        x = overlayContainerView.getX() + f8;
                        f5 = rectF2.left;
                    }
                    width = (int) (x - f5);
                }
                width = (int) (width2 - f6);
            }
        } else {
            width = (overlayContainerView.getWidth() - this.H.getMeasuredWidth()) / 2;
        }
        if (this.r0) {
            i2 = 0;
        } else {
            Rect rect = new Rect();
            View rootView = overlayContainerView.getRootView();
            overlayContainerView.getWindowVisibleDisplayFrame(rect);
            i2 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? nm.m : 0)) - nm.s1(rootView)) - (rect.bottom - rect.top));
        }
        int i10 = (point.y - nm.n) - i2;
        float height2 = this.q0 ? 0.0f : rectF.height();
        if (this.o0) {
            float f10 = f9 + height2;
            height = this.S ? (int) f10 : (int) (overlayContainerView.getY() + (Math.min(f10, i10) - this.H.getMeasuredHeight()));
        } else if (r14 != 0) {
            if (this.l0 || (!this.n0 && f9 + height2 + this.H.getMeasuredHeight() + nm.M(16.0f) > i10)) {
                f9 = (f9 - height2) - this.H.getMeasuredHeight();
                if (!this.m0 || Math.max(0.0f, f9 + height2) + this.H.getMeasuredHeight() <= fArr[1] + rectF.top || rectF.height() != r14.getHeight()) {
                    z2 = true;
                    height = (int) (overlayContainerView.getY() + f9 + height2);
                    if (z && z2 && !this.O && (actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K) != null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
                    }
                    if (this.S || (d16Var = this.E) == null) {
                        f3 = 8.0f;
                    } else {
                        float f11 = rectF.bottom;
                        float f12 = this.b0;
                        float f13 = f11 * f12;
                        this.e0 = 0.0f;
                        this.d0 = 0.0f;
                        float f14 = ((f12 + 1.0f) * rectF.right) / f;
                        f3 = 8.0f;
                        d16Var.x = ((((overlayContainerView.getHeight() - this.W) - this.X) - (this.H.getMeasuredHeight() + f13)) / f) + this.W;
                        this.A = false;
                        if (this.z) {
                            float measuredHeight2 = this.H.getMeasuredHeight();
                            float f15 = this.W;
                            float height3 = overlayContainerView.getHeight() - this.X;
                            float f16 = fArr[1];
                            float f17 = f16 + f13;
                            if (f16 >= f15 && f17 <= height3) {
                                if (f17 + measuredHeight2 <= height3) {
                                    this.E.x = f16;
                                } else if (f16 - measuredHeight2 >= f15) {
                                    this.E.x = f16;
                                    this.A = true;
                                }
                            }
                            float f18 = height3 - (measuredHeight2 + f13);
                            if (f18 >= f15) {
                                this.E.x = Math.max(f15, Math.min(f18, f16));
                            }
                        }
                        if (this.c0) {
                            float measuredHeight3 = this.H.getMeasuredHeight();
                            float f19 = this.W;
                            float height4 = overlayContainerView.getHeight() - this.X;
                            this.A = false;
                            float f20 = f13 + measuredHeight3;
                            float f21 = height4 - f19;
                            d16 d16Var4 = this.E;
                            if (f20 > f21) {
                                d16Var4.x = f19;
                                float f22 = height4 - measuredHeight3;
                                this.f0 = f22;
                                this.d0 = (f19 + f13) - f22;
                            } else {
                                d16Var4.x = Math.max(f19, Math.min((height4 - measuredHeight3) - f13, fArr[1]));
                                this.f0 = this.E.x + f13;
                            }
                        }
                        boolean z7 = this.A;
                        if (z7 && z && !this.O && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.K) != null) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                        }
                        if (this.c0) {
                            measuredHeight = this.f0;
                        } else {
                            d16 d16Var5 = this.E;
                            measuredHeight = z7 ? d16Var5.x - this.H.getMeasuredHeight() : d16Var5.x + f13;
                        }
                        int i11 = (int) measuredHeight;
                        width = (int) (((this.E.w + f14) - this.H.getMeasuredWidth()) + nm.M(4.0f));
                        if (this.T == 3) {
                            width = (int) (this.E.w - nm.M(8.0f));
                        }
                        height = i11;
                    }
                    if (!this.w) {
                        if (eVar != null && eVar.getFragmentView() != null) {
                            eVar.getFragmentView().getRootView().dispatchTouchEvent(nm.S());
                        } else if (viewGroup3 != null) {
                            overlayContainerView.dispatchTouchEvent(nm.S());
                        }
                    }
                    if (this.v && this.n != null) {
                        int i12 = yle.y8;
                        ule uleVar = this.d;
                        W(yle.q1(0.06f, yle.u0(i12, uleVar)));
                        wme K = ane.K(0.06f, i12);
                        if (this.H != null) {
                            int i13 = 0;
                            while (i13 < this.H.getChildCount()) {
                                View childAt3 = i13 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i13);
                                if (childAt3 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt3;
                                    for (int i14 = 0; i14 < actionBarPopupWindow$ActionBarPopupWindowLayout5.getItemsCount(); i14++) {
                                        View childAt4 = actionBarPopupWindow$ActionBarPopupWindowLayout5.P.getChildAt(i14);
                                        if (childAt4 instanceof j8) {
                                            ane.i(childAt4, K, uleVar);
                                        }
                                    }
                                } else if (childAt3 instanceof j8) {
                                    ane.i(childAt3, K, uleVar);
                                }
                                i13++;
                            }
                        }
                        an0Var = this.x;
                        if (an0Var == null) {
                            an0Var = awg.k(uleVar);
                        }
                        i3 = this.C;
                        if (i3 <= 0) {
                            i3 = nm.M(this.x != null ? 22.0f : 12.0f);
                        }
                        z65 z65Var = this.n;
                        c = new kn0(z65Var, z65Var, z65Var).c(this.H, null, true);
                        c.q(an0Var);
                        c.r(nm.M(f3));
                        c.V.e = true;
                        float f23 = i3;
                        c.s(f23);
                        f4 = this.D;
                        if (f4 >= 0.0f) {
                            c.a0 = f4;
                        }
                        this.v0 = c;
                        float f24 = width;
                        float f25 = height;
                        c.i(this.q + f24, this.r + f25);
                        viewGroup = this.H;
                        if (viewGroup == this.K && (viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getChildCount() > 1) {
                            final float f26 = f24 + this.q;
                            final float f27 = f25 + this.r;
                            for (int i15 = 0; i15 < this.H.getChildCount(); i15++) {
                                View childAt5 = this.H.getChildAt(i15);
                                if (childAt5 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    z65 z65Var2 = this.n;
                                    final in0 c2 = new kn0(z65Var2, z65Var2, z65Var2).c(childAt5, null, true);
                                    c2.q(an0Var);
                                    c2.r(nm.M(f3));
                                    c2.V.e = true;
                                    c2.s(f23);
                                    float f28 = this.D;
                                    if (f28 >= 0.0f) {
                                        c2.a0 = f28;
                                    }
                                    c2.i(childAt5.getLeft() + f26, childAt5.getTop() + f27);
                                    childAt5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: y06
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23) {
                                            in0.this.i(f26 + i16, f27 + i17);
                                        }
                                    });
                                    childAt5.setBackground(c2);
                                }
                            }
                        } else {
                            this.H.setBackground(c);
                        }
                    }
                    a16 a16Var3 = this.m;
                    a16Var3.g = this.P;
                    float f29 = width + this.q;
                    this.s0 = f29;
                    float f30 = height + this.r;
                    this.t0 = f30;
                    a16Var3.showAtLocation(overlayContainerView, 0, (int) f29, (int) f30);
                    ValueAnimator valueAnimator3 = this.F0;
                    y(valueAnimator3 != null ? ((Float) valueAnimator3.getAnimatedValue()).floatValue() : 1.0f);
                    if (this.y && this.S) {
                        a16 a16Var4 = this.m;
                        a16Var4.b = true;
                        a16Var4.c = (short) 120;
                    }
                    if (this.w && r14 != 0) {
                        if (r14.getParent() != null) {
                            r14.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        b7 b7Var = new b7(new WeakReference(this), (byte) 6);
                        this.K0 = b7Var;
                        r14.setOnTouchListener(b7Var);
                    }
                    if (this.S && this.d0 > 0.0f && this.E != null) {
                        View.OnTouchListener onTouchListener = this.m.k;
                        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                        OverScroller overScroller = new OverScroller(context);
                        Runnable[] runnableArr = new Runnable[1];
                        runnableArr[0] = new hz5(this, overScroller, runnableArr, b2);
                        this.m.setTouchInterceptor(new b16(this, overScroller, scaledTouchSlop, runnableArr, onTouchListener));
                    }
                    if (this.w0) {
                        F();
                        return;
                    }
                    return;
                }
                f9 = (((overlayContainerView.getHeight() - this.H.getMeasuredHeight()) / f) - height2) - overlayContainerView.getY();
            }
            z2 = false;
            height = (int) (overlayContainerView.getY() + f9 + height2);
            if (z) {
                actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
            }
            if (this.S) {
            }
            f3 = 8.0f;
            if (!this.w) {
            }
            if (this.v) {
                int i122 = yle.y8;
                ule uleVar2 = this.d;
                W(yle.q1(0.06f, yle.u0(i122, uleVar2)));
                wme K2 = ane.K(0.06f, i122);
                if (this.H != null) {
                }
                an0Var = this.x;
                if (an0Var == null) {
                }
                i3 = this.C;
                if (i3 <= 0) {
                }
                z65 z65Var3 = this.n;
                c = new kn0(z65Var3, z65Var3, z65Var3).c(this.H, null, true);
                c.q(an0Var);
                c.r(nm.M(f3));
                c.V.e = true;
                float f232 = i3;
                c.s(f232);
                f4 = this.D;
                if (f4 >= 0.0f) {
                }
                this.v0 = c;
                float f242 = width;
                float f252 = height;
                c.i(this.q + f242, this.r + f252);
                viewGroup = this.H;
                if (viewGroup == this.K) {
                }
                this.H.setBackground(c);
            }
            a16 a16Var32 = this.m;
            a16Var32.g = this.P;
            float f292 = width + this.q;
            this.s0 = f292;
            float f302 = height + this.r;
            this.t0 = f302;
            a16Var32.showAtLocation(overlayContainerView, 0, (int) f292, (int) f302);
            ValueAnimator valueAnimator32 = this.F0;
            y(valueAnimator32 != null ? ((Float) valueAnimator32.getAnimatedValue()).floatValue() : 1.0f);
            if (this.y) {
                a16 a16Var42 = this.m;
                a16Var42.b = true;
                a16Var42.c = (short) 120;
            }
            if (this.w) {
                if (r14.getParent() != null) {
                }
                b7 b7Var2 = new b7(new WeakReference(this), (byte) 6);
                this.K0 = b7Var2;
                r14.setOnTouchListener(b7Var2);
            }
            if (this.S) {
                View.OnTouchListener onTouchListener2 = this.m.k;
                int scaledTouchSlop2 = ViewConfiguration.get(context).getScaledTouchSlop();
                OverScroller overScroller2 = new OverScroller(context);
                Runnable[] runnableArr2 = new Runnable[1];
                runnableArr2[0] = new hz5(this, overScroller2, runnableArr2, b2);
                this.m.setTouchInterceptor(new b16(this, overScroller2, scaledTouchSlop2, runnableArr2, onTouchListener2));
            }
            if (this.w0) {
            }
        } else {
            height = (overlayContainerView.getHeight() - this.H.getMeasuredHeight()) / 2;
        }
        z2 = false;
        if (z) {
        }
        if (this.S) {
        }
        f3 = 8.0f;
        if (!this.w) {
        }
        if (this.v) {
        }
        a16 a16Var322 = this.m;
        a16Var322.g = this.P;
        float f2922 = width + this.q;
        this.s0 = f2922;
        float f3022 = height + this.r;
        this.t0 = f3022;
        a16Var322.showAtLocation(overlayContainerView, 0, (int) f2922, (int) f3022);
        ValueAnimator valueAnimator322 = this.F0;
        y(valueAnimator322 != null ? ((Float) valueAnimator322.getAnimatedValue()).floatValue() : 1.0f);
        if (this.y) {
        }
        if (this.w) {
        }
        if (this.S) {
        }
        if (this.w0) {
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
        int i3 = yle.y8;
        int i4 = yle.z8;
        k2d f = t9f.h(i).f();
        a8 a8Var = new a8(0, this.d, this.e, false, false);
        byte b = 0;
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setText(faf.r(f));
        a8Var.setClipToPadding(false);
        a8Var.a.setPadding((a8Var.d && a8Var.e == null) ? 0 : nm.M(43.0f), 0, (a8Var.d || a8Var.e != null) ? nm.M(43.0f) : 0, 0);
        cg0 cg0Var = new cg0(context);
        cg0Var.getImageReceiver().d = i;
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p(f);
        cg0Var.setRoundRadius(nm.M(34.0f));
        cg0Var.g(f, sd0Var);
        cg0Var.setScaleX(z ? 0.84f : 1.0f);
        cg0Var.setScaleY(z ? 0.84f : 1.0f);
        a8Var.addView(cg0Var, euh.d(34, 34.0f, (fj6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        ule uleVar = this.d;
        if (z) {
            View view = new View(context);
            int M = nm.M(34.0f);
            int i5 = yle.xi;
            ole oleVar = new ole(nm.M(2.0f), yle.u0(i5, uleVar), M);
            view.setBackground(oleVar);
            ane.x(view, oleVar, i5, uleVar, PorterDuff.Mode.SRC_IN);
            a8Var.addView(view, euh.b(36.0f, 36.0f, (fj6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.C0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                a8Var.c(i3, i4);
                num = this.E0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.i(0.12f, i3);
                }
                a8Var.setOnClickListener(new w06(this, runnable, b));
                i2 = this.j0;
                if (i2 > 0) {
                    r(a8Var, euh.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(nm.M(i2));
                    r(a8Var, euh.o(this.j0, -2));
                    return;
                }
            }
            intValue = yle.u0(i3, uleVar);
        }
        Integer num3 = this.D0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : yle.u0(i4, uleVar));
        num = this.E0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new w06(this, runnable, b));
        i2 = this.j0;
        if (i2 > 0) {
        }
    }

    public final void d0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void e0(int i, int i2) {
        View x = x(this.H, i, i2);
        View view = this.L0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.L0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.L0;
        if (view2 != null) {
            view2.getLocationOnScreen(this.M0);
            this.L0.drawableHotspotChanged(i - r1[0], i2 - r1[1]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0168  */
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
        int i2 = yle.y8;
        int i3 = yle.z8;
        a8 a8Var = new a8(0, this.d, this.e, false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        if (tLObject instanceof bxb) {
            bxb bxbVar = (bxb) tLObject;
            a8Var.setText(bxbVar.title);
            a8Var.setSubtext(qe2.V(bxbVar) ? fj6.M0(2131751313, null) : fj6.M0(2131754872, null).toLowerCase());
        } else if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            a8Var.setText(faf.r(k2dVar));
            if (k2dVar.id == t9f.h(t9f.w0).e()) {
                a8Var.setSubtext(fj6.M0(2131742759, null));
            } else if (faf.v(k2dVar)) {
                a8Var.setSubtext(fj6.M0(2131753111, null));
            }
        }
        a8Var.setClipToPadding(false);
        a8Var.a.setPadding((a8Var.d && a8Var.e == null) ? 0 : nm.M(43.0f), 0, (a8Var.d || a8Var.e != null) ? nm.M(43.0f) : 0, 0);
        cg0 cg0Var = new cg0(context);
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.n(tLObject);
        cg0Var.setRoundRadius(nm.M(34.0f));
        cg0Var.g(tLObject, sd0Var);
        cg0Var.setScaleX(z ? 0.84f : 1.0f);
        cg0Var.setScaleY(z ? 0.84f : 1.0f);
        a8Var.addView(cg0Var, euh.d(34, 34.0f, (fj6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        ule uleVar = this.d;
        if (z) {
            View view = new View(context);
            int M = nm.M(34.0f);
            int i4 = yle.xi;
            ole oleVar = new ole(nm.M(2.0f), yle.u0(i4, uleVar), M);
            view.setBackground(oleVar);
            ane.x(view, oleVar, i4, uleVar, PorterDuff.Mode.SRC_IN);
            a8Var.addView(view, euh.b(36.0f, 36.0f, (fj6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.C0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                a8Var.c(i2, i3);
                num = this.E0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.i(0.12f, i2);
                }
                a8Var.setOnClickListener(new w06(this, runnable, (byte) 4));
                i = this.j0;
                if (i > 0) {
                    r(a8Var, euh.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(nm.M(i));
                    r(a8Var, euh.o(this.j0, -2));
                    return;
                }
            }
            intValue = yle.u0(i2, uleVar);
        }
        Integer num3 = this.D0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : yle.u0(i3, uleVar));
        num = this.E0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new w06(this, runnable, (byte) 4));
        i = this.j0;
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
        int i2 = yle.y8;
        int i3 = yle.z8;
        a8 a8Var = new a8(1, this.d, this.e, false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        Integer num2 = this.C0;
        ule uleVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                a8Var.c(i2, i3);
                num = this.E0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.i(0.12f, i2);
                }
                i = this.j0;
                if (i > 0) {
                    r(a8Var, euh.o(-1, -2));
                    return a8Var;
                }
                a8Var.setMinimumWidth(nm.M(i));
                r(a8Var, euh.o(this.j0, -2));
                return a8Var;
            }
            intValue = yle.u0(i2, uleVar);
        }
        Integer num3 = this.D0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : yle.u0(i3, uleVar));
        num = this.E0;
        if (num == null) {
        }
        i = this.j0;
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
    public final void i(boolean z, int i, oq9 oq9Var, String str, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        if (this.e == null) {
            return;
        }
        int i3 = yle.y8;
        int i4 = yle.z8;
        a8 a8Var = new a8((i == 0 && oq9Var == null) ? 1 : 2, this.d, this.e, false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        if (oq9Var != null) {
            a8Var.k(str, 0, oq9Var);
        } else if (i != 0) {
            a8Var.k(str, i, null);
        } else {
            a8Var.setText(str);
        }
        a8Var.setChecked(z);
        Integer num2 = this.C0;
        ule uleVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                a8Var.c(i3, i4);
                num = this.E0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.i(0.12f, i3);
                }
                a8Var.setOnClickListener(new w06(this, runnable, (byte) 5));
                i2 = this.j0;
                if (i2 > 0) {
                    r(a8Var, euh.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(nm.M(i2));
                    r(a8Var, euh.o(this.j0, -2));
                    return;
                }
            }
            intValue = yle.u0(i3, uleVar);
        }
        Integer num3 = this.D0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : yle.u0(i4, uleVar));
        num = this.E0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new w06(this, runnable, (byte) 5));
        i2 = this.j0;
        if (i2 > 0) {
        }
    }

    public final void j(int i, long j, Runnable runnable) {
        TLObject f2 = mk7.w1(i).f2(j);
        n(f2, fj6.M0(f2 instanceof k2d ? 2131742957 : (f2 instanceof bxb) && qe2.V((bxb) f2) ? 2131742971 : 2131742964, null), runnable);
    }

    public final void k() {
        j8 j8Var = new j8(this.e, this.d);
        j8Var.setTag(R.id.fit_width_tag, 1);
        Integer num = this.B0;
        if (num != null) {
            j8Var.setColor(num.intValue());
        }
        r(j8Var, euh.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (z) {
            a(i, null, charSequence, null, yle.z8, yle.y8, runnable);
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
        int i = yle.c6;
        ule uleVar = this.d;
        qw9 W = yle.W(yle.u0(i, uleVar), 0, 12);
        wme M = ane.M(i);
        frameLayout.setBackground(W);
        ane.j(frameLayout, W, null, M, uleVar);
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(17.0f));
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.n(tLObject);
        cg0Var.g(tLObject, sd0Var);
        frameLayout.addView(cg0Var, euh.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        ane.X(textView, yle.d5, uleVar);
        byte b = 1;
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof k2d) {
            textView.setText(faf.r((k2d) tLObject));
        } else if (tLObject instanceof bxb) {
            textView.setText(((bxb) tLObject).title);
        }
        TextView m = nu8.m(frameLayout, textView, euh.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        ane.X(m, yle.k5, uleVar);
        m.setTextSize(1, 13.0f);
        m.setText(nm.J2(str, false, nm.M(1.0f), nm.M(0.66f)));
        frameLayout.addView(m, euh.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new w06(this, runnable, b));
        r(frameLayout, euh.o(-1, 52));
    }

    public final void o(boolean z) {
        int i;
        int i2;
        boolean z2 = this.H instanceof LinearLayout;
        Context context = this.e;
        if (!z2) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.H = linearLayout;
            linearLayout.setOrientation(z ? 1 : 0);
            ViewGroup viewGroup = this.H;
            View view = this.K;
            int i3 = this.p0;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(euh.z(-1.0f), euh.z(i3 > 0 ? i3 / nm.p : -2.0f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, !z ? 4 : 0, this.d, context);
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new v06(this, (byte) 1));
        ViewGroup viewGroup2 = this.H;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (z) {
            i = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, euh.t(-1, -2, 48, i2, i, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        yb ybVar = new yb(this.e, (byte) 26);
        ybVar.setTextSize(1, i);
        ane.X(ybVar, yle.d5, this.d);
        ybVar.setPadding(nm.M(13.0f), nm.M(8.0f), nm.M(13.0f), nm.M(8.0f));
        ybVar.setText(oz3.m(charSequence, ybVar.getPaint().getFontMetricsInt(), false, null, 0));
        ybVar.setTag(R.id.fit_width_tag, 1);
        ybVar.setTypeface(null);
        ex7.i(ybVar);
        if (i2 > 0) {
            ybVar.setMaxWidth(i2);
        }
        r(ybVar, euh.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.fit_width_tag, 1);
        r(view, euh.o(-1, -2));
    }

    public final void r(View view, LinearLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            linearLayout.addView(view, layoutParams);
        } else {
            this.K.a(view, layoutParams);
        }
    }

    public final void s() {
        this.J0 = true;
        this.K.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.P.getChildAt(r2.getItemsCount() - 1);
        if (childAt instanceof a8) {
            mn textView = ((a8) childAt).getTextView();
            textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + an5.a(textView.getText(), textView.getPaint()));
        }
    }

    public final void v() {
        pva pvaVar;
        if (this.J0) {
            this.J0 = false;
            return;
        }
        if (this.I0 && (pvaVar = this.G0) != null) {
            pvaVar.a(true);
            return;
        }
        a16 a16Var = this.m;
        if (a16Var != null) {
            a16Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        d16 d16Var = this.E;
        if (d16Var == null) {
            return;
        }
        this.E = null;
        d16Var.a = this.B && this.S;
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(d16Var.y, 0.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new od4((Object) d16Var, (byte) 27));
        this.F0.addListener(new i8(this, d16Var, viewGroup, (byte) 9));
        if (d16Var.a) {
            this.F0.setDuration(220L);
            this.F0.setInterpolator(i63.g);
        } else {
            boolean z = this.S;
            if (z && this.y) {
                this.F0.setDuration(250L);
                this.F0.setInterpolator(i63.g);
            } else {
                ValueAnimator valueAnimator2 = this.F0;
                if (z) {
                    valueAnimator2.setDuration(380L);
                    this.F0.setInterpolator(i63.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.F0.start();
    }

    public final void y(float f) {
        a16 a16Var;
        View contentView;
        if (!this.y || !this.S || (a16Var = this.m) == null || (contentView = a16Var.getContentView()) == null) {
            return;
        }
        float j = eu2.j(f, 0.35f, 0.45f, 1.0f, 0.0f);
        contentView.setPivotX(0.0f);
        contentView.setPivotY(this.A ? contentView.getHeight() : 0.0f);
        contentView.setAlpha(j);
        float V1 = nm.V1(0.94f, 1.0f, j);
        contentView.setScaleX(V1);
        contentView.setScaleY(V1);
    }

    public final View z(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.H == null) {
            return null;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.H) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
        }
        int i2 = 0;
        while (i2 < this.H.getChildCount() - 1) {
            View childAt = i2 == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i2);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout2.P.getChildAt(i);
                if (childAt2 != null) {
                    return childAt2;
                }
                i -= actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount();
            }
            i2++;
        }
        return null;
    }

    public h16(ViewGroup viewGroup, ule uleVar, View view, boolean z, boolean z2, boolean z3) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.M0 = new int[2];
        this.O0 = new RectF();
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = uleVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) nm.B(yle.u0(yle.X5, uleVar))) > 0.705d ? (short) 102 : (short) 51;
        this.L = z;
        this.M = z2;
        this.N = z3;
        E();
    }

    public h16(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, ule uleVar) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.D = -1.0f;
        this.G = new Rect();
        this.Q = true;
        this.R = -4;
        this.b0 = 1.0f;
        this.A0 = new int[2];
        this.M0 = new int[2];
        this.O0 = new RectF();
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        this.d = uleVar;
    }
}

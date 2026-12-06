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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sy5 {
    public boolean A;
    public final int[] A0;
    public boolean B;
    public Integer B0;
    public int C;
    public Integer C0;
    public float D;
    public Integer D0;
    public oy5 E;
    public Integer E0;
    public od F;
    public ValueAnimator F0;
    public final Rect G;
    public boolean G0;
    public ViewGroup H;
    public c7 H0;
    public final LinearLayout I;
    public View I0;
    public int J;
    public final int[] J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public lm0 K0;
    public final boolean L;
    public final RectF L0;
    public final boolean M;
    public final boolean N;
    public boolean O;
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
    public final nvb d;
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
    public ly5 m;
    public boolean m0;
    public m35 n;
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
    public lm0 v0;
    public boolean w;
    public boolean w0;
    public dm0 x;
    public View x0;
    public boolean y;
    public pd y0;
    public boolean z;
    public wl1 z0;

    public sy5(e eVar, View view, boolean z, boolean z2) {
        fp5 parentLayout;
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
        this.J0 = new int[2];
        this.L0 = new RectF();
        if (eVar.getContext() != null) {
            dm0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
            if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).J0) || (((eVar instanceof xl3) && ((xl3) eVar).X) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).H) || ((eVar instanceof yia) && ((yia) eVar).O)))) && (parentLayout = eVar.getParentLayout()) != null) {
                e safeLastFragment = parentLayout.getSafeLastFragment();
                if (safeLastFragment instanceof wn6) {
                    eVar = safeLastFragment;
                }
            }
            this.c = eVar;
            nvb resourceProvider = eVar.getResourceProvider();
            this.d = resourceProvider;
            this.e = eVar.getContext();
            this.f = view;
            this.s = ((double) ul.B(svb.w0(svb.d6, resourceProvider))) > 0.705d ? (short) 102 : (short) 51;
            this.L = z;
            this.N = z2;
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

    public static sy5 I(ViewGroup viewGroup, nvb nvbVar, View view) {
        return new sy5(viewGroup, nvbVar, view, false, false, false);
    }

    public static sy5 J(ViewGroup viewGroup, nvb nvbVar, View view, boolean z) {
        return new sy5(viewGroup, nvbVar, view, z, false, false);
    }

    public static sy5 K(e eVar, View view) {
        return new sy5(eVar, view, false, true);
    }

    public static sy5 L(e eVar, View view) {
        return new sy5(eVar, view, true, true);
    }

    public static void X(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof l8) {
                    ((l8) childAt).setColor(i);
                } else if (childAt instanceof ViewGroup) {
                    X((ViewGroup) childAt, i);
                }
            }
        }
    }

    public static void e(sy5 sy5Var, kdb kdbVar, final HashSet hashSet, boolean z, Runnable runnable, final mkc mkcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = sy5Var.e;
        xk3 xk3Var = new xk3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        xk3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        sy5Var.r(xk3Var, n0f.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            c8 c8Var = new c8(2, sy5Var.d, sy5Var.e, false, false);
            c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
            int i = svb.E8;
            c8Var.c(i, svb.F8);
            c8Var.i(0.12f, i);
            c8Var.k(fg6.M0(2131744384, null), R.drawable.menu_album_add, null);
            c8Var.setOnClickListener(new hn3(runnable, (byte) 4));
            linearLayout.addView(c8Var, n0f.o(-1, -2));
        }
        ArrayList arrayList2 = kdbVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final pdb pdbVar = (pdb) obj;
            final int i3 = pdbVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            c8 c8Var2 = new c8(2, sy5Var.d, sy5Var.e, false, false);
            c8Var2.setChecked(contains);
            c8Var2.setPadding(ul.M(f3), 0, ul.M(f3), 0);
            int i4 = svb.E8;
            c8Var2.c(i4, svb.F8);
            c8Var2.i(f, i4);
            TLRPC.Photo photo = pdbVar.c;
            if (photo == null || (arrayList = photo.sizes) == null) {
                c8Var2.k(pdbVar.b, R.drawable.msg_folders, null);
            } else {
                c8Var2.l(pdbVar.b, sr5.f(df4.x(pdbVar.c.sizes, ul.M(24.0f), false, df4.x(arrayList, 50, false, null, false), true), pdbVar.c), "50_50", null, null);
            }
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: iy5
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
                    mkcVar.a(pdbVar);
                }
            });
            linearLayout.addView(c8Var2, n0f.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof py5) {
                arrayList.add(view);
            }
            if (view instanceof qy5) {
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
                if (view.isClickable() && view.isEnabled() && !(view instanceof l8)) {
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

    public final c8 B() {
        LinearLayout linearLayout = this.I;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() <= 0) {
                return null;
            }
            View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            if (childAt instanceof c8) {
                return (c8) childAt;
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        View childAt2 = this.K.M.getChildAt(r1.getItemsCount() - 1);
        if (childAt2 instanceof c8) {
            return (c8) childAt2;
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
        return this.K.M.getChildAt(r1.getItemsCount() - 1);
    }

    public final void E() {
        ky5 ky5Var = new ky5(this, this.e, this.d, (this.L ? 1 : 0) | (this.M ? 2 : 0) | (this.N ? 0 : 4));
        this.K = ky5Var;
        ky5Var.setDispatchKeyEventListener(new fy5(this, (byte) 0));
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
        this.y0 = new pd(this, (byte) 2);
        this.x0.getViewTreeObserver().addOnScrollChangedListener(this.y0);
        wl1 wl1Var = new wl1(this, (byte) 5);
        this.z0 = wl1Var;
        this.x0.addOnLayoutChangeListener(wl1Var);
    }

    public final boolean G() {
        ly5 ly5Var = this.m;
        return ly5Var != null && ly5Var.isShowing();
    }

    public final void H() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.M.getChildAt(r1.getItemsCount() - 1);
        if (childAt instanceof c8) {
            ((c8) childAt).setMultiline(false);
        }
    }

    public final sy5 M() {
        sy5 sy5Var = new sy5(this.K, this.d);
        sy5Var.J = this.K.b(sy5Var.I);
        return sy5Var;
    }

    public final void N(sy5 sy5Var) {
        this.G0 = true;
        this.K.getSwipeBack().e(sy5Var.J);
    }

    public final void O() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.M.getChildAt(r3.getItemsCount() - 1);
        if (childAt instanceof c8) {
            c8 c8Var = (c8) childAt;
            c8Var.setRightIcon(R.drawable.msg_text_check);
            c8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            c8Var.getRightIcon().setScaleX(0.85f);
            c8Var.getRightIcon().setScaleY(0.85f);
        }
    }

    public final void P(Runnable runnable) {
        if (runnable == null || this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.M.getChildAt(r0.getItemsCount() - 1);
        if (childAt instanceof c8) {
            c8 c8Var = (c8) childAt;
            c8Var.setRightIcon(R.drawable.msg_mini_lock3);
            c8Var.getRightIcon().setAlpha(0.4f);
            c8Var.setOnClickListener(new gy5(this, runnable, (byte) 2));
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
            wl1 wl1Var = this.z0;
            if (wl1Var != null) {
                this.x0.removeOnLayoutChangeListener(wl1Var);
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
        ly5 ly5Var = this.m;
        if (ly5Var == null || !ly5Var.isShowing() || (view = this.f) == 0 || (viewGroup = this.b) == null || this.H == null || this.K == null) {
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
        if (view instanceof ry5) {
            ((ry5) view).d(rectF);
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
        if (ul.Q1()) {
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
            y = (int) (viewGroup.getY() + (Math.min(f5 + height, ul.q.y) - this.H.getMeasuredHeight()));
        } else {
            if (this.l0 || f5 + height + this.H.getMeasuredHeight() + ul.M(16.0f) > ul.q.y - ul.n) {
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

    public final void T(nm0 nm0Var, rm0 rm0Var, boolean z) {
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            lm0 c = nm0Var.c(viewGroup, null, z);
            c.q(rm0Var);
            c.r(ul.M(8.0f));
            c.T.e = true;
            c.s(ul.M(12.0f));
            viewGroup.setBackground(c);
        }
    }

    public final void U(wm0 wm0Var, float f, float f2) {
        Drawable e = f10.e(this.e, R.drawable.popup_fixed_alert4);
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new zm0(new an0(wm0Var, viewGroup, 5, false), this.H.getX() + this.s0 + f, this.H.getY() + this.t0 + f2, e, ul.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.H.getChildCount(); i++) {
            View childAt = this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new zm0(new an0(wm0Var, childAt, 5, false), this.H.getX() + this.s0 + f + childAt.getX(), this.H.getY() + this.t0 + f2 + childAt.getY(), e, ul.M(12.0f)));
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
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i4);
                    if (childAt2 instanceof c8) {
                        ((c8) childAt2).d(i, i2);
                    }
                }
            } else if (childAt instanceof c8) {
                ((c8) childAt).d(i, i2);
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
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                        if (childAt2 instanceof l8) {
                            ((l8) childAt2).setColor(i);
                        }
                    }
                } else if (childAt instanceof l8) {
                    ((l8) childAt).setColor(i);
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
        c8 c8Var = new c8(0, this.d, this.e, false, false);
        c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        if (i == 0 && drawable == null) {
            c8Var.setText(charSequence);
        } else {
            c8Var.k(charSequence, i, drawable);
        }
        if (!TextUtils.isEmpty(str)) {
            c8Var.setSubtext(str);
        }
        Integer num2 = this.C0;
        nvb nvbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(i3, i2);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, i3);
                }
                c8Var.setOnClickListener(new gy5(this, runnable, (byte) 4));
                i4 = this.j0;
                if (i4 > 0) {
                    r(c8Var, n0f.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(ul.M(i4));
                    r(c8Var, n0f.o(this.j0, -2));
                    return;
                }
            }
            intValue = svb.w0(i3, nvbVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : svb.w0(i2, nvbVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new gy5(this, runnable, (byte) 4));
        i4 = this.j0;
        if (i4 > 0) {
        }
    }

    public final void a0(float f) {
        ly5 ly5Var = this.m;
        if (ly5Var != null) {
            ly5Var.update((int) this.s0, (int) (this.t0 + f), -1, -1);
            lm0 lm0Var = this.v0;
            if (lm0Var != null) {
                lm0Var.i(this.s0, this.t0 + f);
                this.v0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = svb.p7;
            i3 = i2;
        } else {
            i2 = svb.F8;
            i3 = svb.E8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0() {
        if (this.H != null) {
            int i = this.C;
            int round = i > 0 ? Math.round(i / ul.p) : 12;
            int i2 = 0;
            while (i2 < this.H.getChildCount()) {
                View childAt = i2 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    gwb gwbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = gwbVar.getChildAt(0);
                        View childAt3 = gwbVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z = childAt2 instanceof c8;
                        nvb nvbVar = this.d;
                        if (z) {
                            ((c8) childAt2).n(round, true, childAt2 == childAt3);
                        } else if ((childAt2 instanceof la7) || (childAt2 instanceof FrameLayout)) {
                            int i3 = svb.I5;
                            qwb.R(childAt2, svb.Y(svb.w0(i3, nvbVar), round, childAt2 == childAt3 ? round : 0), null, qwb.M(i3), nvbVar);
                        } else if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                            int i4 = svb.I5;
                            kg0 Y = svb.Y(svb.w0(i4, nvbVar), round, childAt2 == childAt3 ? round : 0);
                            mwb M = qwb.M(i4);
                            childAt2.setBackground(Y);
                            qwb.j(childAt2, Y, null, M, nvbVar);
                        }
                        if (childAt3 instanceof c8) {
                            ((c8) childAt3).n(round, childAt3 == childAt2, true);
                        } else if ((childAt3 instanceof la7) || (childAt3 instanceof FrameLayout)) {
                            int i5 = svb.I5;
                            qwb.R(childAt3, svb.Y(svb.w0(i5, nvbVar), childAt2 == childAt3 ? round : 0, round), null, qwb.M(i5), nvbVar);
                        } else if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                            int i6 = svb.I5;
                            kg0 Y2 = svb.Y(svb.w0(i6, nvbVar), childAt2 == childAt3 ? round : 0, round);
                            mwb M2 = qwb.M(i6);
                            childAt3.setBackground(Y2);
                            qwb.j(childAt3, Y2, null, M2, nvbVar);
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
    public final void c(c8 c8Var) {
        int intValue;
        Integer num;
        int i;
        ul.D2(c8Var);
        c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        Integer num2 = this.C0;
        nvb nvbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(svb.E8, svb.F8);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, svb.E8);
                }
                i = this.j0;
                if (i > 0) {
                    r(c8Var, n0f.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(ul.M(i));
                    r(c8Var, n0f.o(this.j0, -2));
                    return;
                }
            }
            intValue = svb.w0(svb.E8, nvbVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : svb.w0(svb.F8, nvbVar));
        num = this.E0;
        if (num == null) {
        }
        i = this.j0;
        if (i > 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0491 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0736  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0758 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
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
        dm0 dm0Var;
        int i3;
        lm0 c;
        float f5;
        ViewGroup viewGroup;
        float f6;
        oy5 oy5Var;
        boolean z3;
        float measuredHeight;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        float x;
        float width2;
        float f7;
        oy5 oy5Var2;
        if (this.m != null || this.I != null || A() <= 0) {
            return;
        }
        b0();
        if (this.x != null) {
            ViewGroup viewGroup2 = this.H;
            if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setEdgeRowsInset(ul.M(5.0f));
            } else if (viewGroup2 != null) {
                for (int i4 = 0; i4 < this.H.getChildCount(); i4++) {
                    if (this.H.getChildAt(i4) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.H.getChildAt(i4)).setEdgeRowsInset(ul.M(5.0f));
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.M.getChildAt(i6).getLayoutParams().width = ul.M(this.k0);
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout4.M.getChildAt(i8).setMinimumWidth(ul.M(this.j0));
                    }
                }
                i7++;
            }
        }
        if ((this.u || this.v) && this.n == null) {
            this.n = new m35();
        }
        ViewGroup viewGroup3 = this.a;
        e eVar = this.c;
        ViewGroup overlayContainerView = viewGroup3 == null ? eVar.getParentLayout().getOverlayContainerView() : viewGroup3;
        this.b = overlayContainerView;
        Context context = this.e;
        if (context == null || overlayContainerView == null) {
            return;
        }
        Point point = ul.q;
        float f8 = point.y / 2.0f;
        float[] fArr = this.o;
        ?? r12 = this.f;
        if (r12 != 0) {
            D(r12, overlayContainerView, fArr);
            f8 = fArr[1];
            f2 = fArr[0];
            if (this.u0) {
                overlayContainerView.getLocationOnScreen(new int[2]);
                f = 2.0f;
                f2 += r15[0];
                f8 += r15[1];
            } else {
                f = 2.0f;
            }
        } else {
            f = 2.0f;
            f2 = 0.0f;
        }
        RectF rectF = new RectF();
        if (r12 instanceof ry5) {
            ((ry5) r12).d(rectF);
            r17 = 0;
        } else {
            int i9 = this.U;
            char c2 = 0;
            if (i9 == 0 || (i = this.V) == 0) {
                rectF.set(0.0f, 0.0f, r12.getMeasuredWidth(), r12.getMeasuredHeight());
                r17 = c2;
            } else {
                rectF.set(0.0f, 0.0f, i9, i);
                r17 = c2;
            }
        }
        float f9 = f2 + rectF.left;
        float f10 = f8 + rectF.top;
        if (this.j) {
            fArr[r17] = 0.0f;
            f9 = 0.0f;
        }
        this.Y = null;
        this.Z = null;
        if (eVar != null && eVar.clipsScrimUnderOccluders() && overlayContainerView.getRootView() != null) {
            this.Y = new ArrayList();
            this.Z = new ArrayList();
            t(overlayContainerView.getRootView(), this.Y, this.Z);
        }
        byte b = 5;
        if (this.s > 0 || this.u || this.v) {
            oy5 oy5Var3 = new oy5(this, context);
            this.E = oy5Var3;
            this.F = new od(oy5Var3, b);
            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(this.F);
            overlayContainerView.addView(this.E, n0f.c(-1.0f, -1));
            this.E.setProgress(0.0f);
            if (this.g0) {
                if (r12 instanceof ry5) {
                    ((ry5) r12).setScrimHidden(true);
                } else {
                    r12.setVisibility(4);
                }
            }
            ValueAnimator valueAnimator = this.F0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.F0 = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.F0 = ofFloat;
            ofFloat.addUpdateListener(new dc4(this, rectF));
            this.F0.addListener(new xw4(this, rectF));
            boolean z4 = this.S;
            ValueAnimator valueAnimator2 = this.F0;
            f3 = f9;
            if (z4) {
                valueAnimator2.setDuration(380L);
                this.F0.setInterpolator(n63.h);
            } else {
                valueAnimator2.setDuration(150L);
            }
            this.F0.start();
        } else {
            f3 = f9;
        }
        if (!this.S || (oy5Var2 = this.E) == null || this.U == 0) {
            f4 = f3;
        } else {
            oy5Var2.w = (overlayContainerView.getWidth() - this.U) / f;
            if (this.T == 3) {
                this.E.w = ul.M(36.0f);
            }
            f4 = (-fArr[r17]) + this.E.w + f3;
        }
        this.H.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.K.getPadding();
        rectF2.set(padding.left, padding.top, this.H.getMeasuredWidth() - padding.right, this.H.getMeasuredHeight() - padding.bottom);
        ly5 ly5Var = new ly5(this, this.H, overlayContainerView);
        this.m = ly5Var;
        ly5Var.setOnDismissListener(new tq(this, overlayContainerView, (byte) 1));
        this.m.setOutsideTouchable(true);
        this.m.setFocusable(!this.h0);
        boolean z5 = r17;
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
            ly5 ly5Var2 = this.m;
            if (z6) {
                ly5Var2.setInputMethodMode(1);
                this.m.setSoftInputMode(32);
            } else {
                ly5Var2.setInputMethodMode(2);
                this.m.setSoftInputMode(0);
            }
        }
        if (ul.Q1()) {
            f10 += overlayContainerView.getPaddingTop();
            f4 -= overlayContainerView.getPaddingLeft();
        }
        if (r12 != 0) {
            byte b2 = this.i;
            if (b2 == 3) {
                x = overlayContainerView.getX() + f4;
            } else {
                if (b2 == 5) {
                    width2 = rectF.width() + overlayContainerView.getX() + f4;
                    f7 = rectF2.right;
                } else if (b2 == 1) {
                    width = (int) (((rectF.width() / f) + (overlayContainerView.getX() + f4)) - (this.H.getMeasuredWidth() / f));
                } else if (rectF2.width() + f4 > overlayContainerView.getWidth()) {
                    width2 = rectF.width() + overlayContainerView.getX() + f4;
                    f7 = rectF2.right;
                } else {
                    x = (overlayContainerView.getX() + f4) - rectF2.left;
                }
                width = (int) (width2 - f7);
            }
            width = (int) x;
        } else {
            width = (overlayContainerView.getWidth() - this.H.getMeasuredWidth()) / 2;
        }
        if (this.r0) {
            i2 = 0;
        } else {
            Rect rect = new Rect();
            View rootView = overlayContainerView.getRootView();
            overlayContainerView.getWindowVisibleDisplayFrame(rect);
            i2 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? ul.m : 0)) - ul.q1(rootView)) - (rect.bottom - rect.top));
        }
        int i10 = (point.y - ul.n) - i2;
        float height2 = this.q0 ? 0.0f : rectF.height();
        if (this.o0) {
            float f11 = f10 + height2;
            height = this.S ? (int) f11 : (int) (overlayContainerView.getY() + (Math.min(f11, i10) - this.H.getMeasuredHeight()));
        } else if (r12 != 0) {
            if (this.l0 || (!this.n0 && f10 + height2 + this.H.getMeasuredHeight() + ul.M(16.0f) > i10)) {
                f10 = (f10 - height2) - this.H.getMeasuredHeight();
                if (!this.m0 || Math.max(0.0f, f10 + height2) + this.H.getMeasuredHeight() <= fArr[1] + rectF.top || rectF.height() != r12.getHeight()) {
                    z = true;
                    height = (int) (overlayContainerView.getY() + f10 + height2);
                    z2 = this.L;
                    if (z2 && z && !this.O && (actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K) != null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
                    }
                    float f12 = 8.0f;
                    if (this.S && (oy5Var = this.E) != null) {
                        float f13 = rectF.bottom;
                        float f14 = this.b0;
                        float f15 = f13 * f14;
                        this.e0 = 0.0f;
                        this.d0 = 0.0f;
                        float f16 = ((f14 + 1.0f) * rectF.right) / f;
                        oy5Var.x = ((((overlayContainerView.getHeight() - this.W) - this.X) - (this.H.getMeasuredHeight() + f15)) / f) + this.W;
                        this.A = false;
                        if (this.z) {
                            float measuredHeight2 = this.H.getMeasuredHeight();
                            float f17 = this.W;
                            float height3 = overlayContainerView.getHeight() - this.X;
                            float f18 = fArr[1];
                            float f19 = f18 + f15;
                            if (f18 >= f17 && f19 <= height3) {
                                if (f19 + measuredHeight2 <= height3) {
                                    this.E.x = f18;
                                } else if (f18 - measuredHeight2 >= f17) {
                                    this.E.x = f18;
                                    this.A = true;
                                }
                            }
                            float f20 = height3 - (measuredHeight2 + f15);
                            if (f20 >= f17) {
                                this.E.x = Math.max(f17, Math.min(f20, f18));
                            }
                        }
                        if (this.c0) {
                            float measuredHeight3 = this.H.getMeasuredHeight();
                            float f21 = this.W;
                            float height4 = overlayContainerView.getHeight() - this.X;
                            this.A = false;
                            float f22 = f15 + measuredHeight3;
                            float f23 = height4 - f21;
                            oy5 oy5Var4 = this.E;
                            if (f22 > f23) {
                                oy5Var4.x = f21;
                                float f24 = height4 - measuredHeight3;
                                this.f0 = f24;
                                this.d0 = (f21 + f15) - f24;
                            } else {
                                oy5Var4.x = Math.max(f21, Math.min((height4 - measuredHeight3) - f15, fArr[1]));
                                this.f0 = this.E.x + f15;
                            }
                        }
                        z3 = this.A;
                        if (z3 && z2 && !this.O && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.K) != null) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                        }
                        if (this.c0) {
                            oy5 oy5Var5 = this.E;
                            measuredHeight = z3 ? oy5Var5.x - this.H.getMeasuredHeight() : f15 + oy5Var5.x;
                        } else {
                            measuredHeight = this.f0;
                        }
                        int i11 = (int) measuredHeight;
                        int measuredWidth = (int) (((this.E.w + f16) - this.H.getMeasuredWidth()) + ul.M(4.0f));
                        if (this.T == 3) {
                            measuredWidth = (int) (this.E.w - ul.M(8.0f));
                        }
                        height = i11;
                        width = measuredWidth;
                    }
                    if (!this.w) {
                        if (eVar != null && eVar.getFragmentView() != null) {
                            eVar.getFragmentView().getRootView().dispatchTouchEvent(ul.S());
                        } else if (viewGroup3 != null) {
                            overlayContainerView.dispatchTouchEvent(ul.S());
                        }
                    }
                    if (this.v && this.n != null) {
                        int i12 = svb.E8;
                        nvb nvbVar = this.d;
                        W(svb.r1(0.06f, svb.w0(i12, nvbVar)));
                        mwb K = qwb.K(0.06f, i12);
                        if (this.H != null) {
                            int i13 = 0;
                            while (i13 < this.H.getChildCount()) {
                                View childAt3 = i13 == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i13);
                                if (childAt3 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt3;
                                    for (int i14 = 0; i14 < actionBarPopupWindow$ActionBarPopupWindowLayout5.getItemsCount(); i14++) {
                                        View childAt4 = actionBarPopupWindow$ActionBarPopupWindowLayout5.M.getChildAt(i14);
                                        if (childAt4 instanceof l8) {
                                            qwb.i(childAt4, K, nvbVar);
                                        }
                                    }
                                } else if (childAt3 instanceof l8) {
                                    qwb.i(childAt3, K, nvbVar);
                                }
                                i13++;
                            }
                        }
                        dm0Var = this.x;
                        if (dm0Var == null) {
                            dm0Var = c2e.k(nvbVar);
                        }
                        dm0 dm0Var2 = dm0Var;
                        i3 = this.C;
                        if (i3 <= 0) {
                            i3 = ul.M(this.x != null ? 22.0f : 12.0f);
                        }
                        m35 m35Var = this.n;
                        c = new nm0(m35Var, m35Var, m35Var).c(this.H, null, true);
                        c.q(dm0Var2);
                        c.r(ul.M(8.0f));
                        c.T.e = true;
                        float f25 = i3;
                        c.s(f25);
                        f5 = this.D;
                        if (f5 >= 0.0f) {
                            c.Z = f5;
                        }
                        this.v0 = c;
                        float f26 = width;
                        float f27 = height;
                        c.i(this.q + f26, this.r + f27);
                        viewGroup = this.H;
                        if (viewGroup == this.K && (viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getChildCount() > 1) {
                            final float f28 = f26 + this.q;
                            final float f29 = f27 + this.r;
                            int i15 = 0;
                            while (i15 < this.H.getChildCount()) {
                                View childAt5 = this.H.getChildAt(i15);
                                if (childAt5 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    m35 m35Var2 = this.n;
                                    f6 = f12;
                                    final lm0 c3 = new nm0(m35Var2, m35Var2, m35Var2).c(childAt5, null, true);
                                    c3.q(dm0Var2);
                                    c3.r(ul.M(f6));
                                    c3.T.e = true;
                                    c3.s(f25);
                                    float f30 = this.D;
                                    if (f30 >= 0.0f) {
                                        c3.Z = f30;
                                    }
                                    c3.i(childAt5.getLeft() + f28, childAt5.getTop() + f29);
                                    childAt5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: jy5
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23) {
                                            lm0.this.i(f28 + i16, f29 + i17);
                                        }
                                    });
                                    childAt5.setBackground(c3);
                                } else {
                                    f6 = f12;
                                }
                                i15++;
                                f12 = f6;
                            }
                        } else {
                            this.H.setBackground(c);
                        }
                    }
                    ly5 ly5Var3 = this.m;
                    ly5Var3.g = this.P;
                    float f31 = width + this.q;
                    this.s0 = f31;
                    float f32 = height + this.r;
                    this.t0 = f32;
                    ly5Var3.showAtLocation(overlayContainerView, 0, (int) f31, (int) f32);
                    ValueAnimator valueAnimator3 = this.F0;
                    y(valueAnimator3 != null ? ((Float) valueAnimator3.getAnimatedValue()).floatValue() : 1.0f);
                    if (this.y && this.S) {
                        ly5 ly5Var4 = this.m;
                        ly5Var4.b = true;
                        ly5Var4.c = (short) 120;
                    }
                    if (this.w && r12 != 0) {
                        if (r12.getParent() != null) {
                            r12.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        c7 c7Var = new c7(new WeakReference(this), (byte) 7);
                        this.H0 = c7Var;
                        r12.setOnTouchListener(c7Var);
                    }
                    if (this.S && this.d0 > 0.0f && this.E != null) {
                        View.OnTouchListener onTouchListener = this.m.k;
                        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                        OverScroller overScroller = new OverScroller(context);
                        Runnable[] runnableArr = new Runnable[1];
                        runnableArr[0] = new dx5(this, overScroller, runnableArr, (byte) 3);
                        this.m.setTouchInterceptor(new my5(this, overScroller, scaledTouchSlop, runnableArr, onTouchListener));
                    }
                    if (this.w0) {
                        F();
                        return;
                    }
                    return;
                }
                f10 = (((overlayContainerView.getHeight() - this.H.getMeasuredHeight()) / f) - height2) - overlayContainerView.getY();
            }
            z = false;
            height = (int) (overlayContainerView.getY() + f10 + height2);
            z2 = this.L;
            if (z2) {
                actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
            }
            float f122 = 8.0f;
            if (this.S) {
                float f132 = rectF.bottom;
                float f142 = this.b0;
                float f152 = f132 * f142;
                this.e0 = 0.0f;
                this.d0 = 0.0f;
                float f162 = ((f142 + 1.0f) * rectF.right) / f;
                oy5Var.x = ((((overlayContainerView.getHeight() - this.W) - this.X) - (this.H.getMeasuredHeight() + f152)) / f) + this.W;
                this.A = false;
                if (this.z) {
                }
                if (this.c0) {
                }
                z3 = this.A;
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                }
                if (this.c0) {
                }
                int i112 = (int) measuredHeight;
                int measuredWidth2 = (int) (((this.E.w + f162) - this.H.getMeasuredWidth()) + ul.M(4.0f));
                if (this.T == 3) {
                }
                height = i112;
                width = measuredWidth2;
            }
            if (!this.w) {
            }
            if (this.v) {
                int i122 = svb.E8;
                nvb nvbVar2 = this.d;
                W(svb.r1(0.06f, svb.w0(i122, nvbVar2)));
                mwb K2 = qwb.K(0.06f, i122);
                if (this.H != null) {
                }
                dm0Var = this.x;
                if (dm0Var == null) {
                }
                dm0 dm0Var22 = dm0Var;
                i3 = this.C;
                if (i3 <= 0) {
                }
                m35 m35Var3 = this.n;
                c = new nm0(m35Var3, m35Var3, m35Var3).c(this.H, null, true);
                c.q(dm0Var22);
                c.r(ul.M(8.0f));
                c.T.e = true;
                float f252 = i3;
                c.s(f252);
                f5 = this.D;
                if (f5 >= 0.0f) {
                }
                this.v0 = c;
                float f262 = width;
                float f272 = height;
                c.i(this.q + f262, this.r + f272);
                viewGroup = this.H;
                if (viewGroup == this.K) {
                }
                this.H.setBackground(c);
            }
            ly5 ly5Var32 = this.m;
            ly5Var32.g = this.P;
            float f312 = width + this.q;
            this.s0 = f312;
            float f322 = height + this.r;
            this.t0 = f322;
            ly5Var32.showAtLocation(overlayContainerView, 0, (int) f312, (int) f322);
            ValueAnimator valueAnimator32 = this.F0;
            y(valueAnimator32 != null ? ((Float) valueAnimator32.getAnimatedValue()).floatValue() : 1.0f);
            if (this.y) {
                ly5 ly5Var42 = this.m;
                ly5Var42.b = true;
                ly5Var42.c = (short) 120;
            }
            if (this.w) {
                if (r12.getParent() != null) {
                }
                c7 c7Var2 = new c7(new WeakReference(this), (byte) 7);
                this.H0 = c7Var2;
                r12.setOnTouchListener(c7Var2);
            }
            if (this.S) {
                View.OnTouchListener onTouchListener2 = this.m.k;
                int scaledTouchSlop2 = ViewConfiguration.get(context).getScaledTouchSlop();
                OverScroller overScroller2 = new OverScroller(context);
                Runnable[] runnableArr2 = new Runnable[1];
                runnableArr2[0] = new dx5(this, overScroller2, runnableArr2, (byte) 3);
                this.m.setTouchInterceptor(new my5(this, overScroller2, scaledTouchSlop2, runnableArr2, onTouchListener2));
            }
            if (this.w0) {
            }
        } else {
            height = (overlayContainerView.getHeight() - this.H.getMeasuredHeight()) / 2;
        }
        z = false;
        z2 = this.L;
        if (z2) {
        }
        float f1222 = 8.0f;
        if (this.S) {
        }
        if (!this.w) {
        }
        if (this.v) {
        }
        ly5 ly5Var322 = this.m;
        ly5Var322.g = this.P;
        float f3122 = width + this.q;
        this.s0 = f3122;
        float f3222 = height + this.r;
        this.t0 = f3222;
        ly5Var322.showAtLocation(overlayContainerView, 0, (int) f3122, (int) f3222);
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
        int i3 = svb.E8;
        int i4 = svb.F8;
        TLRPC.User f = uic.h(i).f();
        c8 c8Var = new c8(0, this.d, this.e, false, false);
        byte b = 0;
        c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        c8Var.setText(ijc.r(f));
        c8Var.setClipToPadding(false);
        c8Var.a.setPadding((c8Var.d && c8Var.e == null) ? 0 : ul.M(43.0f), 0, (c8Var.d || c8Var.e != null) ? ul.M(43.0f) : 0, 0);
        gf0 gf0Var = new gf0(context);
        gf0Var.getImageReceiver().d = i;
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.q(f);
        gf0Var.setRoundRadius(ul.M(34.0f));
        gf0Var.g(f, uc0Var);
        gf0Var.setScaleX(z ? 0.84f : 1.0f);
        gf0Var.setScaleY(z ? 0.84f : 1.0f);
        c8Var.addView(gf0Var, n0f.d(34, 34.0f, (fg6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        nvb nvbVar = this.d;
        if (z) {
            View view = new View(context);
            int M = ul.M(34.0f);
            int i5 = svb.Di;
            hvb hvbVar = new hvb(ul.M(2.0f), svb.w0(i5, nvbVar), M);
            view.setBackground(hvbVar);
            qwb.x(view, hvbVar, i5, nvbVar, PorterDuff.Mode.SRC_IN);
            c8Var.addView(view, n0f.b(36.0f, 36.0f, (fg6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.C0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(i3, i4);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, i3);
                }
                c8Var.setOnClickListener(new gy5(this, runnable, b));
                i2 = this.j0;
                if (i2 > 0) {
                    r(c8Var, n0f.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(ul.M(i2));
                    r(c8Var, n0f.o(this.j0, -2));
                    return;
                }
            }
            intValue = svb.w0(i3, nvbVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : svb.w0(i4, nvbVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new gy5(this, runnable, b));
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
        View view = this.I0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.I0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.I0;
        if (view2 != null) {
            view2.getLocationOnScreen(this.J0);
            this.I0.drawableHotspotChanged(i - r1[0], i2 - r1[1]);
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
        int i2 = svb.E8;
        int i3 = svb.F8;
        c8 c8Var = new c8(0, this.d, this.e, false, false);
        c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            c8Var.setText(chat.title);
            c8Var.setSubtext(se2.V(chat) ? fg6.M0(2131751348, null) : fg6.M0(2131754872, null).toLowerCase());
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            c8Var.setText(ijc.r(user));
            if (user.id == uic.h(uic.t0).e()) {
                c8Var.setSubtext(fg6.M0(2131742943, null));
            } else if (ijc.v(user)) {
                c8Var.setSubtext(fg6.M0(2131753142, null));
            }
        }
        c8Var.setClipToPadding(false);
        c8Var.a.setPadding((c8Var.d && c8Var.e == null) ? 0 : ul.M(43.0f), 0, (c8Var.d || c8Var.e != null) ? ul.M(43.0f) : 0, 0);
        gf0 gf0Var = new gf0(context);
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(tLObject);
        gf0Var.setRoundRadius(ul.M(34.0f));
        gf0Var.g(tLObject, uc0Var);
        gf0Var.setScaleX(z ? 0.84f : 1.0f);
        gf0Var.setScaleY(z ? 0.84f : 1.0f);
        byte b = 3;
        c8Var.addView(gf0Var, n0f.d(34, 34.0f, (fg6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        nvb nvbVar = this.d;
        if (z) {
            View view = new View(context);
            int M = ul.M(34.0f);
            int i4 = svb.Di;
            hvb hvbVar = new hvb(ul.M(2.0f), svb.w0(i4, nvbVar), M);
            view.setBackground(hvbVar);
            qwb.x(view, hvbVar, i4, nvbVar, PorterDuff.Mode.SRC_IN);
            c8Var.addView(view, n0f.b(36.0f, 36.0f, (fg6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.C0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(i2, i3);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, i2);
                }
                c8Var.setOnClickListener(new gy5(this, runnable, b));
                i = this.j0;
                if (i > 0) {
                    r(c8Var, n0f.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(ul.M(i));
                    r(c8Var, n0f.o(this.j0, -2));
                    return;
                }
            }
            intValue = svb.w0(i2, nvbVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : svb.w0(i3, nvbVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new gy5(this, runnable, b));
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
    public final c8 g() {
        int intValue;
        Integer num;
        int i;
        int i2 = svb.E8;
        int i3 = svb.F8;
        c8 c8Var = new c8(1, this.d, this.e, false, false);
        c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        Integer num2 = this.C0;
        nvb nvbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(i2, i3);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, i2);
                }
                i = this.j0;
                if (i > 0) {
                    r(c8Var, n0f.o(-1, -2));
                    return c8Var;
                }
                c8Var.setMinimumWidth(ul.M(i));
                r(c8Var, n0f.o(this.j0, -2));
                return c8Var;
            }
            intValue = svb.w0(i2, nvbVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : svb.w0(i3, nvbVar));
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
    public final void i(boolean z, int i, wn9 wn9Var, String str, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        if (this.e == null) {
            return;
        }
        int i3 = svb.E8;
        int i4 = svb.F8;
        c8 c8Var = new c8((i == 0 && wn9Var == null) ? 1 : 2, this.d, this.e, false, false);
        c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        if (wn9Var != null) {
            c8Var.k(str, 0, wn9Var);
        } else if (i != 0) {
            c8Var.k(str, i, null);
        } else {
            c8Var.setText(str);
        }
        c8Var.setChecked(z);
        Integer num2 = this.C0;
        nvb nvbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(i3, i4);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, i3);
                }
                c8Var.setOnClickListener(new gy5(this, runnable, (byte) 5));
                i2 = this.j0;
                if (i2 > 0) {
                    r(c8Var, n0f.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(ul.M(i2));
                    r(c8Var, n0f.o(this.j0, -2));
                    return;
                }
            }
            intValue = svb.w0(i3, nvbVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : svb.w0(i4, nvbVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new gy5(this, runnable, (byte) 5));
        i2 = this.j0;
        if (i2 > 0) {
        }
    }

    public final void j(int i, long j, Runnable runnable) {
        TLObject b2 = qh7.s1(i).b2(j);
        n(b2, fg6.M0(b2 instanceof TLRPC.User ? 2131743140 : (b2 instanceof TLRPC.Chat) && se2.V((TLRPC.Chat) b2) ? 2131743154 : 2131743147, null), runnable);
    }

    public final void k() {
        l8 l8Var = new l8(this.e, this.d);
        l8Var.setTag(R.id.fit_width_tag, 1);
        Integer num = this.B0;
        if (num != null) {
            l8Var.setColor(num.intValue());
        }
        r(l8Var, n0f.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (z) {
            a(i, null, charSequence, null, svb.F8, svb.E8, runnable);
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
        int i = svb.i6;
        nvb nvbVar = this.d;
        kg0 Y = svb.Y(svb.w0(i, nvbVar), 0, 12);
        mwb M = qwb.M(i);
        frameLayout.setBackground(Y);
        qwb.j(frameLayout, Y, null, M, nvbVar);
        gf0 gf0Var = new gf0(context);
        gf0Var.setRoundRadius(ul.M(17.0f));
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(tLObject);
        gf0Var.g(tLObject, uc0Var);
        frameLayout.addView(gf0Var, n0f.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        qwb.X(textView, svb.j5, nvbVar);
        byte b = 1;
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(ijc.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView l = er8.l(frameLayout, textView, n0f.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        qwb.X(l, svb.q5, nvbVar);
        l.setTextSize(1, 13.0f);
        l.setText(ul.G2(str, false, ul.M(1.0f), ul.M(0.66f)));
        frameLayout.addView(l, n0f.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new gy5(this, runnable, b));
        r(frameLayout, n0f.o(-1, 52));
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
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(n0f.z(-1.0f), n0f.z(i3 > 0 ? i3 / ul.p : -2.0f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, !z ? 4 : 0, this.d, context);
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new fy5(this, (byte) 1));
        ViewGroup viewGroup2 = this.H;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (z) {
            i = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, n0f.t(-1, -2, 48, i2, i, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        zb zbVar = new zb(this.e, (byte) 22);
        zbVar.setTextSize(1, i);
        qwb.X(zbVar, svb.j5, this.d);
        zbVar.setPadding(ul.M(13.0f), ul.M(8.0f), ul.M(13.0f), ul.M(8.0f));
        zbVar.setText(yx3.m(charSequence, zbVar.getPaint().getFontMetricsInt(), false, null, 0));
        zbVar.setTag(R.id.fit_width_tag, 1);
        zbVar.setTypeface(null);
        yt7.i(zbVar);
        if (i2 > 0) {
            zbVar.setMaxWidth(i2);
        }
        r(zbVar, n0f.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.fit_width_tag, 1);
        r(view, n0f.o(-1, -2));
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
        this.G0 = true;
        this.K.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.M.getChildAt(r2.getItemsCount() - 1);
        if (childAt instanceof c8) {
            tm textView = ((c8) childAt).getTextView();
            textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + uk5.a(textView.getText(), textView.getPaint()));
        }
    }

    public final void v() {
        if (this.G0) {
            this.G0 = false;
            return;
        }
        ly5 ly5Var = this.m;
        if (ly5Var != null) {
            ly5Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        oy5 oy5Var = this.E;
        if (oy5Var == null) {
            return;
        }
        this.E = null;
        oy5Var.a = this.B && this.S;
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(oy5Var.y, 0.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new dc4((Object) oy5Var, (byte) 22));
        this.F0.addListener(new k8(this, oy5Var, viewGroup, (byte) 8));
        if (oy5Var.a) {
            this.F0.setDuration(220L);
            this.F0.setInterpolator(n63.g);
        } else {
            boolean z = this.S;
            if (z && this.y) {
                this.F0.setDuration(250L);
                this.F0.setInterpolator(n63.g);
            } else {
                ValueAnimator valueAnimator2 = this.F0;
                if (z) {
                    valueAnimator2.setDuration(380L);
                    this.F0.setInterpolator(n63.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.F0.start();
    }

    public final void y(float f) {
        ly5 ly5Var;
        View contentView;
        if (!this.y || !this.S || (ly5Var = this.m) == null || (contentView = ly5Var.getContentView()) == null) {
            return;
        }
        float h = gu2.h(f, 0.35f, 0.45f, 1.0f, 0.0f);
        contentView.setPivotX(0.0f);
        contentView.setPivotY(this.A ? contentView.getHeight() : 0.0f);
        contentView.setAlpha(h);
        float T1 = ul.T1(0.94f, 1.0f, h);
        contentView.setScaleX(T1);
        contentView.setScaleY(T1);
    }

    public final View z(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.H == null) {
            return null;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.H) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
        }
        int i2 = 0;
        while (i2 < this.H.getChildCount() - 1) {
            View childAt = i2 == this.H.getChildCount() + (-1) ? this.K : this.H.getChildAt(i2);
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

    public sy5(ViewGroup viewGroup, nvb nvbVar, View view, boolean z, boolean z2, boolean z3) {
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
        this.J0 = new int[2];
        this.L0 = new RectF();
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = svb.b1(nvbVar);
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) ul.B(svb.w0(svb.d6, nvbVar))) > 0.705d ? (short) 102 : (short) 51;
        this.L = z;
        this.M = z2;
        this.N = z3;
        E();
    }

    public sy5(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, nvb nvbVar) {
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
        this.J0 = new int[2];
        this.L0 = new RectF();
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.I = linearLayout;
        linearLayout.setOrientation(1);
        this.d = svb.b1(nvbVar);
    }
}

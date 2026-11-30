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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gv5 {
    public int A;
    public View A0;
    public float B;
    public final int[] B0;
    public cv5 C;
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
    public final kqb d;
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
    public av5 m;
    public float m0;
    public k05 n;
    public boolean n0;
    public final float[] o;
    public boolean o0;
    public Runnable p;
    public View p0;
    public float q;
    public bd q0;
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

    public gv5(e eVar, View view, boolean z, boolean z2) {
        vl5 parentLayout;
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
        if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).J0) || (((eVar instanceof dk3) && ((dk3) eVar).X) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).H) || ((eVar instanceof gea) && ((gea) eVar).O)))) && (parentLayout = eVar.getParentLayout()) != null) {
            e safeLastFragment = parentLayout.getSafeLastFragment();
            if (safeLastFragment instanceof kk6) {
                eVar = safeLastFragment;
            }
        }
        this.c = eVar;
        kqb resourceProvider = eVar.getResourceProvider();
        this.d = resourceProvider;
        this.e = eVar.getContext();
        this.f = view;
        this.s = ((double) gl.B(pqb.v0(pqb.d6, resourceProvider))) > 0.705d ? (short) 102 : (short) 51;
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

    public static gv5 I(ViewGroup viewGroup, kqb kqbVar, View view) {
        return new gv5(viewGroup, kqbVar, view, false, false, false);
    }

    public static gv5 J(ViewGroup viewGroup, kqb kqbVar, View view, boolean z) {
        return new gv5(viewGroup, kqbVar, view, z, false, false);
    }

    public static gv5 K(e eVar, View view) {
        return new gv5(eVar, view, false, true);
    }

    public static gv5 L(e eVar, View view) {
        return new gv5(eVar, view, true, true);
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

    public static void e(gv5 gv5Var, h8b h8bVar, final HashSet hashSet, boolean z, Runnable runnable, final gfc gfcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = gv5Var.e;
        cj3 cj3Var = new cj3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        cj3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        gv5Var.r(cj3Var, que.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            a8 a8Var = new a8(2, gv5Var.d, gv5Var.e, false, false);
            a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
            int i = pqb.E8;
            a8Var.c(i, pqb.F8);
            a8Var.h(0.12f, i);
            a8Var.j(sc6.M0(2131744434, null), R.drawable.menu_album_add, null);
            a8Var.setOnClickListener(new ol3(runnable, (byte) 3));
            linearLayout.addView(a8Var, que.o(-1, -2));
        }
        ArrayList arrayList2 = h8bVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final m8b m8bVar = (m8b) obj;
            final int i3 = m8bVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            a8 a8Var2 = new a8(2, gv5Var.d, gv5Var.e, false, false);
            a8Var2.setChecked(contains);
            a8Var2.setPadding(gl.M(f3), 0, gl.M(f3), 0);
            int i4 = pqb.E8;
            a8Var2.c(i4, pqb.F8);
            a8Var2.h(f, i4);
            TLRPC.Photo photo = m8bVar.c;
            if (photo == null || (arrayList = photo.sizes) == null) {
                a8Var2.j(m8bVar.b, R.drawable.msg_folders, null);
            } else {
                a8Var2.k(m8bVar.b, io5.f(tc4.x(m8bVar.c.sizes, gl.M(24.0f), false, tc4.x(arrayList, 50, false, null, false), true), m8bVar.c), "50_50", null, null);
            }
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: xu5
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
                    gfcVar.a(m8bVar);
                }
            });
            linearLayout.addView(a8Var2, que.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof dv5) {
                arrayList.add(view);
            }
            if (view instanceof ev5) {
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
        zu5 zu5Var = new zu5(this, this.e, this.d, (this.J ? 1 : 0) | (this.K ? 2 : 0) | (this.L ? 0 : 4));
        this.I = zu5Var;
        zu5Var.setDispatchKeyEventListener(new vu5(this, (byte) 0));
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
        this.q0 = new bd(this, (byte) 2);
        this.p0.getViewTreeObserver().addOnScrollChangedListener(this.q0);
        rk1 rk1Var = new rk1(this, (byte) 3);
        this.r0 = rk1Var;
        this.p0.addOnLayoutChangeListener(rk1Var);
    }

    public final boolean G() {
        av5 av5Var = this.m;
        return av5Var != null && av5Var.isShowing();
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

    public final gv5 M() {
        gv5 gv5Var = new gv5(this.I, this.d);
        gv5Var.H = this.I.b(gv5Var.G);
        return gv5Var;
    }

    public final void N(gv5 gv5Var) {
        this.y0 = true;
        this.I.getSwipeBack().e(gv5Var.H);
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
            a8Var.setOnClickListener(new wu5(this, runnable, (byte) 2));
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
        av5 av5Var = this.m;
        if (av5Var == null || !av5Var.isShowing() || (view = this.f) == 0 || (viewGroup = this.b) == null || this.F == null || this.I == null) {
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
        if (view instanceof fv5) {
            ((fv5) view).e(rectF);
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
        if (gl.P1()) {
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
            y = (int) (viewGroup.getY() + (Math.min(f5 + height, gl.q.y) - this.F.getMeasuredHeight()));
        } else {
            if (this.f0 || f5 + height + this.F.getMeasuredHeight() + gl.M(16.0f) > gl.q.y - gl.n) {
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
            c.r(gl.M(8.0f));
            c.S.e = true;
            c.s(gl.M(12.0f));
            viewGroup.setBackground(c);
        }
    }

    public final void U(tl0 tl0Var, float f, float f2) {
        Drawable e = b00.e(this.e, R.drawable.popup_fixed_alert4);
        ViewGroup viewGroup = this.F;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new wl0(new xl0(tl0Var, viewGroup, 5, false), this.F.getX() + this.l0 + f, this.F.getY() + this.m0 + f2, e, gl.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.F.getChildCount(); i++) {
            View childAt = this.F.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new wl0(new xl0(tl0Var, childAt, 5, false), this.F.getX() + this.l0 + f + childAt.getX(), this.F.getY() + this.m0 + f2 + childAt.getY(), e, gl.M(12.0f)));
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
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        if (i == 0 && drawable == null) {
            a8Var.setText(charSequence);
        } else {
            a8Var.j(charSequence, i, drawable);
        }
        if (!TextUtils.isEmpty(str)) {
            a8Var.setSubtext(str);
        }
        Integer num2 = this.u0;
        kqb kqbVar = this.d;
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
                a8Var.setOnClickListener(new wu5(this, runnable, (byte) 4));
                i4 = this.d0;
                if (i4 > 0) {
                    r(a8Var, que.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(gl.M(i4));
                    r(a8Var, que.o(this.d0, -2));
                    return;
                }
            }
            intValue = pqb.v0(i3, kqbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : pqb.v0(i2, kqbVar));
        num = this.w0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new wu5(this, runnable, (byte) 4));
        i4 = this.d0;
        if (i4 > 0) {
        }
    }

    public final void a0(float f) {
        av5 av5Var = this.m;
        if (av5Var != null) {
            av5Var.update((int) this.l0, (int) (this.m0 + f), -1, -1);
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = pqb.p7;
            i3 = i2;
        } else {
            i2 = pqb.F8;
            i3 = pqb.E8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0() {
        if (this.F != null) {
            int i = this.A;
            int round = i > 0 ? Math.round(i / gl.p) : 12;
            int i2 = 0;
            while (i2 < this.F.getChildCount()) {
                View childAt = i2 == this.F.getChildCount() - 1 ? this.I : this.F.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    drb drbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = drbVar.getChildAt(0);
                        View childAt3 = drbVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z = childAt2 instanceof a8;
                        kqb kqbVar = this.d;
                        if (z) {
                            ((a8) childAt2).m(round, true, childAt2 == childAt3);
                        } else if ((childAt2 instanceof y67) || (childAt2 instanceof FrameLayout)) {
                            int i3 = pqb.I5;
                            nrb.R(childAt2, pqb.Y(pqb.v0(i3, kqbVar), round, childAt2 == childAt3 ? round : 0), null, nrb.M(i3), kqbVar);
                        } else if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                            int i4 = pqb.I5;
                            hf0 Y = pqb.Y(pqb.v0(i4, kqbVar), round, childAt2 == childAt3 ? round : 0);
                            jrb M = nrb.M(i4);
                            childAt2.setBackground(Y);
                            nrb.j(childAt2, Y, null, M, kqbVar);
                        }
                        if (childAt3 instanceof a8) {
                            ((a8) childAt3).m(round, childAt3 == childAt2, true);
                        } else if ((childAt3 instanceof y67) || (childAt3 instanceof FrameLayout)) {
                            int i5 = pqb.I5;
                            nrb.R(childAt3, pqb.Y(pqb.v0(i5, kqbVar), childAt2 == childAt3 ? round : 0, round), null, nrb.M(i5), kqbVar);
                        } else if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                            int i6 = pqb.I5;
                            hf0 Y2 = pqb.Y(pqb.v0(i6, kqbVar), childAt2 == childAt3 ? round : 0, round);
                            jrb M2 = nrb.M(i6);
                            childAt3.setBackground(Y2);
                            nrb.j(childAt3, Y2, null, M2, kqbVar);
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
        gl.C2(a8Var);
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        Integer num2 = this.u0;
        kqb kqbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.v0 == null) {
                a8Var.c(pqb.E8, pqb.F8);
                num = this.w0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, pqb.E8);
                }
                i = this.d0;
                if (i > 0) {
                    r(a8Var, que.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(gl.M(i));
                    r(a8Var, que.o(this.d0, -2));
                    return;
                }
            }
            intValue = pqb.v0(pqb.E8, kqbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : pqb.v0(pqb.F8, kqbVar));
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
    /* JADX WARN: Removed duplicated region for block: B:132:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x06ba A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:230:? A[RETURN, SYNTHETIC] */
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
        jl0 c;
        int i3;
        float f5;
        ViewGroup viewGroup;
        float f6;
        cv5 cv5Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        float x;
        float f7;
        float width2;
        float f8;
        cv5 cv5Var2;
        if (this.m != null || this.G != null || A() <= 0) {
            return;
        }
        b0();
        if (this.e0 > 0) {
            int i4 = 0;
            while (i4 < this.F.getChildCount() - 1) {
                View childAt = i4 == this.F.getChildCount() - 1 ? this.I : this.F.getChildAt(i4);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i5 = 0; i5 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount(); i5++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(i5).getLayoutParams().width = gl.M(this.e0);
                    }
                }
                i4++;
            }
        } else if (this.d0 > 0) {
            int i6 = 0;
            while (i6 < this.F.getChildCount() - 1) {
                View childAt2 = i6 == this.F.getChildCount() - 1 ? this.I : this.F.getChildAt(i6);
                if (childAt2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt2;
                    for (int i7 = 0; i7 < actionBarPopupWindow$ActionBarPopupWindowLayout3.getItemsCount(); i7++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.M.getChildAt(i7).setMinimumWidth(gl.M(this.d0));
                    }
                }
                i6++;
            }
        }
        if ((this.u || this.v) && this.n == null) {
            this.n = new k05();
        }
        ViewGroup viewGroup2 = this.a;
        e eVar = this.c;
        ViewGroup overlayContainerView = viewGroup2 == null ? eVar.getParentLayout().getOverlayContainerView() : viewGroup2;
        this.b = overlayContainerView;
        Context context = this.e;
        if (context == null || overlayContainerView == null) {
            return;
        }
        Point point = gl.q;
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
        if (r12 instanceof fv5) {
            ((fv5) r12).e(rectF);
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
            cv5 cv5Var3 = new cv5(this, context);
            this.C = cv5Var3;
            this.D = new gs1(cv5Var3, b);
            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(this.D);
            overlayContainerView.addView(this.C, que.c(-1.0f, -1));
            this.C.setProgress(0.0f);
            if (this.a0) {
                if (r12 instanceof fv5) {
                    ((fv5) r12).setScrimHidden(true);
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
            ofFloat.addUpdateListener(new zh4(this, rectF));
            this.x0.addListener(new yd5(this, rectF));
            boolean z2 = this.Q;
            ValueAnimator valueAnimator2 = this.x0;
            f3 = f10;
            if (z2) {
                valueAnimator2.setDuration(380L);
                this.x0.setInterpolator(t43.h);
            } else {
                valueAnimator2.setDuration(150L);
            }
            this.x0.start();
        } else {
            f3 = f10;
        }
        if (!this.Q || (cv5Var2 = this.C) == null || this.S == 0) {
            f4 = f3;
        } else {
            cv5Var2.s = (overlayContainerView.getWidth() - this.S) / f;
            if (this.R == 3) {
                this.C.s = gl.M(36.0f);
            }
            f4 = (-fArr[r17]) + this.C.s + f3;
        }
        this.F.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.I.getPadding();
        rectF2.set(padding.left, padding.top, this.F.getMeasuredWidth() - padding.right, this.F.getMeasuredHeight() - padding.bottom);
        av5 av5Var = new av5(this, this.F, overlayContainerView);
        this.m = av5Var;
        av5Var.setOnDismissListener(new bq(this, overlayContainerView, (byte) 1));
        this.m.setOutsideTouchable(true);
        this.m.setFocusable(!this.b0);
        boolean z3 = r17;
        this.m.setBackgroundDrawable(new ColorDrawable(z3 ? 1 : 0));
        this.m.setAnimationStyle(R.style.PopupContextAnimation);
        if (this.x && this.Q) {
            this.m.setAnimationStyle(z3 ? 1 : 0);
            this.m.b = z3;
        }
        if (this.k0) {
            this.m.setInputMethodMode(2);
            this.m.setSoftInputMode(z3 ? 1 : 0);
        } else if (this.b0) {
            this.m.setInputMethodMode(1);
            this.m.setSoftInputMode(32);
        } else {
            boolean z4 = this.c0;
            av5 av5Var2 = this.m;
            if (z4) {
                av5Var2.setInputMethodMode(1);
                this.m.setSoftInputMode(32);
            } else {
                av5Var2.setInputMethodMode(2);
                this.m.setSoftInputMode(0);
            }
        }
        if (gl.P1()) {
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
            i2 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? gl.m : 0)) - gl.p1(rootView)) - (rect.bottom - rect.top));
        }
        int i10 = (point.y - gl.n) - i2;
        float height2 = this.j0 ? 0.0f : rectF.height();
        if (this.h0) {
            float f12 = f11 + height2;
            height = this.Q ? (int) f12 : (int) (overlayContainerView.getY() + (Math.min(f12, i10) - this.F.getMeasuredHeight()));
        } else if (r12 != 0) {
            if (this.f0 || f11 + height2 + this.F.getMeasuredHeight() + gl.M(16.0f) > i10) {
                f11 = (f11 - height2) - this.F.getMeasuredHeight();
                if (!this.g0 || Math.max(0.0f, f11 + height2) + this.F.getMeasuredHeight() <= fArr[1] + rectF.top || rectF.height() != r12.getHeight()) {
                    z = true;
                    height = (int) (overlayContainerView.getY() + f11 + height2);
                    if (this.J && z && !this.M && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.I) != null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                    }
                    float f13 = 8.0f;
                    if (this.Q && (cv5Var = this.C) != null) {
                        float f14 = rectF.bottom;
                        float f15 = this.Z;
                        float f16 = f14 * f15;
                        float f17 = ((f15 + 1.0f) * rectF.right) / f;
                        cv5Var.w = ((((overlayContainerView.getHeight() - this.U) - this.V) - (this.F.getMeasuredHeight() + f16)) / f) + this.U;
                        this.z = false;
                        if (this.y) {
                            float measuredHeight = this.F.getMeasuredHeight();
                            float f18 = this.U;
                            float height3 = overlayContainerView.getHeight() - this.V;
                            float f19 = fArr[1];
                            float f20 = f19 + f16;
                            if (f19 >= f18 && f20 <= height3) {
                                if (f20 + measuredHeight <= height3) {
                                    this.C.w = f19;
                                } else if (f19 - measuredHeight >= f18) {
                                    this.C.w = f19;
                                    this.z = true;
                                }
                            }
                            float f21 = height3 - (measuredHeight + f16);
                            if (f21 >= f18) {
                                this.C.w = Math.max(f18, Math.min(f21, f19));
                            }
                        }
                        boolean z5 = this.z;
                        cv5 cv5Var4 = this.C;
                        int measuredHeight2 = (int) (!z5 ? cv5Var4.w - this.F.getMeasuredHeight() : f16 + cv5Var4.w);
                        int measuredWidth = (int) (((this.C.s + f17) - this.F.getMeasuredWidth()) + gl.M(4.0f));
                        if (this.R == 3) {
                            measuredWidth = (int) (this.C.s - gl.M(8.0f));
                        }
                        int i11 = measuredWidth;
                        height = measuredHeight2;
                        i9 = i11;
                    }
                    if (!this.w) {
                        if (eVar != null && eVar.getFragmentView() != null) {
                            eVar.getFragmentView().getRootView().dispatchTouchEvent(gl.S());
                        } else if (viewGroup2 != null) {
                            overlayContainerView.dispatchTouchEvent(gl.S());
                        }
                    }
                    if (this.v && this.n != null) {
                        int i12 = pqb.E8;
                        kqb kqbVar = this.d;
                        W(pqb.p1(0.06f, pqb.v0(i12, kqbVar)));
                        jrb K = nrb.K(0.06f, i12);
                        if (this.F != null) {
                            int i13 = 0;
                            while (i13 < this.F.getChildCount()) {
                                View childAt3 = i13 == this.F.getChildCount() + (-1) ? this.I : this.F.getChildAt(i13);
                                if (childAt3 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt3;
                                    for (int i14 = 0; i14 < actionBarPopupWindow$ActionBarPopupWindowLayout4.getItemsCount(); i14++) {
                                        View childAt4 = actionBarPopupWindow$ActionBarPopupWindowLayout4.M.getChildAt(i14);
                                        if (childAt4 instanceof j8) {
                                            nrb.i(childAt4, K, kqbVar);
                                        }
                                    }
                                } else if (childAt3 instanceof j8) {
                                    nrb.i(childAt3, K, kqbVar);
                                }
                                i13++;
                            }
                        }
                        k05 k05Var = this.n;
                        c = new ll0(k05Var, k05Var, k05Var).c(this.F, null, true);
                        c.q(awd.k(kqbVar));
                        c.r(gl.M(8.0f));
                        c.S.e = true;
                        i3 = this.A;
                        if (i3 <= 0) {
                            i3 = gl.M(12.0f);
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
                                    k05 k05Var2 = this.n;
                                    final jl0 c3 = new ll0(k05Var2, k05Var2, k05Var2).c(childAt5, null, true);
                                    f6 = f13;
                                    c3.q(awd.k(kqbVar));
                                    c3.r(gl.M(f6));
                                    c3.S.e = true;
                                    int i16 = this.A;
                                    if (i16 <= 0) {
                                        i16 = gl.M(12.0f);
                                    }
                                    c3.s(i16);
                                    float f26 = this.B;
                                    if (f26 >= 0.0f) {
                                        c3.X = f26;
                                    }
                                    c3.i(childAt5.getLeft() + f24, childAt5.getTop() + f25);
                                    childAt5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: yu5
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View view, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24) {
                                            jl0.this.i(f24 + i17, f25 + i18);
                                        }
                                    });
                                    childAt5.setBackground(c3);
                                } else {
                                    f6 = f13;
                                }
                                i15++;
                                f13 = f6;
                            }
                        } else {
                            this.F.setBackground(c);
                        }
                    }
                    av5 av5Var3 = this.m;
                    av5Var3.g = this.N;
                    float f27 = i9 + this.q;
                    this.l0 = f27;
                    float f28 = height + this.r;
                    this.m0 = f28;
                    av5Var3.showAtLocation(overlayContainerView, 0, (int) f27, (int) f28);
                    ValueAnimator valueAnimator3 = this.x0;
                    y(valueAnimator3 != null ? ((Float) valueAnimator3.getAnimatedValue()).floatValue() : 1.0f);
                    if (this.x && this.Q) {
                        av5 av5Var4 = this.m;
                        av5Var4.b = true;
                        av5Var4.c = (short) 120;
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
            if (this.J) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
            }
            float f132 = 8.0f;
            if (this.Q) {
                float f142 = rectF.bottom;
                float f152 = this.Z;
                float f162 = f142 * f152;
                float f172 = ((f152 + 1.0f) * rectF.right) / f;
                cv5Var.w = ((((overlayContainerView.getHeight() - this.U) - this.V) - (this.F.getMeasuredHeight() + f162)) / f) + this.U;
                this.z = false;
                if (this.y) {
                }
                boolean z52 = this.z;
                cv5 cv5Var42 = this.C;
                int measuredHeight22 = (int) (!z52 ? cv5Var42.w - this.F.getMeasuredHeight() : f162 + cv5Var42.w);
                int measuredWidth2 = (int) (((this.C.s + f172) - this.F.getMeasuredWidth()) + gl.M(4.0f));
                if (this.R == 3) {
                }
                int i112 = measuredWidth2;
                height = measuredHeight22;
                i9 = i112;
            }
            if (!this.w) {
            }
            if (this.v) {
                int i122 = pqb.E8;
                kqb kqbVar2 = this.d;
                W(pqb.p1(0.06f, pqb.v0(i122, kqbVar2)));
                jrb K2 = nrb.K(0.06f, i122);
                if (this.F != null) {
                }
                k05 k05Var3 = this.n;
                c = new ll0(k05Var3, k05Var3, k05Var3).c(this.F, null, true);
                c.q(awd.k(kqbVar2));
                c.r(gl.M(8.0f));
                c.S.e = true;
                i3 = this.A;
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
            av5 av5Var32 = this.m;
            av5Var32.g = this.N;
            float f272 = i9 + this.q;
            this.l0 = f272;
            float f282 = height + this.r;
            this.m0 = f282;
            av5Var32.showAtLocation(overlayContainerView, 0, (int) f272, (int) f282);
            ValueAnimator valueAnimator32 = this.x0;
            y(valueAnimator32 != null ? ((Float) valueAnimator32.getAnimatedValue()).floatValue() : 1.0f);
            if (this.x) {
                av5 av5Var42 = this.m;
                av5Var42.b = true;
                av5Var42.c = (short) 120;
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
        if (this.J) {
        }
        float f1322 = 8.0f;
        if (this.Q) {
        }
        if (!this.w) {
        }
        if (this.v) {
        }
        av5 av5Var322 = this.m;
        av5Var322.g = this.N;
        float f2722 = i9 + this.q;
        this.l0 = f2722;
        float f2822 = height + this.r;
        this.m0 = f2822;
        av5Var322.showAtLocation(overlayContainerView, 0, (int) f2722, (int) f2822);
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
        int i3 = pqb.E8;
        int i4 = pqb.F8;
        TLRPC.User f = pdc.h(i).f();
        a8 a8Var = new a8(0, this.d, this.e, false, false);
        byte b = 0;
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        a8Var.setText(cec.r(f));
        a8Var.setClipToPadding(false);
        a8Var.a.setPadding((a8Var.d && a8Var.e == null) ? 0 : gl.M(43.0f), 0, (a8Var.d || a8Var.e != null) ? gl.M(43.0f) : 0, 0);
        de0 de0Var = new de0(context);
        de0Var.getImageReceiver().d = i;
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.q(f);
        de0Var.setRoundRadius(gl.M(34.0f));
        de0Var.g(f, rb0Var);
        de0Var.setScaleX(z ? 0.84f : 1.0f);
        de0Var.setScaleY(z ? 0.84f : 1.0f);
        a8Var.addView(de0Var, que.d(34, 34.0f, (sc6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        kqb kqbVar = this.d;
        if (z) {
            View view = new View(context);
            int M = gl.M(34.0f);
            int i5 = pqb.Fi;
            eqb eqbVar = new eqb(gl.M(2.0f), pqb.v0(i5, kqbVar), M);
            view.setBackground(eqbVar);
            nrb.x(view, eqbVar, i5, kqbVar, PorterDuff.Mode.SRC_IN);
            a8Var.addView(view, que.b(36.0f, 36.0f, (sc6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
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
                a8Var.setOnClickListener(new wu5(this, runnable, b));
                i2 = this.d0;
                if (i2 > 0) {
                    r(a8Var, que.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(gl.M(i2));
                    r(a8Var, que.o(this.d0, -2));
                    return;
                }
            }
            intValue = pqb.v0(i3, kqbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : pqb.v0(i4, kqbVar));
        num = this.w0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new wu5(this, runnable, b));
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
        int i2 = pqb.E8;
        int i3 = pqb.F8;
        a8 a8Var = new a8(0, this.d, this.e, false, false);
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            a8Var.setText(chat.title);
            a8Var.setSubtext(fd2.V(chat) ? sc6.M0(2131751347, null) : sc6.M0(2131754872, null).toLowerCase());
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            a8Var.setText(cec.r(user));
            if (user.id == pdc.h(pdc.t0).e()) {
                a8Var.setSubtext(sc6.M0(2131742993, null));
            } else if (cec.v(user)) {
                a8Var.setSubtext(sc6.M0(2131753141, null));
            }
        }
        a8Var.setClipToPadding(false);
        a8Var.a.setPadding((a8Var.d && a8Var.e == null) ? 0 : gl.M(43.0f), 0, (a8Var.d || a8Var.e != null) ? gl.M(43.0f) : 0, 0);
        de0 de0Var = new de0(context);
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.k(tLObject);
        de0Var.setRoundRadius(gl.M(34.0f));
        de0Var.g(tLObject, rb0Var);
        de0Var.setScaleX(z ? 0.84f : 1.0f);
        de0Var.setScaleY(z ? 0.84f : 1.0f);
        byte b = 3;
        a8Var.addView(de0Var, que.d(34, 34.0f, (sc6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        kqb kqbVar = this.d;
        if (z) {
            View view = new View(context);
            int M = gl.M(34.0f);
            int i4 = pqb.Fi;
            eqb eqbVar = new eqb(gl.M(2.0f), pqb.v0(i4, kqbVar), M);
            view.setBackground(eqbVar);
            nrb.x(view, eqbVar, i4, kqbVar, PorterDuff.Mode.SRC_IN);
            a8Var.addView(view, que.b(36.0f, 36.0f, (sc6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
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
                a8Var.setOnClickListener(new wu5(this, runnable, b));
                i = this.d0;
                if (i > 0) {
                    r(a8Var, que.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(gl.M(i));
                    r(a8Var, que.o(this.d0, -2));
                    return;
                }
            }
            intValue = pqb.v0(i2, kqbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : pqb.v0(i3, kqbVar));
        num = this.w0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new wu5(this, runnable, b));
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
        int i2 = pqb.E8;
        int i3 = pqb.F8;
        a8 a8Var = new a8(1, this.d, this.e, false, false);
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        Integer num2 = this.u0;
        kqb kqbVar = this.d;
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
                    r(a8Var, que.o(-1, -2));
                    return a8Var;
                }
                a8Var.setMinimumWidth(gl.M(i));
                r(a8Var, que.o(this.d0, -2));
                return a8Var;
            }
            intValue = pqb.v0(i2, kqbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : pqb.v0(i3, kqbVar));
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
    public final void i(boolean z, int i, ej9 ej9Var, String str, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        if (this.e == null) {
            return;
        }
        int i3 = pqb.E8;
        int i4 = pqb.F8;
        a8 a8Var = new a8((i == 0 && ej9Var == null) ? 1 : 2, this.d, this.e, false, false);
        a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        if (ej9Var != null) {
            a8Var.j(str, 0, ej9Var);
        } else if (i != 0) {
            a8Var.j(str, i, null);
        } else {
            a8Var.setText(str);
        }
        a8Var.setChecked(z);
        Integer num2 = this.u0;
        kqb kqbVar = this.d;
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
                a8Var.setOnClickListener(new wu5(this, runnable, (byte) 5));
                i2 = this.d0;
                if (i2 > 0) {
                    r(a8Var, que.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(gl.M(i2));
                    r(a8Var, que.o(this.d0, -2));
                    return;
                }
            }
            intValue = pqb.v0(i3, kqbVar);
        }
        Integer num3 = this.v0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : pqb.v0(i4, kqbVar));
        num = this.w0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new wu5(this, runnable, (byte) 5));
        i2 = this.d0;
        if (i2 > 0) {
        }
    }

    public final void j(int i, long j, Runnable runnable) {
        TLObject b2 = ce7.s1(i).b2(j);
        n(b2, sc6.M0(b2 instanceof TLRPC.User ? 2131743190 : (b2 instanceof TLRPC.Chat) && fd2.V((TLRPC.Chat) b2) ? 2131743204 : 2131743197, null), runnable);
    }

    public final void k() {
        j8 j8Var = new j8(this.e, this.d);
        j8Var.setTag(R.id.fit_width_tag, 1);
        Integer num = this.t0;
        if (num != null) {
            j8Var.setColor(num.intValue());
        }
        r(j8Var, que.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (z) {
            a(i, null, charSequence, null, pqb.F8, pqb.E8, runnable);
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
        int i = pqb.i6;
        kqb kqbVar = this.d;
        hf0 Y = pqb.Y(pqb.v0(i, kqbVar), 0, 12);
        jrb M = nrb.M(i);
        frameLayout.setBackground(Y);
        nrb.j(frameLayout, Y, null, M, kqbVar);
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(gl.M(17.0f));
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.k(tLObject);
        de0Var.g(tLObject, rb0Var);
        frameLayout.addView(de0Var, que.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        nrb.X(textView, pqb.j5, kqbVar);
        byte b = 1;
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(cec.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView l = km8.l(frameLayout, textView, que.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        nrb.X(l, pqb.q5, kqbVar);
        l.setTextSize(1, 13.0f);
        l.setText(gl.F2(str, false, gl.M(1.0f), gl.M(0.66f)));
        frameLayout.addView(l, que.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new wu5(this, runnable, b));
        r(frameLayout, que.o(-1, 52));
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
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(que.z(-1.0f), que.z(i3 > 0 ? i3 / gl.p : -2.0f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, !z ? 4 : 0, this.d, context);
        this.I = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new vu5(this, (byte) 1));
        ViewGroup viewGroup2 = this.F;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.I;
        if (z) {
            i = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, que.t(-1, -2, 48, i2, i, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        wb wbVar = new wb(this.e, (byte) 22);
        wbVar.setTextSize(1, i);
        nrb.X(wbVar, pqb.j5, this.d);
        wbVar.setPadding(gl.M(13.0f), gl.M(8.0f), gl.M(13.0f), gl.M(8.0f));
        wbVar.setText(yv3.m(charSequence, wbVar.getPaint().getFontMetricsInt(), false, null, 0));
        wbVar.setTag(R.id.fit_width_tag, 1);
        wbVar.setTypeface(null);
        ep7.i(wbVar);
        if (i2 > 0) {
            wbVar.setMaxWidth(i2);
        }
        r(wbVar, que.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.fit_width_tag, 1);
        r(view, que.o(-1, -2));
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
            fm textView = ((a8) childAt).getTextView();
            textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + jh5.a(textView.getText(), textView.getPaint()));
        }
    }

    public final void v() {
        if (this.y0) {
            this.y0 = false;
            return;
        }
        av5 av5Var = this.m;
        if (av5Var != null) {
            av5Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        cv5 cv5Var = this.C;
        if (cv5Var == null) {
            return;
        }
        this.C = null;
        ValueAnimator valueAnimator = this.x0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(cv5Var.x, 0.0f);
        this.x0 = ofFloat;
        ofFloat.addUpdateListener(new zh4((Object) cv5Var, (byte) 15));
        this.x0.addListener(new i8(this, cv5Var, viewGroup, (byte) 8));
        boolean z = this.Q;
        if (z && this.x) {
            this.x0.setDuration(250L);
            this.x0.setInterpolator(t43.g);
        } else {
            ValueAnimator valueAnimator2 = this.x0;
            if (z) {
                valueAnimator2.setDuration(380L);
                this.x0.setInterpolator(t43.h);
            } else {
                valueAnimator2.setDuration(150L);
            }
        }
        this.x0.start();
    }

    public final void y(float f) {
        av5 av5Var;
        View contentView;
        if (!this.x || !this.Q || (av5Var = this.m) == null || (contentView = av5Var.getContentView()) == null) {
            return;
        }
        float max = Math.max(0.0f, Math.min(1.0f, (f - 0.35f) / 0.45f));
        contentView.setPivotX(0.0f);
        contentView.setPivotY(this.z ? contentView.getHeight() : 0.0f);
        contentView.setAlpha(max);
        float S1 = gl.S1(0.94f, 1.0f, max);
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

    public gv5(ViewGroup viewGroup, kqb kqbVar, View view, boolean z, boolean z2, boolean z3) {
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
        this.d = kqbVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) gl.B(pqb.v0(pqb.d6, kqbVar))) > 0.705d ? (short) 102 : (short) 51;
        this.J = z;
        this.K = z2;
        this.L = z3;
        E();
    }

    public gv5(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, kqb kqbVar) {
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
        this.d = kqbVar;
    }
}

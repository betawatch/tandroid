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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d76 {
    public boolean A;
    public final int[] A0;
    public boolean B;
    public Integer B0;
    public int C;
    public Integer C0;
    public float D;
    public Integer D0;
    public z66 E;
    public Integer E0;
    public gc F;
    public ValueAnimator F0;
    public final Rect G;
    public e4b G0;
    public ViewGroup H;
    public i4b H0;
    public final LinearLayout I;
    public boolean I0;
    public int J;
    public boolean J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public c7 K0;
    public final boolean L;
    public View L0;
    public final boolean M;
    public final int[] M0;
    public final boolean N;
    public ho0 N0;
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
    public final z6c d;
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
    public w66 m;
    public boolean m0;
    public eb5 n;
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
    public ho0 v0;
    public boolean w;
    public boolean w0;
    public zn0 x;
    public View x0;
    public boolean y;
    public pe y0;
    public boolean z;
    public tn1 z0;

    public d76(e eVar, View view, boolean z) {
        dx5 parentLayout;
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
            zn0 itemOptionsGlassColors = eVar.getItemOptionsGlassColors();
            if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).M0) || (((eVar instanceof eq3) && ((eq3) eVar).a0) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).K) || ((eVar instanceof rta) && ((rta) eVar).R)))) && (parentLayout = eVar.getParentLayout()) != null) {
                e safeLastFragment = parentLayout.getSafeLastFragment();
                if (safeLastFragment instanceof pw6) {
                    eVar = safeLastFragment;
                }
            }
            this.c = eVar;
            z6c resourceProvider = eVar.getResourceProvider();
            this.d = resourceProvider;
            this.e = eVar.getContext();
            this.f = view;
            this.s = ((double) cn.B(d7c.u0(d7c.X5, resourceProvider))) > 0.705d ? (short) 102 : (short) 51;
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

    public static d76 I(ViewGroup viewGroup, z6c z6cVar, View view) {
        return new d76(viewGroup, z6cVar, view, false, false, false);
    }

    public static d76 J(ViewGroup viewGroup, z6c z6cVar, View view, boolean z) {
        return new d76(viewGroup, z6cVar, view, z, false, false);
    }

    public static d76 K(e eVar, View view) {
        return new d76(eVar, view, false);
    }

    public static d76 L(e eVar, View view) {
        return new d76(eVar, view, true);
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

    public static void e(d76 d76Var, job jobVar, final HashSet hashSet, boolean z, Runnable runnable, final cxc cxcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = d76Var.e;
        ep3 ep3Var = new ep3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        ep3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        d76Var.r(ep3Var, eff.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            c8 c8Var = new c8(2, d76Var.d, d76Var.e, false, false);
            c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
            int i = d7c.y8;
            c8Var.c(i, d7c.z8);
            c8Var.i(0.12f, i);
            c8Var.k(uo6.M0(2131744238, null), R.drawable.menu_album_add, null);
            c8Var.setOnClickListener(new or3(runnable, (byte) 5));
            linearLayout.addView(c8Var, eff.o(-1, -2));
        }
        ArrayList arrayList2 = jobVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final oob oobVar = (oob) obj;
            final int i3 = oobVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            c8 c8Var2 = new c8(2, d76Var.d, d76Var.e, false, false);
            c8Var2.setChecked(contains);
            c8Var2.setPadding(cn.M(f3), 0, cn.M(f3), 0);
            int i4 = d7c.y8;
            c8Var2.c(i4, d7c.z8);
            c8Var2.i(f, i4);
            TLRPC.Photo photo = oobVar.c;
            if (photo == null || (arrayList = photo.sizes) == null) {
                c8Var2.k(oobVar.b, R.drawable.msg_folders, null);
            } else {
                c8Var2.l(oobVar.b, tz5.f(mk4.y(oobVar.c.sizes, cn.M(24.0f), false, mk4.y(arrayList, 50, false, null, false), true), oobVar.c), "50_50", null, null);
            }
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: t66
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
                    cxcVar.a(oobVar);
                }
            });
            linearLayout.addView(c8Var2, eff.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof a76) {
                arrayList.add(view);
            }
            if (view instanceof b76) {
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
        View childAt2 = this.K.P.getChildAt(r1.getItemsCount() - 1);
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
        return this.K.P.getChildAt(r1.getItemsCount() - 1);
    }

    public final void E() {
        v66 v66Var = new v66(this, this.e, this.d, (this.L ? 1 : 0) | (this.M ? 2 : 0) | (this.N ? 0 : 4));
        this.K = v66Var;
        v66Var.setDispatchKeyEventListener(new r66(this, (byte) 0));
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
        this.y0 = new pe(this, (byte) 2);
        this.x0.getViewTreeObserver().addOnScrollChangedListener(this.y0);
        tn1 tn1Var = new tn1(this, (byte) 6);
        this.z0 = tn1Var;
        this.x0.addOnLayoutChangeListener(tn1Var);
    }

    public final boolean G() {
        w66 w66Var = this.m;
        return (w66Var != null && w66Var.isShowing()) || this.I0;
    }

    public final void H() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.P.getChildAt(r1.getItemsCount() - 1);
        if (childAt instanceof c8) {
            ((c8) childAt).setMultiline(false);
        }
    }

    public final d76 M() {
        d76 d76Var = new d76(this.K, this.d);
        d76Var.J = this.K.b(d76Var.I);
        return d76Var;
    }

    public final void N(d76 d76Var) {
        this.J0 = true;
        this.K.getSwipeBack().e(d76Var.J);
    }

    public final void O() {
        if (this.e == null || this.K.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.K.P.getChildAt(r3.getItemsCount() - 1);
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
        View childAt = this.K.P.getChildAt(r0.getItemsCount() - 1);
        if (childAt instanceof c8) {
            c8 c8Var = (c8) childAt;
            c8Var.setRightIcon(R.drawable.msg_mini_lock3);
            c8Var.getRightIcon().setAlpha(0.4f);
            c8Var.setOnClickListener(new s66(this, runnable, (byte) 2));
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
            tn1 tn1Var = this.z0;
            if (tn1Var != null) {
                this.x0.removeOnLayoutChangeListener(tn1Var);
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
        w66 w66Var = this.m;
        if (w66Var == null || !w66Var.isShowing() || (view = this.f) == 0 || (viewGroup = this.b) == null || this.H == null || this.K == null) {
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
        if (view instanceof c76) {
            ((c76) view).d(rectF);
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
        if (cn.S1()) {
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
            y = (int) (viewGroup.getY() + (Math.min(f5 + height, cn.q.y) - this.H.getMeasuredHeight()));
        } else {
            if (this.l0 || f5 + height + this.H.getMeasuredHeight() + cn.M(16.0f) > cn.q.y - cn.n) {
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

    public final void T(jo0 jo0Var, mo0 mo0Var, boolean z) {
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            ho0 c = jo0Var.c(viewGroup, null, z);
            c.q(mo0Var);
            c.r(cn.M(8.0f));
            c.V.e = true;
            c.s(cn.M(12.0f));
            viewGroup.setBackground(c);
        }
    }

    public final void U(so0 so0Var, float f, float f2) {
        Drawable e = y50.e(this.e, R.drawable.popup_fixed_alert4);
        ViewGroup viewGroup = this.H;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new vo0(new wo0(so0Var, viewGroup, 5, false), this.H.getX() + this.s0 + f, this.H.getY() + this.t0 + f2, e, cn.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.H.getChildCount(); i++) {
            View childAt = this.H.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new vo0(new wo0(so0Var, childAt, 5, false), this.H.getX() + this.s0 + f + childAt.getX(), this.H.getY() + this.t0 + f2 + childAt.getY(), e, cn.M(12.0f)));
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
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i3);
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
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        if (i == 0 && drawable == null) {
            c8Var.setText(charSequence);
        } else {
            c8Var.k(charSequence, i, drawable);
        }
        if (!TextUtils.isEmpty(str)) {
            c8Var.setSubtext(str);
        }
        Integer num2 = this.C0;
        z6c z6cVar = this.d;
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
                c8Var.setOnClickListener(new s66(this, runnable, (byte) 3));
                i4 = this.j0;
                if (i4 > 0) {
                    r(c8Var, eff.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(cn.M(i4));
                    r(c8Var, eff.o(this.j0, -2));
                    return;
                }
            }
            intValue = d7c.u0(i3, z6cVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : d7c.u0(i2, z6cVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new s66(this, runnable, (byte) 3));
        i4 = this.j0;
        if (i4 > 0) {
        }
    }

    public final void a0(float f) {
        w66 w66Var = this.m;
        if (w66Var != null) {
            w66Var.update((int) this.s0, (int) (this.t0 + f), -1, -1);
            ho0 ho0Var = this.v0;
            if (ho0Var != null) {
                ho0Var.i(this.s0, this.t0 + f);
                this.v0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = d7c.j7;
            i3 = i2;
        } else {
            i2 = d7c.z8;
            i3 = d7c.y8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0() {
        if (this.H != null) {
            int i = this.C;
            int round = i > 0 ? Math.round(i / cn.p) : 12;
            int i2 = 0;
            while (i2 < this.H.getChildCount()) {
                View childAt = i2 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    r7c r7cVar = actionBarPopupWindow$ActionBarPopupWindowLayout.P;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = r7cVar.getChildAt(0);
                        View childAt3 = r7cVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z = childAt2 instanceof c8;
                        z6c z6cVar = this.d;
                        if (z) {
                            ((c8) childAt2).n(round, true, childAt2 == childAt3);
                        } else if ((childAt2 instanceof ri7) || (childAt2 instanceof FrameLayout)) {
                            int i3 = d7c.C5;
                            f8c.R(childAt2, d7c.W(d7c.u0(i3, z6cVar), round, childAt2 == childAt3 ? round : 0), null, f8c.M(i3), z6cVar);
                        } else if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                            int i4 = d7c.C5;
                            k3a W = d7c.W(d7c.u0(i4, z6cVar), round, childAt2 == childAt3 ? round : 0);
                            b8c M = f8c.M(i4);
                            childAt2.setBackground(W);
                            f8c.j(childAt2, W, null, M, z6cVar);
                        }
                        if (childAt3 instanceof c8) {
                            ((c8) childAt3).n(round, childAt3 == childAt2, true);
                        } else if ((childAt3 instanceof ri7) || (childAt3 instanceof FrameLayout)) {
                            int i5 = d7c.C5;
                            f8c.R(childAt3, d7c.W(d7c.u0(i5, z6cVar), childAt2 == childAt3 ? round : 0, round), null, f8c.M(i5), z6cVar);
                        } else if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                            int i6 = d7c.C5;
                            k3a W2 = d7c.W(d7c.u0(i6, z6cVar), childAt2 == childAt3 ? round : 0, round);
                            b8c M2 = f8c.M(i6);
                            childAt3.setBackground(W2);
                            f8c.j(childAt3, W2, null, M2, z6cVar);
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
        cn.F2(c8Var);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        Integer num2 = this.C0;
        z6c z6cVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.D0 == null) {
                c8Var.c(d7c.y8, d7c.z8);
                num = this.E0;
                if (num == null) {
                    c8Var.setSelectorColor(num.intValue());
                } else {
                    c8Var.i(0.12f, d7c.y8);
                }
                i = this.j0;
                if (i > 0) {
                    r(c8Var, eff.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(cn.M(i));
                    r(c8Var, eff.o(this.j0, -2));
                    return;
                }
            }
            intValue = d7c.u0(d7c.y8, z6cVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : d7c.u0(d7c.z8, z6cVar));
        num = this.E0;
        if (num == null) {
        }
        i = this.j0;
        if (i > 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06c5  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x078b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:275:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0771  */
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
        boolean z3;
        float f3;
        zn0 zn0Var;
        int i3;
        ho0 c;
        float f4;
        ViewGroup viewGroup;
        z66 z66Var;
        float measuredHeight;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        float x;
        float width2;
        float f5;
        z66 z66Var2;
        if (this.m != null || this.I != null || this.I0 || A() <= 0) {
            return;
        }
        b0();
        if (this.x != null) {
            ViewGroup viewGroup2 = this.H;
            if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setEdgeRowsInset(cn.M(5.0f));
            } else if (viewGroup2 != null) {
                for (int i4 = 0; i4 < this.H.getChildCount(); i4++) {
                    if (this.H.getChildAt(i4) instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.H.getChildAt(i4)).setEdgeRowsInset(cn.M(5.0f));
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.P.getChildAt(i6).getLayoutParams().width = cn.M(this.k0);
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
                        actionBarPopupWindow$ActionBarPopupWindowLayout4.P.getChildAt(i8).setMinimumWidth(cn.M(this.j0));
                    }
                }
                i7++;
            }
        }
        e4b e4bVar = this.G0;
        boolean z4 = this.L;
        byte b = 2;
        if (e4bVar != null && this.H0 != null && this.H == this.K && !z4) {
            e4bVar.setOnClosed(new wq1(this, b));
            this.I0 = true;
            this.G0.h(this.H0, null, this.K);
            return;
        }
        if ((this.u || this.v) && this.n == null) {
            this.n = new eb5();
        }
        ViewGroup viewGroup3 = this.a;
        e eVar = this.c;
        ViewGroup overlayContainerView = viewGroup3 == null ? eVar.getParentLayout().getOverlayContainerView() : viewGroup3;
        this.b = overlayContainerView;
        Context context = this.e;
        if (context == null || overlayContainerView == null) {
            return;
        }
        Point point = cn.q;
        float f6 = point.y / 2.0f;
        float[] fArr = this.o;
        ?? r14 = this.f;
        if (r14 != 0) {
            D(r14, overlayContainerView, fArr);
            f6 = fArr[1];
            f2 = fArr[0];
            f = 2.0f;
            if (this.u0) {
                overlayContainerView.getLocationOnScreen(new int[2]);
                r18 = 0;
                f2 += r12[0];
                f6 += r12[1];
            } else {
                r18 = 0;
            }
        } else {
            r18 = 0;
            f = 2.0f;
            f2 = 0.0f;
        }
        RectF rectF = new RectF();
        if (r14 instanceof c76) {
            ((c76) r14).d(rectF);
        } else {
            int i9 = this.U;
            if (i9 == 0 || (i = this.V) == 0) {
                rectF.set(0.0f, 0.0f, r14.getMeasuredWidth(), r14.getMeasuredHeight());
            } else {
                rectF.set(0.0f, 0.0f, i9, i);
            }
        }
        float f7 = f2 + rectF.left;
        float f8 = f6 + rectF.top;
        if (this.j) {
            fArr[r18] = 0.0f;
            f7 = 0.0f;
        }
        this.Y = null;
        this.Z = null;
        if (eVar != null && eVar.clipsScrimUnderOccluders() && overlayContainerView.getRootView() != null) {
            this.Y = new ArrayList();
            this.Z = new ArrayList();
            t(overlayContainerView.getRootView(), this.Y, this.Z);
        }
        if (this.s > 0 || this.u || this.v) {
            z66 z66Var3 = new z66(this, context);
            this.E = z66Var3;
            this.F = new gc(z66Var3, (byte) 8);
            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(this.F);
            overlayContainerView.addView(this.E, eff.c(-1.0f, -1));
            this.E.setProgress(0.0f);
            if (this.g0) {
                if (r14 instanceof c76) {
                    ((c76) r14).setScrimHidden(true);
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
            ofFloat.addUpdateListener(new lh4(this, rectF));
            this.F0.addListener(new qo4(this, rectF));
            boolean z5 = this.S;
            ValueAnimator valueAnimator2 = this.F0;
            if (z5) {
                z = z4;
                valueAnimator2.setDuration(380L);
                this.F0.setInterpolator(k93.h);
            } else {
                z = z4;
                valueAnimator2.setDuration(150L);
            }
            this.F0.start();
        } else {
            z = z4;
        }
        if (this.S && (z66Var2 = this.E) != null && this.U != 0) {
            z66Var2.w = (overlayContainerView.getWidth() - this.U) / f;
            if (this.T == 3) {
                this.E.w = cn.M(36.0f);
            }
            f7 = (-fArr[r18]) + this.E.w + f7;
        }
        this.H.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.K.getPadding();
        rectF2.set(padding.left, padding.top, this.H.getMeasuredWidth() - padding.right, this.H.getMeasuredHeight() - padding.bottom);
        w66 w66Var = new w66(this, this.H, overlayContainerView);
        this.m = w66Var;
        w66Var.setOnDismissListener(new cs(this, overlayContainerView, (byte) 1));
        this.m.setOutsideTouchable(true);
        this.m.setFocusable(!this.h0);
        boolean z6 = r18;
        this.m.setBackgroundDrawable(new ColorDrawable(z6 ? 1 : 0));
        this.m.setAnimationStyle(R.style.PopupContextAnimation);
        if (this.y && this.S) {
            this.m.setAnimationStyle(z6 ? 1 : 0);
            this.m.b = z6;
        }
        if (this.r0) {
            this.m.setInputMethodMode(2);
            this.m.setSoftInputMode(z6 ? 1 : 0);
        } else if (this.h0) {
            this.m.setInputMethodMode(1);
            this.m.setSoftInputMode(32);
        } else {
            boolean z7 = this.i0;
            w66 w66Var2 = this.m;
            if (z7) {
                w66Var2.setInputMethodMode(1);
                this.m.setSoftInputMode(32);
            } else {
                w66Var2.setInputMethodMode(2);
                this.m.setSoftInputMode(0);
            }
        }
        if (cn.S1()) {
            f8 += overlayContainerView.getPaddingTop();
            f7 -= overlayContainerView.getPaddingLeft();
        }
        if (r14 != 0) {
            byte b2 = this.i;
            if (b2 == 3) {
                x = overlayContainerView.getX() + f7;
            } else {
                if (b2 == 5) {
                    width2 = rectF.width() + overlayContainerView.getX() + f7;
                    f5 = rectF2.right;
                } else if (b2 == 1) {
                    width = (int) (((rectF.width() / f) + (overlayContainerView.getX() + f7)) - (this.H.getMeasuredWidth() / f));
                } else if (rectF2.width() + f7 > overlayContainerView.getWidth()) {
                    width2 = rectF.width() + overlayContainerView.getX() + f7;
                    f5 = rectF2.right;
                } else {
                    x = (overlayContainerView.getX() + f7) - rectF2.left;
                }
                width = (int) (width2 - f5);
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
            i2 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? cn.m : 0)) - cn.s1(rootView)) - (rect.bottom - rect.top));
        }
        int i10 = (point.y - cn.n) - i2;
        float height2 = this.q0 ? 0.0f : rectF.height();
        if (this.o0) {
            float f9 = f8 + height2;
            height = this.S ? (int) f9 : (int) (overlayContainerView.getY() + (Math.min(f9, i10) - this.H.getMeasuredHeight()));
        } else if (r14 != 0) {
            if (this.l0 || (!this.n0 && f8 + height2 + this.H.getMeasuredHeight() + cn.M(16.0f) > i10)) {
                f8 = (f8 - height2) - this.H.getMeasuredHeight();
                if (!this.m0 || Math.max(0.0f, f8 + height2) + this.H.getMeasuredHeight() <= fArr[1] + rectF.top || rectF.height() != r14.getHeight()) {
                    z2 = true;
                    int y = (int) (overlayContainerView.getY() + f8 + height2);
                    z3 = z2;
                    height = y;
                    if (z && z3 && !this.O && (actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K) != null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
                    }
                    if (this.S || (z66Var = this.E) == null) {
                        f3 = 8.0f;
                    } else {
                        float f10 = rectF.bottom;
                        float f11 = this.b0;
                        float f12 = f10 * f11;
                        this.e0 = 0.0f;
                        this.d0 = 0.0f;
                        float f13 = ((f11 + 1.0f) * rectF.right) / f;
                        z66Var.x = ((((overlayContainerView.getHeight() - this.W) - this.X) - (this.H.getMeasuredHeight() + f12)) / f) + this.W;
                        this.A = false;
                        if (this.z) {
                            float measuredHeight2 = this.H.getMeasuredHeight();
                            float f14 = this.W;
                            float height3 = overlayContainerView.getHeight() - this.X;
                            float f15 = fArr[1];
                            float f16 = f15 + f12;
                            if (f15 >= f14 && f16 <= height3) {
                                if (f16 + measuredHeight2 <= height3) {
                                    this.E.x = f15;
                                } else if (f15 - measuredHeight2 >= f14) {
                                    this.E.x = f15;
                                    this.A = true;
                                }
                            }
                            float f17 = height3 - (measuredHeight2 + f12);
                            if (f17 >= f14) {
                                this.E.x = Math.max(f14, Math.min(f17, f15));
                            }
                        }
                        if (this.c0) {
                            float measuredHeight3 = this.H.getMeasuredHeight();
                            float f18 = this.W;
                            float height4 = overlayContainerView.getHeight() - this.X;
                            this.A = false;
                            float f19 = f12 + measuredHeight3;
                            float f20 = height4 - f18;
                            f3 = 8.0f;
                            z66 z66Var4 = this.E;
                            if (f19 > f20) {
                                z66Var4.x = f18;
                                float f21 = height4 - measuredHeight3;
                                this.f0 = f21;
                                this.d0 = (f18 + f12) - f21;
                            } else {
                                z66Var4.x = Math.max(f18, Math.min((height4 - measuredHeight3) - f12, fArr[1]));
                                this.f0 = this.E.x + f12;
                            }
                        } else {
                            f3 = 8.0f;
                        }
                        boolean z8 = this.A;
                        if (z8 && z && !this.O && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.K) != null) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                        }
                        if (this.c0) {
                            measuredHeight = this.f0;
                        } else {
                            z66 z66Var5 = this.E;
                            measuredHeight = z8 ? z66Var5.x - this.H.getMeasuredHeight() : f12 + z66Var5.x;
                        }
                        int i11 = (int) measuredHeight;
                        int measuredWidth = (int) (((this.E.w + f13) - this.H.getMeasuredWidth()) + cn.M(4.0f));
                        if (this.T == 3) {
                            measuredWidth = (int) (this.E.w - cn.M(f3));
                        }
                        height = i11;
                        width = measuredWidth;
                    }
                    if (!this.w) {
                        if (eVar != null && eVar.getFragmentView() != null) {
                            eVar.getFragmentView().getRootView().dispatchTouchEvent(cn.S());
                        } else if (viewGroup3 != null) {
                            overlayContainerView.dispatchTouchEvent(cn.S());
                        }
                    }
                    if (this.v && this.n != null) {
                        int i12 = d7c.y8;
                        z6c z6cVar = this.d;
                        W(d7c.q1(0.06f, d7c.u0(i12, z6cVar)));
                        b8c K = f8c.K(0.06f, i12);
                        if (this.H != null) {
                            int i13 = 0;
                            while (i13 < this.H.getChildCount()) {
                                View childAt3 = i13 == this.H.getChildCount() - 1 ? this.K : this.H.getChildAt(i13);
                                if (childAt3 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt3;
                                    for (int i14 = 0; i14 < actionBarPopupWindow$ActionBarPopupWindowLayout5.getItemsCount(); i14++) {
                                        View childAt4 = actionBarPopupWindow$ActionBarPopupWindowLayout5.P.getChildAt(i14);
                                        if (childAt4 instanceof l8) {
                                            f8c.i(childAt4, K, z6cVar);
                                        }
                                    }
                                } else if (childAt3 instanceof l8) {
                                    f8c.i(childAt3, K, z6cVar);
                                }
                                i13++;
                            }
                        }
                        zn0Var = this.x;
                        if (zn0Var == null) {
                            zn0Var = che.k(z6cVar);
                        }
                        i3 = this.C;
                        if (i3 <= 0) {
                            i3 = cn.M(this.x != null ? 22.0f : 12.0f);
                        }
                        eb5 eb5Var = this.n;
                        c = new jo0(eb5Var, eb5Var, eb5Var).c(this.H, null, true);
                        c.q(zn0Var);
                        c.r(cn.M(f3));
                        c.V.e = true;
                        float f22 = i3;
                        c.s(f22);
                        f4 = this.D;
                        if (f4 >= 0.0f) {
                            c.a0 = f4;
                        }
                        this.v0 = c;
                        float f23 = width;
                        float f24 = height;
                        c.i(this.q + f23, this.r + f24);
                        viewGroup = this.H;
                        if (viewGroup == this.K && (viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getChildCount() > 1) {
                            final float f25 = f23 + this.q;
                            final float f26 = f24 + this.r;
                            for (int i15 = 0; i15 < this.H.getChildCount(); i15++) {
                                View childAt5 = this.H.getChildAt(i15);
                                if (childAt5 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    eb5 eb5Var2 = this.n;
                                    final ho0 c2 = new jo0(eb5Var2, eb5Var2, eb5Var2).c(childAt5, null, true);
                                    c2.q(zn0Var);
                                    c2.r(cn.M(f3));
                                    c2.V.e = true;
                                    c2.s(f22);
                                    float f27 = this.D;
                                    if (f27 >= 0.0f) {
                                        c2.a0 = f27;
                                    }
                                    c2.i(childAt5.getLeft() + f25, childAt5.getTop() + f26);
                                    childAt5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: u66
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23) {
                                            ho0.this.i(f25 + i16, f26 + i17);
                                        }
                                    });
                                    childAt5.setBackground(c2);
                                }
                            }
                        } else {
                            this.H.setBackground(c);
                        }
                    }
                    w66 w66Var3 = this.m;
                    w66Var3.g = this.P;
                    float f28 = width + this.q;
                    this.s0 = f28;
                    float f29 = height + this.r;
                    this.t0 = f29;
                    w66Var3.showAtLocation(overlayContainerView, 0, (int) f28, (int) f29);
                    ValueAnimator valueAnimator3 = this.F0;
                    y(valueAnimator3 != null ? ((Float) valueAnimator3.getAnimatedValue()).floatValue() : 1.0f);
                    if (this.y && this.S) {
                        w66 w66Var4 = this.m;
                        w66Var4.b = true;
                        w66Var4.c = (short) 120;
                    }
                    if (this.w && r14 != 0) {
                        if (r14.getParent() != null) {
                            r14.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        c7 c7Var = new c7(new WeakReference(this), (byte) 6);
                        this.K0 = c7Var;
                        r14.setOnTouchListener(c7Var);
                    }
                    if (this.S && this.d0 > 0.0f && this.E != null) {
                        View.OnTouchListener onTouchListener = this.m.k;
                        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                        OverScroller overScroller = new OverScroller(context);
                        Runnable[] runnableArr = new Runnable[1];
                        runnableArr[0] = new h56((Object) this, (Object) overScroller, (Object) runnableArr, (byte) 4);
                        this.m.setTouchInterceptor(new x66(this, overScroller, scaledTouchSlop, runnableArr, onTouchListener));
                    }
                    if (this.w0) {
                        F();
                        return;
                    }
                    return;
                }
                f8 = (((overlayContainerView.getHeight() - this.H.getMeasuredHeight()) / f) - height2) - overlayContainerView.getY();
            }
            z2 = false;
            int y2 = (int) (overlayContainerView.getY() + f8 + height2);
            z3 = z2;
            height = y2;
            if (z) {
                actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
            }
            if (this.S) {
            }
            f3 = 8.0f;
            if (!this.w) {
            }
            if (this.v) {
                int i122 = d7c.y8;
                z6c z6cVar2 = this.d;
                W(d7c.q1(0.06f, d7c.u0(i122, z6cVar2)));
                b8c K2 = f8c.K(0.06f, i122);
                if (this.H != null) {
                }
                zn0Var = this.x;
                if (zn0Var == null) {
                }
                i3 = this.C;
                if (i3 <= 0) {
                }
                eb5 eb5Var3 = this.n;
                c = new jo0(eb5Var3, eb5Var3, eb5Var3).c(this.H, null, true);
                c.q(zn0Var);
                c.r(cn.M(f3));
                c.V.e = true;
                float f222 = i3;
                c.s(f222);
                f4 = this.D;
                if (f4 >= 0.0f) {
                }
                this.v0 = c;
                float f232 = width;
                float f242 = height;
                c.i(this.q + f232, this.r + f242);
                viewGroup = this.H;
                if (viewGroup == this.K) {
                }
                this.H.setBackground(c);
            }
            w66 w66Var32 = this.m;
            w66Var32.g = this.P;
            float f282 = width + this.q;
            this.s0 = f282;
            float f292 = height + this.r;
            this.t0 = f292;
            w66Var32.showAtLocation(overlayContainerView, 0, (int) f282, (int) f292);
            ValueAnimator valueAnimator32 = this.F0;
            y(valueAnimator32 != null ? ((Float) valueAnimator32.getAnimatedValue()).floatValue() : 1.0f);
            if (this.y) {
                w66 w66Var42 = this.m;
                w66Var42.b = true;
                w66Var42.c = (short) 120;
            }
            if (this.w) {
                if (r14.getParent() != null) {
                }
                c7 c7Var2 = new c7(new WeakReference(this), (byte) 6);
                this.K0 = c7Var2;
                r14.setOnTouchListener(c7Var2);
            }
            if (this.S) {
                View.OnTouchListener onTouchListener2 = this.m.k;
                int scaledTouchSlop2 = ViewConfiguration.get(context).getScaledTouchSlop();
                OverScroller overScroller2 = new OverScroller(context);
                Runnable[] runnableArr2 = new Runnable[1];
                runnableArr2[0] = new h56((Object) this, (Object) overScroller2, (Object) runnableArr2, (byte) 4);
                this.m.setTouchInterceptor(new x66(this, overScroller2, scaledTouchSlop2, runnableArr2, onTouchListener2));
            }
            if (this.w0) {
            }
        } else {
            height = (overlayContainerView.getHeight() - this.H.getMeasuredHeight()) / 2;
        }
        z3 = false;
        if (z) {
        }
        if (this.S) {
        }
        f3 = 8.0f;
        if (!this.w) {
        }
        if (this.v) {
        }
        w66 w66Var322 = this.m;
        w66Var322.g = this.P;
        float f2822 = width + this.q;
        this.s0 = f2822;
        float f2922 = height + this.r;
        this.t0 = f2922;
        w66Var322.showAtLocation(overlayContainerView, 0, (int) f2822, (int) f2922);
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
        int i3 = d7c.y8;
        int i4 = d7c.z8;
        TLRPC.User f = yuc.h(i).f();
        c8 c8Var = new c8(0, this.d, this.e, false, false);
        byte b = 0;
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        c8Var.setText(lvc.r(f));
        c8Var.setClipToPadding(false);
        c8Var.a.setPadding((c8Var.d && c8Var.e == null) ? 0 : cn.M(43.0f), 0, (c8Var.d || c8Var.e != null) ? cn.M(43.0f) : 0, 0);
        yg0 yg0Var = new yg0(context);
        yg0Var.getImageReceiver().d = i;
        le0 le0Var = new le0((z6c) null);
        le0Var.q(f);
        yg0Var.setRoundRadius(cn.M(34.0f));
        yg0Var.g(f, le0Var);
        yg0Var.setScaleX(z ? 0.84f : 1.0f);
        yg0Var.setScaleY(z ? 0.84f : 1.0f);
        c8Var.addView(yg0Var, eff.d(34, 34.0f, (uo6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        z6c z6cVar = this.d;
        if (z) {
            View view = new View(context);
            int M = cn.M(34.0f);
            int i5 = d7c.xi;
            t6c t6cVar = new t6c(cn.M(2.0f), d7c.u0(i5, z6cVar), M);
            view.setBackground(t6cVar);
            f8c.x(view, t6cVar, i5, z6cVar, PorterDuff.Mode.SRC_IN);
            c8Var.addView(view, eff.b(36.0f, 36.0f, (uo6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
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
                c8Var.setOnClickListener(new s66(this, runnable, b));
                i2 = this.j0;
                if (i2 > 0) {
                    r(c8Var, eff.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(cn.M(i2));
                    r(c8Var, eff.o(this.j0, -2));
                    return;
                }
            }
            intValue = d7c.u0(i3, z6cVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : d7c.u0(i4, z6cVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new s66(this, runnable, b));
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
        int i2 = d7c.y8;
        int i3 = d7c.z8;
        c8 c8Var = new c8(0, this.d, this.e, false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            c8Var.setText(chat.title);
            c8Var.setSubtext(fh2.V(chat) ? uo6.M0(2131751313, null) : uo6.M0(2131754872, null).toLowerCase());
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            c8Var.setText(lvc.r(user));
            if (user.id == yuc.h(yuc.w0).e()) {
                c8Var.setSubtext(uo6.M0(2131742794, null));
            } else if (lvc.v(user)) {
                c8Var.setSubtext(uo6.M0(2131753111, null));
            }
        }
        c8Var.setClipToPadding(false);
        c8Var.a.setPadding((c8Var.d && c8Var.e == null) ? 0 : cn.M(43.0f), 0, (c8Var.d || c8Var.e != null) ? cn.M(43.0f) : 0, 0);
        yg0 yg0Var = new yg0(context);
        le0 le0Var = new le0((z6c) null);
        le0Var.k(tLObject);
        yg0Var.setRoundRadius(cn.M(34.0f));
        yg0Var.g(tLObject, le0Var);
        yg0Var.setScaleX(z ? 0.84f : 1.0f);
        yg0Var.setScaleY(z ? 0.84f : 1.0f);
        c8Var.addView(yg0Var, eff.d(34, 34.0f, (uo6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        z6c z6cVar = this.d;
        if (z) {
            View view = new View(context);
            int M = cn.M(34.0f);
            int i4 = d7c.xi;
            t6c t6cVar = new t6c(cn.M(2.0f), d7c.u0(i4, z6cVar), M);
            view.setBackground(t6cVar);
            f8c.x(view, t6cVar, i4, z6cVar, PorterDuff.Mode.SRC_IN);
            c8Var.addView(view, eff.b(36.0f, 36.0f, (uo6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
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
                c8Var.setOnClickListener(new s66(this, runnable, (byte) 4));
                i = this.j0;
                if (i > 0) {
                    r(c8Var, eff.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(cn.M(i));
                    r(c8Var, eff.o(this.j0, -2));
                    return;
                }
            }
            intValue = d7c.u0(i2, z6cVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : d7c.u0(i3, z6cVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new s66(this, runnable, (byte) 4));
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
        int i2 = d7c.y8;
        int i3 = d7c.z8;
        c8 c8Var = new c8(1, this.d, this.e, false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        Integer num2 = this.C0;
        z6c z6cVar = this.d;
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
                    r(c8Var, eff.o(-1, -2));
                    return c8Var;
                }
                c8Var.setMinimumWidth(cn.M(i));
                r(c8Var, eff.o(this.j0, -2));
                return c8Var;
            }
            intValue = d7c.u0(i2, z6cVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : d7c.u0(i3, z6cVar));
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
    public final void i(boolean z, int i, ix9 ix9Var, String str, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        if (this.e == null) {
            return;
        }
        int i3 = d7c.y8;
        int i4 = d7c.z8;
        c8 c8Var = new c8((i == 0 && ix9Var == null) ? 1 : 2, this.d, this.e, false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        if (ix9Var != null) {
            c8Var.k(str, 0, ix9Var);
        } else if (i != 0) {
            c8Var.k(str, i, null);
        } else {
            c8Var.setText(str);
        }
        c8Var.setChecked(z);
        Integer num2 = this.C0;
        z6c z6cVar = this.d;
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
                c8Var.setOnClickListener(new s66(this, runnable, (byte) 5));
                i2 = this.j0;
                if (i2 > 0) {
                    r(c8Var, eff.o(-1, -2));
                    return;
                } else {
                    c8Var.setMinimumWidth(cn.M(i2));
                    r(c8Var, eff.o(this.j0, -2));
                    return;
                }
            }
            intValue = d7c.u0(i3, z6cVar);
        }
        Integer num3 = this.D0;
        c8Var.d(intValue, num3 != null ? num3.intValue() : d7c.u0(i4, z6cVar));
        num = this.E0;
        if (num == null) {
        }
        c8Var.setOnClickListener(new s66(this, runnable, (byte) 5));
        i2 = this.j0;
        if (i2 > 0) {
        }
    }

    public final void j(int i, long j, Runnable runnable) {
        TLObject f2 = cq7.w1(i).f2(j);
        n(f2, uo6.M0(f2 instanceof TLRPC.User ? 2131742992 : (f2 instanceof TLRPC.Chat) && fh2.V((TLRPC.Chat) f2) ? 2131743006 : 2131742999, null), runnable);
    }

    public final void k() {
        l8 l8Var = new l8(this.e, this.d);
        l8Var.setTag(R.id.fit_width_tag, 1);
        Integer num = this.B0;
        if (num != null) {
            l8Var.setColor(num.intValue());
        }
        r(l8Var, eff.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (z) {
            a(i, null, charSequence, null, d7c.z8, d7c.y8, runnable);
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
        int i = d7c.c6;
        z6c z6cVar = this.d;
        k3a W = d7c.W(d7c.u0(i, z6cVar), 0, 12);
        b8c M = f8c.M(i);
        frameLayout.setBackground(W);
        f8c.j(frameLayout, W, null, M, z6cVar);
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(17.0f));
        le0 le0Var = new le0((z6c) null);
        le0Var.k(tLObject);
        yg0Var.g(tLObject, le0Var);
        frameLayout.addView(yg0Var, eff.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        f8c.X(textView, d7c.d5, z6cVar);
        byte b = 1;
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(lvc.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView m = k09.m(frameLayout, textView, eff.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        f8c.X(m, d7c.k5, z6cVar);
        m.setTextSize(1, 13.0f);
        m.setText(cn.I2(str, false, cn.M(1.0f), cn.M(0.66f)));
        frameLayout.addView(m, eff.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new s66(this, runnable, b));
        r(frameLayout, eff.o(-1, 52));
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
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(eff.z(-1.0f), eff.z(i3 > 0 ? i3 / cn.p : -2.0f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, !z ? 4 : 0, this.d, context);
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new r66(this, (byte) 1));
        ViewGroup viewGroup2 = this.H;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (z) {
            i = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, eff.t(-1, -2, 48, i2, i, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        ac acVar = new ac(this.e, (byte) 22);
        acVar.setTextSize(1, i);
        f8c.X(acVar, d7c.d5, this.d);
        acVar.setPadding(cn.M(13.0f), cn.M(8.0f), cn.M(13.0f), cn.M(8.0f));
        acVar.setText(s24.m(charSequence, acVar.getPaint().getFontMetricsInt(), false, null, 0));
        acVar.setTag(R.id.fit_width_tag, 1);
        acVar.setTypeface(null);
        v28.i(acVar);
        if (i2 > 0) {
            acVar.setMaxWidth(i2);
        }
        r(acVar, eff.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.fit_width_tag, 1);
        r(view, eff.o(-1, -2));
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
        if (childAt instanceof c8) {
            bo textView = ((c8) childAt).getTextView();
            textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + ss5.a(textView.getText(), textView.getPaint()));
        }
    }

    public final void v() {
        e4b e4bVar;
        if (this.J0) {
            this.J0 = false;
            return;
        }
        if (this.I0 && (e4bVar = this.G0) != null) {
            e4bVar.a(true);
            return;
        }
        w66 w66Var = this.m;
        if (w66Var != null) {
            w66Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        z66 z66Var = this.E;
        if (z66Var == null) {
            return;
        }
        this.E = null;
        z66Var.a = this.B && this.S;
        ValueAnimator valueAnimator = this.F0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(z66Var.y, 0.0f);
        this.F0 = ofFloat;
        ofFloat.addUpdateListener(new lh4((Object) z66Var, (byte) 27));
        this.F0.addListener(new k8(this, z66Var, viewGroup, (byte) 8));
        if (z66Var.a) {
            this.F0.setDuration(220L);
            this.F0.setInterpolator(k93.g);
        } else {
            boolean z = this.S;
            if (z && this.y) {
                this.F0.setDuration(250L);
                this.F0.setInterpolator(k93.g);
            } else {
                ValueAnimator valueAnimator2 = this.F0;
                if (z) {
                    valueAnimator2.setDuration(380L);
                    this.F0.setInterpolator(k93.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.F0.start();
    }

    public final void y(float f) {
        w66 w66Var;
        View contentView;
        if (!this.y || !this.S || (w66Var = this.m) == null || (contentView = w66Var.getContentView()) == null) {
            return;
        }
        float j = yw2.j(f, 0.35f, 0.45f, 1.0f, 0.0f);
        contentView.setPivotX(0.0f);
        contentView.setPivotY(this.A ? contentView.getHeight() : 0.0f);
        contentView.setAlpha(j);
        float V1 = cn.V1(0.94f, 1.0f, j);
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

    public d76(ViewGroup viewGroup, z6c z6cVar, View view, boolean z, boolean z2, boolean z3) {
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
        this.d = z6cVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) cn.B(d7c.u0(d7c.X5, z6cVar))) > 0.705d ? (short) 102 : (short) 51;
        this.L = z;
        this.M = z2;
        this.N = z3;
        E();
    }

    public d76(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, z6c z6cVar) {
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
        this.d = z6cVar;
    }
}

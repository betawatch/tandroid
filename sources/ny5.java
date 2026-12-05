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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ny5 {
    public boolean A;
    public Integer A0;
    public int B;
    public Integer B0;
    public float C;
    public Integer C0;
    public jy5 D;
    public Integer D0;
    public et1 E;
    public ValueAnimator E0;
    public final Rect F;
    public boolean F0;
    public ViewGroup G;
    public b7 G0;
    public final LinearLayout H;
    public View H0;
    public int I;
    public final int[] I0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int Q;
    public boolean R;
    public byte S;
    public int T;
    public int U;
    public int V;
    public int W;
    public ArrayList X;
    public ArrayList Y;
    public boolean Z;
    public final ViewGroup a;
    public float a0;
    public ViewGroup b;
    public boolean b0;
    public final e c;
    public float c0;
    public final hvb d;
    public float d0;
    public final Context e;
    public float e0;
    public final View f;
    public boolean f0;
    public Drawable g;
    public boolean g0;
    public int h;
    public boolean h0;
    public byte i;
    public int i0;
    public boolean j;
    public short j0;
    public int k;
    public boolean k0;
    public int l;
    public boolean l0;
    public gy5 m;
    public boolean m0;
    public g35 n;
    public boolean n0;
    public final float[] o;
    public int o0;
    public Runnable p;
    public boolean p0;
    public float q;
    public boolean q0;
    public float r;
    public float r0;
    public short s;
    public float s0;
    public boolean t;
    public boolean t0;
    public boolean u;
    public hm0 u0;
    public boolean v;
    public boolean v0;
    public boolean w;
    public View w0;
    public boolean x;
    public kd x0;
    public boolean y;
    public ql1 y0;
    public boolean z;
    public final int[] z0;

    public ny5(e eVar, View view, boolean z, boolean z2) {
        zo5 parentLayout;
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.C = -1.0f;
        this.F = new Rect();
        this.P = true;
        this.Q = -4;
        this.a0 = 1.0f;
        this.z0 = new int[2];
        this.I0 = new int[2];
        if (eVar.getContext() == null) {
            return;
        }
        if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).J0) || (((eVar instanceof rl3) && ((rl3) eVar).X) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).H) || ((eVar instanceof nia) && ((nia) eVar).O)))) && (parentLayout = eVar.getParentLayout()) != null) {
            e safeLastFragment = parentLayout.getSafeLastFragment();
            if (safeLastFragment instanceof qn6) {
                eVar = safeLastFragment;
            }
        }
        this.c = eVar;
        hvb resourceProvider = eVar.getResourceProvider();
        this.d = resourceProvider;
        this.e = eVar.getContext();
        this.f = view;
        this.s = ((double) pl.B(lvb.v0(lvb.d6, resourceProvider))) > 0.705d ? (short) 102 : (short) 51;
        this.K = z;
        this.M = z2;
        this.L = false;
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

    public static ny5 I(ViewGroup viewGroup, hvb hvbVar, View view) {
        return new ny5(viewGroup, hvbVar, view, false, false, false);
    }

    public static ny5 J(ViewGroup viewGroup, hvb hvbVar, View view, boolean z) {
        return new ny5(viewGroup, hvbVar, view, z, false, false);
    }

    public static ny5 K(e eVar, View view) {
        return new ny5(eVar, view, false, true);
    }

    public static ny5 L(e eVar, View view) {
        return new ny5(eVar, view, true, true);
    }

    public static void X(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof k8) {
                    ((k8) childAt).setColor(i);
                } else if (childAt instanceof ViewGroup) {
                    X((ViewGroup) childAt, i);
                }
            }
        }
    }

    public static void e(ny5 ny5Var, bdb bdbVar, final HashSet hashSet, boolean z, Runnable runnable, final fkc fkcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = ny5Var.e;
        rk3 rk3Var = new rk3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        rk3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        ny5Var.r(rk3Var, j0f.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            b8 b8Var = new b8(2, ny5Var.d, ny5Var.e, false, false);
            b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
            int i = lvb.E8;
            b8Var.c(i, lvb.F8);
            b8Var.h(0.12f, i);
            b8Var.j(ag6.M0(2131744383, null), R.drawable.menu_album_add, null);
            b8Var.setOnClickListener(new bn3(runnable, (byte) 4));
            linearLayout.addView(b8Var, j0f.o(-1, -2));
        }
        ArrayList arrayList2 = bdbVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final gdb gdbVar = (gdb) obj;
            final int i3 = gdbVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            b8 b8Var2 = new b8(2, ny5Var.d, ny5Var.e, false, false);
            b8Var2.setChecked(contains);
            b8Var2.setPadding(pl.M(f3), 0, pl.M(f3), 0);
            int i4 = lvb.E8;
            b8Var2.c(i4, lvb.F8);
            b8Var2.h(f, i4);
            TLRPC.Photo photo = gdbVar.c;
            if (photo == null || (arrayList = photo.sizes) == null) {
                b8Var2.j(gdbVar.b, R.drawable.msg_folders, null);
            } else {
                b8Var2.k(gdbVar.b, lr5.f(ze4.x(gdbVar.c.sizes, pl.M(24.0f), false, ze4.x(arrayList, 50, false, null, false), true), gdbVar.c), "50_50", null, null);
            }
            b8Var2.setOnClickListener(new View.OnClickListener() { // from class: dy5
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
                    fkcVar.a(gdbVar);
                }
            });
            linearLayout.addView(b8Var2, j0f.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void t(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof ky5) {
                arrayList.add(view);
            }
            if (view instanceof ly5) {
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
                if (view.isClickable() && view.isEnabled() && !(view instanceof k8)) {
                    return view;
                }
            }
        }
        return null;
    }

    public final int A() {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
        int i = 0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.G == null) {
            return 0;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.G) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        }
        int i2 = 0;
        while (i < this.G.getChildCount() - 1) {
            View childAt = i == this.G.getChildCount() + (-1) ? this.J : this.G.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                i2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt).getItemsCount() + i2;
            }
            i++;
        }
        return i2;
    }

    public final b8 B() {
        LinearLayout linearLayout = this.H;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() <= 0) {
                return null;
            }
            View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            if (childAt instanceof b8) {
                return (b8) childAt;
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        View childAt2 = this.J.M.getChildAt(r1.getItemsCount() - 1);
        if (childAt2 instanceof b8) {
            return (b8) childAt2;
        }
        return null;
    }

    public final View C() {
        LinearLayout linearLayout = this.H;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        return this.J.M.getChildAt(r1.getItemsCount() - 1);
    }

    public final void E() {
        fy5 fy5Var = new fy5(this, this.e, this.d, (this.K ? 1 : 0) | (this.L ? 2 : 0) | (this.M ? 0 : 4));
        this.J = fy5Var;
        fy5Var.setDispatchKeyEventListener(new ay5(this, (byte) 0));
        this.G = this.J;
    }

    public final void F() {
        Q();
        View view = this.f;
        if (view == null) {
            return;
        }
        this.w0 = view;
        view.getLocationOnScreen(this.z0);
        this.x0 = new kd(this, (byte) 2);
        this.w0.getViewTreeObserver().addOnScrollChangedListener(this.x0);
        ql1 ql1Var = new ql1(this, (byte) 5);
        this.y0 = ql1Var;
        this.w0.addOnLayoutChangeListener(ql1Var);
    }

    public final boolean G() {
        gy5 gy5Var = this.m;
        return gy5Var != null && gy5Var.isShowing();
    }

    public final void H() {
        if (this.e == null || this.J.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.J.M.getChildAt(r1.getItemsCount() - 1);
        if (childAt instanceof b8) {
            ((b8) childAt).setMultiline(false);
        }
    }

    public final ny5 M() {
        ny5 ny5Var = new ny5(this.J, this.d);
        ny5Var.I = this.J.b(ny5Var.H);
        return ny5Var;
    }

    public final void N(ny5 ny5Var) {
        this.F0 = true;
        this.J.getSwipeBack().e(ny5Var.I);
    }

    public final void O() {
        if (this.e == null || this.J.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.J.M.getChildAt(r3.getItemsCount() - 1);
        if (childAt instanceof b8) {
            b8 b8Var = (b8) childAt;
            b8Var.setRightIcon(R.drawable.msg_text_check);
            b8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            b8Var.getRightIcon().setScaleX(0.85f);
            b8Var.getRightIcon().setScaleY(0.85f);
        }
    }

    public final void P(Runnable runnable) {
        if (runnable == null || this.e == null || this.J.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.J.M.getChildAt(r0.getItemsCount() - 1);
        if (childAt instanceof b8) {
            b8 b8Var = (b8) childAt;
            b8Var.setRightIcon(R.drawable.msg_mini_lock3);
            b8Var.getRightIcon().setAlpha(0.4f);
            b8Var.setOnClickListener(new by5(this, runnable, (byte) 2));
        }
    }

    public final void Q() {
        View view = this.w0;
        if (view != null) {
            if (this.x0 != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this.x0);
                }
            }
            ql1 ql1Var = this.y0;
            if (ql1Var != null) {
                this.w0.removeOnLayoutChangeListener(ql1Var);
            }
        }
        this.x0 = null;
        this.y0 = null;
        this.w0 = null;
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
        gy5 gy5Var = this.m;
        if (gy5Var == null || !gy5Var.isShowing() || (view = this.f) == 0 || (viewGroup = this.b) == null || this.G == null || this.J == null) {
            return;
        }
        float[] fArr = this.o;
        D(view, viewGroup, fArr);
        float f2 = fArr[1];
        float f3 = fArr[0];
        if (this.t0) {
            viewGroup.getLocationOnScreen(new int[2]);
            f3 += r7[0];
            f2 += r7[1];
        }
        RectF rectF = new RectF();
        if (view instanceof my5) {
            ((my5) view).e(rectF);
        } else {
            int i2 = this.T;
            if (i2 == 0 || (i = this.U) == 0) {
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
        this.G.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.J.getPadding();
        rectF2.set(padding.left, padding.top, this.G.getMeasuredWidth() - padding.right, this.G.getMeasuredHeight() - padding.bottom);
        if (pl.Q1()) {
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
                f = this.G.getMeasuredWidth() / 2.0f;
            } else if (rectF2.width() + f4 > viewGroup.getWidth()) {
                width = rectF.width() + viewGroup.getX() + f4;
                f = rectF2.right;
            } else {
                x = (int) ((viewGroup.getX() + f4) - rectF2.left);
            }
            x = (int) (width - f);
        }
        float height = this.p0 ? 0.0f : rectF.height();
        if (this.n0) {
            y = (int) (viewGroup.getY() + (Math.min(f5 + height, pl.q.y) - this.G.getMeasuredHeight()));
        } else {
            if (this.k0 || f5 + height + this.G.getMeasuredHeight() + pl.M(16.0f) > pl.q.y - pl.n) {
                f5 = (f5 - height) - this.G.getMeasuredHeight();
                if (this.l0 && Math.max(0.0f, f5 + height) + this.G.getMeasuredHeight() > fArr[1] + rectF.top && rectF.height() == view.getHeight()) {
                    f5 = (((viewGroup.getHeight() - this.G.getMeasuredHeight()) / 2.0f) - height) - viewGroup.getY();
                }
            }
            y = (int) (viewGroup.getY() + f5 + height);
        }
        float f6 = x + this.q;
        this.r0 = f6;
        float f7 = y + this.r;
        this.s0 = f7;
        this.m.update((int) f6, (int) f7, -1, -1);
    }

    public final void S(int i) {
        int i2 = 0;
        while (i2 < this.G.getChildCount()) {
            View childAt = i2 == this.G.getChildCount() + (-1) ? this.J : this.G.getChildAt(i2);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackgroundColor(i);
            }
            i2++;
        }
    }

    public final void T(jm0 jm0Var, mm0 mm0Var, boolean z) {
        ViewGroup viewGroup = this.G;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            hm0 c = jm0Var.c(viewGroup, null, z);
            c.q(mm0Var);
            c.r(pl.M(8.0f));
            c.S.e = true;
            c.s(pl.M(12.0f));
            viewGroup.setBackground(c);
        }
    }

    public final void U(rm0 rm0Var, float f, float f2) {
        Drawable e = a10.e(this.e, R.drawable.popup_fixed_alert4);
        ViewGroup viewGroup = this.G;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new um0(new vm0(rm0Var, viewGroup, 5, false), this.G.getX() + this.r0 + f, this.G.getY() + this.s0 + f2, e, pl.M(12.0f)));
            return;
        }
        for (int i = 0; i < this.G.getChildCount(); i++) {
            View childAt = this.G.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new um0(new vm0(rm0Var, childAt, 5, false), this.G.getX() + this.r0 + f + childAt.getX(), this.G.getY() + this.s0 + f2 + childAt.getY(), e, pl.M(12.0f)));
            }
        }
    }

    public final void V(int i, int i2) {
        this.B0 = Integer.valueOf(i);
        this.C0 = Integer.valueOf(i2);
        int i3 = 0;
        while (i3 < this.G.getChildCount()) {
            View childAt = i3 == this.G.getChildCount() + (-1) ? this.J : this.G.getChildAt(i3);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                for (int i4 = 0; i4 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i4++) {
                    View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i4);
                    if (childAt2 instanceof b8) {
                        ((b8) childAt2).d(i, i2);
                    }
                }
            } else if (childAt instanceof b8) {
                ((b8) childAt).d(i, i2);
            }
            i3++;
        }
    }

    public final void W(int i) {
        this.A0 = Integer.valueOf(i);
        if (this.G != null) {
            int i2 = 0;
            while (i2 < this.G.getChildCount()) {
                View childAt = i2 == this.G.getChildCount() + (-1) ? this.J : this.G.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i3 = 0; i3 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i3++) {
                        View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i3);
                        if (childAt2 instanceof k8) {
                            ((k8) childAt2).setColor(i);
                        }
                    }
                } else if (childAt instanceof k8) {
                    ((k8) childAt).setColor(i);
                }
                i2++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(int i) {
        this.i = i;
        if (i == 5 && this.K) {
            ViewGroup viewGroup = this.G;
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
        b8 b8Var = new b8(0, this.d, this.e, false, false);
        b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        if (i == 0 && drawable == null) {
            b8Var.setText(charSequence);
        } else {
            b8Var.j(charSequence, i, drawable);
        }
        if (!TextUtils.isEmpty(str)) {
            b8Var.setSubtext(str);
        }
        Integer num2 = this.B0;
        hvb hvbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.C0 == null) {
                b8Var.c(i3, i2);
                num = this.D0;
                if (num == null) {
                    b8Var.setSelectorColor(num.intValue());
                } else {
                    b8Var.h(0.12f, i3);
                }
                b8Var.setOnClickListener(new by5(this, runnable, (byte) 4));
                i4 = this.i0;
                if (i4 > 0) {
                    r(b8Var, j0f.o(-1, -2));
                    return;
                } else {
                    b8Var.setMinimumWidth(pl.M(i4));
                    r(b8Var, j0f.o(this.i0, -2));
                    return;
                }
            }
            intValue = lvb.v0(i3, hvbVar);
        }
        Integer num3 = this.C0;
        b8Var.d(intValue, num3 != null ? num3.intValue() : lvb.v0(i2, hvbVar));
        num = this.D0;
        if (num == null) {
        }
        b8Var.setOnClickListener(new by5(this, runnable, (byte) 4));
        i4 = this.i0;
        if (i4 > 0) {
        }
    }

    public final void a0(float f) {
        gy5 gy5Var = this.m;
        if (gy5Var != null) {
            gy5Var.update((int) this.r0, (int) (this.s0 + f), -1, -1);
            hm0 hm0Var = this.u0;
            if (hm0Var != null) {
                hm0Var.i(this.r0, this.s0 + f);
                this.u0.invalidateSelf();
            }
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = lvb.p7;
            i3 = i2;
        } else {
            i2 = lvb.F8;
            i3 = lvb.E8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0() {
        if (this.G != null) {
            int i = this.B;
            int round = i > 0 ? Math.round(i / pl.p) : 12;
            int i2 = 0;
            while (i2 < this.G.getChildCount()) {
                View childAt = i2 == this.G.getChildCount() - 1 ? this.J : this.G.getChildAt(i2);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    zvb zvbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = zvbVar.getChildAt(0);
                        View childAt3 = zvbVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z = childAt2 instanceof b8;
                        hvb hvbVar = this.d;
                        if (z) {
                            ((b8) childAt2).m(round, true, childAt2 == childAt3);
                        } else if ((childAt2 instanceof fa7) || (childAt2 instanceof FrameLayout)) {
                            int i3 = lvb.I5;
                            jwb.R(childAt2, lvb.Y(lvb.v0(i3, hvbVar), round, childAt2 == childAt3 ? round : 0), null, jwb.M(i3), hvbVar);
                        } else if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                            int i4 = lvb.I5;
                            fg0 Y = lvb.Y(lvb.v0(i4, hvbVar), round, childAt2 == childAt3 ? round : 0);
                            fwb M = jwb.M(i4);
                            childAt2.setBackground(Y);
                            jwb.j(childAt2, Y, null, M, hvbVar);
                        }
                        if (childAt3 instanceof b8) {
                            ((b8) childAt3).m(round, childAt3 == childAt2, true);
                        } else if ((childAt3 instanceof fa7) || (childAt3 instanceof FrameLayout)) {
                            int i5 = lvb.I5;
                            jwb.R(childAt3, lvb.Y(lvb.v0(i5, hvbVar), childAt2 == childAt3 ? round : 0, round), null, jwb.M(i5), hvbVar);
                        } else if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                            int i6 = lvb.I5;
                            fg0 Y2 = lvb.Y(lvb.v0(i6, hvbVar), childAt2 == childAt3 ? round : 0, round);
                            fwb M2 = jwb.M(i6);
                            childAt3.setBackground(Y2);
                            jwb.j(childAt3, Y2, null, M2, hvbVar);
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
    public final void c(b8 b8Var) {
        int intValue;
        Integer num;
        int i;
        pl.D2(b8Var);
        b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        Integer num2 = this.B0;
        hvb hvbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.C0 == null) {
                b8Var.c(lvb.E8, lvb.F8);
                num = this.D0;
                if (num == null) {
                    b8Var.setSelectorColor(num.intValue());
                } else {
                    b8Var.h(0.12f, lvb.E8);
                }
                i = this.i0;
                if (i > 0) {
                    r(b8Var, j0f.o(-1, -2));
                    return;
                } else {
                    b8Var.setMinimumWidth(pl.M(i));
                    r(b8Var, j0f.o(this.i0, -2));
                    return;
                }
            }
            intValue = lvb.v0(lvb.E8, hvbVar);
        }
        Integer num3 = this.C0;
        b8Var.d(intValue, num3 != null ? num3.intValue() : lvb.v0(lvb.F8, hvbVar));
        num = this.D0;
        if (num == null) {
        }
        i = this.i0;
        if (i > 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0454 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x071e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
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
        hm0 c;
        int i3;
        float f5;
        ViewGroup viewGroup;
        float f6;
        jy5 jy5Var;
        boolean z3;
        float measuredHeight;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        float x;
        float width2;
        float f7;
        jy5 jy5Var2;
        if (this.m != null || this.H != null || A() <= 0) {
            return;
        }
        b0();
        if (this.j0 > 0) {
            int i4 = 0;
            while (i4 < this.G.getChildCount() - 1) {
                View childAt = i4 == this.G.getChildCount() - 1 ? this.J : this.G.getChildAt(i4);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i5 = 0; i5 < actionBarPopupWindow$ActionBarPopupWindowLayout3.getItemsCount(); i5++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.M.getChildAt(i5).getLayoutParams().width = pl.M(this.j0);
                    }
                }
                i4++;
            }
        } else if (this.i0 > 0) {
            int i6 = 0;
            while (i6 < this.G.getChildCount() - 1) {
                View childAt2 = i6 == this.G.getChildCount() - 1 ? this.J : this.G.getChildAt(i6);
                if (childAt2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt2;
                    for (int i7 = 0; i7 < actionBarPopupWindow$ActionBarPopupWindowLayout4.getItemsCount(); i7++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout4.M.getChildAt(i7).setMinimumWidth(pl.M(this.i0));
                    }
                }
                i6++;
            }
        }
        if ((this.u || this.v) && this.n == null) {
            this.n = new g35();
        }
        ViewGroup viewGroup2 = this.a;
        e eVar = this.c;
        ViewGroup overlayContainerView = viewGroup2 == null ? eVar.getParentLayout().getOverlayContainerView() : viewGroup2;
        this.b = overlayContainerView;
        Context context = this.e;
        if (context == null || overlayContainerView == null) {
            return;
        }
        Point point = pl.q;
        float f8 = point.y / 2.0f;
        float[] fArr = this.o;
        ?? r12 = this.f;
        if (r12 != 0) {
            D(r12, overlayContainerView, fArr);
            f8 = fArr[1];
            f2 = fArr[0];
            if (this.t0) {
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
        if (r12 instanceof my5) {
            ((my5) r12).e(rectF);
            r17 = 0;
        } else {
            int i8 = this.T;
            char c2 = 0;
            if (i8 == 0 || (i = this.U) == 0) {
                rectF.set(0.0f, 0.0f, r12.getMeasuredWidth(), r12.getMeasuredHeight());
                r17 = c2;
            } else {
                rectF.set(0.0f, 0.0f, i8, i);
                r17 = c2;
            }
        }
        float f9 = f2 + rectF.left;
        float f10 = f8 + rectF.top;
        if (this.j) {
            fArr[r17] = 0.0f;
            f9 = 0.0f;
        }
        this.X = null;
        this.Y = null;
        if (eVar != null && eVar.clipsScrimUnderOccluders() && overlayContainerView.getRootView() != null) {
            this.X = new ArrayList();
            this.Y = new ArrayList();
            t(overlayContainerView.getRootView(), this.X, this.Y);
        }
        if (this.s > 0 || this.u || this.v) {
            jy5 jy5Var3 = new jy5(this, context);
            this.D = jy5Var3;
            this.E = new et1(jy5Var3, (byte) 4);
            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(this.E);
            overlayContainerView.addView(this.D, j0f.c(-1.0f, -1));
            this.D.setProgress(0.0f);
            if (this.f0) {
                if (r12 instanceof my5) {
                    ((my5) r12).setScrimHidden(true);
                } else {
                    r12.setVisibility(4);
                }
            }
            ValueAnimator valueAnimator = this.E0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.E0 = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.E0 = ofFloat;
            ofFloat.addUpdateListener(new zb4(this, rectF));
            this.E0.addListener(new sw4(this, rectF));
            boolean z4 = this.R;
            ValueAnimator valueAnimator2 = this.E0;
            f3 = f9;
            if (z4) {
                valueAnimator2.setDuration(380L);
                this.E0.setInterpolator(j63.h);
            } else {
                valueAnimator2.setDuration(150L);
            }
            this.E0.start();
        } else {
            f3 = f9;
        }
        if (!this.R || (jy5Var2 = this.D) == null || this.T == 0) {
            f4 = f3;
        } else {
            jy5Var2.w = (overlayContainerView.getWidth() - this.T) / f;
            if (this.S == 3) {
                this.D.w = pl.M(36.0f);
            }
            f4 = (-fArr[r17]) + this.D.w + f3;
        }
        this.G.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.J.getPadding();
        rectF2.set(padding.left, padding.top, this.G.getMeasuredWidth() - padding.right, this.G.getMeasuredHeight() - padding.bottom);
        gy5 gy5Var = new gy5(this, this.G, overlayContainerView);
        this.m = gy5Var;
        gy5Var.setOnDismissListener(new oq(this, overlayContainerView, (byte) 1));
        this.m.setOutsideTouchable(true);
        this.m.setFocusable(!this.g0);
        boolean z5 = r17;
        this.m.setBackgroundDrawable(new ColorDrawable(z5 ? 1 : 0));
        this.m.setAnimationStyle(R.style.PopupContextAnimation);
        if (this.x && this.R) {
            this.m.setAnimationStyle(z5 ? 1 : 0);
            this.m.b = z5;
        }
        if (this.q0) {
            this.m.setInputMethodMode(2);
            this.m.setSoftInputMode(z5 ? 1 : 0);
        } else if (this.g0) {
            this.m.setInputMethodMode(1);
            this.m.setSoftInputMode(32);
        } else {
            boolean z6 = this.h0;
            gy5 gy5Var2 = this.m;
            if (z6) {
                gy5Var2.setInputMethodMode(1);
                this.m.setSoftInputMode(32);
            } else {
                gy5Var2.setInputMethodMode(2);
                this.m.setSoftInputMode(0);
            }
        }
        if (pl.Q1()) {
            f10 += overlayContainerView.getPaddingTop();
            f4 -= overlayContainerView.getPaddingLeft();
        }
        if (r12 != 0) {
            byte b = this.i;
            if (b == 3) {
                x = overlayContainerView.getX() + f4;
            } else {
                if (b == 5) {
                    width2 = rectF.width() + overlayContainerView.getX() + f4;
                    f7 = rectF2.right;
                } else if (b == 1) {
                    width = (int) (((rectF.width() / f) + (overlayContainerView.getX() + f4)) - (this.G.getMeasuredWidth() / f));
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
            width = (overlayContainerView.getWidth() - this.G.getMeasuredWidth()) / 2;
        }
        if (this.q0) {
            i2 = 0;
        } else {
            Rect rect = new Rect();
            View rootView = overlayContainerView.getRootView();
            overlayContainerView.getWindowVisibleDisplayFrame(rect);
            i2 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? pl.m : 0)) - pl.q1(rootView)) - (rect.bottom - rect.top));
        }
        int i9 = (point.y - pl.n) - i2;
        float height2 = this.p0 ? 0.0f : rectF.height();
        if (this.n0) {
            float f11 = f10 + height2;
            height = this.R ? (int) f11 : (int) (overlayContainerView.getY() + (Math.min(f11, i9) - this.G.getMeasuredHeight()));
        } else if (r12 != 0) {
            if (this.k0 || (!this.m0 && f10 + height2 + this.G.getMeasuredHeight() + pl.M(16.0f) > i9)) {
                f10 = (f10 - height2) - this.G.getMeasuredHeight();
                if (!this.l0 || Math.max(0.0f, f10 + height2) + this.G.getMeasuredHeight() <= fArr[1] + rectF.top || rectF.height() != r12.getHeight()) {
                    z = true;
                    height = (int) (overlayContainerView.getY() + f10 + height2);
                    z2 = this.K;
                    if (z2 && z && !this.N && (actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.J) != null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
                    }
                    if (this.R && (jy5Var = this.D) != null) {
                        float f12 = rectF.bottom;
                        float f13 = this.a0;
                        float f14 = f12 * f13;
                        this.d0 = 0.0f;
                        this.c0 = 0.0f;
                        float f15 = ((f13 + 1.0f) * rectF.right) / f;
                        jy5Var.x = ((((overlayContainerView.getHeight() - this.V) - this.W) - (this.G.getMeasuredHeight() + f14)) / f) + this.V;
                        this.z = false;
                        if (this.y) {
                            float measuredHeight2 = this.G.getMeasuredHeight();
                            float f16 = this.V;
                            float height3 = overlayContainerView.getHeight() - this.W;
                            float f17 = fArr[1];
                            float f18 = f17 + f14;
                            if (f17 >= f16 && f18 <= height3) {
                                if (f18 + measuredHeight2 <= height3) {
                                    this.D.x = f17;
                                } else if (f17 - measuredHeight2 >= f16) {
                                    this.D.x = f17;
                                    this.z = true;
                                }
                            }
                            float f19 = height3 - (measuredHeight2 + f14);
                            if (f19 >= f16) {
                                this.D.x = Math.max(f16, Math.min(f19, f17));
                            }
                        }
                        if (this.b0) {
                            float measuredHeight3 = this.G.getMeasuredHeight();
                            float f20 = this.V;
                            float height4 = overlayContainerView.getHeight() - this.W;
                            this.z = false;
                            float f21 = f14 + measuredHeight3;
                            float f22 = height4 - f20;
                            jy5 jy5Var4 = this.D;
                            if (f21 > f22) {
                                jy5Var4.x = f20;
                                float f23 = height4 - measuredHeight3;
                                this.e0 = f23;
                                this.c0 = (f20 + f14) - f23;
                            } else {
                                jy5Var4.x = Math.max(f20, Math.min((height4 - measuredHeight3) - f14, fArr[1]));
                                this.e0 = this.D.x + f14;
                            }
                        }
                        z3 = this.z;
                        if (z3 && z2 && !this.N && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.J) != null) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                        }
                        if (this.b0) {
                            jy5 jy5Var5 = this.D;
                            measuredHeight = z3 ? jy5Var5.x - this.G.getMeasuredHeight() : f14 + jy5Var5.x;
                        } else {
                            measuredHeight = this.e0;
                        }
                        int i10 = (int) measuredHeight;
                        int measuredWidth = (int) (((this.D.w + f15) - this.G.getMeasuredWidth()) + pl.M(4.0f));
                        if (this.S == 3) {
                            measuredWidth = (int) (this.D.w - pl.M(8.0f));
                        }
                        height = i10;
                        width = measuredWidth;
                    }
                    if (!this.w) {
                        if (eVar != null && eVar.getFragmentView() != null) {
                            eVar.getFragmentView().getRootView().dispatchTouchEvent(pl.S());
                        } else if (viewGroup2 != null) {
                            overlayContainerView.dispatchTouchEvent(pl.S());
                        }
                    }
                    if (this.v && this.n != null) {
                        int i11 = lvb.E8;
                        hvb hvbVar = this.d;
                        W(lvb.p1(0.06f, lvb.v0(i11, hvbVar)));
                        fwb K = jwb.K(0.06f, i11);
                        if (this.G != null) {
                            int i12 = 0;
                            while (i12 < this.G.getChildCount()) {
                                View childAt3 = i12 == this.G.getChildCount() + (-1) ? this.J : this.G.getChildAt(i12);
                                if (childAt3 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt3;
                                    for (int i13 = 0; i13 < actionBarPopupWindow$ActionBarPopupWindowLayout5.getItemsCount(); i13++) {
                                        View childAt4 = actionBarPopupWindow$ActionBarPopupWindowLayout5.M.getChildAt(i13);
                                        if (childAt4 instanceof k8) {
                                            jwb.i(childAt4, K, hvbVar);
                                        }
                                    }
                                } else if (childAt3 instanceof k8) {
                                    jwb.i(childAt3, K, hvbVar);
                                }
                                i12++;
                            }
                        }
                        g35 g35Var = this.n;
                        c = new jm0(g35Var, g35Var, g35Var).c(this.G, null, true);
                        c.q(x1e.k(hvbVar));
                        c.r(pl.M(8.0f));
                        c.S.e = true;
                        i3 = this.B;
                        float f24 = 12.0f;
                        if (i3 <= 0) {
                            i3 = pl.M(12.0f);
                        }
                        c.s(i3);
                        f5 = this.C;
                        if (f5 >= 0.0f) {
                            c.X = f5;
                        }
                        this.u0 = c;
                        float f25 = width;
                        float f26 = height;
                        c.i(this.q + f25, this.r + f26);
                        viewGroup = this.G;
                        if (viewGroup == this.J && (viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getChildCount() > 1) {
                            final float f27 = f25 + this.q;
                            final float f28 = f26 + this.r;
                            int i14 = 0;
                            while (i14 < this.G.getChildCount()) {
                                View childAt5 = this.G.getChildAt(i14);
                                if (childAt5 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    g35 g35Var2 = this.n;
                                    f6 = f24;
                                    final hm0 c3 = new jm0(g35Var2, g35Var2, g35Var2).c(childAt5, null, true);
                                    c3.q(x1e.k(hvbVar));
                                    c3.r(pl.M(8.0f));
                                    c3.S.e = true;
                                    int i15 = this.B;
                                    if (i15 <= 0) {
                                        i15 = pl.M(f6);
                                    }
                                    c3.s(i15);
                                    float f29 = this.C;
                                    if (f29 >= 0.0f) {
                                        c3.X = f29;
                                    }
                                    c3.i(childAt5.getLeft() + f27, childAt5.getTop() + f28);
                                    childAt5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: ey5
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23) {
                                            hm0.this.i(f27 + i16, f28 + i17);
                                        }
                                    });
                                    childAt5.setBackground(c3);
                                } else {
                                    f6 = f24;
                                }
                                i14++;
                                f24 = f6;
                            }
                        } else {
                            this.G.setBackground(c);
                        }
                    }
                    gy5 gy5Var3 = this.m;
                    gy5Var3.g = this.O;
                    float f30 = width + this.q;
                    this.r0 = f30;
                    float f31 = height + this.r;
                    this.s0 = f31;
                    gy5Var3.showAtLocation(overlayContainerView, 0, (int) f30, (int) f31);
                    ValueAnimator valueAnimator3 = this.E0;
                    y(valueAnimator3 != null ? ((Float) valueAnimator3.getAnimatedValue()).floatValue() : 1.0f);
                    if (this.x && this.R) {
                        gy5 gy5Var4 = this.m;
                        gy5Var4.b = true;
                        gy5Var4.c = (short) 120;
                    }
                    if (this.w && r12 != 0) {
                        if (r12.getParent() != null) {
                            r12.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        b7 b7Var = new b7(new WeakReference(this), (byte) 7);
                        this.G0 = b7Var;
                        r12.setOnTouchListener(b7Var);
                    }
                    if (this.R && this.c0 > 0.0f && this.D != null) {
                        View.OnTouchListener onTouchListener = this.m.k;
                        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                        OverScroller overScroller = new OverScroller(context);
                        Runnable[] runnableArr = new Runnable[1];
                        runnableArr[0] = new yw5(this, overScroller, runnableArr, (byte) 3);
                        this.m.setTouchInterceptor(new hy5(this, overScroller, scaledTouchSlop, runnableArr, onTouchListener));
                    }
                    if (this.v0) {
                        F();
                        return;
                    }
                    return;
                }
                f10 = (((overlayContainerView.getHeight() - this.G.getMeasuredHeight()) / f) - height2) - overlayContainerView.getY();
            }
            z = false;
            height = (int) (overlayContainerView.getY() + f10 + height2);
            z2 = this.K;
            if (z2) {
                actionBarPopupWindow$ActionBarPopupWindowLayout2.d = true;
            }
            if (this.R) {
                float f122 = rectF.bottom;
                float f132 = this.a0;
                float f142 = f122 * f132;
                this.d0 = 0.0f;
                this.c0 = 0.0f;
                float f152 = ((f132 + 1.0f) * rectF.right) / f;
                jy5Var.x = ((((overlayContainerView.getHeight() - this.V) - this.W) - (this.G.getMeasuredHeight() + f142)) / f) + this.V;
                this.z = false;
                if (this.y) {
                }
                if (this.b0) {
                }
                z3 = this.z;
                if (z3) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                }
                if (this.b0) {
                }
                int i102 = (int) measuredHeight;
                int measuredWidth2 = (int) (((this.D.w + f152) - this.G.getMeasuredWidth()) + pl.M(4.0f));
                if (this.S == 3) {
                }
                height = i102;
                width = measuredWidth2;
            }
            if (!this.w) {
            }
            if (this.v) {
                int i112 = lvb.E8;
                hvb hvbVar2 = this.d;
                W(lvb.p1(0.06f, lvb.v0(i112, hvbVar2)));
                fwb K2 = jwb.K(0.06f, i112);
                if (this.G != null) {
                }
                g35 g35Var3 = this.n;
                c = new jm0(g35Var3, g35Var3, g35Var3).c(this.G, null, true);
                c.q(x1e.k(hvbVar2));
                c.r(pl.M(8.0f));
                c.S.e = true;
                i3 = this.B;
                float f242 = 12.0f;
                if (i3 <= 0) {
                }
                c.s(i3);
                f5 = this.C;
                if (f5 >= 0.0f) {
                }
                this.u0 = c;
                float f252 = width;
                float f262 = height;
                c.i(this.q + f252, this.r + f262);
                viewGroup = this.G;
                if (viewGroup == this.J) {
                }
                this.G.setBackground(c);
            }
            gy5 gy5Var32 = this.m;
            gy5Var32.g = this.O;
            float f302 = width + this.q;
            this.r0 = f302;
            float f312 = height + this.r;
            this.s0 = f312;
            gy5Var32.showAtLocation(overlayContainerView, 0, (int) f302, (int) f312);
            ValueAnimator valueAnimator32 = this.E0;
            y(valueAnimator32 != null ? ((Float) valueAnimator32.getAnimatedValue()).floatValue() : 1.0f);
            if (this.x) {
                gy5 gy5Var42 = this.m;
                gy5Var42.b = true;
                gy5Var42.c = (short) 120;
            }
            if (this.w) {
                if (r12.getParent() != null) {
                }
                b7 b7Var2 = new b7(new WeakReference(this), (byte) 7);
                this.G0 = b7Var2;
                r12.setOnTouchListener(b7Var2);
            }
            if (this.R) {
                View.OnTouchListener onTouchListener2 = this.m.k;
                int scaledTouchSlop2 = ViewConfiguration.get(context).getScaledTouchSlop();
                OverScroller overScroller2 = new OverScroller(context);
                Runnable[] runnableArr2 = new Runnable[1];
                runnableArr2[0] = new yw5(this, overScroller2, runnableArr2, (byte) 3);
                this.m.setTouchInterceptor(new hy5(this, overScroller2, scaledTouchSlop2, runnableArr2, onTouchListener2));
            }
            if (this.v0) {
            }
        } else {
            height = (overlayContainerView.getHeight() - this.G.getMeasuredHeight()) / 2;
        }
        z = false;
        z2 = this.K;
        if (z2) {
        }
        if (this.R) {
        }
        if (!this.w) {
        }
        if (this.v) {
        }
        gy5 gy5Var322 = this.m;
        gy5Var322.g = this.O;
        float f3022 = width + this.q;
        this.r0 = f3022;
        float f3122 = height + this.r;
        this.s0 = f3122;
        gy5Var322.showAtLocation(overlayContainerView, 0, (int) f3022, (int) f3122);
        ValueAnimator valueAnimator322 = this.E0;
        y(valueAnimator322 != null ? ((Float) valueAnimator322.getAnimatedValue()).floatValue() : 1.0f);
        if (this.x) {
        }
        if (this.w) {
        }
        if (this.R) {
        }
        if (this.v0) {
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
        int i3 = lvb.E8;
        int i4 = lvb.F8;
        TLRPC.User f = nic.h(i).f();
        b8 b8Var = new b8(0, this.d, this.e, false, false);
        byte b = 0;
        b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        b8Var.setText(bjc.r(f));
        b8Var.setClipToPadding(false);
        b8Var.a.setPadding((b8Var.d && b8Var.e == null) ? 0 : pl.M(43.0f), 0, (b8Var.d || b8Var.e != null) ? pl.M(43.0f) : 0, 0);
        bf0 bf0Var = new bf0(context);
        bf0Var.getImageReceiver().d = i;
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.q(f);
        bf0Var.setRoundRadius(pl.M(34.0f));
        bf0Var.g(f, pc0Var);
        bf0Var.setScaleX(z ? 0.84f : 1.0f);
        bf0Var.setScaleY(z ? 0.84f : 1.0f);
        b8Var.addView(bf0Var, j0f.d(34, 34.0f, (ag6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        hvb hvbVar = this.d;
        if (z) {
            View view = new View(context);
            int M = pl.M(34.0f);
            int i5 = lvb.Fi;
            bvb bvbVar = new bvb(pl.M(2.0f), lvb.v0(i5, hvbVar), M);
            view.setBackground(bvbVar);
            jwb.x(view, bvbVar, i5, hvbVar, PorterDuff.Mode.SRC_IN);
            b8Var.addView(view, j0f.b(36.0f, 36.0f, (ag6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.B0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.C0 == null) {
                b8Var.c(i3, i4);
                num = this.D0;
                if (num == null) {
                    b8Var.setSelectorColor(num.intValue());
                } else {
                    b8Var.h(0.12f, i3);
                }
                b8Var.setOnClickListener(new by5(this, runnable, b));
                i2 = this.i0;
                if (i2 > 0) {
                    r(b8Var, j0f.o(-1, -2));
                    return;
                } else {
                    b8Var.setMinimumWidth(pl.M(i2));
                    r(b8Var, j0f.o(this.i0, -2));
                    return;
                }
            }
            intValue = lvb.v0(i3, hvbVar);
        }
        Integer num3 = this.C0;
        b8Var.d(intValue, num3 != null ? num3.intValue() : lvb.v0(i4, hvbVar));
        num = this.D0;
        if (num == null) {
        }
        b8Var.setOnClickListener(new by5(this, runnable, b));
        i2 = this.i0;
        if (i2 > 0) {
        }
    }

    public final void d0(float f, float f2) {
        this.q += f;
        this.r += f2;
    }

    public final void e0(int i, int i2) {
        View x = x(this.G, i, i2);
        View view = this.H0;
        if (x != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.H0 = x;
            if (x != null) {
                x.setPressed(true);
            }
        }
        View view2 = this.H0;
        if (view2 != null) {
            view2.getLocationOnScreen(this.I0);
            this.H0.drawableHotspotChanged(i - r1[0], i2 - r1[1]);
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
        int i2 = lvb.E8;
        int i3 = lvb.F8;
        b8 b8Var = new b8(0, this.d, this.e, false, false);
        b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            b8Var.setText(chat.title);
            b8Var.setSubtext(ne2.V(chat) ? ag6.M0(2131751347, null) : ag6.M0(2131754872, null).toLowerCase());
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            b8Var.setText(bjc.r(user));
            if (user.id == nic.h(nic.t0).e()) {
                b8Var.setSubtext(ag6.M0(2131742942, null));
            } else if (bjc.v(user)) {
                b8Var.setSubtext(ag6.M0(2131753141, null));
            }
        }
        b8Var.setClipToPadding(false);
        b8Var.a.setPadding((b8Var.d && b8Var.e == null) ? 0 : pl.M(43.0f), 0, (b8Var.d || b8Var.e != null) ? pl.M(43.0f) : 0, 0);
        bf0 bf0Var = new bf0(context);
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        bf0Var.setRoundRadius(pl.M(34.0f));
        bf0Var.g(tLObject, pc0Var);
        bf0Var.setScaleX(z ? 0.84f : 1.0f);
        bf0Var.setScaleY(z ? 0.84f : 1.0f);
        byte b = 3;
        b8Var.addView(bf0Var, j0f.d(34, 34.0f, (ag6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        hvb hvbVar = this.d;
        if (z) {
            View view = new View(context);
            int M = pl.M(34.0f);
            int i4 = lvb.Fi;
            bvb bvbVar = new bvb(pl.M(2.0f), lvb.v0(i4, hvbVar), M);
            view.setBackground(bvbVar);
            jwb.x(view, bvbVar, i4, hvbVar, PorterDuff.Mode.SRC_IN);
            b8Var.addView(view, j0f.b(36.0f, 36.0f, (ag6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.B0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.C0 == null) {
                b8Var.c(i2, i3);
                num = this.D0;
                if (num == null) {
                    b8Var.setSelectorColor(num.intValue());
                } else {
                    b8Var.h(0.12f, i2);
                }
                b8Var.setOnClickListener(new by5(this, runnable, b));
                i = this.i0;
                if (i > 0) {
                    r(b8Var, j0f.o(-1, -2));
                    return;
                } else {
                    b8Var.setMinimumWidth(pl.M(i));
                    r(b8Var, j0f.o(this.i0, -2));
                    return;
                }
            }
            intValue = lvb.v0(i2, hvbVar);
        }
        Integer num3 = this.C0;
        b8Var.d(intValue, num3 != null ? num3.intValue() : lvb.v0(i3, hvbVar));
        num = this.D0;
        if (num == null) {
        }
        b8Var.setOnClickListener(new by5(this, runnable, b));
        i = this.i0;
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
    public final b8 g() {
        int intValue;
        Integer num;
        int i;
        int i2 = lvb.E8;
        int i3 = lvb.F8;
        b8 b8Var = new b8(1, this.d, this.e, false, false);
        b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        Integer num2 = this.B0;
        hvb hvbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.C0 == null) {
                b8Var.c(i2, i3);
                num = this.D0;
                if (num == null) {
                    b8Var.setSelectorColor(num.intValue());
                } else {
                    b8Var.h(0.12f, i2);
                }
                i = this.i0;
                if (i > 0) {
                    r(b8Var, j0f.o(-1, -2));
                    return b8Var;
                }
                b8Var.setMinimumWidth(pl.M(i));
                r(b8Var, j0f.o(this.i0, -2));
                return b8Var;
            }
            intValue = lvb.v0(i2, hvbVar);
        }
        Integer num3 = this.C0;
        b8Var.d(intValue, num3 != null ? num3.intValue() : lvb.v0(i3, hvbVar));
        num = this.D0;
        if (num == null) {
        }
        i = this.i0;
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
    public final void i(boolean z, int i, ln9 ln9Var, String str, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        if (this.e == null) {
            return;
        }
        int i3 = lvb.E8;
        int i4 = lvb.F8;
        b8 b8Var = new b8((i == 0 && ln9Var == null) ? 1 : 2, this.d, this.e, false, false);
        b8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        if (ln9Var != null) {
            b8Var.j(str, 0, ln9Var);
        } else if (i != 0) {
            b8Var.j(str, i, null);
        } else {
            b8Var.setText(str);
        }
        b8Var.setChecked(z);
        Integer num2 = this.B0;
        hvb hvbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.C0 == null) {
                b8Var.c(i3, i4);
                num = this.D0;
                if (num == null) {
                    b8Var.setSelectorColor(num.intValue());
                } else {
                    b8Var.h(0.12f, i3);
                }
                b8Var.setOnClickListener(new by5(this, runnable, (byte) 5));
                i2 = this.i0;
                if (i2 > 0) {
                    r(b8Var, j0f.o(-1, -2));
                    return;
                } else {
                    b8Var.setMinimumWidth(pl.M(i2));
                    r(b8Var, j0f.o(this.i0, -2));
                    return;
                }
            }
            intValue = lvb.v0(i3, hvbVar);
        }
        Integer num3 = this.C0;
        b8Var.d(intValue, num3 != null ? num3.intValue() : lvb.v0(i4, hvbVar));
        num = this.D0;
        if (num == null) {
        }
        b8Var.setOnClickListener(new by5(this, runnable, (byte) 5));
        i2 = this.i0;
        if (i2 > 0) {
        }
    }

    public final void j(int i, long j, Runnable runnable) {
        TLObject b2 = kh7.s1(i).b2(j);
        n(b2, ag6.M0(b2 instanceof TLRPC.User ? 2131743139 : (b2 instanceof TLRPC.Chat) && ne2.V((TLRPC.Chat) b2) ? 2131743153 : 2131743146, null), runnable);
    }

    public final void k() {
        k8 k8Var = new k8(this.e, this.d);
        k8Var.setTag(R.id.fit_width_tag, 1);
        Integer num = this.A0;
        if (num != null) {
            k8Var.setColor(num.intValue());
        }
        r(k8Var, j0f.o(-1, 8));
    }

    public final void l(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (z) {
            a(i, null, charSequence, null, lvb.F8, lvb.E8, runnable);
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
        int i = lvb.i6;
        hvb hvbVar = this.d;
        fg0 Y = lvb.Y(lvb.v0(i, hvbVar), 0, 12);
        fwb M = jwb.M(i);
        frameLayout.setBackground(Y);
        jwb.j(frameLayout, Y, null, M, hvbVar);
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(17.0f));
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        bf0Var.g(tLObject, pc0Var);
        frameLayout.addView(bf0Var, j0f.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        jwb.X(textView, lvb.j5, hvbVar);
        byte b = 1;
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(bjc.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView l = xq8.l(frameLayout, textView, j0f.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        jwb.X(l, lvb.q5, hvbVar);
        l.setTextSize(1, 13.0f);
        l.setText(pl.G2(str, false, pl.M(1.0f), pl.M(0.66f)));
        frameLayout.addView(l, j0f.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new by5(this, runnable, b));
        r(frameLayout, j0f.o(-1, 52));
    }

    public final void o(boolean z) {
        int i;
        int i2;
        boolean z2 = this.G instanceof LinearLayout;
        Context context = this.e;
        if (!z2) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.G = linearLayout;
            linearLayout.setOrientation(z ? 1 : 0);
            ViewGroup viewGroup = this.G;
            View view = this.J;
            int i3 = this.o0;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(j0f.z(-1.0f), j0f.z(i3 > 0 ? i3 / pl.p : -2.0f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, !z ? 4 : 0, this.d, context);
        this.J = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ay5(this, (byte) 1));
        ViewGroup viewGroup2 = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.J;
        if (z) {
            i = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, j0f.t(-1, -2, 48, i2, i, 0, 0));
    }

    public final void p(int i, int i2, CharSequence charSequence) {
        xb xbVar = new xb(this.e, (byte) 22);
        xbVar.setTextSize(1, i);
        jwb.X(xbVar, lvb.j5, this.d);
        xbVar.setPadding(pl.M(13.0f), pl.M(8.0f), pl.M(13.0f), pl.M(8.0f));
        xbVar.setText(ux3.m(charSequence, xbVar.getPaint().getFontMetricsInt(), false, null, 0));
        xbVar.setTag(R.id.fit_width_tag, 1);
        xbVar.setTypeface(null);
        rt7.i(xbVar);
        if (i2 > 0) {
            xbVar.setMaxWidth(i2);
        }
        r(xbVar, j0f.o(-1, -2));
    }

    public final void q(View view) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.fit_width_tag, 1);
        r(view, j0f.o(-1, -2));
    }

    public final void r(View view, LinearLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = this.H;
        if (linearLayout != null) {
            linearLayout.addView(view, layoutParams);
        } else {
            this.J.a(view, layoutParams);
        }
    }

    public final void s() {
        this.F0 = true;
        this.J.getSwipeBack().b(true);
    }

    public final void u() {
        if (this.e == null || this.J.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.J.M.getChildAt(r2.getItemsCount() - 1);
        if (childAt instanceof b8) {
            om textView = ((b8) childAt).getTextView();
            textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + ok5.a(textView.getText(), textView.getPaint()));
        }
    }

    public final void v() {
        if (this.F0) {
            this.F0 = false;
            return;
        }
        gy5 gy5Var = this.m;
        if (gy5Var != null) {
            gy5Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void w(ViewGroup viewGroup) {
        jy5 jy5Var = this.D;
        if (jy5Var == null) {
            return;
        }
        this.D = null;
        jy5Var.a = this.A && this.R;
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(jy5Var.y, 0.0f);
        this.E0 = ofFloat;
        ofFloat.addUpdateListener(new zb4((Object) jy5Var, (byte) 22));
        this.E0.addListener(new j8(this, jy5Var, viewGroup, (byte) 8));
        if (jy5Var.a) {
            this.E0.setDuration(220L);
            this.E0.setInterpolator(j63.g);
        } else {
            boolean z = this.R;
            if (z && this.x) {
                this.E0.setDuration(250L);
                this.E0.setInterpolator(j63.g);
            } else {
                ValueAnimator valueAnimator2 = this.E0;
                if (z) {
                    valueAnimator2.setDuration(380L);
                    this.E0.setInterpolator(j63.h);
                } else {
                    valueAnimator2.setDuration(150L);
                }
            }
        }
        this.E0.start();
    }

    public final void y(float f) {
        gy5 gy5Var;
        View contentView;
        if (!this.x || !this.R || (gy5Var = this.m) == null || (contentView = gy5Var.getContentView()) == null) {
            return;
        }
        float i = zt2.i(f, 0.35f, 0.45f, 1.0f, 0.0f);
        contentView.setPivotX(0.0f);
        contentView.setPivotY(this.z ? contentView.getHeight() : 0.0f);
        contentView.setAlpha(i);
        float T1 = pl.T1(0.94f, 1.0f, i);
        contentView.setScaleX(T1);
        contentView.setScaleY(T1);
    }

    public final View z(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.J;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.G == null) {
            return null;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.G) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
        }
        int i2 = 0;
        while (i2 < this.G.getChildCount() - 1) {
            View childAt = i2 == this.G.getChildCount() + (-1) ? this.J : this.G.getChildAt(i2);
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

    public ny5(ViewGroup viewGroup, hvb hvbVar, View view, boolean z, boolean z2, boolean z3) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.C = -1.0f;
        this.F = new Rect();
        this.P = true;
        this.Q = -4;
        this.a0 = 1.0f;
        this.z0 = new int[2];
        this.I0 = new int[2];
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = hvbVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) pl.B(lvb.v0(lvb.d6, hvbVar))) > 0.705d ? (short) 102 : (short) 51;
        this.K = z;
        this.L = z2;
        this.M = z3;
        E();
    }

    public ny5(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, hvb hvbVar) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.C = -1.0f;
        this.F = new Rect();
        this.P = true;
        this.Q = -4;
        this.a0 = 1.0f;
        this.z0 = new int[2];
        this.I0 = new int[2];
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.H = linearLayout;
        linearLayout.setOrientation(1);
        this.d = hvbVar;
    }
}

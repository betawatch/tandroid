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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bw5 {
    public ViewGroup A;
    public final LinearLayout B;
    public int C;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public int K;
    public boolean L;
    public byte M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public ArrayList R;
    public ArrayList S;
    public boolean T;
    public float U;
    public boolean V;
    public boolean W;
    public boolean X;
    public int Y;
    public short Z;
    public final ViewGroup a;
    public boolean a0;
    public ViewGroup b;
    public boolean b0;
    public final e c;
    public boolean c0;
    public final wqb d;
    public int d0;
    public final Context e;
    public boolean e0;
    public final View f;
    public boolean f0;
    public Drawable g;
    public float g0;
    public int h;
    public float h0;
    public byte i;
    public boolean i0;
    public boolean j;
    public boolean j0;
    public int k;
    public View k0;
    public int l;
    public ce l0;
    public vv5 m;
    public pl1 m0;
    public g15 n;
    public final int[] n0;
    public final float[] o;
    public Integer o0;
    public Runnable p;
    public Integer p0;
    public float q;
    public Integer q0;
    public float r;
    public Integer r0;
    public short s;
    public ValueAnimator s0;
    public boolean t;
    public boolean t0;
    public boolean u;
    public a7 u0;
    public boolean v;
    public View v0;
    public boolean w;
    public final int[] w0;
    public xv5 x;
    public dc y;
    public final Rect z;

    public bw5(e eVar, View view, boolean z, boolean z2) {
        qm5 parentLayout;
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.z = new Rect();
        this.J = true;
        this.K = -4;
        this.U = 1.0f;
        this.n0 = new int[2];
        this.w0 = new int[2];
        if (eVar.getContext() == null) {
            return;
        }
        if ((((eVar instanceof ProfileActivity) && ((ProfileActivity) eVar).J0) || (((eVar instanceof bl3) && ((bl3) eVar).X) || (((eVar instanceof ContactsActivity) && ((ContactsActivity) eVar).H) || ((eVar instanceof mea) && ((mea) eVar).O)))) && (parentLayout = eVar.getParentLayout()) != null) {
            e safeLastFragment = parentLayout.getSafeLastFragment();
            if (safeLastFragment instanceof fl6) {
                eVar = safeLastFragment;
            }
        }
        this.c = eVar;
        wqb resourceProvider = eVar.getResourceProvider();
        this.d = resourceProvider;
        this.e = eVar.getContext();
        this.f = view;
        this.s = ((double) hm.B(brb.v0(brb.d6, resourceProvider))) > 0.705d ? (short) 102 : (short) 51;
        this.E = z;
        this.G = z2;
        this.F = false;
        C();
    }

    public static void B(View view, ViewGroup viewGroup, float[] fArr) {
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

    public static bw5 G(ViewGroup viewGroup, wqb wqbVar, View view) {
        return new bw5(viewGroup, wqbVar, view, false, false, false);
    }

    public static bw5 H(ViewGroup viewGroup, wqb wqbVar, View view, boolean z) {
        return new bw5(viewGroup, wqbVar, view, z, false, false);
    }

    public static bw5 I(e eVar, View view) {
        return new bw5(eVar, view, false, true);
    }

    public static bw5 J(e eVar, View view) {
        return new bw5(eVar, view, true, true);
    }

    public static void V(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof j8) {
                    ((j8) childAt).setColor(i);
                } else if (childAt instanceof ViewGroup) {
                    V((ViewGroup) childAt, i);
                }
            }
        }
    }

    public static void e(bw5 bw5Var, o8b o8bVar, final HashSet hashSet, boolean z, Runnable runnable, final rfc rfcVar) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        Context context = bw5Var.e;
        ak3 ak3Var = new ak3(context, (byte) 3);
        LinearLayout linearLayout = new LinearLayout(context);
        ak3Var.addView(linearLayout);
        linearLayout.setOrientation(1);
        bw5Var.q(ak3Var, dve.o(-1, -2));
        float f = 0.12f;
        float f2 = 18.0f;
        if (z && runnable != null) {
            a8 a8Var = new a8(2, bw5Var.d, bw5Var.e, false, false);
            a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
            int i = brb.E8;
            a8Var.c(i, brb.F8);
            a8Var.h(0.12f, i);
            a8Var.j(nd6.M0(2131744410, null), R.drawable.menu_album_add, null);
            a8Var.setOnClickListener(new lm3(runnable, (byte) 3));
            linearLayout.addView(a8Var, dve.o(-1, -2));
        }
        ArrayList arrayList2 = o8bVar.h;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            final t8b t8bVar = (t8b) obj;
            final int i3 = t8bVar.a;
            final boolean contains = hashSet.contains(Integer.valueOf(i3));
            float f3 = f2;
            a8 a8Var2 = new a8(2, bw5Var.d, bw5Var.e, false, false);
            a8Var2.setChecked(contains);
            a8Var2.setPadding(hm.L(f3), 0, hm.L(f3), 0);
            int i4 = brb.E8;
            a8Var2.c(i4, brb.F8);
            a8Var2.h(f, i4);
            TLRPC.Photo photo = t8bVar.c;
            if (photo == null || (arrayList = photo.sizes) == null) {
                a8Var2.j(t8bVar.b, R.drawable.msg_folders, null);
            } else {
                a8Var2.k(t8bVar.b, ep5.f(ad4.w(t8bVar.c.sizes, hm.L(24.0f), false, ad4.w(arrayList, 50, false, null, false), true), t8bVar.c), "50_50", null, null);
            }
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: sv5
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
                    rfcVar.a(t8bVar);
                }
            });
            linearLayout.addView(a8Var2, dve.o(-1, -2));
            f2 = f3;
            f = 0.12f;
        }
    }

    public static void s(View view, ArrayList arrayList, ArrayList arrayList2) {
        if (view.getVisibility() == 0) {
            if (view instanceof yv5) {
                arrayList.add(view);
            }
            if (view instanceof zv5) {
                arrayList2.add(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    s(viewGroup.getChildAt(i), arrayList, arrayList2);
                }
            }
        }
    }

    public static View w(View view, int i, int i2) {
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
                        View w = w(viewGroup.getChildAt(childCount), i, i2);
                        if (w != null) {
                            return w;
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

    public final View A() {
        LinearLayout linearLayout = this.B;
        if (linearLayout != null) {
            if (linearLayout.getChildCount() > 0) {
                return linearLayout.getChildAt(linearLayout.getChildCount() - 1);
            }
            return null;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        return this.D.M.getChildAt(r1.getItemsCount() - 1);
    }

    public final void C() {
        uv5 uv5Var = new uv5(this, this.e, this.d, (this.E ? 1 : 0) | (this.F ? 2 : 0) | (this.G ? 0 : 4));
        this.D = uv5Var;
        uv5Var.setDispatchKeyEventListener(new qv5(this, (byte) 0));
        this.A = this.D;
    }

    public final void D() {
        O();
        View view = this.f;
        if (view == null) {
            return;
        }
        this.k0 = view;
        view.getLocationOnScreen(this.n0);
        this.l0 = new ce(this, (byte) 2);
        this.k0.getViewTreeObserver().addOnScrollChangedListener(this.l0);
        pl1 pl1Var = new pl1(this, (byte) 3);
        this.m0 = pl1Var;
        this.k0.addOnLayoutChangeListener(pl1Var);
    }

    public final boolean E() {
        vv5 vv5Var = this.m;
        return vv5Var != null && vv5Var.isShowing();
    }

    public final void F() {
        if (this.e == null || this.D.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.D.M.getChildAt(r1.getItemsCount() - 1);
        if (childAt instanceof a8) {
            ((a8) childAt).setMultiline(false);
        }
    }

    public final bw5 K() {
        bw5 bw5Var = new bw5(this.D, this.d);
        bw5Var.C = this.D.b(bw5Var.B);
        return bw5Var;
    }

    public final void L(bw5 bw5Var) {
        this.t0 = true;
        this.D.getSwipeBack().e(bw5Var.C);
    }

    public final void M() {
        if (this.e == null || this.D.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.D.M.getChildAt(r3.getItemsCount() - 1);
        if (childAt instanceof a8) {
            a8 a8Var = (a8) childAt;
            a8Var.setRightIcon(R.drawable.msg_text_check);
            a8Var.getRightIcon().setColorFilter(-1, PorterDuff.Mode.MULTIPLY);
            a8Var.getRightIcon().setScaleX(0.85f);
            a8Var.getRightIcon().setScaleY(0.85f);
        }
    }

    public final void N(Runnable runnable) {
        if (runnable == null || this.e == null || this.D.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.D.M.getChildAt(r0.getItemsCount() - 1);
        if (childAt instanceof a8) {
            a8 a8Var = (a8) childAt;
            a8Var.setRightIcon(R.drawable.msg_mini_lock3);
            a8Var.getRightIcon().setAlpha(0.4f);
            a8Var.setOnClickListener(new rv5(this, runnable, (byte) 2));
        }
    }

    public final void O() {
        View view = this.k0;
        if (view != null) {
            if (this.l0 != null) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(this.l0);
                }
            }
            pl1 pl1Var = this.m0;
            if (pl1Var != null) {
                this.k0.removeOnLayoutChangeListener(pl1Var);
            }
        }
        this.l0 = null;
        this.m0 = null;
        this.k0 = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P() {
        View view;
        ViewGroup viewGroup;
        int i;
        int x;
        float width;
        float f;
        int y;
        vv5 vv5Var = this.m;
        if (vv5Var == null || !vv5Var.isShowing() || (view = this.f) == 0 || (viewGroup = this.b) == null || this.A == null || this.D == null) {
            return;
        }
        float[] fArr = this.o;
        B(view, viewGroup, fArr);
        float f2 = fArr[1];
        float f3 = fArr[0];
        if (this.i0) {
            viewGroup.getLocationOnScreen(new int[2]);
            f3 += r7[0];
            f2 += r7[1];
        }
        RectF rectF = new RectF();
        if (view instanceof aw5) {
            ((aw5) view).e(rectF);
        } else {
            int i2 = this.N;
            if (i2 == 0 || (i = this.O) == 0) {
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
        this.A.measure(View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(viewGroup.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.D.getPadding();
        rectF2.set(padding.left, padding.top, this.A.getMeasuredWidth() - padding.right, this.A.getMeasuredHeight() - padding.bottom);
        if (hm.O1()) {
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
                f = this.A.getMeasuredWidth() / 2.0f;
            } else if (rectF2.width() + f4 > viewGroup.getWidth()) {
                width = rectF.width() + viewGroup.getX() + f4;
                f = rectF2.right;
            } else {
                x = (int) ((viewGroup.getX() + f4) - rectF2.left);
            }
            x = (int) (width - f);
        }
        float height = this.e0 ? 0.0f : rectF.height();
        if (this.c0) {
            y = (int) (viewGroup.getY() + (Math.min(f5 + height, hm.q.y) - this.A.getMeasuredHeight()));
        } else {
            if (this.a0 || f5 + height + this.A.getMeasuredHeight() + hm.L(16.0f) > hm.q.y - hm.n) {
                f5 = (f5 - height) - this.A.getMeasuredHeight();
                if (this.b0 && Math.max(0.0f, f5 + height) + this.A.getMeasuredHeight() > fArr[1] + rectF.top && rectF.height() == view.getHeight()) {
                    f5 = (((viewGroup.getHeight() - this.A.getMeasuredHeight()) / 2.0f) - height) - viewGroup.getY();
                }
            }
            y = (int) (viewGroup.getY() + f5 + height);
        }
        float f6 = x + this.q;
        this.g0 = f6;
        float f7 = y + this.r;
        this.h0 = f7;
        this.m.update((int) f6, (int) f7, -1, -1);
    }

    public final void Q(int i) {
        int i2 = 0;
        while (i2 < this.A.getChildCount()) {
            View childAt = i2 == this.A.getChildCount() + (-1) ? this.D : this.A.getChildAt(i2);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackgroundColor(i);
            }
            i2++;
        }
    }

    public final void R(lm0 lm0Var, om0 om0Var, boolean z) {
        ViewGroup viewGroup = this.A;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            jm0 c = lm0Var.c(viewGroup, null, z);
            c.q(om0Var);
            c.r(hm.L(8.0f));
            c.S.e = true;
            c.s(hm.L(12.0f));
            viewGroup.setBackground(c);
        }
    }

    public final void S(tm0 tm0Var, float f, float f2) {
        Drawable e = b10.e(this.e, R.drawable.popup_fixed_alert4);
        ViewGroup viewGroup = this.A;
        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
            viewGroup.setBackground(new wm0(new xm0(tm0Var, viewGroup, 5, false), this.A.getX() + this.g0 + f, this.A.getY() + this.h0 + f2, e, hm.L(12.0f)));
            return;
        }
        for (int i = 0; i < this.A.getChildCount(); i++) {
            View childAt = this.A.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                childAt.setBackground(new wm0(new xm0(tm0Var, childAt, 5, false), this.A.getX() + this.g0 + f + childAt.getX(), this.A.getY() + this.h0 + f2 + childAt.getY(), e, hm.L(12.0f)));
            }
        }
    }

    public final void T(int i, int i2) {
        this.p0 = Integer.valueOf(i);
        this.q0 = Integer.valueOf(i2);
        int i3 = 0;
        while (i3 < this.A.getChildCount()) {
            View childAt = i3 == this.A.getChildCount() + (-1) ? this.D : this.A.getChildAt(i3);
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

    public final void U(int i) {
        this.o0 = Integer.valueOf(i);
        if (this.A != null) {
            int i2 = 0;
            while (i2 < this.A.getChildCount()) {
                View childAt = i2 == this.A.getChildCount() + (-1) ? this.D : this.A.getChildAt(i2);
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
    public final void W(int i) {
        this.i = i;
        if (i == 5 && this.E) {
            ViewGroup viewGroup = this.A;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).c = true;
            }
        }
    }

    public final void X(Drawable drawable) {
        this.g = drawable;
        this.h = 0;
        if (!(drawable instanceof ShapeDrawable) || Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.h = ((ShapeDrawable) drawable).getPaint().getShadowLayerColor();
    }

    public final void Y(float f) {
        vv5 vv5Var = this.m;
        if (vv5Var != null) {
            vv5Var.update((int) this.g0, (int) (this.h0 + f), -1, -1);
        }
    }

    public final void Z() {
        if (this.A != null) {
            int i = 0;
            while (i < this.A.getChildCount()) {
                View childAt = i == this.A.getChildCount() - 1 ? this.D : this.A.getChildAt(i);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    qrb qrbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() > 0) {
                        View childAt2 = qrbVar.getChildAt(0);
                        View childAt3 = qrbVar.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                        boolean z = childAt2 instanceof a8;
                        wqb wqbVar = this.d;
                        if (z) {
                            ((a8) childAt2).n(true, childAt2 == childAt3);
                        } else if ((childAt2 instanceof s77) || (childAt2 instanceof FrameLayout)) {
                            int i2 = brb.I5;
                            asb.R(childAt2, brb.Y(brb.v0(i2, wqbVar), 12, childAt2 == childAt3 ? 12 : 0), null, asb.M(i2), wqbVar);
                        } else if (childAt2 != null && (childAt2.getBackground() instanceof RippleDrawable)) {
                            int i3 = brb.I5;
                            hg0 Y = brb.Y(brb.v0(i3, wqbVar), 12, childAt2 == childAt3 ? 12 : 0);
                            wrb M = asb.M(i3);
                            childAt2.setBackground(Y);
                            asb.j(childAt2, Y, null, M, wqbVar);
                        }
                        if (childAt3 instanceof a8) {
                            ((a8) childAt3).n(childAt3 == childAt2, true);
                        } else if ((childAt3 instanceof s77) || (childAt3 instanceof FrameLayout)) {
                            int i4 = brb.I5;
                            asb.R(childAt3, brb.Y(brb.v0(i4, wqbVar), childAt2 == childAt3 ? 12 : 0, 12), null, asb.M(i4), wqbVar);
                        } else if (childAt3 != null && (childAt3.getBackground() instanceof RippleDrawable)) {
                            int i5 = brb.I5;
                            hg0 Y2 = brb.Y(brb.v0(i5, wqbVar), childAt2 == childAt3 ? 12 : 0, 12);
                            wrb M2 = asb.M(i5);
                            childAt3.setBackground(Y2);
                            asb.j(childAt3, Y2, null, M2, wqbVar);
                        }
                    }
                }
                i++;
            }
        }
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
        a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        if (i == 0 && drawable == null) {
            a8Var.setText(charSequence);
        } else {
            a8Var.j(charSequence, i, drawable);
        }
        if (!TextUtils.isEmpty(str)) {
            a8Var.setSubtext(str);
        }
        Integer num2 = this.p0;
        wqb wqbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.q0 == null) {
                a8Var.c(i3, i2);
                num = this.r0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, i3);
                }
                a8Var.setOnClickListener(new rv5(this, runnable, (byte) 4));
                i4 = this.Y;
                if (i4 > 0) {
                    q(a8Var, dve.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(hm.L(i4));
                    q(a8Var, dve.o(this.Y, -2));
                    return;
                }
            }
            intValue = brb.v0(i3, wqbVar);
        }
        Integer num3 = this.q0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : brb.v0(i2, wqbVar));
        num = this.r0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new rv5(this, runnable, (byte) 4));
        i4 = this.Y;
        if (i4 > 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x043f A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0() {
        float f;
        float f2;
        int i;
        int i2;
        float[] fArr;
        int width;
        int i3;
        int height;
        boolean z;
        boolean z2;
        ViewGroup viewGroup;
        xv5 xv5Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        float x;
        float width2;
        float f3;
        xv5 xv5Var2;
        if (this.m != null || this.B != null || y() <= 0) {
            return;
        }
        Z();
        if (this.Z > 0) {
            int i4 = 0;
            while (i4 < this.A.getChildCount() - 1) {
                View childAt = i4 == this.A.getChildCount() - 1 ? this.D : this.A.getChildAt(i4);
                if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt;
                    for (int i5 = 0; i5 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount(); i5++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(i5).getLayoutParams().width = hm.L(this.Z);
                    }
                }
                i4++;
            }
        } else if (this.Y > 0) {
            int i6 = 0;
            while (i6 < this.A.getChildCount() - 1) {
                View childAt2 = i6 == this.A.getChildCount() - 1 ? this.D : this.A.getChildAt(i6);
                if (childAt2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt2;
                    for (int i7 = 0; i7 < actionBarPopupWindow$ActionBarPopupWindowLayout3.getItemsCount(); i7++) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout3.M.getChildAt(i7).setMinimumWidth(hm.L(this.Y));
                    }
                }
                i6++;
            }
        }
        if ((this.u || this.v) && this.n == null) {
            this.n = new g15();
        }
        ViewGroup viewGroup2 = this.a;
        e eVar = this.c;
        ViewGroup overlayContainerView = viewGroup2 == null ? eVar.getParentLayout().getOverlayContainerView() : viewGroup2;
        this.b = overlayContainerView;
        Context context = this.e;
        if (context == null || overlayContainerView == null) {
            return;
        }
        Point point = hm.q;
        float f4 = point.y / 2.0f;
        float[] fArr2 = this.o;
        View view = this.f;
        if (view != 0) {
            B(view, overlayContainerView, fArr2);
            f4 = fArr2[1];
            f2 = fArr2[0];
            if (this.i0) {
                overlayContainerView.getLocationOnScreen(new int[2]);
                f = 2.0f;
                f2 += r15[0];
                f4 += r15[1];
            } else {
                f = 2.0f;
            }
        } else {
            f = 2.0f;
            f2 = 0.0f;
        }
        RectF rectF = new RectF();
        if (view instanceof aw5) {
            ((aw5) view).e(rectF);
            i = 0;
        } else {
            int i8 = this.N;
            i = 0;
            if (i8 == 0 || (i2 = this.O) == 0) {
                rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
            } else {
                rectF.set(0.0f, 0.0f, i8, i2);
            }
        }
        float f5 = f2 + rectF.left;
        float f6 = f4 + rectF.top;
        if (this.j) {
            fArr2[i] = 0.0f;
            f5 = 0.0f;
        }
        this.R = null;
        this.S = null;
        if (eVar != null && eVar.clipsScrimUnderOccluders() && overlayContainerView.getRootView() != null) {
            this.R = new ArrayList();
            this.S = new ArrayList();
            s(overlayContainerView.getRootView(), this.R, this.S);
        }
        byte b = 7;
        byte b2 = 5;
        if (this.s > 0 || this.u || this.v) {
            xv5 xv5Var3 = new xv5(this, context);
            this.x = xv5Var3;
            this.y = new dc(xv5Var3, b2);
            overlayContainerView.getViewTreeObserver().addOnPreDrawListener(this.y);
            overlayContainerView.addView(this.x, dve.c(-1.0f, -1));
            this.x.setProgress(0.0f);
            if (this.V) {
                if (view instanceof aw5) {
                    ((aw5) view).setScrimHidden(true);
                } else {
                    view.setVisibility(4);
                }
            }
            ValueAnimator valueAnimator = this.s0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s0 = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.s0 = ofFloat;
            ofFloat.addUpdateListener(new ah4(this, (byte) 16));
            this.s0.addListener(new zb5(this, b));
            boolean z3 = this.L;
            ValueAnimator valueAnimator2 = this.s0;
            if (z3) {
                fArr = fArr2;
                valueAnimator2.setDuration(380L);
                this.s0.setInterpolator(r53.h);
            } else {
                fArr = fArr2;
                valueAnimator2.setDuration(150L);
            }
            this.s0.start();
        } else {
            fArr = fArr2;
        }
        if (this.L && (xv5Var2 = this.x) != null && this.N != 0) {
            xv5Var2.s = (overlayContainerView.getWidth() - this.N) / f;
            if (this.M == 3) {
                this.x.s = hm.L(36.0f);
            }
            f5 += (-fArr[i]) + this.x.s;
        }
        this.A.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), TLObject.FLAG_31));
        RectF rectF2 = new RectF();
        Rect padding = this.D.getPadding();
        rectF2.set(padding.left, padding.top, this.A.getMeasuredWidth() - padding.right, this.A.getMeasuredHeight() - padding.bottom);
        vv5 vv5Var = new vv5(this, this.A, overlayContainerView);
        this.m = vv5Var;
        vv5Var.setOnDismissListener(new br(this, overlayContainerView, (byte) 1));
        this.m.setOutsideTouchable(true);
        this.m.setFocusable(!this.W);
        int i9 = i;
        this.m.setBackgroundDrawable(new ColorDrawable(i9));
        this.m.setAnimationStyle(R.style.PopupContextAnimation);
        if (this.f0) {
            this.m.setInputMethodMode(2);
            this.m.setSoftInputMode(i9);
        } else if (this.W) {
            this.m.setInputMethodMode(1);
            this.m.setSoftInputMode(32);
        } else {
            boolean z4 = this.X;
            vv5 vv5Var2 = this.m;
            if (z4) {
                vv5Var2.setInputMethodMode(1);
                this.m.setSoftInputMode(32);
            } else {
                vv5Var2.setInputMethodMode(2);
                this.m.setSoftInputMode(0);
            }
        }
        if (hm.O1()) {
            f6 += overlayContainerView.getPaddingTop();
            f5 -= overlayContainerView.getPaddingLeft();
        }
        if (view != 0) {
            byte b3 = this.i;
            if (b3 == 3) {
                x = overlayContainerView.getX() + f5;
            } else {
                if (b3 == 5) {
                    width2 = rectF.width() + overlayContainerView.getX() + f5;
                    f3 = rectF2.right;
                } else if (b3 == 1) {
                    width = (int) (((rectF.width() / f) + (overlayContainerView.getX() + f5)) - (this.A.getMeasuredWidth() / f));
                } else if (rectF2.width() + f5 > overlayContainerView.getWidth()) {
                    width2 = rectF.width() + overlayContainerView.getX() + f5;
                    f3 = rectF2.right;
                } else {
                    x = (overlayContainerView.getX() + f5) - rectF2.left;
                }
                width = (int) (width2 - f3);
            }
            width = (int) x;
        } else {
            width = (overlayContainerView.getWidth() - this.A.getMeasuredWidth()) / 2;
        }
        if (this.f0) {
            i3 = 0;
        } else {
            Rect rect = new Rect();
            View rootView = overlayContainerView.getRootView();
            overlayContainerView.getWindowVisibleDisplayFrame(rect);
            i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? hm.m : 0)) - hm.o1(rootView)) - (rect.bottom - rect.top));
        }
        int i10 = (point.y - hm.n) - i3;
        float height2 = this.e0 ? 0.0f : rectF.height();
        if (this.c0) {
            float f7 = f6 + height2;
            height = this.L ? (int) f7 : (int) (overlayContainerView.getY() + (Math.min(f7, i10) - this.A.getMeasuredHeight()));
        } else if (view != 0) {
            if (this.a0 || f6 + height2 + this.A.getMeasuredHeight() + hm.L(16.0f) > i10) {
                f6 = (f6 - height2) - this.A.getMeasuredHeight();
                if (!this.b0 || Math.max(0.0f, f6 + height2) + this.A.getMeasuredHeight() <= fArr[1] + rectF.top || rectF.height() != view.getHeight()) {
                    z = true;
                    z2 = z;
                    height = (int) (overlayContainerView.getY() + f6 + height2);
                    if (this.E && z2 && !this.H && (actionBarPopupWindow$ActionBarPopupWindowLayout = this.D) != null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
                    }
                    if (this.L && (xv5Var = this.x) != null) {
                        float f8 = rectF.bottom;
                        float f9 = this.U;
                        float f10 = f8 * f9;
                        float f11 = ((f9 + 1.0f) * rectF.right) / f;
                        xv5Var.w = ((((overlayContainerView.getHeight() - this.P) - this.Q) - (this.A.getMeasuredHeight() + f10)) / f) + this.P;
                        xv5 xv5Var4 = this.x;
                        height = (int) (xv5Var4.w + f10);
                        width = (int) (((xv5Var4.s + f11) - this.A.getMeasuredWidth()) + hm.L(4.0f));
                        if (this.M == 3) {
                            width = (int) (this.x.s - hm.L(8.0f));
                        }
                    }
                    if (!this.w) {
                        if (eVar != null && eVar.getFragmentView() != null) {
                            eVar.getFragmentView().getRootView().dispatchTouchEvent(hm.R());
                        } else if (viewGroup2 != null) {
                            overlayContainerView.dispatchTouchEvent(hm.R());
                        }
                    }
                    if (this.v && this.n != null) {
                        int i11 = brb.E8;
                        wqb wqbVar = this.d;
                        U(brb.p1(0.06f, brb.v0(i11, wqbVar)));
                        wrb K = asb.K(0.06f, i11);
                        if (this.A != null) {
                            int i12 = 0;
                            while (i12 < this.A.getChildCount()) {
                                View childAt3 = i12 == this.A.getChildCount() + (-1) ? this.D : this.A.getChildAt(i12);
                                if (childAt3 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = (ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt3;
                                    for (int i13 = 0; i13 < actionBarPopupWindow$ActionBarPopupWindowLayout4.getItemsCount(); i13++) {
                                        View childAt4 = actionBarPopupWindow$ActionBarPopupWindowLayout4.M.getChildAt(i13);
                                        if (childAt4 instanceof j8) {
                                            asb.i(childAt4, K, wqbVar);
                                        }
                                    }
                                } else if (childAt3 instanceof j8) {
                                    asb.i(childAt3, K, wqbVar);
                                }
                                i12++;
                            }
                        }
                        g15 g15Var = this.n;
                        jm0 c = new lm0(g15Var, g15Var, g15Var).c(this.A, null, true);
                        c.q(swd.k(wqbVar));
                        c.r(hm.L(8.0f));
                        c.S.e = true;
                        c.s(hm.L(12.0f));
                        float f12 = width;
                        float f13 = height;
                        c.i(this.q + f12, this.r + f13);
                        viewGroup = this.A;
                        if (viewGroup == this.D && (viewGroup instanceof LinearLayout) && ((LinearLayout) viewGroup).getChildCount() > 1) {
                            final float f14 = f12 + this.q;
                            final float f15 = f13 + this.r;
                            for (int i14 = 0; i14 < this.A.getChildCount(); i14++) {
                                View childAt5 = this.A.getChildAt(i14);
                                if (childAt5 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    g15 g15Var2 = this.n;
                                    final jm0 c2 = new lm0(g15Var2, g15Var2, g15Var2).c(childAt5, null, true);
                                    c2.q(swd.k(wqbVar));
                                    c2.r(hm.L(8.0f));
                                    c2.S.e = true;
                                    c2.s(hm.L(12.0f));
                                    c2.i(childAt5.getLeft() + f14, childAt5.getTop() + f15);
                                    childAt5.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: tv5
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View view2, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22) {
                                            jm0.this.i(f14 + i15, f15 + i16);
                                        }
                                    });
                                    childAt5.setBackground(c2);
                                }
                            }
                        } else {
                            this.A.setBackground(c);
                        }
                    }
                    vv5 vv5Var3 = this.m;
                    vv5Var3.g = this.I;
                    float f16 = width + this.q;
                    this.g0 = f16;
                    float f17 = height + this.r;
                    this.h0 = f17;
                    vv5Var3.showAtLocation(overlayContainerView, 0, (int) f16, (int) f17);
                    if (this.w && view != 0) {
                        if (view.getParent() != null) {
                            view.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        a7 a7Var = new a7(new WeakReference(this), (byte) 7);
                        this.u0 = a7Var;
                        view.setOnTouchListener(a7Var);
                    }
                    if (this.j0) {
                        D();
                        return;
                    }
                    return;
                }
                f6 = (((overlayContainerView.getHeight() - this.A.getMeasuredHeight()) / f) - height2) - overlayContainerView.getY();
            }
            z = false;
            z2 = z;
            height = (int) (overlayContainerView.getY() + f6 + height2);
            if (this.E) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.d = true;
            }
            if (this.L) {
                float f82 = rectF.bottom;
                float f92 = this.U;
                float f102 = f82 * f92;
                float f112 = ((f92 + 1.0f) * rectF.right) / f;
                xv5Var.w = ((((overlayContainerView.getHeight() - this.P) - this.Q) - (this.A.getMeasuredHeight() + f102)) / f) + this.P;
                xv5 xv5Var42 = this.x;
                height = (int) (xv5Var42.w + f102);
                width = (int) (((xv5Var42.s + f112) - this.A.getMeasuredWidth()) + hm.L(4.0f));
                if (this.M == 3) {
                }
            }
            if (!this.w) {
            }
            if (this.v) {
                int i112 = brb.E8;
                wqb wqbVar2 = this.d;
                U(brb.p1(0.06f, brb.v0(i112, wqbVar2)));
                wrb K2 = asb.K(0.06f, i112);
                if (this.A != null) {
                }
                g15 g15Var3 = this.n;
                jm0 c3 = new lm0(g15Var3, g15Var3, g15Var3).c(this.A, null, true);
                c3.q(swd.k(wqbVar2));
                c3.r(hm.L(8.0f));
                c3.S.e = true;
                c3.s(hm.L(12.0f));
                float f122 = width;
                float f132 = height;
                c3.i(this.q + f122, this.r + f132);
                viewGroup = this.A;
                if (viewGroup == this.D) {
                }
                this.A.setBackground(c3);
            }
            vv5 vv5Var32 = this.m;
            vv5Var32.g = this.I;
            float f162 = width + this.q;
            this.g0 = f162;
            float f172 = height + this.r;
            this.h0 = f172;
            vv5Var32.showAtLocation(overlayContainerView, 0, (int) f162, (int) f172);
            if (this.w) {
                if (view.getParent() != null) {
                }
                a7 a7Var2 = new a7(new WeakReference(this), (byte) 7);
                this.u0 = a7Var2;
                view.setOnTouchListener(a7Var2);
            }
            if (this.j0) {
            }
        } else {
            height = (overlayContainerView.getHeight() - this.A.getMeasuredHeight()) / 2;
        }
        z2 = false;
        if (this.E) {
        }
        if (this.L) {
        }
        if (!this.w) {
        }
        if (this.v) {
        }
        vv5 vv5Var322 = this.m;
        vv5Var322.g = this.I;
        float f1622 = width + this.q;
        this.g0 = f1622;
        float f1722 = height + this.r;
        this.h0 = f1722;
        vv5Var322.showAtLocation(overlayContainerView, 0, (int) f1622, (int) f1722);
        if (this.w) {
        }
        if (this.j0) {
        }
    }

    public final void b(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        int i2;
        int i3;
        if (z) {
            i2 = brb.p7;
            i3 = i2;
        } else {
            i2 = brb.F8;
            i3 = brb.E8;
        }
        a(i, null, charSequence, null, i2, i3, runnable);
    }

    public final void b0(float f, float f2) {
        this.q += f;
        this.r += f2;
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
        hm.B2(a8Var);
        a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        Integer num2 = this.p0;
        wqb wqbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.q0 == null) {
                a8Var.c(brb.E8, brb.F8);
                num = this.r0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, brb.E8);
                }
                i = this.Y;
                if (i > 0) {
                    q(a8Var, dve.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(hm.L(i));
                    q(a8Var, dve.o(this.Y, -2));
                    return;
                }
            }
            intValue = brb.v0(brb.E8, wqbVar);
        }
        Integer num3 = this.q0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : brb.v0(brb.F8, wqbVar));
        num = this.r0;
        if (num == null) {
        }
        i = this.Y;
        if (i > 0) {
        }
    }

    public final void c0(int i, int i2) {
        View w = w(this.A, i, i2);
        View view = this.v0;
        if (w != view) {
            if (view != null) {
                view.setPressed(false);
            }
            this.v0 = w;
            if (w != null) {
                w.setPressed(true);
            }
        }
        View view2 = this.v0;
        if (view2 != null) {
            view2.getLocationOnScreen(this.w0);
            this.v0.drawableHotspotChanged(i - r1[0], i2 - r1[1]);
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
        int i3 = brb.E8;
        int i4 = brb.F8;
        TLRPC.User f = aec.h(i).f();
        a8 a8Var = new a8(0, this.d, this.e, false, false);
        byte b = 0;
        a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        a8Var.setText(nec.r(f));
        a8Var.setClipToPadding(false);
        a8Var.a.setPadding((a8Var.d && a8Var.e == null) ? 0 : hm.L(43.0f), 0, (a8Var.d || a8Var.e != null) ? hm.L(43.0f) : 0, 0);
        df0 df0Var = new df0(context);
        df0Var.getImageReceiver().d = i;
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.q(f);
        df0Var.setRoundRadius(hm.L(34.0f));
        df0Var.g(f, rc0Var);
        df0Var.setScaleX(z ? 0.84f : 1.0f);
        df0Var.setScaleY(z ? 0.84f : 1.0f);
        a8Var.addView(df0Var, dve.d(34, 34.0f, (nd6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        wqb wqbVar = this.d;
        if (z) {
            View view = new View(context);
            int L = hm.L(34.0f);
            int i5 = brb.Fi;
            pqb pqbVar = new pqb(hm.L(2.0f), brb.v0(i5, wqbVar), L);
            view.setBackground(pqbVar);
            asb.x(view, pqbVar, i5, wqbVar, PorterDuff.Mode.SRC_IN);
            a8Var.addView(view, dve.b(36.0f, 36.0f, (nd6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.p0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.q0 == null) {
                a8Var.c(i3, i4);
                num = this.r0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, i3);
                }
                a8Var.setOnClickListener(new rv5(this, runnable, b));
                i2 = this.Y;
                if (i2 > 0) {
                    q(a8Var, dve.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(hm.L(i2));
                    q(a8Var, dve.o(this.Y, -2));
                    return;
                }
            }
            intValue = brb.v0(i3, wqbVar);
        }
        Integer num3 = this.q0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : brb.v0(i4, wqbVar));
        num = this.r0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new rv5(this, runnable, b));
        i2 = this.Y;
        if (i2 > 0) {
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
        int i2 = brb.E8;
        int i3 = brb.F8;
        a8 a8Var = new a8(0, this.d, this.e, false, false);
        a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            a8Var.setText(chat.title);
            a8Var.setSubtext(de2.V(chat) ? nd6.M0(2131751323, null) : nd6.M0(2131754872, null).toLowerCase());
        } else if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            a8Var.setText(nec.r(user));
            if (user.id == aec.h(aec.t0).e()) {
                a8Var.setSubtext(nd6.M0(2131742969, null));
            } else if (nec.v(user)) {
                a8Var.setSubtext(nd6.M0(2131753117, null));
            }
        }
        a8Var.setClipToPadding(false);
        a8Var.a.setPadding((a8Var.d && a8Var.e == null) ? 0 : hm.L(43.0f), 0, (a8Var.d || a8Var.e != null) ? hm.L(43.0f) : 0, 0);
        df0 df0Var = new df0(context);
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(tLObject);
        df0Var.setRoundRadius(hm.L(34.0f));
        df0Var.g(tLObject, rc0Var);
        df0Var.setScaleX(z ? 0.84f : 1.0f);
        df0Var.setScaleY(z ? 0.84f : 1.0f);
        byte b = 3;
        a8Var.addView(df0Var, dve.d(34, 34.0f, (nd6.a0 ? 5 : 3) | 16, -5.0f, 0.0f, -5.0f, 0.0f));
        wqb wqbVar = this.d;
        if (z) {
            View view = new View(context);
            int L = hm.L(34.0f);
            int i4 = brb.Fi;
            pqb pqbVar = new pqb(hm.L(2.0f), brb.v0(i4, wqbVar), L);
            view.setBackground(pqbVar);
            asb.x(view, pqbVar, i4, wqbVar, PorterDuff.Mode.SRC_IN);
            a8Var.addView(view, dve.b(36.0f, 36.0f, (nd6.a0 ? 5 : 3) | 16, -6.0f, 0.0f, -5.0f, 0.0f));
        }
        Integer num2 = this.p0;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.q0 == null) {
                a8Var.c(i2, i3);
                num = this.r0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, i2);
                }
                a8Var.setOnClickListener(new rv5(this, runnable, b));
                i = this.Y;
                if (i > 0) {
                    q(a8Var, dve.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(hm.L(i));
                    q(a8Var, dve.o(this.Y, -2));
                    return;
                }
            }
            intValue = brb.v0(i2, wqbVar);
        }
        Integer num3 = this.q0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : brb.v0(i3, wqbVar));
        num = this.r0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new rv5(this, runnable, b));
        i = this.Y;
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
        int i2 = brb.E8;
        int i3 = brb.F8;
        a8 a8Var = new a8(1, this.d, this.e, false, false);
        a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        Integer num2 = this.p0;
        wqb wqbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.q0 == null) {
                a8Var.c(i2, i3);
                num = this.r0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, i2);
                }
                i = this.Y;
                if (i > 0) {
                    q(a8Var, dve.o(-1, -2));
                    return a8Var;
                }
                a8Var.setMinimumWidth(hm.L(i));
                q(a8Var, dve.o(this.Y, -2));
                return a8Var;
            }
            intValue = brb.v0(i2, wqbVar);
        }
        Integer num3 = this.q0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : brb.v0(i3, wqbVar));
        num = this.r0;
        if (num == null) {
        }
        i = this.Y;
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
    public final void i(boolean z, int i, oj9 oj9Var, String str, Runnable runnable) {
        int intValue;
        Integer num;
        int i2;
        if (this.e == null) {
            return;
        }
        int i3 = brb.E8;
        int i4 = brb.F8;
        a8 a8Var = new a8((i == 0 && oj9Var == null) ? 1 : 2, this.d, this.e, false, false);
        a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        if (oj9Var != null) {
            a8Var.j(str, 0, oj9Var);
        } else if (i != 0) {
            a8Var.j(str, i, null);
        } else {
            a8Var.setText(str);
        }
        a8Var.setChecked(z);
        Integer num2 = this.p0;
        wqb wqbVar = this.d;
        if (num2 != null) {
            intValue = num2.intValue();
        } else {
            if (this.q0 == null) {
                a8Var.c(i3, i4);
                num = this.r0;
                if (num == null) {
                    a8Var.setSelectorColor(num.intValue());
                } else {
                    a8Var.h(0.12f, i3);
                }
                a8Var.setOnClickListener(new rv5(this, runnable, (byte) 5));
                i2 = this.Y;
                if (i2 > 0) {
                    q(a8Var, dve.o(-1, -2));
                    return;
                } else {
                    a8Var.setMinimumWidth(hm.L(i2));
                    q(a8Var, dve.o(this.Y, -2));
                    return;
                }
            }
            intValue = brb.v0(i3, wqbVar);
        }
        Integer num3 = this.q0;
        a8Var.d(intValue, num3 != null ? num3.intValue() : brb.v0(i4, wqbVar));
        num = this.r0;
        if (num == null) {
        }
        a8Var.setOnClickListener(new rv5(this, runnable, (byte) 5));
        i2 = this.Y;
        if (i2 > 0) {
        }
    }

    public final void j() {
        j8 j8Var = new j8(this.e, this.d);
        j8Var.setTag(R.id.fit_width_tag, 1);
        Integer num = this.o0;
        if (num != null) {
            j8Var.setColor(num.intValue());
        }
        q(j8Var, dve.o(-1, 8));
    }

    public final void k(int i, CharSequence charSequence, Runnable runnable, boolean z) {
        if (z) {
            a(i, null, charSequence, null, brb.F8, brb.E8, runnable);
        }
    }

    public final void l(int i, Runnable runnable, String str, boolean z, boolean z2) {
        if (z) {
            b(i, str, runnable, z2);
        }
    }

    public final void m(TLObject tLObject, String str, Runnable runnable) {
        Context context = this.e;
        FrameLayout frameLayout = new FrameLayout(context);
        int i = brb.i6;
        wqb wqbVar = this.d;
        hg0 Y = brb.Y(brb.v0(i, wqbVar), 0, 12);
        wrb M = asb.M(i);
        frameLayout.setBackground(Y);
        asb.j(frameLayout, Y, null, M, wqbVar);
        df0 df0Var = new df0(context);
        df0Var.setRoundRadius(hm.L(17.0f));
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(tLObject);
        df0Var.g(tLObject, rc0Var);
        frameLayout.addView(df0Var, dve.d(34, 34.0f, 19, 13.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        asb.X(textView, brb.j5, wqbVar);
        byte b = 1;
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        if (tLObject instanceof TLRPC.User) {
            textView.setText(nec.r((TLRPC.User) tLObject));
        } else if (tLObject instanceof TLRPC.Chat) {
            textView.setText(((TLRPC.Chat) tLObject).title);
        }
        TextView l = um8.l(frameLayout, textView, dve.d(-2, -2.0f, 55, 59.0f, 6.0f, 16.0f, 0.0f), context);
        asb.X(l, brb.q5, wqbVar);
        l.setTextSize(1, 13.0f);
        l.setText(hm.E2(str, false, hm.L(1.0f), hm.L(0.66f)));
        frameLayout.addView(l, dve.d(-2, -2.0f, 55, 59.0f, 27.0f, 16.0f, 0.0f));
        frameLayout.setOnClickListener(new rv5(this, runnable, b));
        q(frameLayout, dve.o(-1, 52));
    }

    public final void n(boolean z) {
        int i;
        int i2;
        boolean z2 = this.A instanceof LinearLayout;
        Context context = this.e;
        if (!z2) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.A = linearLayout;
            linearLayout.setOrientation(z ? 1 : 0);
            ViewGroup viewGroup = this.A;
            View view = this.D;
            int i3 = this.d0;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dve.z(-1.0f), dve.z(i3 > 0 ? i3 / hm.p : -2.0f));
            layoutParams.gravity = 48;
            viewGroup.addView(view, layoutParams);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, !z ? 4 : 0, this.d, context);
        this.D = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new qv5(this, (byte) 1));
        ViewGroup viewGroup2 = this.A;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.D;
        if (z) {
            i = -8;
            i2 = 0;
        } else {
            i2 = -8;
            i = 0;
        }
        viewGroup2.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, dve.t(-1, -2, 48, i2, i, 0, 0));
    }

    public final void o(int i, int i2, CharSequence charSequence) {
        xb xbVar = new xb(this.e, (byte) 22);
        xbVar.setTextSize(1, i);
        asb.X(xbVar, brb.j5, this.d);
        xbVar.setPadding(hm.L(13.0f), hm.L(8.0f), hm.L(13.0f), hm.L(8.0f));
        xbVar.setText(uw3.m(charSequence, xbVar.getPaint().getFontMetricsInt(), false, null, 0));
        xbVar.setTag(R.id.fit_width_tag, 1);
        xbVar.setTypeface(null);
        op7.i(xbVar);
        if (i2 > 0) {
            xbVar.setMaxWidth(i2);
        }
        q(xbVar, dve.o(-1, -2));
    }

    public final void p(View view) {
        if (view == null) {
            return;
        }
        view.setTag(R.id.fit_width_tag, 1);
        q(view, dve.o(-1, -2));
    }

    public final void q(View view, LinearLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        LinearLayout linearLayout = this.B;
        if (linearLayout != null) {
            linearLayout.addView(view, layoutParams);
        } else {
            this.D.a(view, layoutParams);
        }
    }

    public final void r() {
        this.t0 = true;
        this.D.getSwipeBack().b(true);
    }

    public final void t() {
        if (this.e == null || this.D.getItemsCount() <= 0) {
            return;
        }
        View childAt = this.D.M.getChildAt(r2.getItemsCount() - 1);
        if (childAt instanceof a8) {
            gn textView = ((a8) childAt).getTextView();
            textView.setMaxWidth(textView.getPaddingRight() + textView.getPaddingLeft() + ei5.a(textView.getText(), textView.getPaint()));
        }
    }

    public final void u() {
        if (this.t0) {
            this.t0 = false;
            return;
        }
        vv5 vv5Var = this.m;
        if (vv5Var != null) {
            vv5Var.dismiss();
            return;
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void v(ViewGroup viewGroup) {
        xv5 xv5Var = this.x;
        if (xv5Var == null) {
            return;
        }
        this.x = null;
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(xv5Var.x, 0.0f);
        this.s0 = ofFloat;
        ofFloat.addUpdateListener(new ah4(xv5Var, (byte) 17));
        this.s0.addListener(new i8(this, xv5Var, viewGroup, (byte) 8));
        boolean z = this.L;
        ValueAnimator valueAnimator2 = this.s0;
        if (z) {
            valueAnimator2.setDuration(380L);
            this.s0.setInterpolator(r53.h);
        } else {
            valueAnimator2.setDuration(150L);
        }
        this.s0.start();
    }

    public final View x(int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.A == null) {
            return null;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.A) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
        }
        int i2 = 0;
        while (i2 < this.A.getChildCount() - 1) {
            View childAt = i2 == this.A.getChildCount() + (-1) ? this.D : this.A.getChildAt(i2);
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

    public final int y() {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
        int i = 0;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null && this.A == null) {
            return 0;
        }
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == this.A) {
            return actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        }
        int i2 = 0;
        while (i < this.A.getChildCount() - 1) {
            View childAt = i == this.A.getChildCount() + (-1) ? this.D : this.A.getChildAt(i);
            if (childAt instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                i2 = ((ActionBarPopupWindow$ActionBarPopupWindowLayout) childAt).getItemsCount() + i2;
            }
            i++;
        }
        return i2;
    }

    public final a8 z() {
        LinearLayout linearLayout = this.B;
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.D;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout == null || actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() <= 0) {
            return null;
        }
        View childAt2 = this.D.M.getChildAt(r1.getItemsCount() - 1);
        if (childAt2 instanceof a8) {
            return (a8) childAt2;
        }
        return null;
    }

    public bw5(ViewGroup viewGroup, wqb wqbVar, View view, boolean z, boolean z2, boolean z3) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.z = new Rect();
        this.J = true;
        this.K = -4;
        this.U = 1.0f;
        this.n0 = new int[2];
        this.w0 = new int[2];
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        this.a = viewGroup;
        this.d = wqbVar;
        this.e = viewGroup.getContext();
        this.f = view;
        this.s = ((double) hm.B(brb.v0(brb.d6, wqbVar))) > 0.705d ? (short) 102 : (short) 51;
        this.E = z;
        this.F = z2;
        this.G = z3;
        C();
    }

    public bw5(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, wqb wqbVar) {
        this.i = (byte) 5;
        this.o = new float[2];
        this.t = true;
        this.w = true;
        this.z = new Rect();
        this.J = true;
        this.K = -4;
        this.U = 1.0f;
        this.n0 = new int[2];
        this.w0 = new int[2];
        Context context = actionBarPopupWindow$ActionBarPopupWindowLayout.getContext();
        this.e = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.B = linearLayout;
        linearLayout.setOrientation(1);
        this.d = wqbVar;
    }
}

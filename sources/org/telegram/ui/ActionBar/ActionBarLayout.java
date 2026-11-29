package org.telegram.ui.ActionBar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.Property;
import android.util.SparseIntArray;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ActionBarLayout extends FrameLayout implements qm5, im4 {
    public static Drawable w1;
    public static Drawable x1;
    public static Paint y1;
    public boolean A0;
    public boolean B0;
    public long C0;
    public boolean D0;
    public a E;
    public int E0;
    public yy0 F;
    public Runnable F0;
    public uy0 G;
    public Runnable G0;
    public k6 H;
    public boolean H0;
    public e I;
    public View I0;
    public e J;
    public boolean J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public l6 K0;
    public AnimatorSet L;
    public float L0;
    public final DecelerateInterpolator M;
    public long M0;
    public final OvershootInterpolator N;
    public String N0;
    public final AccelerateDecelerateInterpolator O;
    public int O0;
    public float P;
    public p16 P0;
    public boolean Q;
    public mm5 Q0;
    public boolean R;
    public final Activity R0;
    public int S;
    public final boolean S0;
    public int T;
    public boolean T0;
    public boolean U;
    public boolean U0;
    public VelocityTracker V;
    public List V0;
    public boolean W;
    public List W0;
    public final Rect X0;
    public boolean Y0;
    public Runnable Z0;
    public boolean a;
    public boolean a0;
    public int a1;
    public boolean b;
    public boolean b0;
    public boolean b1;
    public Window c;
    public final ArrayList c0;
    private final Path c1;
    public Runnable d;
    public final ArrayList d0;
    public final float[] d1;
    public Runnable e;
    public final om5 e0;
    public boolean e1;
    public boolean f;
    public s57 f0;
    public final int[] f1;
    public s57 g0;
    public boolean g1;
    public boolean h;
    public uv1 h0;
    public int h1;
    public final ArrayList i0;
    public final mn i1;
    public ArrayList j0;
    public boolean j1;
    public final ArrayList k0;
    public boolean k1;
    public int[] l0;
    public boolean l1;
    public int[] m0;
    public float m1;
    public boolean n;
    public int[] n0;
    public boolean n1;
    public int[] o0;
    public AnimatorSet o1;
    public int p0;
    public ArrayList p1;
    public xv1 q0;
    public final i6 q1;
    public ColorDrawable r;
    public AnimatorSet r0;
    public boolean r1;
    public b s;
    public final qo s0;
    public int s1;
    public float t0;
    public t5d t1;
    public boolean u0;
    public gs5 u1;
    public arb v0;
    public gs5 v1;
    public b w;
    public boolean w0;
    public b x;
    public boolean x0;
    public ls3 y;
    public int y0;
    public boolean z0;

    public ActionBarLayout(Context context, boolean z) {
        super(context);
        this.M = new DecelerateInterpolator(1.5f);
        this.N = new OvershootInterpolator(1.02f);
        this.O = new AccelerateDecelerateInterpolator();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        om5 om5Var = new om5();
        om5Var.b = new SparseIntArray();
        om5Var.c = new int[]{brb.rb, brb.ub, brb.vb, brb.wb, brb.Rc, brb.tb};
        this.e0 = om5Var;
        this.i0 = new ArrayList();
        this.k0 = new ArrayList();
        this.s0 = new qo((int[]) null);
        this.X0 = new Rect();
        this.a1 = -1;
        this.c1 = new Path();
        this.d1 = new float[8];
        this.f1 = new int[2];
        this.i1 = new mn(280L, this, r53.h);
        this.p1 = new ArrayList();
        this.q1 = new i6(this, (byte) 3);
        gs5 gs5Var = gs5.e;
        this.u1 = gs5Var;
        this.v1 = gs5Var;
        this.R0 = (Activity) context;
        this.S0 = z;
        if (x1 == null) {
            x1 = getResources().getDrawable(R.drawable.layer_shadow);
            w1 = getResources().getDrawable(R.drawable.header_shadow).mutate();
            y1 = new Paint();
        }
        m0 m0Var = new m0(this, (byte) 1);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(this, m0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void E(ArrayList arrayList, View view) {
        if (view instanceof im4) {
            arrayList.addAll(((im4) view).D());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                E(arrayList, viewGroup.getChildAt(i));
            }
        }
    }

    public static View s(ViewGroup viewGroup, float f, float f2) {
        View s;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                Rect rect = hm.Q;
                childAt.getHitRect(rect);
                if (!rect.contains((int) f, (int) f2)) {
                    continue;
                } else {
                    if (childAt.canScrollHorizontally(-1)) {
                        return childAt;
                    }
                    if ((childAt instanceof ViewGroup) && (s = s((ViewGroup) childAt, f - rect.left, f2 - rect.top)) != null) {
                        return s;
                    }
                }
            }
        }
        return null;
    }

    public static boolean x(int i, int i2, int i3) {
        if (i != brb.g5 && i != brb.Rc && i != brb.Ie) {
            if (i != brb.ub && i != brb.vb && i != brb.wb && i != brb.Ee && i != brb.Fe && i != brb.Ge && i != brb.He) {
                return true;
            }
            if (i2 != 0 && i3 != 0) {
                return true;
            }
        }
        return false;
    }

    public final int A() {
        View rootView = getRootView();
        Rect rect = this.X0;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        return Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? hm.m : 0)) - hm.o1(rootView)) - (rect.bottom - rect.top));
    }

    public final boolean B() {
        return this.k1 && this.l1;
    }

    public final void C() {
        for (int i = 0; i < this.V0.size(); i++) {
            if (((e) this.V0.get(i)).getFragmentView() != null) {
                try {
                    ((e) this.V0.get(i)).onThemeColorsChanged();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // im4
    public final List D() {
        e lastFragment = getLastFragment();
        if (lastFragment == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        if (lastFragment instanceof im4) {
            arrayList.addAll(((im4) lastFragment).D());
        }
        E(arrayList, lastFragment.getFragmentView());
        return arrayList;
    }

    public final void F(boolean z) {
        I();
        L();
        Runnable runnable = this.d;
        if (runnable != null) {
            hm.r(runnable);
            this.d = null;
        }
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            if (z) {
                animatorSet.cancel();
            }
            this.L = null;
        }
        l6 l6Var = this.K0;
        if (l6Var != null) {
            hm.r(l6Var);
            this.K0 = null;
        }
        setAlpha(1.0f);
        this.s.setAlpha(1.0f);
        this.s.setScaleX(1.0f);
        this.s.setScaleY(1.0f);
        this.w.setAlpha(1.0f);
        this.w.setScaleX(1.0f);
        this.w.setScaleY(1.0f);
    }

    public final void G() {
        eoa eoaVar;
        a aVar;
        if (this.b0 || this.R || h() || this.V0.isEmpty()) {
            return;
        }
        mc5 mc5Var = mc5.f0;
        if (mc5Var != null && mc5Var.y) {
            mc5Var.f(false);
            return;
        }
        if (!h0() && (aVar = this.E) != null && !aVar.z()) {
            a aVar2 = this.E;
            if (aVar2.o0) {
                aVar2.p(true);
                return;
            }
        }
        e eVar = (e) bq1.m(1, this.V0);
        if (h0() || (eoaVar = eVar.simpleActionBar) == null || !eoaVar.F()) {
            k6 k6Var = this.H;
            if ((k6Var == null || k6Var.onBackPressed(true)) && ((e) bq1.m(1, this.V0)).onBackPressed(true) && !this.V0.isEmpty()) {
                j(true, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r5.U == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H(float f, float f2) {
        k6 k6Var;
        eoa eoaVar;
        if (this.U) {
            AnimatorSet animatorSet = this.o1;
            if (animatorSet != null) {
                animatorSet.end();
                this.o1 = null;
            }
            return false;
        }
        if (!this.k1 && !this.j1 && !this.b0 && !this.R && !h() && this.V0.size() > 1 && !w() && ((k6Var = this.H) == null || !k6Var.hasShownSheet())) {
            e eVar = (e) bq1.m(1, this.V0);
            if (eVar.onBackPressed(false) && (((eoaVar = eVar.simpleActionBar) == null || (eoaVar.a0 == null && (eoaVar.M || !eoaVar.L))) && !eVar.hasShownSheet() && eVar.canBeginSlide())) {
                this.l1 = false;
                this.k1 = true;
                this.j1 = true;
                this.n1 = f < ((float) hm.q.x) / 2.0f;
                this.m1 = f2;
                Q();
                Activity activity = this.R0;
                if (activity != null && activity.getCurrentFocus() != null) {
                    hm.t1(activity.getCurrentFocus());
                }
                eVar.onBeginSlide();
                return true;
            }
        }
        return false;
    }

    public final void I() {
        if (!this.a0 || this.F0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            this.L = null;
            animatorSet.cancel();
        }
        this.a0 = false;
        this.b0 = false;
        this.C0 = 0L;
        this.I = null;
        this.J = null;
        Runnable runnable = this.F0;
        this.F0 = null;
        if (runnable != null) {
            runnable.run();
        }
        g();
        g();
    }

    public final void J(String str) {
        Runnable runnable = this.Z0;
        if (runnable != null) {
            runnable.run();
        }
        ArrayList arrayList = dp5.z().f;
        for (int i = 0; i < arrayList.size(); i++) {
            ((ln) arrayList.get(i)).z0 = 0;
        }
        f(str);
    }

    public final void K() {
        Iterator it = this.V0.iterator();
        while (it.hasNext()) {
            ((e) it.next()).onLowMemory();
        }
    }

    public final void L() {
        Runnable runnable;
        if (!this.a0 || (runnable = this.G0) == null) {
            return;
        }
        this.a0 = false;
        this.b0 = false;
        this.C0 = 0L;
        this.I = null;
        this.J = null;
        this.G0 = null;
        runnable.run();
        g();
    }

    public final void M() {
        if (!this.V0.isEmpty()) {
            ((e) bq1.m(1, this.V0)).onPause();
        }
        k6 k6Var = this.H;
        if (k6Var != null) {
            k6Var.onPause();
        }
    }

    public final void N() {
        if (!this.V0.isEmpty()) {
            ((e) bq1.m(1, this.V0)).onResume();
        }
        k6 k6Var = this.H;
        if (k6Var != null) {
            k6Var.onResume();
        }
    }

    public final void O(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        List list = this.V0;
        if (z) {
            if (list.size() >= 2) {
                ((e) bq1.m(1, this.V0)).prepareFragmentToSlide(true, false);
                e eVar = (e) bq1.m(2, this.V0);
                eVar.prepareFragmentToSlide(false, false);
                eVar.onPause();
                View view = eVar.fragmentView;
                if (view != null && (viewGroup2 = (ViewGroup) view.getParent()) != null) {
                    eVar.onRemoveFromParent();
                    viewGroup2.removeViewInLayout(eVar.fragmentView);
                }
                a aVar = eVar.actionBar;
                if (aVar != null && aVar.L && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    viewGroup.removeViewInLayout(eVar.actionBar);
                }
                eVar.detachSheets();
            }
        } else {
            if (list.size() < 2) {
                f("onSlideAnimationEnd exit");
                return;
            }
            e eVar2 = (e) bq1.m(1, this.V0);
            eVar2.prepareFragmentToSlide(true, false);
            eVar2.onPause();
            eVar2.onFragmentDestroy();
            eVar2.setParentLayout(null);
            List list2 = this.V0;
            list2.remove(list2.size() - 1);
            J("onSlideAnimationEnd");
            b bVar = this.s;
            bVar.setAlpha(1.0f);
            b bVar2 = this.w;
            this.s = bVar2;
            this.w = bVar;
            bringChildToFront(bVar2);
            View view2 = this.x;
            if (view2 != null) {
                bringChildToFront(view2);
            }
            if (this.V0.size() > 0) {
                e eVar3 = (e) bq1.m(1, this.V0);
                this.E = eVar3.actionBar;
                eVar3.onResume();
                eVar3.onBecomeFullyVisible();
                eVar3.prepareFragmentToSlide(false, false);
            }
        }
        this.w.setVisibility(4);
        this.R = false;
        this.U = false;
        this.s.setTranslationX(0.0f);
        this.w.setTranslationX(0.0f);
        this.s.setLayerType(0, null);
        setInnerTranslationX(0.0f);
    }

    public final void P(Canvas canvas, ViewGroup viewGroup) {
        if (this.F == null || getHeight() >= viewGroup.getHeight()) {
            return;
        }
        canvas.save();
        canvas.translate(this.F.getX() + getX(), this.F.getY() + getY());
        this.F.draw(canvas);
        canvas.restore();
    }

    public final void Q() {
        byte b = 0;
        this.Q = false;
        this.R = true;
        this.w.setVisibility(0);
        this.W = false;
        e eVar = (e) bq1.m(2, this.V0);
        View view = eVar.fragmentView;
        if (view == null && (view = eVar.performCreateView(this.R0)) != null && eVar.isSupportEdgeToEdge() && eVar.drawEdgeNavigationBar()) {
            h6 h6Var = new h6(eVar, b);
            WeakHashMap weakHashMap = lkc.a;
            dkc.i(view, h6Var);
            this.w.invalidate();
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            eVar.onRemoveFromParent();
            viewGroup.removeView(view);
        }
        this.w.addView(view);
        this.w.setShouldHandleBottomInsets(eVar.getEdgeToEdgeSupportMode());
        this.w.setDrawNavigationBar(eVar.drawEdgeNavigationBar());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.topMargin = 0;
        view.setLayoutParams(layoutParams);
        a aVar = eVar.actionBar;
        if (aVar != null && aVar.L) {
            hm.B2(aVar);
            if (this.J0) {
                eVar.actionBar.setOccupyStatusBar(false);
            }
            this.w.addView(eVar.actionBar);
        }
        eVar.setTitleOverlayTextIfActionBarAttached(this.N0, this.O0, this.P0);
        eVar.attachSheets(this.w);
        if (!eVar.hasOwnBackground && view.getBackground() == null) {
            asb.h(brb.d6, null, view);
        }
        eVar.onResume();
        if (this.r0 != null) {
            this.j0 = eVar.getThemeDescriptions();
        }
        this.s.setLayerType(2, null);
        ((e) bq1.m(1, this.V0)).prepareFragmentToSlide(true, true);
        eVar.prepareFragmentToSlide(false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0257  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R(nm5 nm5Var) {
        mm5 mm5Var;
        ArrayList arrayList;
        su3 su3Var;
        e eVar;
        int i;
        int i2;
        LaunchActivity launchActivity;
        Dialog dialog;
        e eVar2 = nm5Var.a;
        boolean z = nm5Var.b;
        boolean z2 = nm5Var.c;
        boolean z3 = nm5Var.d;
        boolean z4 = nm5Var.e;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = nm5Var.f;
        byte b = 0;
        if (eVar2 == null || h() || !(((mm5Var = this.Q0) == null || !z3 || mm5Var.l(this, nm5Var)) && eVar2.onFragmentCreate())) {
            return false;
        }
        su3 edgeToEdgeSupportMode = eVar2.getEdgeToEdgeSupportMode();
        su3 su3Var2 = su3.a;
        byte b2 = 1;
        boolean z5 = edgeToEdgeSupportMode != su3Var2;
        boolean drawEdgeNavigationBar = eVar2.drawEdgeNavigationBar();
        e lastFragment = getLastFragment();
        Dialog visibleDialog = lastFragment != null ? lastFragment.getVisibleDialog() : null;
        if (visibleDialog == null && (launchActivity = LaunchActivity.H1) != null) {
            ArrayList arrayList2 = launchActivity.D0;
            int size = arrayList2.size() - 1;
            while (true) {
                if (size < 0) {
                    dialog = null;
                    break;
                }
                dialog = (Dialog) arrayList2.get(size);
                if (dialog.isShowing()) {
                    break;
                }
                size--;
            }
            if (dialog != null) {
                ArrayList arrayList3 = LaunchActivity.H1.D0;
                int size2 = arrayList3.size() - 1;
                while (true) {
                    if (size2 < 0) {
                        visibleDialog = null;
                        break;
                    }
                    Dialog dialog2 = (Dialog) arrayList3.get(size2);
                    if (dialog2.isShowing()) {
                        visibleDialog = dialog2;
                        break;
                    }
                    size2--;
                }
            }
        }
        if (lastFragment != null && visibleDialog != null && visibleDialog.isShowing() && ((visibleDialog instanceof o22) || (visibleDialog instanceof wx0))) {
            ch0 ch0Var = new ch0();
            ch0Var.a = true;
            lastFragment.showAsSheet(eVar2, ch0Var);
            return true;
        }
        if (f21.a) {
            fd4.b("present fragment " + eVar2.getClass().getSimpleName() + " args=" + eVar2.getArguments());
        }
        int i3 = 0;
        while (true) {
            arrayList = lfb.y1;
            if (i3 >= arrayList.size()) {
                break;
            }
            ((lfb) arrayList.get(i3)).o(false);
            i3++;
        }
        arrayList.clear();
        yy0 yy0Var = this.F;
        if (yy0Var != null && !yy0Var.c) {
            LaunchActivity.K();
        }
        if (this.h && this.b0) {
            Runnable runnable = this.e;
            if (runnable != null) {
                hm.r(runnable);
                this.e = null;
            }
            j(false, true);
        }
        eVar2.setInPreviewMode(z4);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout2.getParent() != null) {
                ((ViewGroup) this.K.getParent()).removeView(this.K);
            }
            this.K = null;
        }
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        eVar2.setInMenuMode(actionBarPopupWindow$ActionBarPopupWindowLayout != null);
        Activity activity = this.R0;
        if (activity.getCurrentFocus() != null && eVar2.hideKeyboardOnShow() && !z4) {
            hm.t1(activity.getCurrentFocus());
        }
        boolean z6 = z4 || (!z2 && ye7.f1().getBoolean("view_animations", true));
        if (this.V0.isEmpty()) {
            su3Var = su3Var2;
            eVar = null;
        } else {
            su3Var = su3Var2;
            eVar = (e) bq1.m(1, this.V0);
        }
        eVar2.setParentLayout(this);
        View view = eVar2.fragmentView;
        if (view == null) {
            view = eVar2.performCreateView(activity);
            if (view != null && eVar2.isSupportEdgeToEdge() && eVar2.drawEdgeNavigationBar()) {
                h6 h6Var = new h6(eVar2, b2);
                WeakHashMap weakHashMap = lkc.a;
                dkc.i(view, h6Var);
                this.w.invalidate();
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                eVar2.onRemoveFromParent();
                viewGroup.removeView(view);
            }
        }
        this.w.addView(view);
        b bVar = this.w;
        if (z4) {
            edgeToEdgeSupportMode = su3Var;
        }
        bVar.setShouldHandleBottomInsets(edgeToEdgeSupportMode);
        this.w.setDrawNavigationBar(!z4 && drawEdgeNavigationBar);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            this.w.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            i = hm.L(24.0f) + actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.topMargin = ((getMeasuredHeight() - hm.n) - i) - hm.L(6.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setLayoutParams(layoutParams);
        } else {
            i = 0;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        if (z4) {
            int previewHeight = eVar2.getPreviewHeight();
            int i4 = hm.m;
            if (previewHeight > 0) {
                i2 = 2;
                if (previewHeight < getMeasuredHeight() - i4) {
                    layoutParams2.height = previewHeight;
                    layoutParams2.topMargin = (((getMeasuredHeight() - i4) - previewHeight) / 2) + i4;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                        layoutParams2.bottomMargin = mk9.w(8.0f, i, layoutParams2.bottomMargin);
                    }
                    int L = hm.L(8.0f);
                    layoutParams2.leftMargin = L;
                    layoutParams2.rightMargin = L;
                }
            } else {
                i2 = 2;
            }
            int L2 = hm.L(actionBarPopupWindow$ActionBarPopupWindowLayout != null ? 0.0f : 24.0f);
            layoutParams2.bottomMargin = L2;
            layoutParams2.topMargin = L2;
            int i5 = hm.m;
            int i6 = L2 + i5;
            layoutParams2.topMargin = i6;
            if (z5) {
                layoutParams2.topMargin = i6 + i5;
            }
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            }
            int L3 = hm.L(8.0f);
            layoutParams2.leftMargin = L3;
            layoutParams2.rightMargin = L3;
        } else {
            i2 = 2;
            layoutParams2.leftMargin = 0;
            layoutParams2.rightMargin = 0;
            layoutParams2.bottomMargin = 0;
            layoutParams2.topMargin = 0;
        }
        view.setLayoutParams(layoutParams2);
        a aVar = eVar2.actionBar;
        if (aVar != null && aVar.L) {
            if (this.J0) {
                aVar.setOccupyStatusBar(false);
            }
            hm.B2(eVar2.actionBar);
            this.w.addView(eVar2.actionBar);
        }
        eVar2.setTitleOverlayTextIfActionBarAttached(this.N0, this.O0, this.P0);
        eVar2.attachSheets(this.w);
        this.V0.add(eVar2);
        J("presentFragment");
        eVar2.onResume();
        this.E = eVar2.actionBar;
        if (!eVar2.hasOwnBackground && view.getBackground() == null) {
            asb.h(brb.d6, null, view);
        }
        b bVar2 = this.s;
        b bVar3 = this.w;
        this.s = bVar3;
        this.w = bVar2;
        bVar3.setVisibility(0);
        setInnerTranslationX(0.0f);
        this.s.setTranslationY(0.0f);
        if (z4) {
            if (!(eVar2 instanceof zv1)) {
                float L4 = hm.L(actionBarPopupWindow$ActionBarPopupWindowLayout == null ? 24.0f : 12.0f);
                yj yjVar = blc.a;
                view.setOutlineProvider(new zkc(0, L4));
            } else if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                view.setOutlineProvider(new m6());
            } else {
                float L5 = hm.L(29.0f);
                yj yjVar2 = blc.a;
                view.setOutlineProvider(new zkc(0, L5));
            }
            view.setClipToOutline(true);
            view.setElevation(hm.L(4.0f));
            if (Build.VERSION.SDK_INT >= 28) {
                view.setOutlineSpotShadowColor(-1342177280);
                view.setOutlineAmbientShadowColor(-1342177280);
            }
            ColorDrawable colorDrawable = this.r;
            if (colorDrawable == null) {
                colorDrawable = new ColorDrawable(771751936);
                this.r = colorDrawable;
            }
            colorDrawable.setAlpha(0);
            brb.r0.setAlpha(0);
        }
        bringChildToFront(this.s);
        b bVar4 = this.x;
        if (bVar4 != null) {
            bringChildToFront(bVar4);
        }
        if (!z6) {
            V(eVar, z);
            View view2 = this.I0;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        if (this.r0 != null) {
            this.j0 = eVar2.getThemeDescriptions();
        }
        if (!z6 && !z4) {
            View view3 = this.I0;
            if (view3 != null) {
                view3.setAlpha(1.0f);
                this.I0.setVisibility(0);
            }
            if (eVar != null) {
                eVar.onTransitionAnimationStart(false, false);
                eVar.onTransitionAnimationEnd(false, false);
            }
            eVar2.onTransitionAnimationStart(true, false);
            eVar2.onTransitionAnimationEnd(true, false);
            eVar2.onBecomeFullyVisible();
            return true;
        }
        if (this.H0 && this.V0.size() == 1) {
            V(eVar, z);
            this.C0 = System.currentTimeMillis();
            this.a0 = true;
            this.G0 = new bg2(eVar, eVar2, (byte) 21);
            ArrayList arrayList4 = new ArrayList();
            int i7 = i2;
            float[] fArr = new float[i7];
            // fill-array-data instruction
            fArr[0] = 0.0f;
            fArr[1] = 1.0f;
            Property property = View.ALPHA;
            arrayList4.add(ObjectAnimator.ofFloat(this, (Property<ActionBarLayout, Float>) property, fArr));
            float[] fArr2 = new float[i7];
            // fill-array-data instruction
            fArr2[0] = 0.9f;
            fArr2[1] = 1.0f;
            arrayList4.add(ObjectAnimator.ofFloat(this, (Property<ActionBarLayout, Float>) View.SCALE_X, fArr2));
            float[] fArr3 = new float[i7];
            // fill-array-data instruction
            fArr3[0] = 0.9f;
            fArr3[1] = 1.0f;
            arrayList4.add(ObjectAnimator.ofFloat(this, (Property<ActionBarLayout, Float>) View.SCALE_Y, fArr3));
            View view4 = this.I0;
            if (view4 != null) {
                view4.setVisibility(0);
                float[] fArr4 = new float[i7];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                arrayList4.add(ObjectAnimator.ofFloat(this.I0, (Property<View, Float>) property, fArr4));
            }
            if (eVar != null) {
                eVar.onTransitionAnimationStart(false, false);
            }
            eVar2.onTransitionAnimationStart(true, false);
            AnimatorSet animatorSet = new AnimatorSet();
            this.L = animatorSet;
            animatorSet.playTogether(arrayList4);
            this.L.setInterpolator(r53.h);
            this.L.setDuration(200L);
            this.L.addListener(new j6(this, (byte) 1));
            this.L.start();
            return true;
        }
        this.b0 = z4;
        this.C0 = System.currentTimeMillis();
        this.a0 = true;
        qc7 qc7Var = new qc7(this, z4, actionBarPopupWindow$ActionBarPopupWindowLayout, z, eVar, eVar2);
        e eVar3 = eVar;
        this.G0 = qc7Var;
        boolean needDelayOpenAnimation = eVar2.needDelayOpenAnimation();
        boolean z7 = !needDelayOpenAnimation;
        if (!needDelayOpenAnimation) {
            if (eVar3 != null) {
                eVar3.onTransitionAnimationStart(false, false);
            }
            eVar2.onTransitionAnimationStart(true, false);
        }
        this.Y0 = false;
        this.J = eVar3;
        this.I = eVar2;
        AnimatorSet onCustomTransitionAnimation = !z4 ? eVar2.onCustomTransitionAnimation(true, new i6(this, (byte) 5)) : null;
        if (onCustomTransitionAnimation != null) {
            if (!z4 && ((this.s.b || this.w.b) && eVar3 != null)) {
                eVar3.saveKeyboardPositionBeforeTransition();
            }
            this.L = onCustomTransitionAnimation;
            return true;
        }
        this.s.setAlpha(0.0f);
        b bVar5 = this.s;
        if (z4) {
            bVar5.setTranslationX(0.0f);
            this.s.setScaleX(0.9f);
            this.s.setScaleY(0.9f);
        } else {
            bVar5.setTranslationX(48.0f);
            this.s.setScaleX(1.0f);
            this.s.setScaleY(1.0f);
        }
        if (!this.s.b && !this.w.b) {
            if (!eVar2.needDelayOpenAnimation()) {
                g0(true, true, z4);
                return true;
            }
            p6 p6Var = new p6(this, eVar2, z4, b);
            this.e = p6Var;
            hm.d3(p6Var, 200L);
            return true;
        }
        if (eVar3 != null && !z4) {
            eVar3.saveKeyboardPositionBeforeTransition();
        }
        this.d = new n6(this, z7, eVar3, eVar2, z4);
        if (eVar2.needDelayOpenAnimation()) {
            this.e = new o6(this, eVar3, eVar2, z4);
        }
        hm.d3(this.d, 250L);
        return true;
    }

    public final boolean S(e eVar) {
        return R(new nm5(eVar));
    }

    public final boolean T(e eVar, boolean z) {
        nm5 nm5Var = new nm5(eVar);
        nm5Var.b = z;
        return R(nm5Var);
    }

    public final boolean U(e eVar, boolean z, boolean z2) {
        nm5 nm5Var = new nm5(eVar);
        nm5Var.b = z;
        nm5Var.c = z2;
        nm5Var.d = true;
        nm5Var.e = false;
        return R(nm5Var);
    }

    public final void V(e eVar, boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (eVar == null) {
            return;
        }
        eVar.onBecomeFullyHidden();
        eVar.onPause();
        if (z) {
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
            this.V0.remove(eVar);
            J("presentFragmentInternalRemoveOld");
        } else {
            View view = eVar.fragmentView;
            if (view != null && (viewGroup2 = (ViewGroup) view.getParent()) != null) {
                eVar.onRemoveFromParent();
                try {
                    viewGroup2.removeViewInLayout(eVar.fragmentView);
                } catch (Exception e) {
                    fd4.g(e, true);
                    try {
                        viewGroup2.removeView(eVar.fragmentView);
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                }
            }
            a aVar = eVar.actionBar;
            if (aVar != null && aVar.L && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                viewGroup.removeViewInLayout(eVar.actionBar);
            }
            eVar.detachSheets();
        }
        this.w.setVisibility(4);
    }

    public final void W(boolean z, boolean z2) {
        if (this.a0 || this.R) {
            this.z0 = true;
            this.A0 = z;
            this.B0 = z2;
            return;
        }
        int size = this.V0.size();
        if (!z) {
            size--;
        }
        if (this.h) {
            size--;
        }
        for (int i = 0; i < size; i++) {
            ((e) this.V0.get(i)).clearViews();
            ((e) this.V0.get(i)).setParentLayout(this);
        }
        mm5 mm5Var = this.Q0;
        if (mm5Var != null) {
            mm5Var.b(this, z);
        }
        if (z2) {
            e0();
        }
    }

    public final void X() {
        W(true, true);
    }

    public final void Y() {
        this.s.removeAllViews();
        this.w.removeAllViews();
        this.E = null;
        this.I = null;
        this.J = null;
    }

    public final void Z() {
        byte b;
        while (true) {
            b = 0;
            if (this.V0.size() <= 0) {
                break;
            } else {
                d0((e) this.V0.get(0), false);
            }
        }
        View view = this.I0;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(180L).withEndAction(new i6(this, b)).start();
        }
    }

    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            int[] iArr = new int[arrayList.size()];
            this.d0.add(iArr);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                iArr[i] = ((csb) arrayList.get(i)).c();
            }
        }
    }

    public final void a0(int i) {
        if (i < 0 || i >= getFragmentStack().size()) {
            return;
        }
        c0((e) getFragmentStack().get(i), false);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        t5d t5dVar = this.t1;
        if (t5dVar != null) {
            m(view, t5dVar);
        }
    }

    public final boolean b(int i, e eVar) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        mm5 mm5Var = this.Q0;
        if ((mm5Var != null && !mm5Var.h(eVar, this)) || !eVar.onFragmentCreate() || this.V0.contains(eVar)) {
            return false;
        }
        eVar.setParentLayout(this);
        Activity activity = this.R0;
        byte b = 1;
        if (i == -1 || i == -2) {
            if (!this.V0.isEmpty()) {
                e eVar2 = (e) bq1.m(1, this.V0);
                eVar2.onPause();
                a aVar = eVar2.actionBar;
                if (aVar != null && aVar.L && (viewGroup2 = (ViewGroup) aVar.getParent()) != null) {
                    viewGroup2.removeView(eVar2.actionBar);
                }
                View view = eVar2.fragmentView;
                if (view != null && (viewGroup = (ViewGroup) view.getParent()) != null) {
                    eVar2.onRemoveFromParent();
                    viewGroup.removeView(eVar2.fragmentView);
                }
                eVar2.detachSheets();
            }
            this.V0.add(eVar);
            if (i != -2) {
                View view2 = eVar.fragmentView;
                if (view2 == null) {
                    view2 = eVar.performCreateView(activity);
                    if (view2 != null && eVar.isSupportEdgeToEdge() && eVar.drawEdgeNavigationBar()) {
                        h6 h6Var = new h6(eVar, b);
                        WeakHashMap weakHashMap = lkc.a;
                        dkc.i(view2, h6Var);
                        this.s.invalidate();
                    }
                } else {
                    ViewGroup viewGroup3 = (ViewGroup) view2.getParent();
                    if (viewGroup3 != null) {
                        eVar.onRemoveFromParent();
                        viewGroup3.removeView(view2);
                    }
                }
                if (!eVar.hasOwnBackground && view2.getBackground() == null) {
                    asb.h(brb.d6, null, view2);
                }
                this.s.addView(view2, dve.c(-1.0f, -1));
                this.s.setShouldHandleBottomInsets(eVar.getEdgeToEdgeSupportMode());
                this.s.setDrawNavigationBar(eVar.drawEdgeNavigationBar());
                a aVar2 = eVar.actionBar;
                if (aVar2 != null && aVar2.L) {
                    if (this.J0) {
                        aVar2.setOccupyStatusBar(false);
                    }
                    ViewGroup viewGroup4 = (ViewGroup) eVar.actionBar.getParent();
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(eVar.actionBar);
                    }
                    this.s.addView(eVar.actionBar);
                }
                eVar.setTitleOverlayTextIfActionBarAttached(this.N0, this.O0, this.P0);
                eVar.attachSheets(this.s);
                eVar.onResume();
                eVar.onTransitionAnimationEnd(false, true);
                eVar.onTransitionAnimationEnd(true, true);
                eVar.onBecomeFullyVisible();
            }
            J("addFragmentToStack " + i);
        } else {
            if (i == -3) {
                View view3 = eVar.fragmentView;
                if (view3 == null) {
                    view3 = eVar.performCreateView(activity);
                    if (view3 != null && eVar.isSupportEdgeToEdge() && eVar.drawEdgeNavigationBar()) {
                        h6 h6Var2 = new h6(eVar, b);
                        WeakHashMap weakHashMap2 = lkc.a;
                        dkc.i(view3, h6Var2);
                        this.s.invalidate();
                    }
                } else {
                    ViewGroup viewGroup5 = (ViewGroup) view3.getParent();
                    if (viewGroup5 != null) {
                        eVar.onRemoveFromParent();
                        viewGroup5.removeView(view3);
                    }
                }
                if (!eVar.hasOwnBackground && view3.getBackground() == null) {
                    asb.h(brb.d6, null, view3);
                }
                b bVar = this.s;
                bVar.addView(view3, Utilities.j(0, bVar.getChildCount(), 0), dve.c(-1.0f, -1));
                this.s.setShouldHandleBottomInsets(eVar.getEdgeToEdgeSupportMode());
                this.s.setDrawNavigationBar(eVar.drawEdgeNavigationBar());
                a aVar3 = eVar.actionBar;
                if (aVar3 != null && aVar3.L) {
                    if (this.J0) {
                        aVar3.setOccupyStatusBar(false);
                    }
                    ViewGroup viewGroup6 = (ViewGroup) eVar.actionBar.getParent();
                    if (viewGroup6 != null) {
                        viewGroup6.removeView(eVar.actionBar);
                    }
                    this.s.addView(eVar.actionBar);
                }
                eVar.setTitleOverlayTextIfActionBarAttached(this.N0, this.O0, this.P0);
                eVar.attachSheets(this.s);
                i = 0;
            }
            this.V0.add(i, eVar);
            J("addFragmentToStack");
        }
        if (!this.H0) {
            setVisibility(0);
            View view4 = this.I0;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        }
        return true;
    }

    public final void b0(e eVar) {
        c0(eVar, false);
    }

    public final void c(ArrayList arrayList) {
        if (arrayList != null) {
            this.i0.add(arrayList);
            int[] iArr = new int[arrayList.size()];
            this.c0.add(iArr);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                csb csbVar = (csb) arrayList.get(i);
                iArr[i] = csbVar.c();
                bsb bsbVar = csbVar.g;
                csbVar.g = null;
                if (bsbVar != null) {
                    ArrayList arrayList2 = this.k0;
                    if (!arrayList2.contains(bsbVar)) {
                        arrayList2.add(bsbVar);
                    }
                }
            }
        }
    }

    public final void c0(e eVar, boolean z) {
        if ((this.V0.size() > 0 && bq1.m(1, this.V0) == eVar) || (this.V0.size() > 1 && bq1.m(2, this.V0) == eVar)) {
            L();
            I();
        }
        f("removeFragmentFromStack " + z);
        if (this.H0 && this.V0.size() == 1 && hm.O1()) {
            j(true, false);
            return;
        }
        if (this.Q0 != null && this.V0.size() == 1 && hm.O1()) {
            this.Q0.k(this);
        }
        d0(eVar, eVar.allowFinishFragmentInsteadOfRemoveFromStack() && !z);
    }

    public final void d(boolean z) {
        Animator customSlideTransition;
        e eVar = !this.V0.isEmpty() ? (e) bq1.m(1, this.V0) : null;
        if (eVar == null) {
            return;
        }
        float x = this.s.getX();
        AnimatorSet animatorSet = new AnimatorSet();
        boolean shouldOverrideSlideTransition = eVar.shouldOverrideSlideTransition(false, z);
        b bVar = this.s;
        Property property = View.TRANSLATION_X;
        if (z) {
            int max = Math.max((int) ((320.0f / bVar.getMeasuredWidth()) * x), B() ? op7.q5 : op7.E1);
            if (!shouldOverrideSlideTransition) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.s, (Property<b, Float>) property, 0.0f);
                long j = max;
                animatorSet.playTogether(ofFloat.setDuration(j), ObjectAnimator.ofFloat(this, "innerTranslationX", 0.0f).setDuration(j));
                if (B()) {
                    animatorSet.setInterpolator(r53.h);
                }
            }
        } else {
            x = Math.abs(bVar.getMeasuredWidth() - x);
            int max2 = Math.max((int) ((200.0f / this.s.getMeasuredWidth()) * x), B() ? 380 : 50);
            if (!shouldOverrideSlideTransition) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.s, (Property<b, Float>) property, r5.getMeasuredWidth() + (this.k1 ? hm.L(56.0f) : 0));
                long j2 = max2;
                animatorSet.playTogether(ofFloat2.setDuration(j2), ObjectAnimator.ofFloat(this, "innerTranslationX", this.s.getMeasuredWidth()).setDuration(j2));
                if (B()) {
                    animatorSet.setInterpolator(r53.h);
                }
            }
        }
        Animator customSlideTransition2 = eVar.getCustomSlideTransition(false, z, x);
        if (customSlideTransition2 != null) {
            animatorSet.playTogether(customSlideTransition2);
        }
        e eVar2 = (e) bq1.m(2, this.V0);
        if (eVar2 != null && (customSlideTransition = eVar2.getCustomSlideTransition(false, z, x)) != null) {
            animatorSet.playTogether(customSlideTransition);
        }
        animatorSet.addListener(new y5(this, z));
        this.o1 = animatorSet;
        animatorSet.start();
        this.U = true;
    }

    public final void d0(e eVar, boolean z) {
        if (this.V0.contains(eVar)) {
            if (z && bq1.m(1, this.V0) == eVar) {
                eVar.finishFragment();
                return;
            }
            if (bq1.m(1, this.V0) == eVar && this.V0.size() > 1) {
                eVar.finishFragment(false);
                return;
            }
            eVar.onPause();
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
            this.V0.remove(eVar);
            J("removeFragmentFromStackInternal " + z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.F == null || u(true) <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, getHeight() - (this.F.getMeasuredHeight() + this.u1.d), getWidth(), getHeight(), this.F.getBackgroundPaint());
        }
        this.b1 = true;
        if (this.T0) {
            canvas2.save();
            float L = hm.L(24.0f);
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.c1.rewind();
            this.c1.addRoundRect(rectF, L, L, Path.Direction.CW);
            canvas2.clipPath(this.c1);
        }
        super.dispatchDraw(canvas2);
        if (this.T0) {
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        mm5 mm5Var = this.Q0;
        return (mm5Var != null && mm5Var.j()) || super.dispatchKeyEventPreIme(keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r3.d() != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r3.d() != null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        bh0 bh0Var;
        boolean z = motionEvent.getY() > ((float) ((getHeight() - u(true)) - this.u1.d));
        k6 k6Var = this.H;
        bh0 bh0Var2 = null;
        if (k6Var != null && k6Var.getLastSheet() != null) {
            bh0Var = this.H.getLastSheet();
            if (bh0Var.y()) {
            }
        }
        bh0Var = null;
        if (bh0Var == null && getLastFragment() != null && getLastFragment().getLastSheet() != null) {
            bh0Var = getLastFragment().getLastSheet();
            if (bh0Var.y()) {
            }
            if (bh0Var2 != null) {
                if (motionEvent.getAction() == 0) {
                    this.r1 = z;
                }
                if (!this.r1) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.r1 = false;
                    }
                    return bh0Var2.d().dispatchTouchEvent(motionEvent);
                }
            }
            if (motionEvent.getAction() != 1 || motionEvent.getAction() == 3) {
                this.r1 = false;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        bh0Var2 = bh0Var;
        if (bh0Var2 != null) {
        }
        if (motionEvent.getAction() != 1) {
        }
        this.r1 = false;
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x0275, code lost:
    
        if (r21.a1 != (-1)) goto L112;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0272  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        int i2;
        Canvas canvas2;
        int i3;
        b bVar;
        View childAt;
        int i4;
        int i5;
        Canvas canvas3;
        WindowInsets rootWindowInsets;
        float f;
        float min;
        uy0 uy0Var;
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingRight = getPaddingRight() + ((int) this.P);
        int paddingLeft = getPaddingLeft();
        int paddingLeft2 = getPaddingLeft() + width;
        if (view == this.w) {
            paddingLeft2 = hm.L(1.0f) + paddingRight;
        } else if (view == this.s) {
            i = paddingLeft2;
            i2 = paddingRight;
            int save = canvas.save();
            if (view != this.F || (uy0Var = this.G) == null) {
                canvas2 = canvas;
            } else {
                boolean z = this.b1;
                boolean z2 = this.e1;
                int width2 = getWidth();
                getY();
                getHeight();
                canvas2 = canvas;
                uy0Var.a(canvas2, z, z2, width2, 1.0f);
                this.b1 = false;
            }
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31 && !this.b && (paddingRight != 0 || this.a1 != -1)) {
                if (view != this.s) {
                    WindowInsets rootWindowInsets2 = getRootWindowInsets();
                    if (rootWindowInsets2 != null) {
                        RectF rectF = hm.P;
                        float f2 = paddingRight;
                        rectF.set(f2, 0.0f, getWidth() + paddingRight, getHeight());
                        if (B()) {
                            if (this.k1) {
                                f = 56.0f;
                                min = hm.R1(1.0f, hm.R1(0.9f, 0.85f, 1.0f - this.s.getAlpha()), Utilities.l(f2 / hm.N(56.0f)));
                            } else {
                                f = 56.0f;
                                min = 1.0f - Math.min(0.25f, (0.05f * f2) / hm.N(56.0f));
                            }
                            float j2 = (paddingRight <= hm.L(f) || this.U || !this.k1) ? Utilities.j(paddingRight, hm.L(f), 0) : f2;
                            if (!this.k1 || this.n1) {
                                canvas2.translate(-j2, 0.0f);
                                i = (int) (i + j2);
                            } else {
                                canvas2.translate(-j2, 0.0f);
                                rectF.set(f2, 0.0f, getWidth() + paddingRight, getHeight());
                                i = (int) (i + j2);
                            }
                            canvas2.scale(min, min, this.n1 ? rectF.right - hm.L(82.0f) : rectF.left + hm.L(82.0f), this.k1 ? this.m1 : rectF.centerY());
                        }
                        RoundedCorner roundedCorner = rootWindowInsets2.getRoundedCorner(0);
                        RoundedCorner roundedCorner2 = rootWindowInsets2.getRoundedCorner(1);
                        RoundedCorner roundedCorner3 = rootWindowInsets2.getRoundedCorner(2);
                        RoundedCorner roundedCorner4 = rootWindowInsets2.getRoundedCorner(3);
                        float radius = roundedCorner == null ? 0.0f : roundedCorner.getRadius();
                        float[] fArr = this.d1;
                        fArr[1] = radius;
                        fArr[0] = radius;
                        float radius2 = roundedCorner2 == null ? 0.0f : roundedCorner2.getRadius();
                        fArr[3] = radius2;
                        fArr[2] = radius2;
                        float radius3 = roundedCorner3 == null ? 0.0f : roundedCorner3.getRadius();
                        fArr[5] = radius3;
                        fArr[4] = radius3;
                        float radius4 = roundedCorner4 == null ? 0.0f : roundedCorner4.getRadius();
                        fArr[7] = radius4;
                        fArr[6] = radius4;
                        if (this.U0) {
                            float l = Utilities.l(Math.abs(paddingRight) / hm.N(12.0f));
                            fArr[0] = fArr[0] * l;
                            fArr[1] = fArr[1] * l;
                            fArr[6] = fArr[6] * l;
                            fArr[7] = fArr[7] * l;
                        }
                        this.c1.rewind();
                        this.c1.addRoundRect(rectF, fArr, Path.Direction.CW);
                        canvas2.clipPath(this.c1);
                    }
                } else if (view == this.w && (rootWindowInsets = getRootWindowInsets()) != null) {
                    RoundedCorner roundedCorner5 = rootWindowInsets.getRoundedCorner(0);
                    RoundedCorner roundedCorner6 = rootWindowInsets.getRoundedCorner(3);
                    i += Math.max(roundedCorner5 == null ? 0 : roundedCorner5.getRadius(), roundedCorner6 == null ? 0 : roundedCorner6.getRadius());
                    if (B()) {
                        i = getPaddingLeft() + width;
                    }
                }
            }
            int save2 = canvas2.save();
            if (!z() && !this.h) {
                canvas2.clipRect(i2, 0, i, getHeight());
            }
            if ((!this.h || this.b0) && view == (bVar = this.s) && (childAt = bVar.getChildAt(0)) != null) {
                this.r.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.r.draw(canvas2);
                if (this.K == null) {
                    int L = hm.L(32.0f);
                    int measuredWidth = (getMeasuredWidth() - L) / 2;
                    int translationY = (int) ((bVar.getTranslationY() + childAt.getTop()) - hm.L(12.0f));
                    brb.r0.setBounds(measuredWidth, translationY, L + measuredWidth, (L / 2) + translationY);
                    brb.r0.draw(canvas2);
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas2.restoreToCount(save2);
            i4 = paddingRight != 0 ? -1 : -1;
            i5 = this.a1;
            if (i5 == i4) {
                i5 = width - paddingRight;
            }
            if (view != this.s) {
                int b = owe.b((i5 * op7.d4) / hm.L(20.0f), 0, op7.d4);
                if (b > 0) {
                    int i6 = u(false) == 0 ? ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin : 0;
                    if (i3 < 31 || this.b) {
                        Drawable drawable = x1;
                        drawable.setBounds(paddingRight - drawable.getIntrinsicWidth(), view.getTop(), paddingRight, view.getBottom() + i6);
                        x1.setAlpha(b);
                        x1.draw(canvas2);
                    }
                }
            } else if (view == this.w) {
                y1.setColor(Color.argb((int) (owe.a(i5 / width, 0.0f, 0.8f) * 120.0f), 0, 0, 0));
                if (this.a1 != -1) {
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight() * 1.5f, y1);
                } else {
                    canvas3 = canvas;
                    canvas3.drawRect(i2, 0.0f, i, getHeight() * 1.5f, y1);
                }
                canvas3.restoreToCount(save);
                return drawChild;
            }
            canvas3 = canvas2;
            canvas3.restoreToCount(save);
            return drawChild;
        }
        i2 = paddingLeft;
        i = paddingLeft2;
        int save3 = canvas.save();
        if (view != this.F) {
        }
        canvas2 = canvas;
        i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31) {
            if (view != this.s) {
            }
        }
        int save22 = canvas2.save();
        if (!z()) {
            canvas2.clipRect(i2, 0, i, getHeight());
        }
        if (!this.h) {
        }
        this.r.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
        this.r.draw(canvas2);
        if (this.K == null) {
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas2.restoreToCount(save22);
        if (paddingRight != 0) {
        }
        i5 = this.a1;
        if (i5 == i4) {
        }
        if (view != this.s) {
        }
        canvas3 = canvas2;
        canvas3.restoreToCount(save3);
        return drawChild2;
    }

    public final void e(pm5 pm5Var, Runnable runnable) {
        arb arbVar;
        if (this.a0 || this.R) {
            this.u0 = true;
            this.v0 = pm5Var.a;
            this.x0 = pm5Var.c;
            this.y0 = pm5Var.b;
            this.w0 = pm5Var.g;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        AnimatorSet animatorSet = this.r0;
        Object obj = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.r0 = null;
        }
        int size = pm5Var.e ? 1 : this.V0.size();
        er6 er6Var = new er6((Object) this, size, (Object) pm5Var, (Object) runnable, (byte) 2);
        if (size < 1 || !pm5Var.f || !pm5Var.g) {
            er6Var.run();
            return;
        }
        if (pm5Var.m == null) {
            f0(null);
        }
        int i = pm5Var.b;
        if (i != -1 && (arbVar = pm5Var.a) != null) {
            arbVar.u(i);
            brb.x1(pm5Var.a, true, false, true, false, false);
        }
        arb arbVar2 = pm5Var.a;
        boolean z = pm5Var.c;
        if (runnable == null) {
            brb.t(arbVar2, true, z);
            er6Var.run();
            return;
        }
        c1 c1Var = new c1(er6Var, (byte) 3);
        int i2 = brb.a;
        if (arbVar2 == null) {
            c1Var.run();
            return;
        }
        ThemeEditorView themeEditorView = ThemeEditorView.p;
        if (themeEditorView != null) {
            themeEditorView.a();
        }
        try {
        } catch (Exception e) {
            e = e;
        }
        if (arbVar2.b == null && arbVar2.d == null) {
            if (!z) {
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.remove("theme");
                edit.apply();
            }
            brb.km.clear();
            brb.f0 = 0;
            brb.g0 = null;
            brb.d0 = null;
            brb.e0 = null;
            if (!z && brb.M == null) {
                brb.K = arbVar2;
                if (brb.I == brb.J) {
                    brb.T = 2000;
                    brb.U = SystemClock.elapsedRealtime();
                    hm.d3(new qi6((byte) 4), 2100L);
                }
            }
            brb.I = arbVar2;
            brb.r1(false, false);
            if (brb.M == null && !brb.Q) {
                ye7.t1(arbVar2.F).J4(arbVar2, arbVar2.i(false), z, false);
            }
            c1Var.run();
        }
        if (!z) {
            SharedPreferences.Editor edit2 = ye7.f1().edit();
            edit2.putString("theme", arbVar2.k());
            edit2.apply();
        }
        String[] strArr = new String[1];
        try {
            pd7 pd7Var = new pd7((Object) strArr, (Object) arbVar2, z, (Object) c1Var, (byte) 17);
            int i3 = brb.wm + 1;
            brb.wm = i3;
            i71 i71Var = new i71(i3, c1Var, pd7Var);
            String str = arbVar2.d;
            if (str != null) {
                Utilities.i.c(new gwa((Object) i71Var, obj, (Object) str, obj, (byte) 12));
            } else {
                Utilities.i.c(new gwa((Object) i71Var, (Object) new File(arbVar2.b), obj, (Object) strArr, (byte) 12));
            }
        } catch (Exception e2) {
            e = e2;
            arbVar2 = arbVar2;
            z = z;
            c1Var = c1Var;
            fd4.g(e, true);
            if (brb.M == null) {
                ye7.t1(arbVar2.F).J4(arbVar2, arbVar2.i(false), z, false);
            }
            c1Var.run();
        }
    }

    public final void e0() {
        List list;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.V0.isEmpty()) {
            return;
        }
        int size = this.V0.size() - 1;
        if (this.V0.isEmpty()) {
            return;
        }
        if (this.V0.isEmpty() || this.V0.size() - 1 != size || ((e) this.V0.get(size)).fragmentView == null) {
            byte b = 0;
            int i = 0;
            while (true) {
                list = this.V0;
                if (i >= size) {
                    break;
                }
                e eVar = (e) list.get(i);
                a aVar = eVar.actionBar;
                if (aVar != null && aVar.L && (viewGroup2 = (ViewGroup) aVar.getParent()) != null) {
                    viewGroup2.removeView(eVar.actionBar);
                }
                View view = eVar.fragmentView;
                if (view != null && (viewGroup = (ViewGroup) view.getParent()) != null) {
                    eVar.onPause();
                    eVar.onRemoveFromParent();
                    viewGroup.removeView(eVar.fragmentView);
                }
                i++;
            }
            e eVar2 = (e) list.get(size);
            eVar2.setParentLayout(this);
            View view2 = eVar2.fragmentView;
            if (view2 == null) {
                view2 = eVar2.performCreateView(this.R0);
                if (view2 != null && eVar2.isSupportEdgeToEdge() && eVar2.drawEdgeNavigationBar()) {
                    h6 h6Var = new h6(eVar2, b);
                    WeakHashMap weakHashMap = lkc.a;
                    dkc.i(view2, h6Var);
                    this.s.invalidate();
                }
            } else {
                ViewGroup viewGroup3 = (ViewGroup) view2.getParent();
                if (viewGroup3 != null) {
                    eVar2.onRemoveFromParent();
                    viewGroup3.removeView(view2);
                }
            }
            this.s.addView(view2, dve.c(-1.0f, -1));
            this.s.setShouldHandleBottomInsets(eVar2.getEdgeToEdgeSupportMode());
            this.s.setDrawNavigationBar(eVar2.drawEdgeNavigationBar());
            a aVar2 = eVar2.actionBar;
            if (aVar2 != null && aVar2.L) {
                if (this.J0) {
                    aVar2.setOccupyStatusBar(false);
                }
                hm.B2(eVar2.actionBar);
                this.s.addView(eVar2.actionBar);
            }
            eVar2.setTitleOverlayTextIfActionBarAttached(this.N0, this.O0, this.P0);
            eVar2.attachSheets(this.s);
            eVar2.onResume();
            eVar2.onBecomeFullyVisible();
            this.E = eVar2.actionBar;
            if (eVar2.hasOwnBackground || view2.getBackground() != null) {
                return;
            }
            asb.h(brb.d6, null, view2);
        }
    }

    public final void f(String str) {
        boolean z = f21.a;
        ArrayList arrayList = this.p1;
        StringBuilder l = b10.l(str, " ");
        l.append(this.V0.size());
        arrayList.add(0, l.toString());
        if (this.p1.size() > 20) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < 10; i++) {
                arrayList2.add((String) this.p1.get(i));
            }
            this.p1 = arrayList2;
        }
        i6 i6Var = this.q1;
        hm.r(i6Var);
        hm.d3(i6Var, 500L);
    }

    public final void f0(xv1 xv1Var) {
        try {
            int i = brb.f5;
            this.l0 = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.l0[i2] = xv1Var != null ? xv1Var.h(i2) : brb.w0(null, i2, false);
            }
        } catch (Exception e) {
            fd4.g(e, true);
            this.l0 = null;
        }
    }

    public final void g() {
        if (this.z0) {
            W(this.A0, this.B0);
            this.z0 = false;
        } else if (this.u0) {
            pm5 pm5Var = new pm5(this.v0, this.y0, this.x0, true);
            boolean z = this.w0;
            if (!z) {
                pm5Var.g = z;
                pm5Var.f = z;
            }
            e(pm5Var, null);
            this.v0 = null;
            this.u0 = false;
        }
    }

    public final void g0(boolean z, boolean z2, boolean z3) {
        if (z2) {
            this.L0 = 0.0f;
            this.M0 = System.nanoTime() / 1000000;
        }
        l6 l6Var = new l6(this, z2, z3, z);
        this.K0 = l6Var;
        hm.c3(l6Var);
    }

    @Override // qm5
    public e getBackgroundFragment() {
        if (getFragmentStack().size() <= 1) {
            return null;
        }
        return (e) getFragmentStack().get(getFragmentStack().size() - 2);
    }

    public my0 getBottomSheet() {
        return null;
    }

    public yy0 getBottomSheetTabs() {
        return this.F;
    }

    public float getCurrentPreviewFragmentAlpha() {
        if (!this.h && !this.b0 && !this.n) {
            return 0.0f;
        }
        e eVar = this.J;
        return ((eVar == null || !eVar.inPreviewMode) ? this.s : this.w).getAlpha();
    }

    public ls3 getDrawerLayoutContainer() {
        return this.y;
    }

    @Override // qm5
    public List<e> getFragmentStack() {
        return this.V0;
    }

    public float getInnerTranslationX() {
        return this.P;
    }

    @Override // qm5
    public e getLastFragment() {
        if (this.V0.isEmpty()) {
            return null;
        }
        return (e) bq1.m(1, this.V0);
    }

    public e getLastFragmentIncludeMainTabs() {
        e lastFragment = getLastFragment();
        return lastFragment instanceof fl6 ? ((fl6) lastFragment).c0() : lastFragment;
    }

    @Override // qm5
    public s57 getMessageDrawableOutMediaStart() {
        return this.g0;
    }

    @Override // qm5
    public s57 getMessageDrawableOutStart() {
        return this.f0;
    }

    @Override // qm5
    public Activity getParentActivity() {
        Context context = getView().getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        no5.i("NavigationLayout added in non-activity context!");
        return null;
    }

    @Override // qm5
    public List<ee0> getPulledDialogs() {
        return this.W0;
    }

    @Override // qm5
    public e getSafeLastFragment() {
        if (getFragmentStack().isEmpty()) {
            return null;
        }
        for (int size = getFragmentStack().size() - 1; size >= 0; size--) {
            e eVar = (e) getFragmentStack().get(size);
            if (eVar != null && eVar.getContext() != null && !eVar.isFinishing() && !eVar.isRemovingFromStack()) {
                return eVar;
            }
        }
        return null;
    }

    public x34 getSheetFragment() {
        return v();
    }

    @Override // qm5
    public float getThemeAnimationValue() {
        return this.t0;
    }

    @Override // qm5
    public Window getWindow() {
        Window window = this.c;
        if (window != null) {
            return window;
        }
        if (getParentActivity() != null) {
            return getParentActivity().getWindow();
        }
        return null;
    }

    public final boolean h() {
        if (this.b0) {
            return false;
        }
        if (this.a0 && (this.C0 < System.currentTimeMillis() - 1500 || this.h)) {
            F(true);
        }
        return this.a0;
    }

    public final boolean h0() {
        e eVar = !this.V0.isEmpty() ? (e) bq1.m(1, this.V0) : null;
        return (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().y()) ? false : true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i() {
        j(false, false);
    }

    public final void j(boolean z, boolean z2) {
        boolean z3;
        e lastFragment = getLastFragment();
        if (lastFragment == null || !lastFragment.closeLastFragment()) {
            mm5 mm5Var = this.Q0;
            if ((mm5Var != null && !mm5Var.k(this)) || h() || this.V0.isEmpty()) {
                return;
            }
            Activity activity = this.R0;
            if (activity.getCurrentFocus() != null) {
                hm.t1(activity.getCurrentFocus());
            }
            setInnerTranslationX(0.0f);
            byte b = 0;
            byte b2 = 1;
            boolean z4 = !z2 && (this.h || this.b0 || (z && ye7.f1().getBoolean("view_animations", true)));
            e eVar = (e) bq1.m(1, this.V0);
            AnimatorSet animatorSet = null;
            e eVar2 = this.V0.size() > 1 ? (e) bq1.m(2, this.V0) : null;
            if (eVar2 != null) {
                hm.k3(activity, brb.w0(null, brb.s8, false) == -1 || (eVar2.hasForceLightStatusBar() && !brb.B0().o()));
                b bVar = this.s;
                this.s = this.w;
                this.w = bVar;
                eVar2.setParentLayout(this);
                View view = eVar2.fragmentView;
                if (view == null && (view = eVar2.performCreateView(activity)) != null && eVar2.isSupportEdgeToEdge() && eVar2.drawEdgeNavigationBar()) {
                    h6 h6Var = new h6(eVar2, b);
                    WeakHashMap weakHashMap = lkc.a;
                    dkc.i(view, h6Var);
                    this.s.invalidate();
                }
                if (!this.h) {
                    this.s.setVisibility(0);
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        eVar2.onRemoveFromParent();
                        try {
                            viewGroup.removeView(view);
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                    }
                    this.s.addView(view);
                    this.s.setShouldHandleBottomInsets(eVar2.getEdgeToEdgeSupportMode());
                    this.s.setDrawNavigationBar(eVar2.drawEdgeNavigationBar());
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    layoutParams.leftMargin = 0;
                    layoutParams.rightMargin = 0;
                    layoutParams.bottomMargin = 0;
                    layoutParams.topMargin = 0;
                    view.setLayoutParams(layoutParams);
                    a aVar = eVar2.actionBar;
                    if (aVar != null && aVar.L) {
                        if (this.J0) {
                            aVar.setOccupyStatusBar(false);
                        }
                        hm.B2(eVar2.actionBar);
                        this.s.addView(eVar2.actionBar);
                    }
                    eVar2.setTitleOverlayTextIfActionBarAttached(this.N0, this.O0, this.P0);
                    eVar2.attachSheets(this.s);
                }
                this.I = eVar2;
                this.J = eVar;
                eVar2.onTransitionAnimationStart(true, true);
                eVar.onTransitionAnimationStart(false, true);
                eVar2.onResume();
                if (this.r0 != null) {
                    this.j0 = eVar2.getThemeDescriptions();
                }
                this.E = eVar2.actionBar;
                if (!eVar2.hasOwnBackground && view.getBackground() == null) {
                    asb.h(brb.d6, null, view);
                }
                if (z4) {
                    this.C0 = System.currentTimeMillis();
                    this.a0 = true;
                    eVar.setRemovingFromStack(true);
                    this.F0 = new bu6((Object) this, (Object) eVar, (Object) eVar2, (byte) 7);
                    if (!this.h && !this.b0) {
                        animatorSet = eVar.onCustomTransitionAnimation(false, new i6(this, (byte) 4));
                    }
                    if (animatorSet == null) {
                        if (!this.h) {
                            if (this.s.b || this.w.b) {
                                p1 p1Var = new p1(this, b2);
                                this.d = p1Var;
                                hm.d3(p1Var, 200L);
                            } else if (!this.b0) {
                                z3 = false;
                                g0(false, true, z3);
                            }
                        }
                        z3 = true;
                        g0(false, true, z3);
                    } else {
                        this.L = animatorSet;
                        v31 v31Var = v31.x;
                        if (v31Var != null && v31Var.m) {
                            v31Var.b();
                        }
                    }
                    J("closeLastFragment");
                } else {
                    k(eVar);
                    eVar.onTransitionAnimationEnd(false, true);
                    eVar2.onTransitionAnimationEnd(true, true);
                    eVar2.onBecomeFullyVisible();
                }
            } else if (!this.H0 || z2) {
                d0(eVar, false);
                setVisibility(8);
                View view2 = this.I0;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else {
                this.C0 = System.currentTimeMillis();
                this.a0 = true;
                this.F0 = new bg2(this, eVar, (byte) 20);
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(this, (Property<ActionBarLayout, Float>) property, 1.0f, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this, (Property<ActionBarLayout, Float>) View.SCALE_X, 1.0f, 0.9f));
                arrayList.add(ObjectAnimator.ofFloat(this, (Property<ActionBarLayout, Float>) View.SCALE_Y, 1.0f, 0.9f));
                View view3 = this.I0;
                if (view3 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 1.0f, 0.0f));
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.L = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.L.setInterpolator(this.O);
                this.L.setDuration(200L);
                this.L.addListener(new j6(this, (byte) 0));
                this.L.start();
            }
            eVar.onFragmentClosed();
        }
    }

    public final void k(e eVar) {
        eVar.finishing = true;
        eVar.onPause();
        eVar.onFragmentDestroy();
        eVar.setParentLayout(null);
        this.V0.remove(eVar);
        this.w.setVisibility(4);
        this.w.setTranslationY(0.0f);
        bringChildToFront(this.s);
        b bVar = this.x;
        if (bVar != null) {
            bringChildToFront(bVar);
        }
        J("closeLastFragmentInternalRemoveOld");
    }

    public final void l() {
        List fragmentStack = getFragmentStack();
        if (fragmentStack.isEmpty()) {
            return;
        }
        ((e) bq1.m(1, fragmentStack)).dismissCurrentDialog();
    }

    public final void m(View view, t5d t5dVar) {
        boolean z = this.T0;
        if (z) {
            if (!(view instanceof b) || !((b) view).y) {
                lkc.b(view, t5d.b);
                return;
            }
            int i = t5dVar.a.f(8).d;
            View view2 = getParent() instanceof View ? (View) getParent() : null;
            int max = Math.max(0, i - (view2 != null ? Math.max(0, view2.getHeight() - getBottom()) : 0));
            t5d t5dVar2 = t5d.b;
            int i2 = Build.VERSION.SDK_INT;
            j5d i5dVar = i2 >= 34 ? new i5d(t5dVar2) : i2 >= 30 ? new h5d(t5dVar2) : i2 >= 29 ? new g5d(t5dVar2) : new f5d(t5dVar2);
            i5dVar.c(8, gs5.b(0, 0, 0, max));
            lkc.b(view, i5dVar.b());
            return;
        }
        boolean z2 = this.U0;
        boolean z3 = (z || z2 || !(getParent() instanceof RelativeLayout)) ? false : true;
        gs5 gs5Var = this.u1;
        gs5 gs5Var2 = this.v1;
        if (view instanceof yy0) {
            hm.v3(view, z2 ? 0 : gs5Var.a, 0, z3 ? 0 : gs5Var.c, gs5Var.d);
            return;
        }
        if (view instanceof b) {
            b bVar = (b) view;
            int u = u(false);
            int i3 = u > 0 ? gs5Var.d + u : 0;
            su3 su3Var = bVar.x;
            boolean z4 = su3Var == su3.c;
            int i4 = (z4 || z2) ? 0 : gs5Var2.a;
            int i5 = (z4 || z3) ? 0 : gs5Var2.c;
            int i6 = (!z4 || z2) ? gs5Var2.a : 0;
            int i7 = (!z4 || z3) ? gs5Var2.c : 0;
            if (su3Var == su3.a) {
                i3 = Math.max(i3, gs5Var2.d);
                lkc.b(view, t5d.b);
            } else {
                lkc.b(view, t5dVar.a.m(i6, 0, i7, i3));
            }
            view.setPadding(i4, 0, i5, i3);
        }
    }

    public final void n(Canvas canvas, int i, int i2) {
        if (w1 == null || !rha.z1) {
            return;
        }
        int i3 = i / 2;
        if (w1.getAlpha() != i3) {
            w1.setAlpha(i3);
        }
        w1.setBounds(0, i2, getMeasuredWidth(), w1.getIntrinsicHeight() + i2);
        w1.draw(canvas);
    }

    public final void o(Canvas canvas, int i) {
        n(canvas, op7.d4, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a = true;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.V0.isEmpty()) {
            return;
        }
        int size = this.V0.size();
        for (int i = 0; i < size; i++) {
            e eVar = (e) this.V0.get(i);
            eVar.onConfigurationChanged(configuration);
            Dialog dialog = eVar.visibleDialog;
            if (dialog instanceof my0) {
                ((my0) dialog).a0(configuration);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.U || h() || onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        a aVar;
        r6 r6Var;
        if (i == 82 && !h() && !this.R && (aVar = this.E) != null && !aVar.z() && (r6Var = aVar.F) != null) {
            int childCount = r6Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = r6Var.getChildAt(i2);
                if (childAt instanceof r7) {
                    r7 r7Var = (r7) childAt;
                    if (r7Var.getVisibility() != 0) {
                        continue;
                    } else {
                        if (r7Var.t()) {
                            r7Var.U(null, null);
                            break;
                        }
                        if (r7Var.T) {
                            r6Var.o(((Integer) r7Var.getTag()).intValue());
                            break;
                        }
                    }
                }
                i2++;
            }
        }
        return super.onKeyUp(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2 = getHeight() > getWidth();
        if (this.g1 != z2) {
            this.g1 = z2;
            this.h1 = 0;
        }
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                yy0 yy0Var = this.F;
                if (childAt == yy0Var) {
                    yy0Var.setCurrentAccount(aec.t0);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 8388659;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i13, getLayoutDirection());
                int i14 = i13 & op7.w1;
                int i15 = absoluteGravity & 7;
                if (i15 == 1) {
                    i5 = (((paddingRight - paddingLeft) - measuredWidth) / 2) + paddingLeft + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin + paddingLeft;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i11 = layoutParams.topMargin;
                        } else if (i14 != 80) {
                            i11 = layoutParams.topMargin;
                        } else {
                            i8 = paddingBottom - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        i10 = i11 + paddingTop;
                        if (childAt != this.F && this.h1 != 0 && (this.e1 || ((getParent() instanceof View) && ((View) getParent()).getHeight() > getHeight()))) {
                            i10 = this.h1;
                        } else if (childAt == this.F) {
                            this.h1 = i10;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != this.F) {
                    }
                    if (childAt == this.F) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = paddingRight - measuredWidth;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i14 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != this.F) {
                }
                if (childAt == this.F) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        e eVar = !this.V0.isEmpty() ? (e) bq1.m(1, this.V0) : null;
        if (eVar != null && !eVar.isSupportEdgeToEdge() && h0()) {
            int A = A();
            eVar.setKeyboardHeightFromParent(A);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + A, TLObject.FLAG_30));
            return;
        }
        mm5 mm5Var = this.Q0;
        if (mm5Var != null) {
            int[] iArr = this.f1;
            iArr[0] = i;
            iArr[1] = i2;
            mm5Var.e(iArr);
            i = iArr[0];
            i2 = iArr[1];
        }
        this.e1 = A() > hm.L(20.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k6 k6Var;
        boolean z = false;
        if (!h() && !this.D0 && !this.U && !this.k1) {
            if (this.V0.size() > 1 && ((k6Var = this.H) == null || k6Var.getLastSheet() == null || !this.H.getLastSheet().s())) {
                if (motionEvent != null) {
                    if (motionEvent.getAction() == 0) {
                        if (((e) bq1.m(1, this.V0)).isSwipeBackEnabled(motionEvent)) {
                            this.E0 = motionEvent.getPointerId(0);
                            this.Q = true;
                            this.S = (int) motionEvent.getX();
                            this.T = (int) motionEvent.getY();
                            VelocityTracker velocityTracker = this.V;
                            if (velocityTracker != null) {
                                velocityTracker.clear();
                            }
                        } else {
                            this.Q = false;
                            this.R = false;
                            b bVar = this.s;
                            if (bVar != null) {
                                bVar.setLayerType(0, null);
                                return false;
                            }
                        }
                    } else if (motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.E0) {
                        if (this.V == null) {
                            this.V = VelocityTracker.obtain();
                        }
                        int max = Math.max(0, (int) (motionEvent.getX() - this.S));
                        int abs = Math.abs(((int) motionEvent.getY()) - this.T);
                        this.V.addMovement(motionEvent);
                        if (this.a0 || this.h || !this.Q || this.R || max < hm.Z0(true, 0.4f) || Math.abs(max) / 3 <= abs) {
                            if (this.R) {
                                if (!this.W) {
                                    Activity activity = this.R0;
                                    if (activity.getCurrentFocus() != null) {
                                        hm.t1(activity.getCurrentFocus());
                                    }
                                    ((e) bq1.m(1, this.V0)).onBeginSlide();
                                    this.W = true;
                                }
                                boolean B = B();
                                b bVar2 = this.s;
                                if (B) {
                                    float f = max;
                                    bVar2.setTranslationX((f / getWidth()) * hm.L(56.0f) * 5);
                                    setInnerTranslationX((f / getWidth()) * hm.L(56.0f) * 5);
                                } else {
                                    float f2 = max;
                                    bVar2.setTranslationX(f2);
                                    setInnerTranslationX(f2);
                                }
                            }
                        } else if (((e) bq1.m(1, this.V0)).canBeginSlide() && s(this, motionEvent.getX(), motionEvent.getY()) == null) {
                            this.S = (int) motionEvent.getX();
                            Q();
                        } else {
                            this.Q = false;
                        }
                    }
                }
                if (motionEvent != null && motionEvent.getPointerId(0) == this.E0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6)) {
                    VelocityTracker velocityTracker2 = this.V;
                    if (velocityTracker2 == null) {
                        velocityTracker2 = VelocityTracker.obtain();
                        this.V = velocityTracker2;
                    }
                    velocityTracker2.addMovement(motionEvent);
                    this.V.computeCurrentVelocity(1000);
                    e eVar = (e) bq1.m(1, this.V0);
                    if (!this.h && !this.b0 && !this.R && eVar.isSwipeBackEnabled(motionEvent)) {
                        float xVelocity = this.V.getXVelocity();
                        float yVelocity = this.V.getYVelocity();
                        if (xVelocity >= 3500.0f && xVelocity > Math.abs(yVelocity) && eVar.canBeginSlide()) {
                            this.S = (int) motionEvent.getX();
                            Q();
                            if (!this.W) {
                                if (((Activity) getContext()).getCurrentFocus() != null) {
                                    hm.t1(((Activity) getContext()).getCurrentFocus());
                                }
                                this.W = true;
                            }
                        }
                    }
                    if (this.R) {
                        float x = this.s.getX();
                        float xVelocity2 = this.V.getXVelocity();
                        float yVelocity2 = this.V.getYVelocity();
                        if (!B() ? x < this.s.getMeasuredWidth() / 3.0f : !(x >= hm.L(56.0f) / 2 && xVelocity2 >= -1000.0f)) {
                            if (xVelocity2 < 3500.0f || Math.abs(xVelocity2) < Math.abs(yVelocity2)) {
                                z = true;
                            }
                        }
                        d(z);
                    } else {
                        this.Q = false;
                        this.R = false;
                        b bVar3 = this.s;
                        if (bVar3 != null) {
                            bVar3.setLayerType(0, null);
                        }
                    }
                    VelocityTracker velocityTracker3 = this.V;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.V = null;
                    }
                } else if (motionEvent == null) {
                    this.Q = false;
                    this.R = false;
                    b bVar4 = this.s;
                    if (bVar4 != null) {
                        bVar4.setLayerType(0, null);
                    }
                    VelocityTracker velocityTracker4 = this.V;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.V = null;
                    }
                }
            }
            return this.R;
        }
        return false;
    }

    public final void p() {
        boolean z = true;
        this.n = true;
        this.h = false;
        e eVar = (e) bq1.m(2, this.V0);
        e eVar2 = (e) bq1.m(1, this.V0);
        eVar2.fragmentView.setOutlineProvider(null);
        eVar2.fragmentView.setClipToOutline(false);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eVar2.fragmentView.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.topMargin = 0;
        layoutParams.height = -1;
        eVar2.fragmentView.setLayoutParams(layoutParams);
        V(eVar, false);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(eVar2.fragmentView, (Property<View, Float>) View.SCALE_X, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(eVar2.fragmentView, (Property<View, Float>) View.SCALE_Y, 1.0f, 1.05f, 1.0f));
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new r53(0.42d, 0.0d, 0.58d, 1.0d));
        animatorSet.addListener(new v5(this, eVar2, (byte) 2));
        animatorSet.start();
        try {
            performHapticFeedback(3);
        } catch (Exception unused) {
        }
        this.s.setShouldHandleBottomInsets(eVar2.getEdgeToEdgeSupportMode());
        this.s.setDrawNavigationBar(eVar2.drawEdgeNavigationBar());
        eVar2.setInPreviewMode(false);
        eVar2.setInMenuMode(false);
        try {
            Activity activity = this.R0;
            if (brb.w0(null, brb.s8, false) != -1 && (!eVar2.hasForceLightStatusBar() || brb.B0().o())) {
                z = false;
            }
            hm.k3(activity, z);
        } catch (Exception unused2) {
        }
    }

    public final boolean q(Menu menu) {
        return !this.V0.isEmpty() && ((e) bq1.m(1, this.V0)).extendActionMode(menu);
    }

    public final e r() {
        if (getFragmentStack().isEmpty()) {
            return null;
        }
        for (int size = getFragmentStack().size() - 1; size >= 0; size--) {
            e eVar = (e) getFragmentStack().get(size);
            if (eVar != null && !eVar.isFinishing() && !eVar.isRemovingFromStack() && rj6.class.isInstance(eVar)) {
                return eVar;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        onTouchEvent(null);
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // qm5
    public void setBackgroundView(View view) {
        this.I0 = view;
    }

    @Override // qm5
    public void setDelegate(mm5 mm5Var) {
        this.Q0 = mm5Var;
    }

    @Override // qm5
    public void setDrawerLayoutContainer(ls3 ls3Var) {
        this.y = ls3Var;
    }

    @Override // qm5
    public void setFragmentPanTranslationOffset(int i) {
        b bVar = this.s;
        if (bVar != null) {
            bVar.setFragmentPanTranslationOffset(i);
        }
    }

    @Override // qm5
    public void setFragmentStack(List<e> list) {
        this.V0 = list;
        yy0 yy0Var = this.F;
        byte b = 2;
        byte b2 = 1;
        if (yy0Var != null) {
            i6 i6Var = new i6(this, b2);
            i6 i6Var2 = new i6(this, b);
            yy0Var.J.remove(i6Var);
            yy0Var.K.remove(i6Var2);
            hm.B2(this.F);
            this.F = null;
        }
        boolean z = this.S0;
        Activity activity = this.R0;
        if (z) {
            yy0 yy0Var2 = new yy0(activity, this);
            this.F = yy0Var2;
            this.G = new uy0(yy0Var2);
            yy0 yy0Var3 = this.F;
            i6 i6Var3 = new i6(this, b2);
            i6 i6Var4 = new i6(this, b);
            yy0Var3.J.add(i6Var3);
            yy0Var3.K.add(i6Var4);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hm.L(76.0f));
            layoutParams.gravity = 87;
            addView(this.F, layoutParams);
            gz0 gz0Var = LaunchActivity.H1.x0;
            if (gz0Var != null) {
                gz0Var.setTabsView(this.F);
            }
        }
        b bVar = this.w;
        if (bVar != null) {
            hm.B2(bVar);
        }
        b bVar2 = new b(activity, this);
        this.w = bVar2;
        addView(bVar2);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.w.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        layoutParams2.gravity = 51;
        this.w.setLayoutParams(layoutParams2);
        b bVar3 = this.s;
        if (bVar3 != null) {
            hm.B2(bVar3);
        }
        b bVar4 = new b(activity, this);
        this.s = bVar4;
        addView(bVar4);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
        layoutParams3.width = -1;
        layoutParams3.height = -1;
        layoutParams3.gravity = 51;
        this.s.setLayoutParams(layoutParams3);
        b bVar5 = this.x;
        if (bVar5 != null) {
            hm.B2(bVar5);
        }
        b bVar6 = new b(activity, this);
        this.x = bVar6;
        this.i1.a = bVar6;
        addView(bVar6);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        layoutParams4.width = -1;
        layoutParams4.height = -1;
        layoutParams4.gravity = 51;
        this.x.setLayoutParams(layoutParams4);
        k6 k6Var = this.H;
        if (k6Var != null) {
            k6Var.setParentLayout(this);
            k6 k6Var2 = this.H;
            View view = k6Var2.fragmentView;
            if (view == null) {
                view = k6Var2.performCreateView(activity);
            }
            if (view.getParent() != this.x) {
                hm.B2(view);
                this.x.addView(view, dve.c(-1.0f, -1));
                this.x.setShouldHandleBottomInsets(this.H.getEdgeToEdgeSupportMode());
            }
            this.H.onResume();
            this.H.onBecomeFullyVisible();
        }
        Iterator it = this.V0.iterator();
        while (it.hasNext()) {
            ((e) it.next()).setParentLayout(this);
        }
    }

    public void setFragmentStackChangedListener(Runnable runnable) {
        this.Z0 = runnable;
    }

    @Override // qm5
    public void setInBubbleMode(boolean z) {
        this.f = z;
    }

    public void setInnerTranslationX(float f) {
        int navigationBarColor;
        int navigationBarColor2;
        this.P = f;
        invalidate();
        if (this.V0.size() < 2 || this.s.getMeasuredWidth() <= 0) {
            return;
        }
        float l = B() ? Utilities.l(f / (hm.L(56.0f) * 6)) : f / this.s.getMeasuredWidth();
        e eVar = (e) bq1.m(2, this.V0);
        eVar.onSlideProgress(false, l);
        e eVar2 = (e) bq1.m(1, this.V0);
        float a = owe.a(l * 2.0f, 0.0f, 1.0f);
        if (!eVar2.isBeginToShow() || (navigationBarColor = eVar2.getNavigationBarColor()) == (navigationBarColor2 = eVar.getNavigationBarColor())) {
            return;
        }
        eVar2.setNavigationBarColor(co2.f(a, navigationBarColor, navigationBarColor2));
    }

    @Override // qm5
    public void setIsSheet(boolean z) {
        this.b = z;
    }

    @Override // qm5
    public void setNavigationBarColor(int i) {
        if (this.s1 != i) {
            this.s1 = i;
            invalidate();
        }
        ls3 ls3Var = this.y;
        if (ls3Var != null) {
            ls3Var.setInternalNavigationBarColor(i);
        }
        yy0 yy0Var = this.F;
        if (yy0Var != null) {
            yy0Var.i(i, (this.R || this.U) ? false : true);
        }
    }

    public void setOverrideWidthOffset(int i) {
        this.a1 = i;
        invalidate();
    }

    @Override // qm5
    public void setPulledDialogs(List<ee0> list) {
        this.W0 = list;
    }

    @Override // qm5
    public void setRemoveActionBarExtraHeight(boolean z) {
        this.J0 = z;
    }

    public void setThemeAnimationValue(float f) {
        this.t0 = f;
        for (int i = 0; i < this.p0; i++) {
            int f2 = co2.f(f, this.n0[i], this.o0[i]);
            xv1 xv1Var = this.q0;
            int[] iArr = this.m0;
            if (xv1Var != null) {
                xv1Var.i(iArr[i], f2);
            } else {
                int i2 = iArr[i];
                SparseIntArray sparseIntArray = brb.mm;
                if (sparseIntArray != null) {
                    sparseIntArray.put(i2, f2);
                }
            }
        }
        ArrayList arrayList = this.i0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            ArrayList arrayList2 = (ArrayList) arrayList.get(i3);
            int[] iArr2 = (int[]) this.c0.get(i3);
            int[] iArr3 = (int[]) this.d0.get(i3);
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                int red = Color.red(iArr3[i4]);
                int green = Color.green(iArr3[i4]);
                int blue = Color.blue(iArr3[i4]);
                int alpha = Color.alpha(iArr3[i4]);
                int red2 = Color.red(iArr2[i4]);
                int green2 = Color.green(iArr2[i4]);
                ArrayList arrayList3 = arrayList;
                int blue2 = Color.blue(iArr2[i4]);
                int i5 = size;
                int i6 = i3;
                int argb = Color.argb(Math.min(op7.d4, (int) (((alpha - r4) * f) + Color.alpha(iArr2[i4]))), Math.min(op7.d4, (int) (((red - red2) * f) + red2)), Math.min(op7.d4, (int) (((green - green2) * f) + green2)), Math.min(op7.d4, (int) (((blue - blue2) * f) + blue2)));
                csb csbVar = (csb) arrayList2.get(i4);
                wqb wqbVar = csbVar.n;
                int i7 = csbVar.e;
                if (wqbVar != null) {
                    wqbVar.i(i7, argb);
                } else {
                    SparseIntArray sparseIntArray2 = brb.mm;
                    if (sparseIntArray2 != null) {
                        sparseIntArray2.put(i7, argb);
                    }
                }
                csbVar.e(argb, false, false);
                i4++;
                i3 = i6;
                arrayList = arrayList3;
                size = i5;
            }
            i3++;
        }
        ArrayList arrayList4 = this.k0;
        int size3 = arrayList4.size();
        for (int i8 = 0; i8 < size3; i8++) {
            bsb bsbVar = (bsb) arrayList4.get(i8);
            if (bsbVar != null) {
                bsbVar.b();
                bsbVar.a(f);
            }
        }
        ArrayList arrayList5 = this.j0;
        if (arrayList5 != null) {
            int size4 = arrayList5.size();
            for (int i9 = 0; i9 < size4; i9++) {
                csb csbVar2 = (csb) this.j0.get(i9);
                csbVar2.e(brb.v0(csbVar2.e, csbVar2.n), false, false);
            }
        }
        uv1 uv1Var = this.h0;
        if (uv1Var != null) {
            xv1 xv1Var2 = uv1Var.a;
            xv1Var2.G.A0.invalidate();
            xv1Var2.t.K = f;
            xv1Var2.u.K = f;
            xv1Var2.t(f);
        }
        mm5 mm5Var = this.Q0;
        if (mm5Var != null) {
            mm5Var.a(f);
        }
        zrb zrbVar = asb.a;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (f >= 1.0f || currentAnimationTimeMillis != asb.c || f != asb.d) {
            asb.c = currentAnimationTimeMillis;
            asb.d = f;
            asb.b0(this, f >= 1.0f);
        } else if (getWindowToken() == null) {
            asb.c0(this, false);
        }
        C();
    }

    @Override // qm5
    public void setUseAlphaAnimations(boolean z) {
        this.H0 = z;
    }

    @Override // qm5
    public void setWindow(Window window) {
        this.c = window;
    }

    public final void t() {
        if (this.h || this.b0) {
            if (!this.a0 || this.F0 == null) {
                Runnable runnable = this.e;
                if (runnable != null) {
                    hm.r(runnable);
                    this.e = null;
                }
                j(true, false);
            }
        }
    }

    public final int u(boolean z) {
        yy0 yy0Var;
        if (!this.S0 || (yy0Var = this.F) == null) {
            return 0;
        }
        return z ? (int) yy0Var.H : yy0Var.I;
    }

    public final x34 v() {
        Activity activity = this.R0;
        if (activity == null) {
            return null;
        }
        if (this.H == null) {
            k6 k6Var = new k6(this);
            this.H = k6Var;
            k6Var.setParentLayout(this);
            k6 k6Var2 = this.H;
            View view = k6Var2.fragmentView;
            if (view == null) {
                view = k6Var2.performCreateView(activity);
            }
            if (view.getParent() != this.x) {
                hm.B2(view);
                this.x.addView(view, dve.c(-1.0f, -1));
                this.x.setShouldHandleBottomInsets(this.H.getEdgeToEdgeSupportMode());
                this.x.setDrawNavigationBar(this.H.drawEdgeNavigationBar());
            }
            this.H.onResume();
            this.H.onBecomeFullyVisible();
        }
        return this.H;
    }

    public final boolean w() {
        return this.h || this.b0;
    }

    public final boolean y() {
        return this.T0;
    }

    public final boolean z() {
        return this.a0 || this.U;
    }

    @Override // qm5
    public FrameLayout getOverlayContainerView() {
        return this;
    }

    @Override // qm5
    public ViewGroup getView() {
        return this;
    }

    @Override // qm5
    public void setHighlightActionButtons(boolean z) {
    }
}

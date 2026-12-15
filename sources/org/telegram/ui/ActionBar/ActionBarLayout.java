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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class ActionBarLayout extends FrameLayout implements fr5, bp4 {
    public static Drawable w1;
    public static Drawable x1;
    public static Paint y1;
    public boolean A0;
    public boolean B0;
    public long C0;
    public boolean D0;
    public a E;
    public int E0;
    public hz0 F;
    public Runnable F0;
    public dz0 G;
    public Runnable G0;
    public l6 H;
    public boolean H0;
    public e I;
    public View I0;
    public e J;
    public boolean J0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout K;
    public m6 K0;
    public AnimatorSet L;
    public float L0;
    public final DecelerateInterpolator M;
    public long M0;
    public final OvershootInterpolator N;
    public String N0;
    public final AccelerateDecelerateInterpolator O;
    public int O0;
    public float P;
    public k66 P0;
    public boolean Q;
    public br5 Q0;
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
    public final dr5 e0;
    public boolean e1;
    public boolean f;
    public z97 f0;
    public final int[] f1;
    public z97 g0;
    public boolean g1;
    public boolean h;
    public bw1 h0;
    public int h1;
    public final ArrayList i0;
    public final gn i1;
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
    public ew1 q0;
    public final j6 q1;
    public ColorDrawable r;
    public AnimatorSet r0;
    public boolean r1;
    public b s;
    public final qo s0;
    public int s1;
    public float t0;
    public ndd t1;
    public boolean u0;
    public uw5 u1;
    public byb v0;
    public uw5 v1;
    public b w;
    public boolean w0;
    public b x;
    public boolean x0;
    public cu3 y;
    public int y0;
    public boolean z0;

    public ActionBarLayout(Context context, boolean z) {
        super(context);
        this.M = new DecelerateInterpolator(1.5f);
        this.N = new OvershootInterpolator(1.02f);
        this.O = new AccelerateDecelerateInterpolator();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        dr5 dr5Var = new dr5();
        dr5Var.b = new SparseIntArray();
        dr5Var.c = new int[]{cyb.lb, cyb.ob, cyb.pb, cyb.qb, cyb.Lc, cyb.nb};
        this.e0 = dr5Var;
        this.i0 = new ArrayList();
        this.k0 = new ArrayList();
        this.s0 = new qo((int[]) null);
        this.X0 = new Rect();
        this.a1 = -1;
        this.c1 = new Path();
        this.d1 = new float[8];
        this.f1 = new int[2];
        this.i1 = new gn(280L, this, f73.h);
        this.p1 = new ArrayList();
        this.q1 = new j6(this, (byte) 2);
        uw5 uw5Var = uw5.e;
        this.u1 = uw5Var;
        this.v1 = uw5Var;
        this.R0 = (Activity) context;
        this.S0 = z;
        if (x1 == null) {
            x1 = getResources().getDrawable(R.drawable.layer_shadow);
            w1 = getResources().getDrawable(R.drawable.header_shadow).mutate();
            y1 = new Paint();
        }
        m0 m0Var = new m0(this, (byte) 1);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(this, m0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void C(ArrayList arrayList, View view) {
        if (view instanceof bp4) {
            arrayList.addAll(((bp4) view).F());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                C(arrayList, viewGroup.getChildAt(i));
            }
        }
    }

    public static View r(ViewGroup viewGroup, float f, float f2) {
        View r;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                Rect rect = bm.Q;
                childAt.getHitRect(rect);
                if (!rect.contains((int) f, (int) f2)) {
                    continue;
                } else {
                    if (childAt.canScrollHorizontally(-1)) {
                        return childAt;
                    }
                    if ((childAt instanceof ViewGroup) && (r = r((ViewGroup) childAt, f - rect.left, f2 - rect.top)) != null) {
                        return r;
                    }
                }
            }
        }
        return null;
    }

    public static boolean w(int i, int i2, int i3) {
        if (i != cyb.a5 && i != cyb.Lc && i != cyb.Ce) {
            if (i != cyb.ob && i != cyb.pb && i != cyb.qb && i != cyb.ye && i != cyb.ze && i != cyb.Ae && i != cyb.Be) {
                return true;
            }
            if (i2 != 0 && i3 != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean A() {
        return this.k1 && this.l1;
    }

    public final void B() {
        for (int i = 0; i < this.V0.size(); i++) {
            if (((e) this.V0.get(i)).getFragmentView() != null) {
                try {
                    ((e) this.V0.get(i)).onThemeColorsChanged();
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
        }
    }

    public final void D(boolean z) {
        H();
        K();
        Runnable runnable = this.d;
        if (runnable != null) {
            bm.r(runnable);
            this.d = null;
        }
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            if (z) {
                animatorSet.cancel();
            }
            this.L = null;
        }
        m6 m6Var = this.K0;
        if (m6Var != null) {
            bm.r(m6Var);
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

    public final void E() {
        bva bvaVar;
        a aVar;
        if (this.b0 || this.R || h() || this.V0.isEmpty()) {
            return;
        }
        ch5 ch5Var = ch5.f0;
        if (ch5Var != null && ch5Var.y) {
            ch5Var.f(false);
            return;
        }
        if (!g0() && (aVar = this.E) != null && !aVar.C()) {
            a aVar2 = this.E;
            if (aVar2.o0) {
                aVar2.r(true);
                return;
            }
        }
        e eVar = (e) ds1.p(1, this.V0);
        if (g0() || (bvaVar = eVar.simpleActionBar) == null || !bvaVar.R()) {
            l6 l6Var = this.H;
            if ((l6Var == null || l6Var.onBackPressed(true)) && ((e) ds1.p(1, this.V0)).onBackPressed(true) && !this.V0.isEmpty()) {
                j(true, false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bp4
    public final List F() {
        e lastFragment = getLastFragment();
        if (lastFragment == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        if (lastFragment instanceof bp4) {
            arrayList.addAll(((bp4) lastFragment).F());
        }
        C(arrayList, lastFragment.getFragmentView());
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r5.U == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G(float f, float f2) {
        l6 l6Var;
        bva bvaVar;
        if (this.U) {
            AnimatorSet animatorSet = this.o1;
            if (animatorSet != null) {
                animatorSet.end();
                this.o1 = null;
            }
            return false;
        }
        if (!this.k1 && !this.j1 && !this.b0 && !this.R && !h() && this.V0.size() > 1 && !v() && ((l6Var = this.H) == null || !l6Var.hasShownSheet())) {
            e eVar = (e) ds1.p(1, this.V0);
            if (eVar.onBackPressed(false) && (((bvaVar = eVar.simpleActionBar) == null || (bvaVar.f0 == null && (bvaVar.O || !bvaVar.N))) && !eVar.hasShownSheet() && eVar.canBeginSlide())) {
                this.l1 = false;
                this.k1 = true;
                this.j1 = true;
                this.n1 = f < ((float) bm.q.x) / 2.0f;
                this.m1 = f2;
                P();
                Activity activity = this.R0;
                if (activity != null && activity.getCurrentFocus() != null) {
                    bm.w1(activity.getCurrentFocus());
                }
                eVar.onBeginSlide();
                return true;
            }
        }
        return false;
    }

    public final void H() {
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

    public final void I(String str) {
        Runnable runnable = this.Z0;
        if (runnable != null) {
            runnable.run();
        }
        ArrayList arrayList = rt5.z().f;
        for (int i = 0; i < arrayList.size(); i++) {
            ((fn) arrayList.get(i)).z0 = 0;
        }
        f(str);
    }

    public final void J() {
        Iterator it = this.V0.iterator();
        while (it.hasNext()) {
            ((e) it.next()).onLowMemory();
        }
    }

    public final void K() {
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

    public final void L() {
        if (!this.V0.isEmpty()) {
            ((e) ds1.p(1, this.V0)).onPause();
        }
        l6 l6Var = this.H;
        if (l6Var != null) {
            l6Var.onPause();
        }
    }

    public final void M() {
        if (!this.V0.isEmpty()) {
            ((e) ds1.p(1, this.V0)).onResume();
        }
        l6 l6Var = this.H;
        if (l6Var != null) {
            l6Var.onResume();
        }
    }

    public final void N(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        List list = this.V0;
        if (z) {
            if (list.size() >= 2) {
                ((e) ds1.p(1, this.V0)).prepareFragmentToSlide(true, false);
                e eVar = (e) ds1.p(2, this.V0);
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
            e eVar2 = (e) ds1.p(1, this.V0);
            eVar2.prepareFragmentToSlide(true, false);
            eVar2.onPause();
            eVar2.onFragmentDestroy();
            eVar2.setParentLayout(null);
            List list2 = this.V0;
            list2.remove(list2.size() - 1);
            I("onSlideAnimationEnd");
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
                e eVar3 = (e) ds1.p(1, this.V0);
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

    public final void O(Canvas canvas, ViewGroup viewGroup) {
        if (this.F == null || getHeight() >= viewGroup.getHeight()) {
            return;
        }
        canvas.save();
        canvas.translate(this.F.getX() + getX(), this.F.getY() + getY());
        this.F.draw(canvas);
        canvas.restore();
    }

    public final void P() {
        byte b = 0;
        this.Q = false;
        this.R = true;
        this.w.setVisibility(0);
        this.W = false;
        e eVar = (e) ds1.p(2, this.V0);
        View view = eVar.fragmentView;
        if (view == null && (view = eVar.performCreateView(this.R0)) != null && eVar.isSupportEdgeToEdge() && eVar.drawEdgeNavigationBar()) {
            i6 i6Var = new i6(eVar, b);
            WeakHashMap weakHashMap = rrc.a;
            jrc.i(view, i6Var);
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
            bm.E2(aVar);
            if (this.J0) {
                eVar.actionBar.setOccupyStatusBar(false);
            }
            this.w.addView(eVar.actionBar);
        }
        eVar.setTitleOverlayTextIfActionBarAttached(this.N0, this.O0, this.P0);
        eVar.attachSheets(this.w);
        if (!eVar.hasOwnBackground && view.getBackground() == null) {
            ezb.h(cyb.X5, null, view);
        }
        eVar.onResume();
        if (this.r0 != null) {
            this.j0 = eVar.getThemeDescriptions();
        }
        this.s.setLayerType(2, null);
        ((e) ds1.p(1, this.V0)).prepareFragmentToSlide(true, true);
        eVar.prepareFragmentToSlide(false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Q(cr5 cr5Var) {
        br5 br5Var;
        ArrayList arrayList;
        jw3 jw3Var;
        e eVar;
        int i;
        int i2;
        LaunchActivity launchActivity;
        Dialog dialog;
        e d0 = zv0.d0(cr5Var.a);
        cr5Var.a = d0;
        boolean z = cr5Var.b;
        boolean z2 = cr5Var.c;
        boolean z3 = cr5Var.d;
        boolean z4 = cr5Var.e;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = cr5Var.f;
        byte b = 0;
        if (d0 == null || h() || !(((br5Var = this.Q0) == null || !z3 || br5Var.l(this, cr5Var)) && d0.onFragmentCreate())) {
            return false;
        }
        jw3 edgeToEdgeSupportMode = d0.getEdgeToEdgeSupportMode();
        jw3 jw3Var2 = jw3.a;
        boolean z5 = edgeToEdgeSupportMode != jw3Var2;
        boolean drawEdgeNavigationBar = d0.drawEdgeNavigationBar();
        e lastFragment = getLastFragment();
        Dialog visibleDialog = lastFragment != null ? lastFragment.getVisibleDialog() : null;
        if (visibleDialog == null && (launchActivity = LaunchActivity.I1) != null) {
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
                ArrayList arrayList3 = LaunchActivity.I1.D0;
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
        if (lastFragment != null && visibleDialog != null && visibleDialog.isShowing() && ((visibleDialog instanceof b32) || (visibleDialog instanceof fy0))) {
            kh0 kh0Var = new kh0();
            kh0Var.a = true;
            lastFragment.showAsSheet(d0, kh0Var);
            return true;
        }
        if (o21.a) {
            bg4.b("present fragment " + d0.getClass().getSimpleName() + " args=" + d0.getArguments());
        }
        int i3 = 0;
        while (true) {
            arrayList = nmb.y1;
            if (i3 >= arrayList.size()) {
                break;
            }
            ((nmb) arrayList.get(i3)).o(false);
            i3++;
        }
        arrayList.clear();
        hz0 hz0Var = this.F;
        if (hz0Var != null && !hz0Var.c) {
            LaunchActivity.K();
        }
        if (this.h && this.b0) {
            Runnable runnable = this.e;
            if (runnable != null) {
                bm.r(runnable);
                this.e = null;
            }
            j(false, true);
        }
        d0.setInPreviewMode(z4);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.K;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout2.getParent() != null) {
                ((ViewGroup) this.K.getParent()).removeView(this.K);
            }
            this.K = null;
        }
        this.K = actionBarPopupWindow$ActionBarPopupWindowLayout;
        d0.setInMenuMode(actionBarPopupWindow$ActionBarPopupWindowLayout != null);
        Activity activity = this.R0;
        if (activity.getCurrentFocus() != null && d0.hideKeyboardOnShow() && !z4) {
            bm.w1(activity.getCurrentFocus());
        }
        boolean z6 = z4 || (!z2 && lj7.e1().getBoolean("view_animations", true));
        if (this.V0.isEmpty()) {
            jw3Var = jw3Var2;
            eVar = null;
        } else {
            jw3Var = jw3Var2;
            eVar = (e) ds1.p(1, this.V0);
        }
        d0.setParentLayout(this);
        View view = d0.fragmentView;
        if (view == null) {
            view = d0.performCreateView(activity);
            if (view != null && d0.isSupportEdgeToEdge() && d0.drawEdgeNavigationBar()) {
                i6 i6Var = new i6(d0, b);
                WeakHashMap weakHashMap = rrc.a;
                jrc.i(view, i6Var);
                this.w.invalidate();
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                d0.onRemoveFromParent();
                viewGroup.removeView(view);
            }
        }
        this.w.addView(view);
        b bVar = this.w;
        if (z4) {
            edgeToEdgeSupportMode = jw3Var;
        }
        bVar.setShouldHandleBottomInsets(edgeToEdgeSupportMode);
        this.w.setDrawNavigationBar(!z4 && drawEdgeNavigationBar);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            this.w.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            i = bm.M(24.0f) + actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.topMargin = ((getMeasuredHeight() - bm.n) - i) - bm.M(6.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setLayoutParams(layoutParams);
        } else {
            i = 0;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        if (z4) {
            int previewHeight = d0.getPreviewHeight();
            int i4 = bm.m;
            if (previewHeight > 0) {
                i2 = 2;
                if (previewHeight < getMeasuredHeight() - i4) {
                    layoutParams2.height = previewHeight;
                    layoutParams2.topMargin = (((getMeasuredHeight() - i4) - previewHeight) / 2) + i4;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                        layoutParams2.bottomMargin = ps9.v(8.0f, i, layoutParams2.bottomMargin);
                    }
                    int M = bm.M(8.0f);
                    layoutParams2.leftMargin = M;
                    layoutParams2.rightMargin = M;
                }
            } else {
                i2 = 2;
            }
            int M2 = bm.M(actionBarPopupWindow$ActionBarPopupWindowLayout != null ? 0.0f : 24.0f);
            layoutParams2.bottomMargin = M2;
            layoutParams2.topMargin = M2;
            int i5 = bm.m;
            int i6 = M2 + i5;
            layoutParams2.topMargin = i6;
            if (z5) {
                layoutParams2.topMargin = i6 + i5;
            }
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            }
            int M3 = bm.M(8.0f);
            layoutParams2.leftMargin = M3;
            layoutParams2.rightMargin = M3;
        } else {
            i2 = 2;
            layoutParams2.leftMargin = 0;
            layoutParams2.rightMargin = 0;
            layoutParams2.bottomMargin = 0;
            layoutParams2.topMargin = 0;
        }
        view.setLayoutParams(layoutParams2);
        a aVar = d0.actionBar;
        if (aVar != null && aVar.L) {
            if (this.J0) {
                aVar.setOccupyStatusBar(false);
            }
            bm.E2(d0.actionBar);
            this.w.addView(d0.actionBar);
        }
        d0.setTitleOverlayTextIfActionBarAttached(this.N0, this.O0, this.P0);
        d0.attachSheets(this.w);
        this.V0.add(d0);
        I("presentFragment");
        d0.onResume();
        this.E = d0.actionBar;
        if (!d0.hasOwnBackground && view.getBackground() == null) {
            ezb.h(cyb.X5, null, view);
        }
        b bVar2 = this.s;
        b bVar3 = this.w;
        this.s = bVar3;
        this.w = bVar2;
        bVar3.setVisibility(0);
        setInnerTranslationX(0.0f);
        this.s.setTranslationY(0.0f);
        if (z4) {
            if (!(d0 instanceof gw1)) {
                float M4 = bm.M(actionBarPopupWindow$ActionBarPopupWindowLayout == null ? 24.0f : 12.0f);
                sj sjVar = hsc.a;
                view.setOutlineProvider(new fsc(0, M4));
            } else if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                view.setOutlineProvider(new n6());
            } else {
                float M5 = bm.M(29.0f);
                sj sjVar2 = hsc.a;
                view.setOutlineProvider(new fsc(0, M5));
            }
            view.setClipToOutline(true);
            view.setElevation(bm.M(4.0f));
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
            cyb.p0.setAlpha(0);
        }
        bringChildToFront(this.s);
        b bVar4 = this.x;
        if (bVar4 != null) {
            bringChildToFront(bVar4);
        }
        if (!z6) {
            U(eVar, z);
            View view2 = this.I0;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        if (this.r0 != null) {
            this.j0 = d0.getThemeDescriptions();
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
            d0.onTransitionAnimationStart(true, false);
            d0.onTransitionAnimationEnd(true, false);
            d0.onBecomeFullyVisible();
            return true;
        }
        if (this.H0 && this.V0.size() == 1) {
            U(eVar, z);
            this.C0 = System.currentTimeMillis();
            this.a0 = true;
            this.G0 = new ch2(eVar, d0, (byte) 21);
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
            d0.onTransitionAnimationStart(true, false);
            AnimatorSet animatorSet = new AnimatorSet();
            this.L = animatorSet;
            animatorSet.playTogether(arrayList4);
            this.L.setInterpolator(f73.h);
            this.L.setDuration(200L);
            this.L.addListener(new k6(this, (byte) 1));
            this.L.start();
            return true;
        }
        this.b0 = z4;
        this.C0 = System.currentTimeMillis();
        this.a0 = true;
        jh7 jh7Var = new jh7(this, z4, actionBarPopupWindow$ActionBarPopupWindowLayout, z, eVar, d0);
        e eVar2 = eVar;
        this.G0 = jh7Var;
        boolean needDelayOpenAnimation = d0.needDelayOpenAnimation();
        boolean z7 = !needDelayOpenAnimation;
        if (!needDelayOpenAnimation) {
            if (eVar2 != null) {
                eVar2.onTransitionAnimationStart(false, false);
            }
            d0.onTransitionAnimationStart(true, false);
        }
        this.Y0 = false;
        this.J = eVar2;
        this.I = d0;
        AnimatorSet onCustomTransitionAnimation = !z4 ? d0.onCustomTransitionAnimation(true, new j6(this, (byte) 4)) : null;
        if (onCustomTransitionAnimation != null) {
            if (!z4 && ((this.s.b || this.w.b) && eVar2 != null)) {
                eVar2.saveKeyboardPositionBeforeTransition();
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
            if (!d0.needDelayOpenAnimation()) {
                f0(true, true, z4);
                return true;
            }
            q6 q6Var = new q6(this, d0, z4, b);
            this.e = q6Var;
            bm.g3(q6Var, 200L);
            return true;
        }
        if (eVar2 != null && !z4) {
            eVar2.saveKeyboardPositionBeforeTransition();
        }
        this.d = new o6(this, z7, eVar2, d0, z4);
        if (d0.needDelayOpenAnimation()) {
            this.e = new p6(this, eVar2, d0, z4);
        }
        bm.g3(this.d, 250L);
        return true;
    }

    public final boolean R(e eVar) {
        return Q(new cr5(eVar));
    }

    public final boolean S(e eVar, boolean z) {
        cr5 cr5Var = new cr5(eVar);
        cr5Var.b = z;
        return Q(cr5Var);
    }

    public final boolean T(e eVar, boolean z, boolean z2) {
        cr5 cr5Var = new cr5(eVar);
        cr5Var.b = z;
        cr5Var.c = z2;
        cr5Var.d = true;
        cr5Var.e = false;
        return Q(cr5Var);
    }

    public final void U(e eVar, boolean z) {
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
            I("presentFragmentInternalRemoveOld");
        } else {
            View view = eVar.fragmentView;
            if (view != null && (viewGroup2 = (ViewGroup) view.getParent()) != null) {
                eVar.onRemoveFromParent();
                try {
                    viewGroup2.removeViewInLayout(eVar.fragmentView);
                } catch (Exception e) {
                    bg4.g(e, true);
                    try {
                        viewGroup2.removeView(eVar.fragmentView);
                    } catch (Exception e2) {
                        bg4.g(e2, true);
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

    public final void V(boolean z, boolean z2) {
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
        br5 br5Var = this.Q0;
        if (br5Var != null) {
            br5Var.b(this, z);
        }
        if (z2) {
            d0();
        }
    }

    public final void W() {
        V(true, true);
    }

    public final void X() {
        this.s.removeAllViews();
        this.w.removeAllViews();
        this.E = null;
        this.I = null;
        this.J = null;
    }

    public final void Y() {
        while (this.V0.size() > 0) {
            c0((e) this.V0.get(0), false);
        }
        View view = this.I0;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(180L).withEndAction(new j6(this, (byte) 5)).start();
        }
    }

    public final void Z(int i) {
        if (i < 0 || i >= getFragmentStack().size()) {
            return;
        }
        b0((e) getFragmentStack().get(i), false);
    }

    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            int[] iArr = new int[arrayList.size()];
            this.d0.add(iArr);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                iArr[i] = ((gzb) arrayList.get(i)).c();
            }
        }
    }

    public final void a0(e eVar) {
        b0(eVar, false);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        ndd nddVar = this.t1;
        if (nddVar != null) {
            m(view, nddVar);
        }
    }

    public final boolean b(int i, e eVar) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        e d0 = zv0.d0(eVar);
        br5 br5Var = this.Q0;
        byte b = 0;
        if ((br5Var != null && !br5Var.h(d0, this)) || !d0.onFragmentCreate() || this.V0.contains(d0)) {
            return false;
        }
        d0.setParentLayout(this);
        Activity activity = this.R0;
        if (i == -1 || i == -2) {
            if (!this.V0.isEmpty()) {
                e eVar2 = (e) ds1.p(1, this.V0);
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
            this.V0.add(d0);
            if (i != -2) {
                View view2 = d0.fragmentView;
                if (view2 == null) {
                    view2 = d0.performCreateView(activity);
                    if (view2 != null && d0.isSupportEdgeToEdge() && d0.drawEdgeNavigationBar()) {
                        i6 i6Var = new i6(d0, b);
                        WeakHashMap weakHashMap = rrc.a;
                        jrc.i(view2, i6Var);
                        this.s.invalidate();
                    }
                } else {
                    ViewGroup viewGroup3 = (ViewGroup) view2.getParent();
                    if (viewGroup3 != null) {
                        d0.onRemoveFromParent();
                        viewGroup3.removeView(view2);
                    }
                }
                if (!d0.hasOwnBackground && view2.getBackground() == null) {
                    ezb.h(cyb.X5, null, view2);
                }
                this.s.addView(view2, h3f.c(-1.0f, -1));
                this.s.setShouldHandleBottomInsets(d0.getEdgeToEdgeSupportMode());
                this.s.setDrawNavigationBar(d0.drawEdgeNavigationBar());
                a aVar2 = d0.actionBar;
                if (aVar2 != null && aVar2.L) {
                    if (this.J0) {
                        aVar2.setOccupyStatusBar(false);
                    }
                    ViewGroup viewGroup4 = (ViewGroup) d0.actionBar.getParent();
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(d0.actionBar);
                    }
                    this.s.addView(d0.actionBar);
                }
                d0.setTitleOverlayTextIfActionBarAttached(this.N0, this.O0, this.P0);
                d0.attachSheets(this.s);
                d0.onResume();
                d0.onTransitionAnimationEnd(false, true);
                d0.onTransitionAnimationEnd(true, true);
                d0.onBecomeFullyVisible();
            }
            I("addFragmentToStack " + i);
        } else {
            if (i == -3) {
                View view3 = d0.fragmentView;
                if (view3 == null) {
                    view3 = d0.performCreateView(activity);
                    if (view3 != null && d0.isSupportEdgeToEdge() && d0.drawEdgeNavigationBar()) {
                        i6 i6Var2 = new i6(d0, b);
                        WeakHashMap weakHashMap2 = rrc.a;
                        jrc.i(view3, i6Var2);
                        this.s.invalidate();
                    }
                } else {
                    ViewGroup viewGroup5 = (ViewGroup) view3.getParent();
                    if (viewGroup5 != null) {
                        d0.onRemoveFromParent();
                        viewGroup5.removeView(view3);
                    }
                }
                if (!d0.hasOwnBackground && view3.getBackground() == null) {
                    ezb.h(cyb.X5, null, view3);
                }
                b bVar = this.s;
                bVar.addView(view3, Utilities.j(0, bVar.getChildCount(), 0), h3f.c(-1.0f, -1));
                this.s.setShouldHandleBottomInsets(d0.getEdgeToEdgeSupportMode());
                this.s.setDrawNavigationBar(d0.drawEdgeNavigationBar());
                a aVar3 = d0.actionBar;
                if (aVar3 != null && aVar3.L) {
                    if (this.J0) {
                        aVar3.setOccupyStatusBar(false);
                    }
                    ViewGroup viewGroup6 = (ViewGroup) d0.actionBar.getParent();
                    if (viewGroup6 != null) {
                        viewGroup6.removeView(d0.actionBar);
                    }
                    this.s.addView(d0.actionBar);
                }
                d0.setTitleOverlayTextIfActionBarAttached(this.N0, this.O0, this.P0);
                d0.attachSheets(this.s);
                i = 0;
            }
            this.V0.add(i, d0);
            I("addFragmentToStack");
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

    public final void b0(e eVar, boolean z) {
        if ((this.V0.size() > 0 && ds1.p(1, this.V0) == eVar) || (this.V0.size() > 1 && ds1.p(2, this.V0) == eVar)) {
            K();
            H();
        }
        f("removeFragmentFromStack " + z);
        if (this.H0 && this.V0.size() == 1 && bm.R1()) {
            j(true, false);
            return;
        }
        if (this.Q0 != null && this.V0.size() == 1 && bm.R1()) {
            this.Q0.k(this);
        }
        c0(eVar, eVar.allowFinishFragmentInsteadOfRemoveFromStack() && !z);
    }

    public final void c(ArrayList arrayList) {
        if (arrayList != null) {
            this.i0.add(arrayList);
            int[] iArr = new int[arrayList.size()];
            this.c0.add(iArr);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                gzb gzbVar = (gzb) arrayList.get(i);
                iArr[i] = gzbVar.c();
                fzb fzbVar = gzbVar.g;
                gzbVar.g = null;
                if (fzbVar != null) {
                    ArrayList arrayList2 = this.k0;
                    if (!arrayList2.contains(fzbVar)) {
                        arrayList2.add(fzbVar);
                    }
                }
            }
        }
    }

    public final void c0(e eVar, boolean z) {
        if (this.V0.contains(eVar)) {
            if (z && ds1.p(1, this.V0) == eVar) {
                eVar.finishFragment();
                return;
            }
            if (ds1.p(1, this.V0) == eVar && this.V0.size() > 1) {
                eVar.finishFragment(false);
                return;
            }
            eVar.onPause();
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
            this.V0.remove(eVar);
            I("removeFragmentFromStackInternal " + z);
        }
    }

    public final void d(boolean z) {
        Animator customSlideTransition;
        e eVar = !this.V0.isEmpty() ? (e) ds1.p(1, this.V0) : null;
        if (eVar == null) {
            return;
        }
        float x = this.s.getX();
        AnimatorSet animatorSet = new AnimatorSet();
        boolean shouldOverrideSlideTransition = eVar.shouldOverrideSlideTransition(false, z);
        b bVar = this.s;
        Property property = View.TRANSLATION_X;
        if (z) {
            int max = Math.max((int) ((320.0f / bVar.getMeasuredWidth()) * x), A() ? rv7.q5 : rv7.E1);
            if (!shouldOverrideSlideTransition) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.s, (Property<b, Float>) property, 0.0f);
                long j = max;
                animatorSet.playTogether(ofFloat.setDuration(j), ObjectAnimator.ofFloat(this, "innerTranslationX", 0.0f).setDuration(j));
                if (A()) {
                    animatorSet.setInterpolator(f73.h);
                }
            }
        } else {
            x = Math.abs(bVar.getMeasuredWidth() - x);
            int max2 = Math.max((int) ((200.0f / this.s.getMeasuredWidth()) * x), A() ? 380 : 50);
            if (!shouldOverrideSlideTransition) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.s, (Property<b, Float>) property, r5.getMeasuredWidth() + (this.k1 ? bm.M(56.0f) : 0));
                long j2 = max2;
                animatorSet.playTogether(ofFloat2.setDuration(j2), ObjectAnimator.ofFloat(this, "innerTranslationX", this.s.getMeasuredWidth()).setDuration(j2));
                if (A()) {
                    animatorSet.setInterpolator(f73.h);
                }
            }
        }
        Animator customSlideTransition2 = eVar.getCustomSlideTransition(false, z, x);
        if (customSlideTransition2 != null) {
            animatorSet.playTogether(customSlideTransition2);
        }
        e eVar2 = (e) ds1.p(2, this.V0);
        if (eVar2 != null && (customSlideTransition = eVar2.getCustomSlideTransition(false, z, x)) != null) {
            animatorSet.playTogether(customSlideTransition);
        }
        animatorSet.addListener(new y5(this, z));
        this.o1 = animatorSet;
        animatorSet.start();
        this.U = true;
    }

    public final void d0() {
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
                    i6 i6Var = new i6(eVar2, b);
                    WeakHashMap weakHashMap = rrc.a;
                    jrc.i(view2, i6Var);
                    this.s.invalidate();
                }
            } else {
                ViewGroup viewGroup3 = (ViewGroup) view2.getParent();
                if (viewGroup3 != null) {
                    eVar2.onRemoveFromParent();
                    viewGroup3.removeView(view2);
                }
            }
            this.s.addView(view2, h3f.c(-1.0f, -1));
            this.s.setShouldHandleBottomInsets(eVar2.getEdgeToEdgeSupportMode());
            this.s.setDrawNavigationBar(eVar2.drawEdgeNavigationBar());
            a aVar2 = eVar2.actionBar;
            if (aVar2 != null && aVar2.L) {
                if (this.J0) {
                    aVar2.setOccupyStatusBar(false);
                }
                bm.E2(eVar2.actionBar);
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
            ezb.h(cyb.X5, null, view2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.F == null || t(true) <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, getHeight() - (this.F.getMeasuredHeight() + this.u1.d), getWidth(), getHeight(), this.F.getBackgroundPaint());
        }
        this.b1 = true;
        if (this.T0) {
            canvas2.save();
            float M = bm.M(24.0f);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.c1.rewind();
            this.c1.addRoundRect(rectF, M, M, Path.Direction.CW);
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
        br5 br5Var = this.Q0;
        return (br5Var != null && br5Var.j()) || super.dispatchKeyEventPreIme(keyEvent);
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
        jh0 jh0Var;
        boolean z = motionEvent.getY() > ((float) ((getHeight() - t(true)) - this.u1.d));
        l6 l6Var = this.H;
        jh0 jh0Var2 = null;
        if (l6Var != null && l6Var.getLastSheet() != null) {
            jh0Var = this.H.getLastSheet();
            if (jh0Var.x()) {
            }
        }
        jh0Var = null;
        if (jh0Var == null && getLastFragment() != null && getLastFragment().getLastSheet() != null) {
            jh0Var = getLastFragment().getLastSheet();
            if (jh0Var.x()) {
            }
            if (jh0Var2 != null) {
                if (motionEvent.getAction() == 0) {
                    this.r1 = z;
                }
                if (!this.r1) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.r1 = false;
                    }
                    return jh0Var2.d().dispatchTouchEvent(motionEvent);
                }
            }
            if (motionEvent.getAction() != 1 || motionEvent.getAction() == 3) {
                this.r1 = false;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        jh0Var2 = jh0Var;
        if (jh0Var2 != null) {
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
        dz0 dz0Var;
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingRight = getPaddingRight() + ((int) this.P);
        int paddingLeft = getPaddingLeft();
        int paddingLeft2 = getPaddingLeft() + width;
        if (view == this.w) {
            paddingLeft2 = bm.M(1.0f) + paddingRight;
        } else if (view == this.s) {
            i = paddingLeft2;
            i2 = paddingRight;
            int save = canvas.save();
            if (view != this.F || (dz0Var = this.G) == null) {
                canvas2 = canvas;
            } else {
                boolean z = this.b1;
                boolean z2 = this.e1;
                int width2 = getWidth();
                getY();
                getHeight();
                canvas2 = canvas;
                dz0Var.a(canvas2, z, z2, width2, 1.0f);
                this.b1 = false;
            }
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31 && !this.b && (paddingRight != 0 || this.a1 != -1)) {
                if (view != this.s) {
                    WindowInsets rootWindowInsets2 = getRootWindowInsets();
                    if (rootWindowInsets2 != null) {
                        RectF rectF = bm.P;
                        float f2 = paddingRight;
                        rectF.set(f2, 0.0f, getWidth() + paddingRight, getHeight());
                        if (A()) {
                            if (this.k1) {
                                f = 56.0f;
                                min = bm.U1(1.0f, bm.U1(0.9f, 0.85f, 1.0f - this.s.getAlpha()), Utilities.l(f2 / bm.O(56.0f)));
                            } else {
                                f = 56.0f;
                                min = 1.0f - Math.min(0.25f, (0.05f * f2) / bm.O(56.0f));
                            }
                            float j2 = (paddingRight <= bm.M(f) || this.U || !this.k1) ? Utilities.j(paddingRight, bm.M(f), 0) : f2;
                            if (!this.k1 || this.n1) {
                                canvas2.translate(-j2, 0.0f);
                                i = (int) (i + j2);
                            } else {
                                canvas2.translate(-j2, 0.0f);
                                rectF.set(f2, 0.0f, getWidth() + paddingRight, getHeight());
                                i = (int) (i + j2);
                            }
                            canvas2.scale(min, min, this.n1 ? rectF.right - bm.M(82.0f) : rectF.left + bm.M(82.0f), this.k1 ? this.m1 : rectF.centerY());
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
                            float l = Utilities.l(Math.abs(paddingRight) / bm.O(12.0f));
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
                    if (A()) {
                        i = getPaddingLeft() + width;
                    }
                }
            }
            int save2 = canvas2.save();
            if (!y() && !this.h) {
                canvas2.clipRect(i2, 0, i, getHeight());
            }
            if ((!this.h || this.b0) && view == (bVar = this.s) && (childAt = bVar.getChildAt(0)) != null) {
                this.r.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.r.draw(canvas2);
                if (this.K == null) {
                    int M = bm.M(32.0f);
                    int measuredWidth = (getMeasuredWidth() - M) / 2;
                    int translationY = (int) ((bVar.getTranslationY() + childAt.getTop()) - bm.M(12.0f));
                    cyb.p0.setBounds(measuredWidth, translationY, M + measuredWidth, (M / 2) + translationY);
                    cyb.p0.draw(canvas2);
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
                int b = m4f.b((i5 * rv7.d4) / bm.M(20.0f), 0, rv7.d4);
                if (b > 0) {
                    int i6 = t(false) == 0 ? ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin : 0;
                    if (i3 < 31 || this.b) {
                        Drawable drawable = x1;
                        drawable.setBounds(paddingRight - drawable.getIntrinsicWidth(), view.getTop(), paddingRight, view.getBottom() + i6);
                        x1.setAlpha(b);
                        x1.draw(canvas2);
                    }
                }
            } else if (view == this.w) {
                y1.setColor(Color.argb((int) (m4f.a(i5 / width, 0.0f, 0.8f) * 120.0f), 0, 0, 0));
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
        if (!y()) {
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

    public final void e(er5 er5Var, Runnable runnable) {
        byb bybVar;
        if (this.a0 || this.R) {
            this.u0 = true;
            this.v0 = er5Var.a;
            this.x0 = er5Var.c;
            this.y0 = er5Var.b;
            this.w0 = er5Var.g;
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
        int size = er5Var.e ? 1 : this.V0.size();
        mv6 mv6Var = new mv6((Object) this, size, (Object) er5Var, (Object) runnable, (byte) 2);
        if (size < 1 || !er5Var.f || !er5Var.g) {
            mv6Var.run();
            return;
        }
        if (er5Var.m == null) {
            e0(null);
        }
        int i = er5Var.b;
        if (i != -1 && (bybVar = er5Var.a) != null) {
            bybVar.u(i);
            cyb.x1(er5Var.a, true, false, true, false, false);
        }
        byb bybVar2 = er5Var.a;
        boolean z = er5Var.c;
        if (runnable == null) {
            cyb.q(bybVar2, true, z);
            mv6Var.run();
            return;
        }
        c1 c1Var = new c1(mv6Var, (byte) 3);
        int i2 = cyb.a;
        if (bybVar2 == null) {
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
        if (bybVar2.b == null && bybVar2.d == null) {
            if (!z) {
                SharedPreferences.Editor edit = lj7.e1().edit();
                edit.remove("theme");
                edit.apply();
            }
            cyb.cm.clear();
            cyb.d0 = 0;
            cyb.e0 = null;
            cyb.b0 = null;
            cyb.c0 = null;
            if (!z && cyb.M == null) {
                cyb.K = bybVar2;
                if (cyb.I == cyb.J) {
                    cyb.T = 2000;
                    cyb.U = SystemClock.elapsedRealtime();
                    bm.g3(new kn6((byte) 4), 2100L);
                }
            }
            cyb.I = bybVar2;
            cyb.r1(false, false);
            if (cyb.M == null && !cyb.Q) {
                lj7.s1(bybVar2.F).J4(bybVar2, bybVar2.i(false), z, false);
            }
            c1Var.run();
        }
        if (!z) {
            SharedPreferences.Editor edit2 = lj7.e1().edit();
            edit2.putString("theme", bybVar2.k());
            edit2.apply();
        }
        String[] strArr = new String[1];
        try {
            ni7 ni7Var = new ni7((Object) strArr, (Object) bybVar2, z, (Object) c1Var, (byte) 18);
            int i3 = cyb.om + 1;
            cyb.om = i3;
            u71 u71Var = new u71(i3, c1Var, ni7Var);
            String str = bybVar2.d;
            if (str != null) {
                Utilities.i.b(new a2b((Object) u71Var, obj, (Object) str, obj, (byte) 14));
            } else {
                Utilities.i.b(new a2b((Object) u71Var, (Object) new File(bybVar2.b), obj, (Object) strArr, (byte) 14));
            }
        } catch (Exception e2) {
            e = e2;
            bybVar2 = bybVar2;
            z = z;
            c1Var = c1Var;
            bg4.g(e, true);
            if (cyb.M == null) {
                lj7.s1(bybVar2.F).J4(bybVar2, bybVar2.i(false), z, false);
            }
            c1Var.run();
        }
    }

    public final void e0(ew1 ew1Var) {
        try {
            int i = cyb.Z4;
            this.l0 = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.l0[i2] = ew1Var != null ? ew1Var.i(i2) : cyb.v0(null, i2, false);
            }
        } catch (Exception e) {
            bg4.g(e, true);
            this.l0 = null;
        }
    }

    public final void f(String str) {
        boolean z = o21.a;
        ArrayList arrayList = this.p1;
        StringBuilder m = o40.m(str, " ");
        m.append(this.V0.size());
        arrayList.add(0, m.toString());
        if (this.p1.size() > 20) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < 10; i++) {
                arrayList2.add((String) this.p1.get(i));
            }
            this.p1 = arrayList2;
        }
        j6 j6Var = this.q1;
        bm.r(j6Var);
        bm.g3(j6Var, 500L);
    }

    public final void f0(boolean z, boolean z2, boolean z3) {
        if (z2) {
            this.L0 = 0.0f;
            this.M0 = System.nanoTime() / 1000000;
        }
        m6 m6Var = new m6(this, z2, z3, z);
        this.K0 = m6Var;
        bm.f3(m6Var);
    }

    public final void g() {
        if (this.z0) {
            V(this.A0, this.B0);
            this.z0 = false;
        } else if (this.u0) {
            er5 er5Var = new er5(this.v0, this.y0, this.x0, true);
            boolean z = this.w0;
            if (!z) {
                er5Var.g = z;
                er5Var.f = z;
            }
            e(er5Var, null);
            this.v0 = null;
            this.u0 = false;
        }
    }

    public final boolean g0() {
        e eVar = !this.V0.isEmpty() ? (e) ds1.p(1, this.V0) : null;
        return (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().x()) ? false : true;
    }

    @Override // fr5
    public e getBackgroundFragment() {
        if (getFragmentStack().size() <= 1) {
            return null;
        }
        return (e) getFragmentStack().get(getFragmentStack().size() - 2);
    }

    @Override // fr5
    public vy0 getBottomSheet() {
        return null;
    }

    public hz0 getBottomSheetTabs() {
        return this.F;
    }

    public float getCurrentPreviewFragmentAlpha() {
        if (!this.h && !this.b0 && !this.n) {
            return 0.0f;
        }
        e eVar = this.J;
        return ((eVar == null || !eVar.inPreviewMode) ? this.s : this.w).getAlpha();
    }

    public cu3 getDrawerLayoutContainer() {
        return this.y;
    }

    @Override // fr5
    public List<e> getFragmentStack() {
        return this.V0;
    }

    public float getInnerTranslationX() {
        return this.P;
    }

    @Override // fr5
    public e getLastFragment() {
        if (this.V0.isEmpty()) {
            return null;
        }
        return (e) ds1.p(1, this.V0);
    }

    public e getLastFragmentIncludeMainTabs() {
        e lastFragment = getLastFragment();
        return lastFragment instanceof yp6 ? ((yp6) lastFragment).d0() : lastFragment;
    }

    @Override // fr5
    public z97 getMessageDrawableOutMediaStart() {
        return this.g0;
    }

    @Override // fr5
    public z97 getMessageDrawableOutStart() {
        return this.f0;
    }

    @Override // fr5
    public Activity getParentActivity() {
        Context context = getView().getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        gi6.j("NavigationLayout added in non-activity context!");
        return null;
    }

    @Override // fr5
    public List<ne0> getPulledDialogs() {
        return this.W0;
    }

    @Override // fr5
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

    public s54 getSheetFragment() {
        return u();
    }

    @Override // fr5
    public float getThemeAnimationValue() {
        return this.t0;
    }

    @Override // fr5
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
            D(true);
        }
        return this.a0;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void i(boolean z) {
        j(z, false);
    }

    public final void j(boolean z, boolean z2) {
        boolean z3;
        e lastFragment = getLastFragment();
        if (lastFragment == null || !lastFragment.closeLastFragment()) {
            br5 br5Var = this.Q0;
            if ((br5Var != null && !br5Var.k(this)) || h() || this.V0.isEmpty()) {
                return;
            }
            Activity activity = this.R0;
            if (activity.getCurrentFocus() != null) {
                bm.w1(activity.getCurrentFocus());
            }
            setInnerTranslationX(0.0f);
            byte b = 0;
            byte b2 = 1;
            boolean z4 = !z2 && (this.h || this.b0 || (z && lj7.e1().getBoolean("view_animations", true)));
            e eVar = (e) ds1.p(1, this.V0);
            AnimatorSet animatorSet = null;
            e eVar2 = this.V0.size() > 1 ? (e) ds1.p(2, this.V0) : null;
            if (eVar2 != null) {
                bm.n3(activity, cyb.v0(null, cyb.m8, false) == -1 || (eVar2.hasForceLightStatusBar() && !cyb.A0().o()));
                b bVar = this.s;
                this.s = this.w;
                this.w = bVar;
                eVar2.setParentLayout(this);
                View view = eVar2.fragmentView;
                if (view == null && (view = eVar2.performCreateView(activity)) != null && eVar2.isSupportEdgeToEdge() && eVar2.drawEdgeNavigationBar()) {
                    i6 i6Var = new i6(eVar2, b);
                    WeakHashMap weakHashMap = rrc.a;
                    jrc.i(view, i6Var);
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
                            bg4.g(e, true);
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
                        bm.E2(eVar2.actionBar);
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
                    ezb.h(cyb.X5, null, view);
                }
                if (z4) {
                    this.C0 = System.currentTimeMillis();
                    this.a0 = true;
                    eVar.setRemovingFromStack(true);
                    this.F0 = new iy6((Object) this, (Object) eVar, (Object) eVar2, (byte) 7);
                    if (!this.h && !this.b0) {
                        animatorSet = eVar.onCustomTransitionAnimation(false, new j6(this, (byte) 3));
                    }
                    if (animatorSet == null) {
                        if (!this.h) {
                            if (this.s.b || this.w.b) {
                                p1 p1Var = new p1(this, b2);
                                this.d = p1Var;
                                bm.g3(p1Var, 200L);
                            } else if (!this.b0) {
                                z3 = false;
                                f0(false, true, z3);
                            }
                        }
                        z3 = true;
                        f0(false, true, z3);
                    } else {
                        this.L = animatorSet;
                        e41 e41Var = e41.x;
                        if (e41Var != null && e41Var.m) {
                            e41Var.b();
                        }
                    }
                    I("closeLastFragment");
                } else {
                    k(eVar);
                    eVar.onTransitionAnimationEnd(false, true);
                    eVar2.onTransitionAnimationEnd(true, true);
                    eVar2.onBecomeFullyVisible();
                }
            } else if (!this.H0 || z2) {
                c0(eVar, false);
                setVisibility(8);
                View view2 = this.I0;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else {
                this.C0 = System.currentTimeMillis();
                this.a0 = true;
                this.F0 = new ch2(this, eVar, (byte) 20);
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
                this.L.addListener(new k6(this, (byte) 0));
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
        I("closeLastFragmentInternalRemoveOld");
    }

    public final void l() {
        List fragmentStack = getFragmentStack();
        if (fragmentStack.isEmpty()) {
            return;
        }
        ((e) ds1.p(1, fragmentStack)).dismissCurrentDialog();
    }

    public final void m(View view, ndd nddVar) {
        boolean z = this.T0;
        if (z) {
            if (!(view instanceof b) || !((b) view).y) {
                rrc.b(view, ndd.b);
                return;
            }
            int i = nddVar.a.f(8).d;
            View view2 = getParent() instanceof View ? (View) getParent() : null;
            int max = Math.max(0, i - (view2 != null ? Math.max(0, view2.getHeight() - getBottom()) : 0));
            ndd nddVar2 = ndd.b;
            int i2 = Build.VERSION.SDK_INT;
            ddd cddVar = i2 >= 34 ? new cdd(nddVar2) : i2 >= 30 ? new bdd(nddVar2) : i2 >= 29 ? new add(nddVar2) : new zcd(nddVar2);
            cddVar.c(8, uw5.b(0, 0, 0, max));
            rrc.b(view, cddVar.b());
            return;
        }
        boolean z2 = this.U0;
        boolean z3 = (z || z2 || !(getParent() instanceof RelativeLayout)) ? false : true;
        uw5 uw5Var = this.u1;
        uw5 uw5Var2 = this.v1;
        if (view instanceof hz0) {
            bm.y3(view, z2 ? 0 : uw5Var.a, 0, z3 ? 0 : uw5Var.c, uw5Var.d);
            return;
        }
        if (view instanceof b) {
            b bVar = (b) view;
            int t = t(false);
            int i3 = t > 0 ? uw5Var.d + t : 0;
            jw3 jw3Var = bVar.x;
            boolean z4 = jw3Var == jw3.c;
            int i4 = (z4 || z2) ? 0 : uw5Var2.a;
            int i5 = (z4 || z3) ? 0 : uw5Var2.c;
            int i6 = (!z4 || z2) ? uw5Var2.a : 0;
            int i7 = (!z4 || z3) ? uw5Var2.c : 0;
            if (jw3Var == jw3.a) {
                i3 = Math.max(i3, uw5Var2.d);
                rrc.b(view, ndd.b);
            } else {
                rrc.b(view, nddVar.a.m(i6, 0, i7, i3));
            }
            view.setPadding(i4, 0, i5, i3);
        }
    }

    public final void n(Canvas canvas, int i, int i2) {
        if (w1 == null || !goa.z1) {
            return;
        }
        int i3 = i / 2;
        if (w1.getAlpha() != i3) {
            w1.setAlpha(i3);
        }
        w1.setBounds(0, i2, getMeasuredWidth(), w1.getIntrinsicHeight() + i2);
        w1.draw(canvas);
    }

    public final void o() {
        boolean z = true;
        this.n = true;
        this.h = false;
        e eVar = (e) ds1.p(2, this.V0);
        e eVar2 = (e) ds1.p(1, this.V0);
        eVar2.fragmentView.setOutlineProvider(null);
        eVar2.fragmentView.setClipToOutline(false);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) eVar2.fragmentView.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.topMargin = 0;
        layoutParams.height = -1;
        eVar2.fragmentView.setLayoutParams(layoutParams);
        U(eVar, false);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(eVar2.fragmentView, (Property<View, Float>) View.SCALE_X, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(eVar2.fragmentView, (Property<View, Float>) View.SCALE_Y, 1.0f, 1.05f, 1.0f));
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new f73(0.42d, 0.0d, 0.58d, 1.0d));
        animatorSet.addListener(new v5((Object) this, (Object) eVar2, (byte) 2));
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
            if (cyb.v0(null, cyb.m8, false) != -1 && (!eVar2.hasForceLightStatusBar() || cyb.A0().o())) {
                z = false;
            }
            bm.n3(activity, z);
        } catch (Exception unused2) {
        }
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
            if (dialog instanceof vy0) {
                ((vy0) dialog).W(configuration);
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
        s6 s6Var;
        if (i == 82 && !h() && !this.R && (aVar = this.E) != null && !aVar.C() && (s6Var = aVar.F) != null) {
            int childCount = s6Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = s6Var.getChildAt(i2);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.getVisibility() != 0) {
                        continue;
                    } else {
                        if (t7Var.t()) {
                            t7Var.U(null, null);
                            break;
                        }
                        if (t7Var.T) {
                            s6Var.n(((Integer) t7Var.getTag()).intValue());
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
                hz0 hz0Var = this.F;
                if (childAt == hz0Var) {
                    hz0Var.setCurrentAccount(dlc.t0);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 8388659;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i13, getLayoutDirection());
                int i14 = i13 & rv7.w1;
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
        e eVar = !this.V0.isEmpty() ? (e) ds1.p(1, this.V0) : null;
        if (eVar != null && !eVar.isSupportEdgeToEdge() && g0()) {
            int z = z();
            eVar.setKeyboardHeightFromParent(z);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + z, TLObject.FLAG_30));
            return;
        }
        br5 br5Var = this.Q0;
        if (br5Var != null) {
            int[] iArr = this.f1;
            iArr[0] = i;
            iArr[1] = i2;
            br5Var.e(iArr);
            i = iArr[0];
            i2 = iArr[1];
        }
        this.e1 = z() > bm.M(20.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l6 l6Var;
        boolean z = false;
        if (!h() && !this.D0 && !this.U && !this.k1) {
            if (this.V0.size() > 1 && ((l6Var = this.H) == null || l6Var.getLastSheet() == null || !this.H.getLastSheet().s())) {
                if (motionEvent != null) {
                    if (motionEvent.getAction() == 0) {
                        if (((e) ds1.p(1, this.V0)).isSwipeBackEnabled(motionEvent)) {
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
                        if (this.a0 || this.h || !this.Q || this.R || max < bm.c1(true, 0.4f) || Math.abs(max) / 3 <= abs) {
                            if (this.R) {
                                if (!this.W) {
                                    Activity activity = this.R0;
                                    if (activity.getCurrentFocus() != null) {
                                        bm.w1(activity.getCurrentFocus());
                                    }
                                    ((e) ds1.p(1, this.V0)).onBeginSlide();
                                    this.W = true;
                                }
                                boolean A = A();
                                b bVar2 = this.s;
                                if (A) {
                                    float f = max;
                                    bVar2.setTranslationX((f / getWidth()) * bm.M(56.0f) * 5);
                                    setInnerTranslationX((f / getWidth()) * bm.M(56.0f) * 5);
                                } else {
                                    float f2 = max;
                                    bVar2.setTranslationX(f2);
                                    setInnerTranslationX(f2);
                                }
                            }
                        } else if (((e) ds1.p(1, this.V0)).canBeginSlide() && r(this, motionEvent.getX(), motionEvent.getY()) == null) {
                            this.S = (int) motionEvent.getX();
                            P();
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
                    e eVar = (e) ds1.p(1, this.V0);
                    if (!this.h && !this.b0 && !this.R && eVar.isSwipeBackEnabled(motionEvent)) {
                        float xVelocity = this.V.getXVelocity();
                        float yVelocity = this.V.getYVelocity();
                        if (xVelocity >= 3500.0f && xVelocity > Math.abs(yVelocity) && eVar.canBeginSlide()) {
                            this.S = (int) motionEvent.getX();
                            P();
                            if (!this.W) {
                                if (((Activity) getContext()).getCurrentFocus() != null) {
                                    bm.w1(((Activity) getContext()).getCurrentFocus());
                                }
                                this.W = true;
                            }
                        }
                    }
                    if (this.R) {
                        float x = this.s.getX();
                        float xVelocity2 = this.V.getXVelocity();
                        float yVelocity2 = this.V.getYVelocity();
                        if (!A() ? x < this.s.getMeasuredWidth() / 3.0f : !(x >= bm.M(56.0f) / 2 && xVelocity2 >= -1000.0f)) {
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

    public final boolean p(Menu menu) {
        return !this.V0.isEmpty() && ((e) ds1.p(1, this.V0)).extendActionMode(menu);
    }

    public final e q() {
        if (getFragmentStack().isEmpty()) {
            return null;
        }
        for (int size = getFragmentStack().size() - 1; size >= 0; size--) {
            e eVar = (e) getFragmentStack().get(size);
            if (eVar != null && !eVar.isFinishing() && !eVar.isRemovingFromStack() && ko6.class.isInstance(eVar)) {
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

    public final void s() {
        if (this.h || this.b0) {
            if (!this.a0 || this.F0 == null) {
                Runnable runnable = this.e;
                if (runnable != null) {
                    bm.r(runnable);
                    this.e = null;
                }
                j(true, false);
            }
        }
    }

    @Override // fr5
    public void setBackgroundView(View view) {
        this.I0 = view;
    }

    @Override // fr5
    public void setDelegate(br5 br5Var) {
        this.Q0 = br5Var;
    }

    @Override // fr5
    public void setDrawerLayoutContainer(cu3 cu3Var) {
        this.y = cu3Var;
    }

    @Override // fr5
    public void setFragmentPanTranslationOffset(int i) {
        b bVar = this.s;
        if (bVar != null) {
            bVar.setFragmentPanTranslationOffset(i);
        }
    }

    @Override // fr5
    public void setFragmentStack(List<e> list) {
        this.V0 = list;
        hz0 hz0Var = this.F;
        byte b = 1;
        byte b2 = 0;
        if (hz0Var != null) {
            j6 j6Var = new j6(this, b2);
            j6 j6Var2 = new j6(this, b);
            hz0Var.J.remove(j6Var);
            hz0Var.K.remove(j6Var2);
            bm.E2(this.F);
            this.F = null;
        }
        boolean z = this.S0;
        Activity activity = this.R0;
        if (z) {
            hz0 hz0Var2 = new hz0(activity, this);
            this.F = hz0Var2;
            this.G = new dz0(hz0Var2);
            hz0 hz0Var3 = this.F;
            j6 j6Var3 = new j6(this, b2);
            j6 j6Var4 = new j6(this, b);
            hz0Var3.J.add(j6Var3);
            hz0Var3.K.add(j6Var4);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.M(76.0f));
            layoutParams.gravity = 87;
            addView(this.F, layoutParams);
            pz0 pz0Var = LaunchActivity.I1.x0;
            if (pz0Var != null) {
                pz0Var.setTabsView(this.F);
            }
        }
        b bVar = this.w;
        if (bVar != null) {
            bm.E2(bVar);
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
            bm.E2(bVar3);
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
            bm.E2(bVar5);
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
        l6 l6Var = this.H;
        if (l6Var != null) {
            l6Var.setParentLayout(this);
            l6 l6Var2 = this.H;
            View view = l6Var2.fragmentView;
            if (view == null) {
                view = l6Var2.performCreateView(activity);
            }
            if (view.getParent() != this.x) {
                bm.E2(view);
                this.x.addView(view, h3f.c(-1.0f, -1));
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

    @Override // fr5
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
        float l = A() ? Utilities.l(f / (bm.M(56.0f) * 6)) : f / this.s.getMeasuredWidth();
        e eVar = (e) ds1.p(2, this.V0);
        eVar.onSlideProgress(false, l);
        e eVar2 = (e) ds1.p(1, this.V0);
        float a = m4f.a(l * 2.0f, 0.0f, 1.0f);
        if (!eVar2.isBeginToShow() || (navigationBarColor = eVar2.getNavigationBarColor()) == (navigationBarColor2 = eVar.getNavigationBarColor())) {
            return;
        }
        eVar2.setNavigationBarColor(hp2.f(a, navigationBarColor, navigationBarColor2));
    }

    @Override // fr5
    public void setIsSheet(boolean z) {
        this.b = z;
    }

    @Override // fr5
    public void setNavigationBarColor(int i) {
        if (this.s1 != i) {
            this.s1 = i;
            invalidate();
        }
        cu3 cu3Var = this.y;
        if (cu3Var != null) {
            cu3Var.setInternalNavigationBarColor(i);
        }
        hz0 hz0Var = this.F;
        if (hz0Var != null) {
            hz0Var.i(i, (this.R || this.U) ? false : true);
        }
    }

    public void setOverrideWidthOffset(int i) {
        this.a1 = i;
        invalidate();
    }

    @Override // fr5
    public void setPulledDialogs(List<ne0> list) {
        this.W0 = list;
    }

    @Override // fr5
    public void setRemoveActionBarExtraHeight(boolean z) {
        this.J0 = z;
    }

    public void setThemeAnimationValue(float f) {
        this.t0 = f;
        for (int i = 0; i < this.p0; i++) {
            int f2 = hp2.f(f, this.n0[i], this.o0[i]);
            ew1 ew1Var = this.q0;
            int[] iArr = this.m0;
            if (ew1Var != null) {
                ew1Var.j(iArr[i], f2);
            } else {
                int i2 = iArr[i];
                SparseIntArray sparseIntArray = cyb.em;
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
                int argb = Color.argb(Math.min(rv7.d4, (int) (((alpha - r4) * f) + Color.alpha(iArr2[i4]))), Math.min(rv7.d4, (int) (((red - red2) * f) + red2)), Math.min(rv7.d4, (int) (((green - green2) * f) + green2)), Math.min(rv7.d4, (int) (((blue - blue2) * f) + blue2)));
                gzb gzbVar = (gzb) arrayList2.get(i4);
                yxb yxbVar = gzbVar.n;
                int i7 = gzbVar.e;
                if (yxbVar != null) {
                    yxbVar.j(i7, argb);
                } else {
                    SparseIntArray sparseIntArray2 = cyb.em;
                    if (sparseIntArray2 != null) {
                        sparseIntArray2.put(i7, argb);
                    }
                }
                gzbVar.e(argb, false, false);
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
            fzb fzbVar = (fzb) arrayList4.get(i8);
            if (fzbVar != null) {
                fzbVar.b();
                fzbVar.a(f);
            }
        }
        ArrayList arrayList5 = this.j0;
        if (arrayList5 != null) {
            int size4 = arrayList5.size();
            for (int i9 = 0; i9 < size4; i9++) {
                gzb gzbVar2 = (gzb) this.j0.get(i9);
                gzbVar2.e(cyb.u0(gzbVar2.e, gzbVar2.n), false, false);
            }
        }
        bw1 bw1Var = this.h0;
        if (bw1Var != null) {
            ew1 ew1Var2 = bw1Var.a;
            ew1Var2.z.A0.invalidate();
            ew1Var2.m.K = f;
            ew1Var2.n.K = f;
            ew1Var2.u(f);
        }
        br5 br5Var = this.Q0;
        if (br5Var != null) {
            br5Var.a(f);
        }
        dzb dzbVar = ezb.a;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (f >= 1.0f || currentAnimationTimeMillis != ezb.c || f != ezb.d) {
            ezb.c = currentAnimationTimeMillis;
            ezb.d = f;
            ezb.b0(this, f >= 1.0f);
        } else if (getWindowToken() == null) {
            ezb.c0(this, false);
        }
        B();
    }

    @Override // fr5
    public void setUseAlphaAnimations(boolean z) {
        this.H0 = z;
    }

    @Override // fr5
    public void setWindow(Window window) {
        this.c = window;
    }

    public final int t(boolean z) {
        hz0 hz0Var;
        if (!this.S0 || (hz0Var = this.F) == null) {
            return 0;
        }
        return z ? (int) hz0Var.H : hz0Var.I;
    }

    public final s54 u() {
        Activity activity = this.R0;
        if (activity == null) {
            return null;
        }
        if (this.H == null) {
            l6 l6Var = new l6(this);
            this.H = l6Var;
            l6Var.setParentLayout(this);
            l6 l6Var2 = this.H;
            View view = l6Var2.fragmentView;
            if (view == null) {
                view = l6Var2.performCreateView(activity);
            }
            if (view.getParent() != this.x) {
                bm.E2(view);
                this.x.addView(view, h3f.c(-1.0f, -1));
                this.x.setShouldHandleBottomInsets(this.H.getEdgeToEdgeSupportMode());
                this.x.setDrawNavigationBar(this.H.drawEdgeNavigationBar());
            }
            this.H.onResume();
            this.H.onBecomeFullyVisible();
        }
        return this.H;
    }

    public final boolean v() {
        return this.h || this.b0;
    }

    public final boolean x() {
        return this.T0;
    }

    public final boolean y() {
        return this.a0 || this.U;
    }

    public final int z() {
        View rootView = getRootView();
        Rect rect = this.X0;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        return Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? bm.m : 0)) - bm.r1(rootView)) - (rect.bottom - rect.top));
    }

    @Override // fr5
    public FrameLayout getOverlayContainerView() {
        return this;
    }

    @Override // fr5
    public ViewGroup getView() {
        return this;
    }

    @Override // fr5
    public void setHighlightActionButtons(boolean z) {
    }
}

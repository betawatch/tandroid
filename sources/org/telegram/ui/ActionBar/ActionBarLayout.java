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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ActionBarLayout extends FrameLayout implements hm5, ql4 {
    public static Drawable A1;
    public static Paint B1;
    public static Drawable z1;
    public boolean A0;
    public int B0;
    public boolean C0;
    public boolean D0;
    public boolean E0;
    public long F0;
    public boolean G0;
    public a H;
    public int H0;
    public yy0 I;
    public Runnable I0;
    public uy0 J;
    public Runnable J0;
    public m6 K;
    public boolean K0;
    public e L;
    public View L0;
    public e M;
    public boolean M0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout N;
    public n6 N0;
    public AnimatorSet O;
    public float O0;
    public final DecelerateInterpolator P;
    public long P0;
    public final OvershootInterpolator Q;
    public String Q0;
    public final AccelerateDecelerateInterpolator R;
    public int R0;
    public float S;
    public e16 S0;
    public boolean T;
    public dm5 T0;
    public boolean U;
    public final Activity U0;
    public int V;
    public final boolean V0;
    public int W;
    public boolean W0;
    public boolean X0;
    public List Y0;
    public List Z0;
    public boolean a;
    public boolean a0;
    public final Rect a1;
    public boolean b;
    public VelocityTracker b0;
    public boolean b1;
    public Window c;
    public boolean c0;
    public Runnable c1;
    public Runnable d;
    public boolean d0;
    public int d1;
    public Runnable e;
    public boolean e0;
    public boolean e1;
    public boolean f;
    public final ArrayList f0;
    private final Path f1;
    public final ArrayList g0;
    public final float[] g1;
    public boolean h;
    public final fm5 h0;
    public boolean h1;
    public q47 i0;
    public final int[] i1;
    public q47 j0;
    public boolean j1;
    public pk6 k0;
    public int k1;
    public final ArrayList l0;
    public final un l1;
    public ArrayList m0;
    public boolean m1;
    public boolean n;
    public final ArrayList n0;
    public boolean n1;
    public int[] o0;
    public boolean o1;
    public int[] p0;
    public float p1;
    public int[] q0;
    public boolean q1;
    public ColorDrawable r;
    public int[] r0;
    public AnimatorSet r1;
    public b s;
    public int s0;
    public ArrayList s1;
    public iu1 t0;
    public final k6 t1;
    public AnimatorSet u0;
    public boolean u1;
    public final ep v0;
    public int v1;
    public b w;
    public float w0;
    public mbg w1;
    public b x;
    public boolean x0;
    public wr5 x1;
    public vr3 y;
    public dve y0;
    public wr5 y1;
    public boolean z0;

    public ActionBarLayout(Context context, boolean z) {
        super(context);
        this.P = new DecelerateInterpolator(1.5f);
        this.Q = new OvershootInterpolator(1.02f);
        this.R = new AccelerateDecelerateInterpolator();
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        fm5 fm5Var = new fm5();
        fm5Var.b = new SparseIntArray();
        fm5Var.c = new int[]{eve.lb, eve.ob, eve.pb, eve.qb, eve.Lc, eve.nb};
        this.h0 = fm5Var;
        this.l0 = new ArrayList();
        this.n0 = new ArrayList();
        this.v0 = new ep((int[]) null);
        this.a1 = new Rect();
        this.d1 = -1;
        this.f1 = new Path();
        this.g1 = new float[8];
        this.i1 = new int[2];
        this.l1 = new un(280L, this, q33.h);
        this.s1 = new ArrayList();
        this.t1 = new k6(this, (byte) 2);
        wr5 wr5Var = wr5.e;
        this.x1 = wr5Var;
        this.y1 = wr5Var;
        this.U0 = (Activity) context;
        this.V0 = z;
        if (A1 == null) {
            A1 = getResources().getDrawable(R.drawable.layer_shadow);
            z1 = getResources().getDrawable(R.drawable.header_shadow).mutate();
            B1 = new Paint();
        }
        l0 l0Var = new l0(this, (byte) 1);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(this, l0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void D(ArrayList arrayList, View view) {
        if (view instanceof ql4) {
            arrayList.addAll(((ql4) view).H());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                D(arrayList, viewGroup.getChildAt(i));
            }
        }
    }

    public static int f(float f, int i, int i2) {
        int alpha = Color.alpha(i);
        int alpha2 = Color.alpha(i2);
        float f2 = ((alpha2 - alpha) * f) + alpha;
        return (alpha == alpha2 || f2 <= 0.0f) ? im2.f(f, i, i2) : im2.p(im2.f(Utilities.i((alpha2 * f) / f2, 1.0f, 0.0f), i, i2), Utilities.j(Math.round(f2), jq7.d4, 0));
    }

    public static View s(ViewGroup viewGroup, float f, float f2) {
        View s;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                Rect rect = pm.Q;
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
        if (i != eve.a5 && i != eve.Lc && i != eve.Ce) {
            if (i != eve.ob && i != eve.pb && i != eve.qb && i != eve.ye && i != eve.ze && i != eve.Ae && i != eve.Be) {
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
        Rect rect = this.a1;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        return Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? pm.m : 0)) - pm.s1(rootView)) - (rect.bottom - rect.top));
    }

    public final boolean B() {
        return this.n1 && this.o1;
    }

    public final void C() {
        for (int i = 0; i < this.Y0.size(); i++) {
            if (((e) this.Y0.get(i)).getFragmentView() != null) {
                try {
                    ((e) this.Y0.get(i)).onThemeColorsChanged();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        }
    }

    public final void E(boolean z) {
        I();
        L();
        Runnable runnable = this.d;
        if (runnable != null) {
            pm.r(runnable);
            this.d = null;
        }
        AnimatorSet animatorSet = this.O;
        if (animatorSet != null) {
            if (z) {
                animatorSet.cancel();
            }
            this.O = null;
        }
        n6 n6Var = this.N0;
        if (n6Var != null) {
            pm.r(n6Var);
            this.N0 = null;
        }
        setAlpha(1.0f);
        this.s.setAlpha(1.0f);
        this.s.setScaleX(1.0f);
        this.s.setScaleY(1.0f);
        this.w.setAlpha(1.0f);
        this.w.setScaleX(1.0f);
        this.w.setScaleY(1.0f);
    }

    public final void F() {
        sja sjaVar;
        a aVar;
        if (this.e0 || this.U || i() || this.Y0.isEmpty()) {
            return;
        }
        ad5 ad5Var = ad5.i0;
        if (ad5Var != null && ad5Var.y) {
            ad5Var.f(false);
            return;
        }
        if (!h0() && (aVar = this.H) != null && !aVar.D()) {
            a aVar2 = this.H;
            if (aVar2.r0) {
                aVar2.t(true);
                return;
            }
        }
        e eVar = (e) op1.n(1, this.Y0);
        if (h0() || (sjaVar = eVar.simpleActionBar) == null || !sjaVar.S()) {
            m6 m6Var = this.K;
            if ((m6Var == null || m6Var.onBackPressed(true)) && ((e) op1.n(1, this.Y0)).onBackPressed(true) && !this.Y0.isEmpty()) {
                k(true, false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r5.a0 == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G(float f, float f2) {
        m6 m6Var;
        sja sjaVar;
        if (this.a0) {
            AnimatorSet animatorSet = this.r1;
            if (animatorSet != null) {
                animatorSet.end();
                this.r1 = null;
            }
            return false;
        }
        if (!this.n1 && !this.m1 && !this.e0 && !this.U && !i() && this.Y0.size() > 1 && !w() && ((m6Var = this.K) == null || !m6Var.hasShownSheet())) {
            e eVar = (e) op1.n(1, this.Y0);
            if (eVar.onBackPressed(false) && (((sjaVar = eVar.simpleActionBar) == null || (sjaVar.i0 == null && (sjaVar.R || !sjaVar.Q))) && !eVar.hasShownSheet() && eVar.canBeginSlide())) {
                this.o1 = false;
                this.n1 = true;
                this.m1 = true;
                this.q1 = f < ((float) pm.q.x) / 2.0f;
                this.p1 = f2;
                Q();
                Activity activity = this.U0;
                if (activity != null && activity.getCurrentFocus() != null) {
                    pm.x1(activity.getCurrentFocus());
                }
                eVar.onBeginSlide();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ql4
    public final List H() {
        e lastFragment = getLastFragment();
        if (lastFragment == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        if (lastFragment instanceof ql4) {
            arrayList.addAll(((ql4) lastFragment).H());
        }
        D(arrayList, lastFragment.getFragmentView());
        return arrayList;
    }

    public final void I() {
        if (!this.d0 || this.I0 == null) {
            return;
        }
        AnimatorSet animatorSet = this.O;
        if (animatorSet != null) {
            this.O = null;
            animatorSet.cancel();
        }
        this.d0 = false;
        this.e0 = false;
        this.F0 = 0L;
        this.L = null;
        this.M = null;
        Runnable runnable = this.I0;
        this.I0 = null;
        if (runnable != null) {
            runnable.run();
        }
        h();
        h();
    }

    public final void J(String str) {
        Runnable runnable = this.c1;
        if (runnable != null) {
            runnable.run();
        }
        ArrayList arrayList = uo5.z().f;
        for (int i = 0; i < arrayList.size(); i++) {
            ((tn) arrayList.get(i)).A0 = 0;
        }
        g(str);
    }

    public final void K() {
        Iterator it = this.Y0.iterator();
        while (it.hasNext()) {
            ((e) it.next()).onLowMemory();
        }
    }

    public final void L() {
        Runnable runnable;
        if (!this.d0 || (runnable = this.J0) == null) {
            return;
        }
        this.d0 = false;
        this.e0 = false;
        this.F0 = 0L;
        this.L = null;
        this.M = null;
        this.J0 = null;
        runnable.run();
        h();
    }

    public final void M() {
        if (!this.Y0.isEmpty()) {
            ((e) op1.n(1, this.Y0)).onPause();
        }
        m6 m6Var = this.K;
        if (m6Var != null) {
            m6Var.onPause();
        }
    }

    public final void N() {
        if (!this.Y0.isEmpty()) {
            ((e) op1.n(1, this.Y0)).onResume();
        }
        m6 m6Var = this.K;
        if (m6Var != null) {
            m6Var.onResume();
        }
    }

    public final void O(boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        List list = this.Y0;
        if (z) {
            if (list.size() >= 2) {
                ((e) op1.n(1, this.Y0)).prepareFragmentToSlide(true, false);
                e eVar = (e) op1.n(2, this.Y0);
                eVar.prepareFragmentToSlide(false, false);
                eVar.onPause();
                View view = eVar.fragmentView;
                if (view != null && (viewGroup2 = (ViewGroup) view.getParent()) != null) {
                    eVar.onRemoveFromParent();
                    viewGroup2.removeViewInLayout(eVar.fragmentView);
                }
                a aVar = eVar.actionBar;
                if (aVar != null && aVar.O && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    viewGroup.removeViewInLayout(eVar.actionBar);
                }
                eVar.detachSheets();
            }
        } else {
            if (list.size() < 2) {
                g("onSlideAnimationEnd exit");
                return;
            }
            e eVar2 = (e) op1.n(1, this.Y0);
            eVar2.prepareFragmentToSlide(true, false);
            eVar2.onPause();
            eVar2.onFragmentDestroy();
            eVar2.setParentLayout(null);
            List list2 = this.Y0;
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
            if (this.Y0.size() > 0) {
                e eVar3 = (e) op1.n(1, this.Y0);
                this.H = eVar3.actionBar;
                eVar3.onResume();
                eVar3.onBecomeFullyVisible();
                eVar3.prepareFragmentToSlide(false, false);
            }
        }
        this.w.setVisibility(4);
        this.U = false;
        this.a0 = false;
        this.s.setTranslationX(0.0f);
        this.w.setTranslationX(0.0f);
        this.s.setLayerType(0, null);
        setInnerTranslationX(0.0f);
    }

    public final void P(Canvas canvas, ViewGroup viewGroup) {
        if (this.I == null || getHeight() >= viewGroup.getHeight()) {
            return;
        }
        canvas.save();
        canvas.translate(this.I.getX() + getX(), this.I.getY() + getY());
        this.I.draw(canvas);
        canvas.restore();
    }

    public final void Q() {
        byte b = 0;
        this.T = false;
        this.U = true;
        this.w.setVisibility(0);
        this.c0 = false;
        e eVar = (e) op1.n(2, this.Y0);
        View view = eVar.fragmentView;
        if (view == null && (view = eVar.performCreateView(this.U0)) != null && eVar.isSupportEdgeToEdge() && eVar.drawEdgeNavigationBar()) {
            j6 j6Var = new j6(eVar, b);
            WeakHashMap weakHashMap = eqf.a;
            wpf.i(view, j6Var);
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
        if (aVar != null && aVar.O) {
            pm.F2(aVar);
            if (this.M0) {
                eVar.actionBar.setOccupyStatusBar(false);
            }
            this.w.addView(eVar.actionBar);
        }
        eVar.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
        eVar.attachSheets(this.w);
        if (!eVar.hasOwnBackground && view.getBackground() == null) {
            fwe.h(eve.X5, null, view);
        }
        eVar.onResume();
        if (this.u0 != null) {
            this.m0 = eVar.getThemeDescriptions();
        }
        this.s.setLayerType(2, null);
        ((e) op1.n(1, this.Y0)).prepareFragmentToSlide(true, true);
        eVar.prepareFragmentToSlide(false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R(em5 em5Var) {
        dm5 dm5Var;
        ArrayList arrayList;
        zt3 zt3Var;
        e eVar;
        int i;
        int i2;
        LaunchActivity launchActivity;
        Dialog dialog;
        e i0 = sv0.i0(em5Var.a);
        em5Var.a = i0;
        boolean z = em5Var.b;
        boolean z2 = em5Var.c;
        boolean z3 = em5Var.d;
        boolean z4 = em5Var.e;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = em5Var.f;
        byte b = 0;
        if (i0 == null || i() || !(((dm5Var = this.T0) == null || !z3 || dm5Var.l(this, em5Var)) && i0.onFragmentCreate())) {
            return false;
        }
        zt3 edgeToEdgeSupportMode = i0.getEdgeToEdgeSupportMode();
        zt3 zt3Var2 = zt3.a;
        boolean z5 = edgeToEdgeSupportMode != zt3Var2;
        boolean drawEdgeNavigationBar = i0.drawEdgeNavigationBar();
        e lastFragment = getLastFragment();
        Dialog visibleDialog = lastFragment != null ? lastFragment.getVisibleDialog() : null;
        if (visibleDialog == null && (launchActivity = LaunchActivity.N1) != null) {
            ArrayList arrayList2 = launchActivity.G0;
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
                ArrayList arrayList3 = LaunchActivity.N1.G0;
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
        if (lastFragment != null && visibleDialog != null && visibleDialog.isShowing() && ((visibleDialog instanceof f12) || (visibleDialog instanceof xx0))) {
            th0 th0Var = new th0();
            th0Var.a = true;
            lastFragment.showAsSheet(i0, th0Var);
            return true;
        }
        if (i21.a) {
            xc4.b("present fragment " + i0.getClass().getSimpleName() + " args=" + i0.getArguments());
        }
        int i3 = 0;
        while (true) {
            arrayList = v9b.B1;
            if (i3 >= arrayList.size()) {
                break;
            }
            ((v9b) arrayList.get(i3)).o(false);
            i3++;
        }
        arrayList.clear();
        yy0 yy0Var = this.I;
        if (yy0Var != null && !yy0Var.c) {
            LaunchActivity.L();
        }
        if (this.h && this.e0) {
            Runnable runnable = this.e;
            if (runnable != null) {
                pm.r(runnable);
                this.e = null;
            }
            k(false, true);
        }
        i0.setInPreviewMode(z4);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = this.N;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
            if (actionBarPopupWindow$ActionBarPopupWindowLayout2.getParent() != null) {
                ((ViewGroup) this.N.getParent()).removeView(this.N);
            }
            this.N = null;
        }
        this.N = actionBarPopupWindow$ActionBarPopupWindowLayout;
        i0.setInMenuMode(actionBarPopupWindow$ActionBarPopupWindowLayout != null);
        Activity activity = this.U0;
        if (activity.getCurrentFocus() != null && i0.hideKeyboardOnShow() && !z4) {
            pm.x1(activity.getCurrentFocus());
        }
        boolean z6 = z4 || (!z2 && rd7.g1().getBoolean("view_animations", true));
        if (this.Y0.isEmpty()) {
            zt3Var = zt3Var2;
            eVar = null;
        } else {
            zt3Var = zt3Var2;
            eVar = (e) op1.n(1, this.Y0);
        }
        i0.setParentLayout(this);
        View view = i0.fragmentView;
        if (view == null) {
            view = i0.performCreateView(activity);
            if (view != null && i0.isSupportEdgeToEdge() && i0.drawEdgeNavigationBar()) {
                j6 j6Var = new j6(i0, b);
                WeakHashMap weakHashMap = eqf.a;
                wpf.i(view, j6Var);
                this.w.invalidate();
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                i0.onRemoveFromParent();
                viewGroup.removeView(view);
            }
        }
        this.w.addView(view);
        b bVar = this.w;
        if (z4) {
            edgeToEdgeSupportMode = zt3Var;
        }
        bVar.setShouldHandleBottomInsets(edgeToEdgeSupportMode);
        this.w.setDrawNavigationBar(!z4 && drawEdgeNavigationBar);
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            this.w.addView(actionBarPopupWindow$ActionBarPopupWindowLayout);
            actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            i = pm.M(24.0f) + actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarPopupWindow$ActionBarPopupWindowLayout.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.topMargin = ((getMeasuredHeight() - pm.n) - i) - pm.M(6.0f);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setLayoutParams(layoutParams);
        } else {
            i = 0;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = -1;
        if (z4) {
            int previewHeight = i0.getPreviewHeight();
            int i4 = pm.m;
            if (previewHeight > 0) {
                i2 = 2;
                if (previewHeight < getMeasuredHeight() - i4) {
                    layoutParams2.height = previewHeight;
                    layoutParams2.topMargin = (((getMeasuredHeight() - i4) - previewHeight) / 2) + i4;
                    if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                        layoutParams2.bottomMargin = s98.u(8.0f, i, layoutParams2.bottomMargin);
                    }
                    int M = pm.M(8.0f);
                    layoutParams2.leftMargin = M;
                    layoutParams2.rightMargin = M;
                }
            } else {
                i2 = 2;
            }
            int M2 = pm.M(actionBarPopupWindow$ActionBarPopupWindowLayout != null ? 0.0f : 24.0f);
            layoutParams2.bottomMargin = M2;
            layoutParams2.topMargin = M2;
            int i5 = pm.m;
            int i6 = M2 + i5;
            layoutParams2.topMargin = i6;
            if (z5) {
                layoutParams2.topMargin = i6 + i5;
            }
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            }
            int M3 = pm.M(8.0f);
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
        a aVar = i0.actionBar;
        if (aVar != null && aVar.O) {
            if (this.M0) {
                aVar.setOccupyStatusBar(false);
            }
            pm.F2(i0.actionBar);
            this.w.addView(i0.actionBar);
        }
        i0.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
        i0.attachSheets(this.w);
        this.Y0.add(i0);
        J("presentFragment");
        i0.onResume();
        this.H = i0.actionBar;
        if (!i0.hasOwnBackground && view.getBackground() == null) {
            fwe.h(eve.X5, null, view);
        }
        b bVar2 = this.s;
        b bVar3 = this.w;
        this.s = bVar3;
        this.w = bVar2;
        bVar3.setVisibility(0);
        setInnerTranslationX(0.0f);
        this.s.setTranslationY(0.0f);
        if (z4) {
            if (!(i0 instanceof ku1)) {
                float M4 = pm.M(actionBarPopupWindow$ActionBarPopupWindowLayout == null ? 24.0f : 12.0f);
                jk jkVar = xqf.a;
                view.setOutlineProvider(new vqf(0, M4));
            } else if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                view.setOutlineProvider(new o6());
            } else {
                float M5 = pm.M(29.0f);
                jk jkVar2 = xqf.a;
                view.setOutlineProvider(new vqf(0, M5));
            }
            view.setClipToOutline(true);
            view.setElevation(pm.M(4.0f));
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
            eve.p0.setAlpha(0);
        }
        bringChildToFront(this.s);
        b bVar4 = this.x;
        if (bVar4 != null) {
            bringChildToFront(bVar4);
        }
        if (!z6) {
            V(eVar, z);
            View view2 = this.L0;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
        if (this.u0 != null) {
            this.m0 = i0.getThemeDescriptions();
        }
        if (!z6 && !z4) {
            View view3 = this.L0;
            if (view3 != null) {
                view3.setAlpha(1.0f);
                this.L0.setVisibility(0);
            }
            if (eVar != null) {
                eVar.onTransitionAnimationStart(false, false);
                eVar.onTransitionAnimationEnd(false, false);
            }
            i0.onTransitionAnimationStart(true, false);
            i0.onTransitionAnimationEnd(true, false);
            i0.onBecomeFullyVisible();
            return true;
        }
        if (this.K0 && this.Y0.size() == 1) {
            V(eVar, z);
            this.F0 = System.currentTimeMillis();
            this.d0 = true;
            this.J0 = new he2(eVar, i0, (byte) 21);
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
            View view4 = this.L0;
            if (view4 != null) {
                view4.setVisibility(0);
                float[] fArr4 = new float[i7];
                // fill-array-data instruction
                fArr4[0] = 0.0f;
                fArr4[1] = 1.0f;
                arrayList4.add(ObjectAnimator.ofFloat(this.L0, (Property<View, Float>) property, fArr4));
            }
            if (eVar != null) {
                eVar.onTransitionAnimationStart(false, false);
            }
            i0.onTransitionAnimationStart(true, false);
            AnimatorSet animatorSet = new AnimatorSet();
            this.O = animatorSet;
            animatorSet.playTogether(arrayList4);
            this.O.setInterpolator(q33.h);
            this.O.setDuration(200L);
            this.O.addListener(new l6(this, (byte) 1));
            this.O.start();
            return true;
        }
        this.e0 = z4;
        this.F0 = System.currentTimeMillis();
        this.d0 = true;
        sb7 sb7Var = new sb7(this, z4, actionBarPopupWindow$ActionBarPopupWindowLayout, z, eVar, i0);
        e eVar2 = eVar;
        this.J0 = sb7Var;
        boolean needDelayOpenAnimation = i0.needDelayOpenAnimation();
        boolean z7 = !needDelayOpenAnimation;
        if (!needDelayOpenAnimation) {
            if (eVar2 != null) {
                eVar2.onTransitionAnimationStart(false, false);
            }
            i0.onTransitionAnimationStart(true, false);
        }
        this.b1 = false;
        this.M = eVar2;
        this.L = i0;
        AnimatorSet onCustomTransitionAnimation = !z4 ? i0.onCustomTransitionAnimation(true, new k6(this, (byte) 4)) : null;
        if (onCustomTransitionAnimation != null) {
            if (!z4 && ((this.s.b || this.w.b) && eVar2 != null)) {
                eVar2.saveKeyboardPositionBeforeTransition();
            }
            this.O = onCustomTransitionAnimation;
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
            if (!i0.needDelayOpenAnimation()) {
                g0(true, true, z4);
                return true;
            }
            r6 r6Var = new r6(this, i0, z4, b);
            this.e = r6Var;
            pm.i3(r6Var, 200L);
            return true;
        }
        if (eVar2 != null && !z4) {
            eVar2.saveKeyboardPositionBeforeTransition();
        }
        this.d = new p6(this, z7, eVar2, i0, z4);
        if (i0.needDelayOpenAnimation()) {
            this.e = new q6(this, eVar2, i0, z4);
        }
        pm.i3(this.d, 250L);
        return true;
    }

    public final boolean S(e eVar) {
        return R(new em5(eVar));
    }

    public final boolean T(e eVar, boolean z) {
        em5 em5Var = new em5(eVar);
        em5Var.b = z;
        return R(em5Var);
    }

    public final boolean U(e eVar, boolean z, boolean z2) {
        em5 em5Var = new em5(eVar);
        em5Var.b = z;
        em5Var.c = z2;
        em5Var.d = true;
        em5Var.e = false;
        return R(em5Var);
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
            this.Y0.remove(eVar);
            J("presentFragmentInternalRemoveOld");
        } else {
            View view = eVar.fragmentView;
            if (view != null && (viewGroup2 = (ViewGroup) view.getParent()) != null) {
                eVar.onRemoveFromParent();
                try {
                    viewGroup2.removeViewInLayout(eVar.fragmentView);
                } catch (Exception e) {
                    xc4.g(e, true);
                    try {
                        viewGroup2.removeView(eVar.fragmentView);
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                    }
                }
            }
            a aVar = eVar.actionBar;
            if (aVar != null && aVar.O && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                viewGroup.removeViewInLayout(eVar.actionBar);
            }
            eVar.detachSheets();
        }
        this.w.setVisibility(4);
    }

    public final void W(boolean z, boolean z2) {
        if (this.d0 || this.U) {
            this.C0 = true;
            this.D0 = z;
            this.E0 = z2;
            return;
        }
        int size = this.Y0.size();
        if (!z) {
            size--;
        }
        if (this.h) {
            size--;
        }
        for (int i = 0; i < size; i++) {
            ((e) this.Y0.get(i)).clearViews();
            ((e) this.Y0.get(i)).setParentLayout(this);
        }
        dm5 dm5Var = this.T0;
        if (dm5Var != null) {
            dm5Var.b(this, z);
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
        this.H = null;
        this.L = null;
        this.M = null;
    }

    public final void Z() {
        while (this.Y0.size() > 0) {
            d0((e) this.Y0.get(0), false);
        }
        View view = this.L0;
        if (view != null) {
            view.animate().alpha(0.0f).setDuration(180L).withEndAction(new k6(this, (byte) 5)).start();
        }
    }

    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            int[] iArr = new int[arrayList.size()];
            this.g0.add(iArr);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                iArr[i] = ((hwe) arrayList.get(i)).c();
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
        mbg mbgVar = this.w1;
        if (mbgVar != null) {
            n(view, mbgVar);
        }
    }

    public final boolean b(int i, e eVar) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        e i0 = sv0.i0(eVar);
        dm5 dm5Var = this.T0;
        byte b = 0;
        if ((dm5Var != null && !dm5Var.h(i0, this)) || !i0.onFragmentCreate() || this.Y0.contains(i0)) {
            return false;
        }
        i0.setParentLayout(this);
        Activity activity = this.U0;
        if (i == -1 || i == -2) {
            if (!this.Y0.isEmpty()) {
                e eVar2 = (e) op1.n(1, this.Y0);
                eVar2.onPause();
                a aVar = eVar2.actionBar;
                if (aVar != null && aVar.O && (viewGroup2 = (ViewGroup) aVar.getParent()) != null) {
                    viewGroup2.removeView(eVar2.actionBar);
                }
                View view = eVar2.fragmentView;
                if (view != null && (viewGroup = (ViewGroup) view.getParent()) != null) {
                    eVar2.onRemoveFromParent();
                    viewGroup.removeView(eVar2.fragmentView);
                }
                eVar2.detachSheets();
            }
            this.Y0.add(i0);
            if (i != -2) {
                View view2 = i0.fragmentView;
                if (view2 == null) {
                    view2 = i0.performCreateView(activity);
                    if (view2 != null && i0.isSupportEdgeToEdge() && i0.drawEdgeNavigationBar()) {
                        j6 j6Var = new j6(i0, b);
                        WeakHashMap weakHashMap = eqf.a;
                        wpf.i(view2, j6Var);
                        this.s.invalidate();
                    }
                } else {
                    ViewGroup viewGroup3 = (ViewGroup) view2.getParent();
                    if (viewGroup3 != null) {
                        i0.onRemoveFromParent();
                        viewGroup3.removeView(view2);
                    }
                }
                if (!i0.hasOwnBackground && view2.getBackground() == null) {
                    fwe.h(eve.X5, null, view2);
                }
                this.s.addView(view2, f2i.c(-1.0f, -1));
                this.s.setShouldHandleBottomInsets(i0.getEdgeToEdgeSupportMode());
                this.s.setDrawNavigationBar(i0.drawEdgeNavigationBar());
                a aVar2 = i0.actionBar;
                if (aVar2 != null && aVar2.O) {
                    if (this.M0) {
                        aVar2.setOccupyStatusBar(false);
                    }
                    ViewGroup viewGroup4 = (ViewGroup) i0.actionBar.getParent();
                    if (viewGroup4 != null) {
                        viewGroup4.removeView(i0.actionBar);
                    }
                    this.s.addView(i0.actionBar);
                }
                i0.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
                i0.attachSheets(this.s);
                i0.onResume();
                i0.onTransitionAnimationEnd(false, true);
                i0.onTransitionAnimationEnd(true, true);
                i0.onBecomeFullyVisible();
            }
            J("addFragmentToStack " + i);
        } else {
            if (i == -3) {
                View view3 = i0.fragmentView;
                if (view3 == null) {
                    view3 = i0.performCreateView(activity);
                    if (view3 != null && i0.isSupportEdgeToEdge() && i0.drawEdgeNavigationBar()) {
                        j6 j6Var2 = new j6(i0, b);
                        WeakHashMap weakHashMap2 = eqf.a;
                        wpf.i(view3, j6Var2);
                        this.s.invalidate();
                    }
                } else {
                    ViewGroup viewGroup5 = (ViewGroup) view3.getParent();
                    if (viewGroup5 != null) {
                        i0.onRemoveFromParent();
                        viewGroup5.removeView(view3);
                    }
                }
                if (!i0.hasOwnBackground && view3.getBackground() == null) {
                    fwe.h(eve.X5, null, view3);
                }
                b bVar = this.s;
                bVar.addView(view3, Utilities.j(0, bVar.getChildCount(), 0), f2i.c(-1.0f, -1));
                this.s.setShouldHandleBottomInsets(i0.getEdgeToEdgeSupportMode());
                this.s.setDrawNavigationBar(i0.drawEdgeNavigationBar());
                a aVar3 = i0.actionBar;
                if (aVar3 != null && aVar3.O) {
                    if (this.M0) {
                        aVar3.setOccupyStatusBar(false);
                    }
                    ViewGroup viewGroup6 = (ViewGroup) i0.actionBar.getParent();
                    if (viewGroup6 != null) {
                        viewGroup6.removeView(i0.actionBar);
                    }
                    this.s.addView(i0.actionBar);
                }
                i0.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
                i0.attachSheets(this.s);
                i = 0;
            }
            this.Y0.add(i, i0);
            J("addFragmentToStack");
        }
        if (!this.K0) {
            setVisibility(0);
            View view4 = this.L0;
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
            this.l0.add(arrayList);
            int[] iArr = new int[arrayList.size()];
            this.f0.add(iArr);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                hwe hweVar = (hwe) arrayList.get(i);
                iArr[i] = hweVar.c();
                gwe gweVar = hweVar.g;
                hweVar.g = null;
                if (gweVar != null) {
                    ArrayList arrayList2 = this.n0;
                    if (!arrayList2.contains(gweVar)) {
                        arrayList2.add(gweVar);
                    }
                }
            }
        }
    }

    public final void c0(e eVar, boolean z) {
        if ((this.Y0.size() > 0 && op1.n(1, this.Y0) == eVar) || (this.Y0.size() > 1 && op1.n(2, this.Y0) == eVar)) {
            L();
            I();
        }
        g("removeFragmentFromStack " + z);
        if (this.K0 && this.Y0.size() == 1 && pm.S1()) {
            k(true, false);
            return;
        }
        if (this.T0 != null && this.Y0.size() == 1 && pm.S1()) {
            this.T0.k(this);
        }
        d0(eVar, eVar.allowFinishFragmentInsteadOfRemoveFromStack() && !z);
    }

    public final void d(boolean z) {
        Animator customSlideTransition;
        e eVar = !this.Y0.isEmpty() ? (e) op1.n(1, this.Y0) : null;
        if (eVar == null) {
            return;
        }
        float x = this.s.getX();
        AnimatorSet animatorSet = new AnimatorSet();
        boolean shouldOverrideSlideTransition = eVar.shouldOverrideSlideTransition(false, z);
        b bVar = this.s;
        Property property = View.TRANSLATION_X;
        if (z) {
            int max = Math.max((int) ((320.0f / bVar.getMeasuredWidth()) * x), B() ? jq7.q5 : jq7.E1);
            if (!shouldOverrideSlideTransition) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.s, (Property<b, Float>) property, 0.0f);
                long j = max;
                animatorSet.playTogether(ofFloat.setDuration(j), ObjectAnimator.ofFloat(this, "innerTranslationX", 0.0f).setDuration(j));
                if (B()) {
                    animatorSet.setInterpolator(q33.h);
                }
            }
        } else {
            x = Math.abs(bVar.getMeasuredWidth() - x);
            int max2 = Math.max((int) ((200.0f / this.s.getMeasuredWidth()) * x), B() ? 380 : 50);
            if (!shouldOverrideSlideTransition) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.s, (Property<b, Float>) property, r5.getMeasuredWidth() + (this.n1 ? pm.M(56.0f) : 0));
                long j2 = max2;
                animatorSet.playTogether(ofFloat2.setDuration(j2), ObjectAnimator.ofFloat(this, "innerTranslationX", this.s.getMeasuredWidth()).setDuration(j2));
                if (B()) {
                    animatorSet.setInterpolator(q33.h);
                }
            }
        }
        Animator customSlideTransition2 = eVar.getCustomSlideTransition(false, z, x);
        if (customSlideTransition2 != null) {
            animatorSet.playTogether(customSlideTransition2);
        }
        e eVar2 = (e) op1.n(2, this.Y0);
        if (eVar2 != null && (customSlideTransition = eVar2.getCustomSlideTransition(false, z, x)) != null) {
            animatorSet.playTogether(customSlideTransition);
        }
        animatorSet.addListener(new z5(this, z));
        this.r1 = animatorSet;
        animatorSet.start();
        this.a0 = true;
    }

    public final void d0(e eVar, boolean z) {
        if (this.Y0.contains(eVar)) {
            if (z && op1.n(1, this.Y0) == eVar) {
                eVar.finishFragment();
                return;
            }
            if (op1.n(1, this.Y0) == eVar && this.Y0.size() > 1) {
                eVar.finishFragment(false);
                return;
            }
            eVar.onPause();
            eVar.onFragmentDestroy();
            eVar.setParentLayout(null);
            this.Y0.remove(eVar);
            J("removeFragmentFromStackInternal " + z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.I == null || u(true) <= 0) {
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, getHeight() - (this.I.getMeasuredHeight() + this.x1.d), getWidth(), getHeight(), this.I.getBackgroundPaint());
        }
        this.e1 = true;
        if (this.W0) {
            canvas2.save();
            float M = pm.M(24.0f);
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f1.rewind();
            this.f1.addRoundRect(rectF, M, M, Path.Direction.CW);
            canvas2.clipPath(this.f1);
        }
        super.dispatchDraw(canvas2);
        if (this.W0) {
            canvas2.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        dm5 dm5Var = this.T0;
        return (dm5Var != null && dm5Var.j()) || super.dispatchKeyEventPreIme(keyEvent);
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
        sh0 sh0Var;
        boolean z = motionEvent.getY() > ((float) ((getHeight() - u(true)) - this.x1.d));
        m6 m6Var = this.K;
        sh0 sh0Var2 = null;
        if (m6Var != null && m6Var.getLastSheet() != null) {
            sh0Var = this.K.getLastSheet();
            if (sh0Var.w()) {
            }
        }
        sh0Var = null;
        if (sh0Var == null && getLastFragment() != null && getLastFragment().getLastSheet() != null) {
            sh0Var = getLastFragment().getLastSheet();
            if (sh0Var.w()) {
            }
            if (sh0Var2 != null) {
                if (motionEvent.getAction() == 0) {
                    this.u1 = z;
                }
                if (!this.u1) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.u1 = false;
                    }
                    return sh0Var2.d().dispatchTouchEvent(motionEvent);
                }
            }
            if (motionEvent.getAction() != 1 || motionEvent.getAction() == 3) {
                this.u1 = false;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        sh0Var2 = sh0Var;
        if (sh0Var2 != null) {
        }
        if (motionEvent.getAction() != 1) {
        }
        this.u1 = false;
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:97:0x0275, code lost:
    
        if (r21.d1 != (-1)) goto L112;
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
        int paddingRight = getPaddingRight() + ((int) this.S);
        int paddingLeft = getPaddingLeft();
        int paddingLeft2 = getPaddingLeft() + width;
        if (view == this.w) {
            paddingLeft2 = pm.M(1.0f) + paddingRight;
        } else if (view == this.s) {
            i = paddingLeft2;
            i2 = paddingRight;
            int save = canvas.save();
            if (view != this.I || (uy0Var = this.J) == null) {
                canvas2 = canvas;
            } else {
                boolean z = this.e1;
                boolean z2 = this.h1;
                int width2 = getWidth();
                getY();
                getHeight();
                canvas2 = canvas;
                uy0Var.a(canvas2, z, z2, width2, 1.0f);
                this.e1 = false;
            }
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31 && !this.b && (paddingRight != 0 || this.d1 != -1)) {
                if (view != this.s) {
                    WindowInsets rootWindowInsets2 = getRootWindowInsets();
                    if (rootWindowInsets2 != null) {
                        RectF rectF = pm.P;
                        float f2 = paddingRight;
                        rectF.set(f2, 0.0f, getWidth() + paddingRight, getHeight());
                        if (B()) {
                            if (this.n1) {
                                f = 56.0f;
                                min = pm.V1(1.0f, pm.V1(0.9f, 0.85f, 1.0f - this.s.getAlpha()), Utilities.l(f2 / pm.O(56.0f)));
                            } else {
                                f = 56.0f;
                                min = 1.0f - Math.min(0.25f, (0.05f * f2) / pm.O(56.0f));
                            }
                            float j2 = (paddingRight <= pm.M(f) || this.a0 || !this.n1) ? Utilities.j(paddingRight, pm.M(f), 0) : f2;
                            if (!this.n1 || this.q1) {
                                canvas2.translate(-j2, 0.0f);
                                i = (int) (i + j2);
                            } else {
                                canvas2.translate(-j2, 0.0f);
                                rectF.set(f2, 0.0f, getWidth() + paddingRight, getHeight());
                                i = (int) (i + j2);
                            }
                            canvas2.scale(min, min, this.q1 ? rectF.right - pm.M(82.0f) : rectF.left + pm.M(82.0f), this.n1 ? this.p1 : rectF.centerY());
                        }
                        RoundedCorner roundedCorner = rootWindowInsets2.getRoundedCorner(0);
                        RoundedCorner roundedCorner2 = rootWindowInsets2.getRoundedCorner(1);
                        RoundedCorner roundedCorner3 = rootWindowInsets2.getRoundedCorner(2);
                        RoundedCorner roundedCorner4 = rootWindowInsets2.getRoundedCorner(3);
                        float radius = roundedCorner == null ? 0.0f : roundedCorner.getRadius();
                        float[] fArr = this.g1;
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
                        if (this.X0) {
                            float l = Utilities.l(Math.abs(paddingRight) / pm.O(12.0f));
                            fArr[0] = fArr[0] * l;
                            fArr[1] = fArr[1] * l;
                            fArr[6] = fArr[6] * l;
                            fArr[7] = fArr[7] * l;
                        }
                        this.f1.rewind();
                        this.f1.addRoundRect(rectF, fArr, Path.Direction.CW);
                        canvas2.clipPath(this.f1);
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
            if ((!this.h || this.e0) && view == (bVar = this.s) && (childAt = bVar.getChildAt(0)) != null) {
                this.r.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.r.draw(canvas2);
                if (this.N == null) {
                    int M = pm.M(32.0f);
                    int measuredWidth = (getMeasuredWidth() - M) / 2;
                    int translationY = (int) ((bVar.getTranslationY() + childAt.getTop()) - pm.M(12.0f));
                    eve.p0.setBounds(measuredWidth, translationY, M + measuredWidth, (M / 2) + translationY);
                    eve.p0.draw(canvas2);
                }
            }
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas2.restoreToCount(save2);
            i4 = paddingRight != 0 ? -1 : -1;
            i5 = this.d1;
            if (i5 == i4) {
                i5 = width - paddingRight;
            }
            if (view != this.s) {
                int b = s3i.b((i5 * jq7.d4) / pm.M(20.0f), 0, jq7.d4);
                if (b > 0) {
                    int i6 = u(false) == 0 ? ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin : 0;
                    if (i3 < 31 || this.b) {
                        Drawable drawable = A1;
                        drawable.setBounds(paddingRight - drawable.getIntrinsicWidth(), view.getTop(), paddingRight, view.getBottom() + i6);
                        A1.setAlpha(b);
                        A1.draw(canvas2);
                    }
                }
            } else if (view == this.w) {
                B1.setColor(Color.argb((int) (s3i.a(i5 / width, 0.0f, 0.8f) * 120.0f), 0, 0, 0));
                if (this.d1 != -1) {
                    canvas3 = canvas;
                    canvas3.drawRect(0.0f, 0.0f, getWidth(), getHeight() * 1.5f, B1);
                } else {
                    canvas3 = canvas;
                    canvas3.drawRect(i2, 0.0f, i, getHeight() * 1.5f, B1);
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
        if (view != this.I) {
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
        if (this.N == null) {
        }
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas2.restoreToCount(save22);
        if (paddingRight != 0) {
        }
        i5 = this.d1;
        if (i5 == i4) {
        }
        if (view != this.s) {
        }
        canvas3 = canvas2;
        canvas3.restoreToCount(save3);
        return drawChild2;
    }

    public final void e(gm5 gm5Var, Runnable runnable) {
        dve dveVar;
        if (this.d0 || this.U) {
            this.x0 = true;
            this.y0 = gm5Var.a;
            this.A0 = gm5Var.c;
            this.B0 = gm5Var.b;
            this.z0 = gm5Var.g;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        AnimatorSet animatorSet = this.u0;
        String str = null;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.u0 = null;
        }
        int size = gm5Var.e ? 1 : this.Y0.size();
        er6 er6Var = new er6((Object) this, size, (Object) gm5Var, (Object) runnable, (byte) 2);
        if (size < 1 || !gm5Var.f || !gm5Var.g) {
            er6Var.run();
            return;
        }
        if (gm5Var.m == null) {
            f0(null);
        }
        int i = gm5Var.b;
        if (i != -1 && (dveVar = gm5Var.a) != null) {
            dveVar.u(i);
            eve.y1(gm5Var.a, true, false, true, false, false);
        }
        dve dveVar2 = gm5Var.a;
        boolean z = gm5Var.c;
        if (runnable == null) {
            eve.q(dveVar2, true, z);
            er6Var.run();
            return;
        }
        b1 b1Var = new b1(er6Var, (byte) 3);
        int i2 = eve.a;
        if (dveVar2 == null) {
            b1Var.run();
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
        if (dveVar2.b == null && dveVar2.d == null) {
            if (!z) {
                SharedPreferences.Editor edit = rd7.g1().edit();
                edit.remove("theme");
                edit.apply();
            }
            eve.cm.clear();
            eve.d0 = 0;
            eve.e0 = null;
            eve.b0 = null;
            eve.c0 = null;
            if (!z && eve.M == null) {
                eve.K = dveVar2;
                if (eve.I == eve.J) {
                    eve.T = 2000;
                    eve.U = SystemClock.elapsedRealtime();
                    pm.i3(new ph6((byte) 7), 2100L);
                }
            }
            eve.I = dveVar2;
            eve.s1(false, false);
            if (eve.M == null && !eve.Q) {
                rd7.w1(dveVar2.I).N4(dveVar2, dveVar2.i(false), z, false);
            }
            b1Var.run();
        }
        if (!z) {
            SharedPreferences.Editor edit2 = rd7.g1().edit();
            edit2.putString("theme", dveVar2.k());
            edit2.apply();
        }
        String[] strArr = new String[1];
        try {
            uc7 uc7Var = new uc7((Object) strArr, (Object) dveVar2, z, (Object) b1Var, (byte) 18);
            int i3 = eve.om + 1;
            eve.om = i3;
            j71 j71Var = new j71(i3, b1Var, uc7Var);
            String str2 = dveVar2.d;
            if (str2 != null) {
                Utilities.i.b(new fqa((Object) j71Var, (Object) str, str2, (Object) str, (byte) 16));
            } else {
                Utilities.i.b(new fqa((Object) j71Var, (Object) new File(dveVar2.b), str, (Object) strArr, (byte) 16));
            }
        } catch (Exception e2) {
            e = e2;
            dveVar2 = dveVar2;
            z = z;
            b1Var = b1Var;
            xc4.g(e, true);
            if (eve.M == null) {
                rd7.w1(dveVar2.I).N4(dveVar2, dveVar2.i(false), z, false);
            }
            b1Var.run();
        }
    }

    public final void e0() {
        List list;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.Y0.isEmpty()) {
            return;
        }
        int size = this.Y0.size() - 1;
        if (this.Y0.isEmpty()) {
            return;
        }
        if (this.Y0.isEmpty() || this.Y0.size() - 1 != size || ((e) this.Y0.get(size)).fragmentView == null) {
            byte b = 0;
            int i = 0;
            while (true) {
                list = this.Y0;
                if (i >= size) {
                    break;
                }
                e eVar = (e) list.get(i);
                a aVar = eVar.actionBar;
                if (aVar != null && aVar.O && (viewGroup2 = (ViewGroup) aVar.getParent()) != null) {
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
                view2 = eVar2.performCreateView(this.U0);
                if (view2 != null && eVar2.isSupportEdgeToEdge() && eVar2.drawEdgeNavigationBar()) {
                    j6 j6Var = new j6(eVar2, b);
                    WeakHashMap weakHashMap = eqf.a;
                    wpf.i(view2, j6Var);
                    this.s.invalidate();
                }
            } else {
                ViewGroup viewGroup3 = (ViewGroup) view2.getParent();
                if (viewGroup3 != null) {
                    eVar2.onRemoveFromParent();
                    viewGroup3.removeView(view2);
                }
            }
            this.s.addView(view2, f2i.c(-1.0f, -1));
            this.s.setShouldHandleBottomInsets(eVar2.getEdgeToEdgeSupportMode());
            this.s.setDrawNavigationBar(eVar2.drawEdgeNavigationBar());
            a aVar2 = eVar2.actionBar;
            if (aVar2 != null && aVar2.O) {
                if (this.M0) {
                    aVar2.setOccupyStatusBar(false);
                }
                pm.F2(eVar2.actionBar);
                this.s.addView(eVar2.actionBar);
            }
            eVar2.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
            eVar2.attachSheets(this.s);
            eVar2.onResume();
            eVar2.onBecomeFullyVisible();
            this.H = eVar2.actionBar;
            if (eVar2.hasOwnBackground || view2.getBackground() != null) {
                return;
            }
            fwe.h(eve.X5, null, view2);
        }
    }

    public final void f0(iu1 iu1Var) {
        try {
            int i = eve.Z4;
            this.o0 = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.o0[i2] = iu1Var != null ? iu1Var.h(i2) : eve.v0(null, i2, false);
            }
        } catch (Exception e) {
            xc4.g(e, true);
            this.o0 = null;
        }
    }

    public final void g(String str) {
        boolean z = i21.a;
        ArrayList arrayList = this.s1;
        StringBuilder l = b50.l(str, " ");
        l.append(this.Y0.size());
        arrayList.add(0, l.toString());
        if (this.s1.size() > 20) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < 10; i++) {
                arrayList2.add((String) this.s1.get(i));
            }
            this.s1 = arrayList2;
        }
        k6 k6Var = this.t1;
        pm.r(k6Var);
        pm.i3(k6Var, 500L);
    }

    public final void g0(boolean z, boolean z2, boolean z3) {
        if (z2) {
            this.O0 = 0.0f;
            this.P0 = System.nanoTime() / 1000000;
        }
        n6 n6Var = new n6(this, z2, z3, z);
        this.N0 = n6Var;
        pm.h3(n6Var);
    }

    @Override // hm5
    public e getBackgroundFragment() {
        if (getFragmentStack().size() <= 1) {
            return null;
        }
        return (e) getFragmentStack().get(getFragmentStack().size() - 2);
    }

    public ny0 getBottomSheet() {
        return null;
    }

    public yy0 getBottomSheetTabs() {
        return this.I;
    }

    public float getCurrentPreviewFragmentAlpha() {
        if (!this.h && !this.e0 && !this.n) {
            return 0.0f;
        }
        e eVar = this.M;
        return ((eVar == null || !eVar.inPreviewMode) ? this.s : this.w).getAlpha();
    }

    public vr3 getDrawerLayoutContainer() {
        return this.y;
    }

    @Override // hm5
    public List<e> getFragmentStack() {
        return this.Y0;
    }

    public float getInnerTranslationX() {
        return this.S;
    }

    @Override // hm5
    public e getLastFragment() {
        if (this.Y0.isEmpty()) {
            return null;
        }
        return (e) op1.n(1, this.Y0);
    }

    public e getLastFragmentIncludeMainTabs() {
        e lastFragment = getLastFragment();
        return lastFragment instanceof dl6 ? ((dl6) lastFragment).u0() : lastFragment;
    }

    @Override // hm5
    public q47 getMessageDrawableOutMediaStart() {
        return this.j0;
    }

    @Override // hm5
    public q47 getMessageDrawableOutStart() {
        return this.i0;
    }

    @Override // hm5
    public Activity getParentActivity() {
        Context context = getView().getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        ld6.l("NavigationLayout added in non-activity context!");
        return null;
    }

    @Override // hm5
    public List<xe0> getPulledDialogs() {
        return this.Z0;
    }

    @Override // hm5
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

    public h24 getSheetFragment() {
        return v();
    }

    @Override // hm5
    public float getThemeAnimationValue() {
        return this.w0;
    }

    @Override // hm5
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

    public final void h() {
        if (this.C0) {
            W(this.D0, this.E0);
            this.C0 = false;
        } else if (this.x0) {
            gm5 gm5Var = new gm5(this.y0, this.B0, this.A0, true);
            boolean z = this.z0;
            if (!z) {
                gm5Var.g = z;
                gm5Var.f = z;
            }
            e(gm5Var, null);
            this.y0 = null;
            this.x0 = false;
        }
    }

    public final boolean h0() {
        e eVar = !this.Y0.isEmpty() ? (e) op1.n(1, this.Y0) : null;
        return (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().w()) ? false : true;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final boolean i() {
        if (this.e0) {
            return false;
        }
        if (this.d0 && (this.F0 < System.currentTimeMillis() - 1500 || this.h)) {
            E(true);
        }
        return this.d0;
    }

    public final void j() {
        k(false, false);
    }

    public final void k(boolean z, boolean z2) {
        boolean z3;
        e lastFragment = getLastFragment();
        if (lastFragment == null || !lastFragment.closeLastFragment()) {
            dm5 dm5Var = this.T0;
            if ((dm5Var != null && !dm5Var.k(this)) || i() || this.Y0.isEmpty()) {
                return;
            }
            Activity activity = this.U0;
            if (activity.getCurrentFocus() != null) {
                pm.x1(activity.getCurrentFocus());
            }
            setInnerTranslationX(0.0f);
            byte b = 0;
            byte b2 = 1;
            boolean z4 = !z2 && (this.h || this.e0 || (z && rd7.g1().getBoolean("view_animations", true)));
            e eVar = (e) op1.n(1, this.Y0);
            AnimatorSet animatorSet = null;
            e eVar2 = this.Y0.size() > 1 ? (e) op1.n(2, this.Y0) : null;
            byte b3 = 8;
            if (eVar2 != null) {
                pm.p3(activity, eve.v0(null, eve.m8, false) == -1 || (eVar2.hasForceLightStatusBar() && !eve.B0().o()));
                b bVar = this.s;
                this.s = this.w;
                this.w = bVar;
                eVar2.setParentLayout(this);
                View view = eVar2.fragmentView;
                if (view == null && (view = eVar2.performCreateView(activity)) != null && eVar2.isSupportEdgeToEdge() && eVar2.drawEdgeNavigationBar()) {
                    j6 j6Var = new j6(eVar2, b);
                    WeakHashMap weakHashMap = eqf.a;
                    wpf.i(view, j6Var);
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
                            xc4.g(e, true);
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
                    if (aVar != null && aVar.O) {
                        if (this.M0) {
                            aVar.setOccupyStatusBar(false);
                        }
                        pm.F2(eVar2.actionBar);
                        this.s.addView(eVar2.actionBar);
                    }
                    eVar2.setTitleOverlayTextIfActionBarAttached(this.Q0, this.R0, this.S0);
                    eVar2.attachSheets(this.s);
                }
                this.L = eVar2;
                this.M = eVar;
                eVar2.onTransitionAnimationStart(true, true);
                eVar.onTransitionAnimationStart(false, true);
                eVar2.onResume();
                if (this.u0 != null) {
                    this.m0 = eVar2.getThemeDescriptions();
                }
                this.H = eVar2.actionBar;
                if (!eVar2.hasOwnBackground && view.getBackground() == null) {
                    fwe.h(eve.X5, null, view);
                }
                if (z4) {
                    this.F0 = System.currentTimeMillis();
                    this.d0 = true;
                    eVar.setRemovingFromStack(true);
                    this.I0 = new ar6(this, eVar, eVar2, b3);
                    if (!this.h && !this.e0) {
                        animatorSet = eVar.onCustomTransitionAnimation(false, new k6(this, (byte) 3));
                    }
                    if (animatorSet == null) {
                        if (!this.h) {
                            if (this.s.b || this.w.b) {
                                o1 o1Var = new o1(this, b2);
                                this.d = o1Var;
                                pm.i3(o1Var, 200L);
                            } else if (!this.e0) {
                                z3 = false;
                                g0(false, true, z3);
                            }
                        }
                        z3 = true;
                        g0(false, true, z3);
                    } else {
                        this.O = animatorSet;
                        w31 w31Var = w31.x;
                        if (w31Var != null && w31Var.m) {
                            w31Var.b();
                        }
                    }
                    J("closeLastFragment");
                } else {
                    l(eVar);
                    eVar.onTransitionAnimationEnd(false, true);
                    eVar2.onTransitionAnimationEnd(true, true);
                    eVar2.onBecomeFullyVisible();
                }
            } else if (!this.K0 || z2) {
                d0(eVar, false);
                setVisibility(8);
                View view2 = this.L0;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            } else {
                this.F0 = System.currentTimeMillis();
                this.d0 = true;
                this.I0 = new he2(this, eVar, (byte) 20);
                ArrayList arrayList = new ArrayList();
                Property property = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(this, (Property<ActionBarLayout, Float>) property, 1.0f, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this, (Property<ActionBarLayout, Float>) View.SCALE_X, 1.0f, 0.9f));
                arrayList.add(ObjectAnimator.ofFloat(this, (Property<ActionBarLayout, Float>) View.SCALE_Y, 1.0f, 0.9f));
                View view3 = this.L0;
                if (view3 != null) {
                    arrayList.add(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 1.0f, 0.0f));
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.O = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.O.setInterpolator(this.R);
                this.O.setDuration(200L);
                this.O.addListener(new l6(this, (byte) 0));
                this.O.start();
            }
            eVar.onFragmentClosed();
        }
    }

    public final void l(e eVar) {
        eVar.finishing = true;
        eVar.onPause();
        eVar.onFragmentDestroy();
        eVar.setParentLayout(null);
        this.Y0.remove(eVar);
        this.w.setVisibility(4);
        this.w.setTranslationY(0.0f);
        bringChildToFront(this.s);
        b bVar = this.x;
        if (bVar != null) {
            bringChildToFront(bVar);
        }
        J("closeLastFragmentInternalRemoveOld");
    }

    public final void m() {
        List fragmentStack = getFragmentStack();
        if (fragmentStack.isEmpty()) {
            return;
        }
        ((e) op1.n(1, fragmentStack)).dismissCurrentDialog();
    }

    public final void n(View view, mbg mbgVar) {
        boolean z = this.W0;
        if (z) {
            if (!(view instanceof b) || !((b) view).y) {
                eqf.b(view, mbg.b);
                return;
            }
            int i = mbgVar.a.f(8).d;
            View view2 = getParent() instanceof View ? (View) getParent() : null;
            int max = Math.max(0, i - (view2 != null ? Math.max(0, view2.getHeight() - getBottom()) : 0));
            mbg mbgVar2 = mbg.b;
            int i2 = Build.VERSION.SDK_INT;
            cbg bbgVar = i2 >= 34 ? new bbg(mbgVar2) : i2 >= 30 ? new abg(mbgVar2) : i2 >= 29 ? new zag(mbgVar2) : new yag(mbgVar2);
            bbgVar.c(8, wr5.b(0, 0, 0, max));
            eqf.b(view, bbgVar.b());
            return;
        }
        boolean z2 = this.X0;
        boolean z3 = (z || z2 || !(getParent() instanceof RelativeLayout)) ? false : true;
        wr5 wr5Var = this.x1;
        wr5 wr5Var2 = this.y1;
        if (view instanceof yy0) {
            pm.A3(view, z2 ? 0 : wr5Var.a, 0, z3 ? 0 : wr5Var.c, wr5Var.d);
            return;
        }
        if (view instanceof b) {
            b bVar = (b) view;
            int u = u(false);
            int i3 = u > 0 ? wr5Var.d + u : 0;
            zt3 zt3Var = bVar.x;
            boolean z4 = zt3Var == zt3.c;
            int i4 = (z4 || z2) ? 0 : wr5Var2.a;
            int i5 = (z4 || z3) ? 0 : wr5Var2.c;
            int i6 = (!z4 || z2) ? wr5Var2.a : 0;
            int i7 = (!z4 || z3) ? wr5Var2.c : 0;
            if (zt3Var == zt3.a) {
                i3 = Math.max(i3, wr5Var2.d);
                eqf.b(view, mbg.b);
            } else {
                eqf.b(view, mbgVar.a.m(i6, 0, i7, i3));
            }
            view.setPadding(i4, 0, i5, i3);
        }
    }

    public final void o(Canvas canvas, int i, int i2) {
        if (z1 == null || !yda.z1) {
            return;
        }
        int i3 = i / 2;
        if (z1.getAlpha() != i3) {
            z1.setAlpha(i3);
        }
        z1.setBounds(0, i2, getMeasuredWidth(), z1.getIntrinsicHeight() + i2);
        z1.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a = true;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.Y0.isEmpty()) {
            return;
        }
        int size = this.Y0.size();
        for (int i = 0; i < size; i++) {
            e eVar = (e) this.Y0.get(i);
            eVar.onConfigurationChanged(configuration);
            Dialog dialog = eVar.visibleDialog;
            if (dialog instanceof ny0) {
                ((ny0) dialog).W(configuration);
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
        return this.a0 || i() || onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        a aVar;
        t6 t6Var;
        if (i == 82 && !i() && !this.U && (aVar = this.H) != null && !aVar.D() && (t6Var = aVar.I) != null) {
            int childCount = t6Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    break;
                }
                View childAt = t6Var.getChildAt(i2);
                if (childAt instanceof t7) {
                    t7 t7Var = (t7) childAt;
                    if (t7Var.getVisibility() != 0) {
                        continue;
                    } else {
                        if (t7Var.t()) {
                            t7Var.V(null, null);
                            break;
                        }
                        if (t7Var.W) {
                            t6Var.n(((Integer) t7Var.getTag()).intValue());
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
        if (this.j1 != z2) {
            this.j1 = z2;
            this.k1 = 0;
        }
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i3 - i) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                yy0 yy0Var = this.I;
                if (childAt == yy0Var) {
                    yy0Var.setCurrentAccount(yhf.w0);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 8388659;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i13, getLayoutDirection());
                int i14 = i13 & jq7.w1;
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
                        if (childAt != this.I && this.k1 != 0 && (this.h1 || ((getParent() instanceof View) && ((View) getParent()).getHeight() > getHeight()))) {
                            i10 = this.k1;
                        } else if (childAt == this.I) {
                            this.k1 = i10;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != this.I) {
                    }
                    if (childAt == this.I) {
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
                if (childAt != this.I) {
                }
                if (childAt == this.I) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        e eVar = !this.Y0.isEmpty() ? (e) op1.n(1, this.Y0) : null;
        if (eVar != null && !eVar.isSupportEdgeToEdge() && h0()) {
            int A = A();
            eVar.setKeyboardHeightFromParent(A);
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2) + A, TLObject.FLAG_30));
            return;
        }
        dm5 dm5Var = this.T0;
        if (dm5Var != null) {
            int[] iArr = this.i1;
            iArr[0] = i;
            iArr[1] = i2;
            dm5Var.e(iArr);
            i = iArr[0];
            i2 = iArr[1];
        }
        this.h1 = A() > pm.M(20.0f);
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m6 m6Var;
        boolean z = false;
        if (!i() && !this.G0 && !this.a0 && !this.n1) {
            if (this.Y0.size() > 1 && ((m6Var = this.K) == null || m6Var.getLastSheet() == null || !this.K.getLastSheet().s())) {
                if (motionEvent != null) {
                    if (motionEvent.getAction() == 0) {
                        if (((e) op1.n(1, this.Y0)).isSwipeBackEnabled(motionEvent)) {
                            this.H0 = motionEvent.getPointerId(0);
                            this.T = true;
                            this.V = (int) motionEvent.getX();
                            this.W = (int) motionEvent.getY();
                            VelocityTracker velocityTracker = this.b0;
                            if (velocityTracker != null) {
                                velocityTracker.clear();
                            }
                        } else {
                            this.T = false;
                            this.U = false;
                            b bVar = this.s;
                            if (bVar != null) {
                                bVar.setLayerType(0, null);
                                return false;
                            }
                        }
                    } else if (motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.H0) {
                        if (this.b0 == null) {
                            this.b0 = VelocityTracker.obtain();
                        }
                        int max = Math.max(0, (int) (motionEvent.getX() - this.V));
                        int abs = Math.abs(((int) motionEvent.getY()) - this.W);
                        this.b0.addMovement(motionEvent);
                        if (this.d0 || this.h || !this.T || this.U || max < pm.d1(true, 0.4f) || Math.abs(max) / 3 <= abs) {
                            if (this.U) {
                                if (!this.c0) {
                                    Activity activity = this.U0;
                                    if (activity.getCurrentFocus() != null) {
                                        pm.x1(activity.getCurrentFocus());
                                    }
                                    ((e) op1.n(1, this.Y0)).onBeginSlide();
                                    this.c0 = true;
                                }
                                boolean B = B();
                                b bVar2 = this.s;
                                if (B) {
                                    float f = max;
                                    bVar2.setTranslationX((f / getWidth()) * pm.M(56.0f) * 5);
                                    setInnerTranslationX((f / getWidth()) * pm.M(56.0f) * 5);
                                } else {
                                    float f2 = max;
                                    bVar2.setTranslationX(f2);
                                    setInnerTranslationX(f2);
                                }
                            }
                        } else if (((e) op1.n(1, this.Y0)).canBeginSlide() && s(this, motionEvent.getX(), motionEvent.getY()) == null) {
                            this.V = (int) motionEvent.getX();
                            Q();
                        } else {
                            this.T = false;
                        }
                    }
                }
                if (motionEvent != null && motionEvent.getPointerId(0) == this.H0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6)) {
                    VelocityTracker velocityTracker2 = this.b0;
                    if (velocityTracker2 == null) {
                        velocityTracker2 = VelocityTracker.obtain();
                        this.b0 = velocityTracker2;
                    }
                    velocityTracker2.addMovement(motionEvent);
                    this.b0.computeCurrentVelocity(1000);
                    e eVar = (e) op1.n(1, this.Y0);
                    if (!this.h && !this.e0 && !this.U && eVar.isSwipeBackEnabled(motionEvent)) {
                        float xVelocity = this.b0.getXVelocity();
                        float yVelocity = this.b0.getYVelocity();
                        if (xVelocity >= 3500.0f && xVelocity > Math.abs(yVelocity) && eVar.canBeginSlide()) {
                            this.V = (int) motionEvent.getX();
                            Q();
                            if (!this.c0) {
                                if (((Activity) getContext()).getCurrentFocus() != null) {
                                    pm.x1(((Activity) getContext()).getCurrentFocus());
                                }
                                this.c0 = true;
                            }
                        }
                    }
                    if (this.U) {
                        float x = this.s.getX();
                        float xVelocity2 = this.b0.getXVelocity();
                        float yVelocity2 = this.b0.getYVelocity();
                        if (!B() ? x < this.s.getMeasuredWidth() / 3.0f : !(x >= pm.M(56.0f) / 2 && xVelocity2 >= -1000.0f)) {
                            if (xVelocity2 < 3500.0f || Math.abs(xVelocity2) < Math.abs(yVelocity2)) {
                                z = true;
                            }
                        }
                        d(z);
                    } else {
                        this.T = false;
                        this.U = false;
                        b bVar3 = this.s;
                        if (bVar3 != null) {
                            bVar3.setLayerType(0, null);
                        }
                    }
                    VelocityTracker velocityTracker3 = this.b0;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.b0 = null;
                    }
                } else if (motionEvent == null) {
                    this.T = false;
                    this.U = false;
                    b bVar4 = this.s;
                    if (bVar4 != null) {
                        bVar4.setLayerType(0, null);
                    }
                    VelocityTracker velocityTracker4 = this.b0;
                    if (velocityTracker4 != null) {
                        velocityTracker4.recycle();
                        this.b0 = null;
                    }
                }
            }
            return this.U;
        }
        return false;
    }

    public final void p() {
        boolean z = true;
        this.n = true;
        this.h = false;
        e eVar = (e) op1.n(2, this.Y0);
        e eVar2 = (e) op1.n(1, this.Y0);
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
        animatorSet.setInterpolator(new q33(0.42d, 0.0d, 0.58d, 1.0d));
        animatorSet.addListener(new w5((Object) this, (Object) eVar2, (byte) 2));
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
            Activity activity = this.U0;
            if (eve.v0(null, eve.m8, false) != -1 && (!eVar2.hasForceLightStatusBar() || eve.B0().o())) {
                z = false;
            }
            pm.p3(activity, z);
        } catch (Exception unused2) {
        }
    }

    public final boolean q(Menu menu) {
        return !this.Y0.isEmpty() && ((e) op1.n(1, this.Y0)).extendActionMode(menu);
    }

    public final e r() {
        if (getFragmentStack().isEmpty()) {
            return null;
        }
        for (int size = getFragmentStack().size() - 1; size >= 0; size--) {
            e eVar = (e) getFragmentStack().get(size);
            if (eVar != null && !eVar.isFinishing() && !eVar.isRemovingFromStack() && pj6.class.isInstance(eVar)) {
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

    @Override // hm5
    public void setBackgroundView(View view) {
        this.L0 = view;
    }

    @Override // hm5
    public void setDelegate(dm5 dm5Var) {
        this.T0 = dm5Var;
    }

    @Override // hm5
    public void setDrawerLayoutContainer(vr3 vr3Var) {
        this.y = vr3Var;
    }

    @Override // hm5
    public void setFragmentPanTranslationOffset(int i) {
        b bVar = this.s;
        if (bVar != null) {
            bVar.setFragmentPanTranslationOffset(i);
        }
    }

    @Override // hm5
    public void setFragmentStack(List<e> list) {
        this.Y0 = list;
        yy0 yy0Var = this.I;
        byte b = 1;
        byte b2 = 0;
        if (yy0Var != null) {
            k6 k6Var = new k6(this, b2);
            k6 k6Var2 = new k6(this, b);
            yy0Var.M.remove(k6Var);
            yy0Var.N.remove(k6Var2);
            pm.F2(this.I);
            this.I = null;
        }
        boolean z = this.V0;
        Activity activity = this.U0;
        if (z) {
            yy0 yy0Var2 = new yy0(activity, this);
            this.I = yy0Var2;
            this.J = new uy0(yy0Var2);
            yy0 yy0Var3 = this.I;
            k6 k6Var3 = new k6(this, b2);
            k6 k6Var4 = new k6(this, b);
            yy0Var3.M.add(k6Var3);
            yy0Var3.N.add(k6Var4);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.M(76.0f));
            layoutParams.gravity = 87;
            addView(this.I, layoutParams);
            hz0 hz0Var = LaunchActivity.N1.A0;
            if (hz0Var != null) {
                hz0Var.setTabsView(this.I);
            }
        }
        b bVar = this.w;
        if (bVar != null) {
            pm.F2(bVar);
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
            pm.F2(bVar3);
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
            pm.F2(bVar5);
        }
        b bVar6 = new b(activity, this);
        this.x = bVar6;
        this.l1.a = bVar6;
        addView(bVar6);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.x.getLayoutParams();
        layoutParams4.width = -1;
        layoutParams4.height = -1;
        layoutParams4.gravity = 51;
        this.x.setLayoutParams(layoutParams4);
        m6 m6Var = this.K;
        if (m6Var != null) {
            m6Var.setParentLayout(this);
            m6 m6Var2 = this.K;
            View view = m6Var2.fragmentView;
            if (view == null) {
                view = m6Var2.performCreateView(activity);
            }
            if (view.getParent() != this.x) {
                pm.F2(view);
                this.x.addView(view, f2i.c(-1.0f, -1));
                this.x.setShouldHandleBottomInsets(this.K.getEdgeToEdgeSupportMode());
            }
            this.K.onResume();
            this.K.onBecomeFullyVisible();
        }
        Iterator it = this.Y0.iterator();
        while (it.hasNext()) {
            ((e) it.next()).setParentLayout(this);
        }
    }

    public void setFragmentStackChangedListener(Runnable runnable) {
        this.c1 = runnable;
    }

    @Override // hm5
    public void setInBubbleMode(boolean z) {
        this.f = z;
    }

    public void setInnerTranslationX(float f) {
        int navigationBarColor;
        int navigationBarColor2;
        this.S = f;
        invalidate();
        if (this.Y0.size() < 2 || this.s.getMeasuredWidth() <= 0) {
            return;
        }
        float l = B() ? Utilities.l(f / (pm.M(56.0f) * 6)) : f / this.s.getMeasuredWidth();
        e eVar = (e) op1.n(2, this.Y0);
        eVar.onSlideProgress(false, l);
        e eVar2 = (e) op1.n(1, this.Y0);
        float a = s3i.a(l * 2.0f, 0.0f, 1.0f);
        if (!eVar2.isBeginToShow() || (navigationBarColor = eVar2.getNavigationBarColor()) == (navigationBarColor2 = eVar.getNavigationBarColor())) {
            return;
        }
        eVar2.setNavigationBarColor(im2.f(a, navigationBarColor, navigationBarColor2));
    }

    @Override // hm5
    public void setIsSheet(boolean z) {
        this.b = z;
    }

    @Override // hm5
    public void setNavigationBarColor(int i) {
        if (this.v1 != i) {
            this.v1 = i;
            invalidate();
        }
        vr3 vr3Var = this.y;
        if (vr3Var != null) {
            vr3Var.setInternalNavigationBarColor(i);
        }
        yy0 yy0Var = this.I;
        if (yy0Var != null) {
            yy0Var.i(i, (this.U || this.a0) ? false : true);
        }
    }

    public void setOverrideWidthOffset(int i) {
        this.d1 = i;
        invalidate();
    }

    @Override // hm5
    public void setPulledDialogs(List<xe0> list) {
        this.Z0 = list;
    }

    @Override // hm5
    public void setRemoveActionBarExtraHeight(boolean z) {
        this.M0 = z;
    }

    public void setThemeAnimationValue(float f) {
        this.w0 = f;
        for (int i = 0; i < this.s0; i++) {
            int f2 = f(f, this.q0[i], this.r0[i]);
            iu1 iu1Var = this.t0;
            int[] iArr = this.p0;
            if (iu1Var != null) {
                iu1Var.i(iArr[i], f2);
            } else {
                int i2 = iArr[i];
                SparseIntArray sparseIntArray = eve.em;
                if (sparseIntArray != null) {
                    sparseIntArray.put(i2, f2);
                }
            }
        }
        ArrayList arrayList = this.l0;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ArrayList arrayList2 = (ArrayList) arrayList.get(i3);
            int[] iArr2 = (int[]) this.f0.get(i3);
            int[] iArr3 = (int[]) this.g0.get(i3);
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                int f3 = f(f, iArr2[i4], iArr3[i4]);
                hwe hweVar = (hwe) arrayList2.get(i4);
                ave aveVar = hweVar.n;
                int i5 = hweVar.e;
                if (aveVar != null) {
                    aveVar.i(i5, f3);
                } else {
                    SparseIntArray sparseIntArray2 = eve.em;
                    if (sparseIntArray2 != null) {
                        sparseIntArray2.put(i5, f3);
                    }
                }
                hweVar.e(f3, false, false);
            }
        }
        ArrayList arrayList3 = this.n0;
        int size3 = arrayList3.size();
        for (int i6 = 0; i6 < size3; i6++) {
            gwe gweVar = (gwe) arrayList3.get(i6);
            if (gweVar != null) {
                gweVar.b();
                gweVar.a(f);
            }
        }
        ArrayList arrayList4 = this.m0;
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            for (int i7 = 0; i7 < size4; i7++) {
                hwe hweVar2 = (hwe) this.m0.get(i7);
                hweVar2.e(eve.u0(hweVar2.e, hweVar2.n), false, false);
            }
        }
        pk6 pk6Var = this.k0;
        if (pk6Var != null) {
            iu1 iu1Var2 = (iu1) pk6Var.b;
            iu1Var2.B.E0.invalidate();
            iu1Var2.o.K = f;
            iu1Var2.p.K = f;
            iu1Var2.v(f);
        }
        dm5 dm5Var = this.T0;
        if (dm5Var != null) {
            dm5Var.a(f);
        }
        ewe eweVar = fwe.a;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (f >= 1.0f || currentAnimationTimeMillis != fwe.c || f != fwe.d) {
            fwe.c = currentAnimationTimeMillis;
            fwe.d = f;
            fwe.b0(this, f >= 1.0f);
        } else if (getWindowToken() == null) {
            fwe.c0(this, false);
        }
        C();
    }

    @Override // hm5
    public void setUseAlphaAnimations(boolean z) {
        this.K0 = z;
    }

    @Override // hm5
    public void setWindow(Window window) {
        this.c = window;
    }

    public final void t() {
        if (this.h || this.e0) {
            if (!this.d0 || this.I0 == null) {
                Runnable runnable = this.e;
                if (runnable != null) {
                    pm.r(runnable);
                    this.e = null;
                }
                k(true, false);
            }
        }
    }

    public final int u(boolean z) {
        yy0 yy0Var;
        if (!this.V0 || (yy0Var = this.I) == null) {
            return 0;
        }
        return z ? (int) yy0Var.K : yy0Var.L;
    }

    public final h24 v() {
        Activity activity = this.U0;
        if (activity == null) {
            return null;
        }
        if (this.K == null) {
            m6 m6Var = new m6(this);
            this.K = m6Var;
            m6Var.setParentLayout(this);
            m6 m6Var2 = this.K;
            View view = m6Var2.fragmentView;
            if (view == null) {
                view = m6Var2.performCreateView(activity);
            }
            if (view.getParent() != this.x) {
                pm.F2(view);
                this.x.addView(view, f2i.c(-1.0f, -1));
                this.x.setShouldHandleBottomInsets(this.K.getEdgeToEdgeSupportMode());
                this.x.setDrawNavigationBar(this.K.drawEdgeNavigationBar());
            }
            this.K.onResume();
            this.K.onBecomeFullyVisible();
        }
        return this.K;
    }

    public final boolean w() {
        return this.h || this.e0;
    }

    public final boolean y() {
        return this.W0;
    }

    public final boolean z() {
        return this.d0 || this.a0;
    }

    @Override // hm5
    public FrameLayout getOverlayContainerView() {
        return this;
    }

    @Override // hm5
    public ViewGroup getView() {
        return this;
    }

    @Override // hm5
    public void setHighlightActionButtons(boolean z) {
    }
}

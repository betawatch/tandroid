package org.telegram.ui.ActionBar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class e {
    protected a actionBar;
    protected Bundle arguments;
    private int bottomInset;
    private v21 bulletinDelegate;
    protected boolean finishing;
    protected boolean fragmentBeginToShow;
    public View fragmentView;
    private Runnable fullyVisibleListener;
    protected boolean inBubbleMode;
    protected boolean inMenuMode;
    protected boolean inPreviewMode;
    public boolean isFinished;
    private boolean isFullyVisible;
    private ViewGroup listViewForSimpleGlass;
    protected View navigationBarFadeView;
    protected Dialog parentDialog;
    protected fp5 parentLayout;
    private fh0 previewDelegate;
    private boolean removingFromStack;
    protected nvb resourceProvider;
    public ArrayList<dh0> sheetsStack;
    protected ata simpleActionBar;
    private hh0 simpleGlass;
    private jta simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = uic.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final t25 glassEngine = new t25();
    private final nvb themedColors = new ud(this, 1);
    protected uu5 mSystemInsets = uu5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new ch0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        a54 v;
        if (eVar == null) {
            return false;
        }
        if (eVar.hasShownFullyVisibleSheet()) {
            return true;
        }
        return (eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownFullyVisibleSheet();
    }

    public static boolean hasSheets(e eVar) {
        a54 v;
        if (eVar == null) {
            return false;
        }
        if (eVar.hasShownSheet()) {
            return true;
        }
        return (eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownSheet();
    }

    public boolean X(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public void addSheet(dh0 dh0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        dkb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = dh0Var;
            dh0Var.n(new nc8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(dh0Var);
        updateSheetsVisibility();
    }

    public boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return true;
    }

    public boolean allowPresentFragment() {
        return true;
    }

    public void attachSheets(b bVar) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                dh0 dh0Var = this.sheetsStack.get(i);
                if (dh0Var != null && dh0Var.x()) {
                    ul.D2(dh0Var.d());
                    bVar.addView(dh0Var.d());
                }
            }
        }
    }

    public boolean canBeginSlide() {
        return true;
    }

    public void checkSystemBarColors() {
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            ((LaunchActivity) parentActivity).H(true, true, true);
        }
    }

    public void clearSheets() {
        ArrayList<dh0> arrayList = this.sheetsStack;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.sheetsStack.size() - 1;
        while (true) {
            ArrayList<dh0> arrayList2 = this.sheetsStack;
            if (size < 0) {
                arrayList2.clear();
                return;
            } else {
                arrayList2.get(size).a(true);
                size--;
            }
        }
    }

    public void clearViews() {
        View view = this.fragmentView;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                try {
                    onRemoveFromParent();
                    viewGroup.removeViewInLayout(this.fragmentView);
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
            this.fragmentView = null;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ul.D2(ataVar);
            this.simpleActionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    public boolean clipsScrimUnderOccluders() {
        return false;
    }

    public boolean closeLastFragment() {
        return false;
    }

    public boolean closeOpenMenuOverlay(boolean z) {
        jta jtaVar = this.simpleMenuOverlay;
        if (jtaVar == null || !jtaVar.I) {
            return false;
        }
        if (z) {
            jtaVar.a(true);
        }
        return true;
    }

    public boolean closeSheet() {
        ArrayList<dh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return false;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (this.sheetsStack.get(size).t()) {
                this.sheetsStack.get(size).p();
                return true;
            }
        }
        return false;
    }

    public a createActionBar(Context context) {
        fp5 fp5Var;
        a aVar = new a(context, getResourceProvider());
        qwb.h(svb.s8, this.themedColors, aVar);
        qwb.l(aVar, 3, svb.t8, this.themedColors);
        qwb.a(aVar, svb.z8, this.themedColors, true);
        qwb.l(aVar, 1, svb.v8, this.themedColors);
        qwb.b(aVar, svb.y8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((fp5Var = this.parentLayout) == null || !((ActionBarLayout) fp5Var).T0)) {
            return aVar;
        }
        aVar.setOccupyStatusBar(false);
        return aVar;
    }

    public o createArticleViewer(boolean z) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        if (!z) {
            if ((getLastSheet() instanceof kx) && getLastSheet().t()) {
                return ((kx) getLastSheet()).L;
            }
            fp5 fp5Var = this.parentLayout;
            if ((fp5Var instanceof ActionBarLayout) && ((ActionBarLayout) fp5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof kx)) {
                kx kxVar = (kx) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (kxVar.t()) {
                    return kxVar.L;
                }
            }
        }
        o oVar = new o(this);
        kx kxVar2 = oVar.L;
        addSheet(kxVar2);
        wy0.a(kxVar2);
        return oVar;
    }

    public dkb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        dkb dkbVar = new dkb(this);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).b) {
            dkbVar.r1 = true;
        }
        this.sheetsStack.add(dkbVar);
        updateSheetsVisibility();
        return dkbVar;
    }

    public ata createSimpleActionBar(Context context) {
        fp5 fp5Var;
        ata ataVar = new ata(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((fp5Var = this.parentLayout) == null || !((ActionBarLayout) fp5Var).T0)) {
            return ataVar;
        }
        ataVar.setOccupyStatusBar(false);
        return ataVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                dh0 dh0Var = this.sheetsStack.get(i);
                if (dh0Var != null && dh0Var.x()) {
                    ul.D2(dh0Var.d());
                }
            }
        }
    }

    public void dismissCurrentDialog() {
        Dialog dialog = this.visibleDialog;
        if (dialog == null) {
            return;
        }
        try {
            dialog.dismiss();
            this.visibleDialog = null;
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = ul.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        fh0 fh0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (!this.inPreviewMode || (fh0Var = this.previewDelegate) == null) {
            finishFragment(true);
        } else {
            ((pk3) ((am9) fh0Var).b).a();
        }
    }

    public void finishPreviewFragment() {
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null) {
            ((ActionBarLayout) fp5Var).t();
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.currentAccount);
    }

    public a getActionBar() {
        return this.actionBar;
    }

    public Bundle getArguments() {
        return this.arguments;
    }

    public o getArticleViewer() {
        if ((getLastSheet() instanceof kx) && getLastSheet().t()) {
            return ((kx) getLastSheet()).L;
        }
        fp5 fp5Var = this.parentLayout;
        if (!(fp5Var instanceof ActionBarLayout) || ((ActionBarLayout) fp5Var).v() == null || !(((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof kx)) {
            return null;
        }
        kx kxVar = (kx) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
        if (kxVar.t()) {
            return kxVar.L;
        }
        return null;
    }

    public ap5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public hh0 getBaseSimpleGlass() {
        hh0 hh0Var = this.simpleGlass;
        if (hh0Var != null) {
            return hh0Var;
        }
        hh0 hh0Var2 = new hh0(this.glassEngine, new i6(this, (byte) 4));
        this.simpleGlass = hh0Var2;
        return hh0Var2;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public v21 getBulletinDelegate() {
        return this.bulletinDelegate;
    }

    public FrameLayout getBulletinLayoutContainer() {
        return getLayoutContainer();
    }

    public int getClassGuid() {
        return this.classGuid;
    }

    public ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(getAccountInstance().a);
    }

    public nx2 getContactsController() {
        return nx2.r(getAccountInstance().a);
    }

    public Context getContext() {
        return getParentActivity();
    }

    public int getCurrentAccount() {
        return this.currentAccount;
    }

    public Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        return null;
    }

    public ss3 getDownloadController() {
        return ss3.q(getAccountInstance().a);
    }

    public rv3 getEdgeToEdgeSupportMode() {
        return isSupportEdgeToEdge() ? rv3.b : rv3.a;
    }

    public df4 getFileLoader() {
        return df4.H(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        fp5 fp5Var = this.parentLayout;
        return (fp5Var == null || fp5Var.getFragmentStack().size() <= i + 1) ? this : (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public mz4 getGiftAuctionsController() {
        return mz4.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        fp5 fp5Var = this.parentLayout;
        if (fp5Var == null) {
            return false;
        }
        ActionBarLayout actionBarLayout = (ActionBarLayout) fp5Var;
        return (actionBarLayout.h && actionBarLayout.K == null) || actionBarLayout.b0;
    }

    public dm0 getItemOptionsGlassColors() {
        return null;
    }

    public dh0 getLastSheet() {
        ArrayList<dh0> arrayList = this.sheetsStack;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
            if (this.sheetsStack.get(size).t()) {
                return this.sheetsStack.get(size);
            }
        }
        return null;
    }

    public dkb getLastStoryViewer() {
        ArrayList<dh0> arrayList = this.sheetsStack;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
            if ((this.sheetsStack.get(size) instanceof dkb) && this.sheetsStack.get(size).t()) {
                return (dkb) this.sheetsStack.get(size);
            }
        }
        return null;
    }

    public FrameLayout getLayoutContainer() {
        View view = this.fragmentView;
        if (view == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof FrameLayout) {
            return (FrameLayout) parent;
        }
        return null;
    }

    public ce9 getListViewForSimpleGlass() {
        return null;
    }

    public zh6 getLocationController() {
        return zh6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.z();
    }

    public yw6 getMediaDataController() {
        return yw6.d0(getAccountInstance().a);
    }

    public qh7 getMessagesController() {
        return qh7.s1(getAccountInstance().a);
    }

    public gk7 getMessagesStorage() {
        return gk7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int w0 = svb.w0(svb.a7, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                dh0 dh0Var = this.sheetsStack.get(i);
                if (dh0Var.x()) {
                    w0 = dh0Var.e(w0);
                }
            }
        }
        return w0;
    }

    public yt7 getNotificationCenter() {
        return yt7.f(getAccountInstance().a);
    }

    public xv7 getNotificationsController() {
        return xv7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public dkb getOrCreateStoryViewer(int i) {
        ArrayList<dh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        dkb dkbVar = null;
        dkb dkbVar2 = (arrayList.isEmpty() || !(f10.g(1, this.sheetsStack) instanceof dkb)) ? null : (dkb) f10.g(1, this.sheetsStack);
        if (dkbVar2 == null || dkbVar2.h == i) {
            dkbVar = dkbVar2;
        } else {
            dkbVar2.o(true);
            removeSheet(dkbVar2);
        }
        if (dkbVar != null) {
            return dkbVar;
        }
        dkb dkbVar3 = new dkb(this);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null && ((ActionBarLayout) fp5Var).b) {
            dkbVar3.r1 = true;
        }
        this.sheetsStack.add(dkbVar3);
        updateSheetsVisibility();
        return dkbVar3;
    }

    public Activity getParentActivity() {
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null) {
            return fp5Var.getParentActivity();
        }
        return null;
    }

    public fp5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public nvb getResourceProvider() {
        return this.resourceProvider;
    }

    public q5a getScrollViewForSimpleGlass() {
        return null;
    }

    public z4a getSecretChatHelper() {
        return z4a.i(getAccountInstance().a);
    }

    public vea getSendMessagesHelper() {
        return vea.B(getAccountInstance().a);
    }

    public ata getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public jta getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            ata ataVar = this.simpleActionBar;
            if (ataVar == null || !(ataVar.getParent() instanceof FrameLayout)) {
                return null;
            }
            viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        }
        jta jtaVar = this.simpleMenuOverlay;
        if (jtaVar == null || jtaVar.getParent() != viewGroup) {
            jta jtaVar2 = this.simpleMenuOverlay;
            if (jtaVar2 != null) {
                jtaVar2.a(false);
                ul.D2(this.simpleMenuOverlay);
            }
            jta jtaVar3 = new jta(viewGroup.getContext());
            this.simpleMenuOverlay = jtaVar3;
            viewGroup.addView(jtaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<swb> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return svb.w0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return svb.Q0(str);
    }

    public Paint getThemedPaint(String str) {
        Paint e = getResourceProvider() != null ? getResourceProvider().e(str) : null;
        return e != null ? e : svb.U0(str);
    }

    public uic getUserConfig() {
        return uic.h(getAccountInstance().a);
    }

    public Dialog getVisibleDialog() {
        return this.visibleDialog;
    }

    public boolean hasForceLightStatusBar() {
        return false;
    }

    public boolean hasOwnBackground() {
        return this.hasOwnBackground;
    }

    public boolean hasSheet() {
        ArrayList<dh0> arrayList = this.sheetsStack;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public boolean hasShownFullyVisibleSheet() {
        if (!hasSheet()) {
            return false;
        }
        for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
            if (this.sheetsStack.get(size).t() && this.sheetsStack.get(size).i()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasShownSheet() {
        if (!hasSheet()) {
            return false;
        }
        for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
            if (this.sheetsStack.get(size).t()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasStoryViewer() {
        return getLastStoryViewer() != null;
    }

    public boolean hideKeyboardOnShow() {
        return true;
    }

    public boolean isActionBarCrossfadeEnabled() {
        return this.actionBar != null;
    }

    public boolean isBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public boolean isBotView(View view) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                this.sheetsStack.get(i);
            }
        }
        return false;
    }

    public boolean isFinishing() {
        return this.finishing;
    }

    public boolean isInBubbleMode() {
        return this.inBubbleMode;
    }

    public boolean isInPreviewMode() {
        return this.inPreviewMode;
    }

    public boolean isLastFragment() {
        fp5 fp5Var = this.parentLayout;
        return fp5Var != null && fp5Var.getLastFragment() == this;
    }

    public boolean isLightStatusBar() {
        if (getLastStoryViewer() != null && !getLastStoryViewer().H0) {
            return false;
        }
        if (!hasForceLightStatusBar() || svb.C0().o()) {
            nvb resourceProvider = getResourceProvider();
            int i = svb.s8;
            a aVar = this.actionBar;
            if (aVar != null && aVar.C()) {
                i = svb.w8;
            } else if (this.simpleActionBar != null) {
                i = svb.a7;
            }
            if (qo2.h(resourceProvider != null ? resourceProvider.g(i) : svb.x0(null, i, true)) <= 0.699999988079071d) {
                return false;
            }
        }
        return true;
    }

    public boolean isPaused() {
        return this.isPaused;
    }

    public boolean isRemovingFromStack() {
        return this.removingFromStack;
    }

    public boolean isStoryViewer(View view) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                dh0 dh0Var = this.sheetsStack.get(i);
                if ((dh0Var instanceof dkb) && view == ((dkb) dh0Var).s) {
                    return true;
                }
            }
        }
        return false;
    }

    @Deprecated
    public boolean isSupportEdgeToEdge() {
        return false;
    }

    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void movePreviewFragment(float f) {
        ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
        if (!actionBarLayout.h || actionBarLayout.K != null || actionBarLayout.b0) {
            return;
        }
        float translationY = actionBarLayout.s.getTranslationY();
        float f2 = -f;
        if (f2 <= 0.0f) {
            if (f2 < (-ul.M(60.0f))) {
                actionBarLayout.p();
            }
            if (translationY == f2) {
                actionBarLayout.s.setTranslationY(f2);
                actionBarLayout.invalidate();
                return;
            }
            return;
        }
        f2 = 0.0f;
        if (translationY == f2) {
        }
    }

    public boolean needDelayOpenAnimation() {
        return false;
    }

    public boolean onBackPressed(boolean z) {
        if (closeOpenMenuOverlay(z)) {
            return false;
        }
        if (!hasShownSheet()) {
            return true;
        }
        if (z) {
            closeSheet();
        }
        return false;
    }

    public void onBecomeFullyHidden() {
        this.isFullyVisible = false;
        updateSheetsVisibility();
    }

    public void onBecomeFullyVisible() {
        String title;
        this.isFullyVisible = true;
        if (((AccessibilityManager) org.telegram.messenger.a.b.getSystemService("accessibility")).isEnabled()) {
            a actionBar = getActionBar();
            if (actionBar == null) {
                ata ataVar = this.simpleActionBar;
                if (ataVar != null) {
                    title = ataVar.getTitle();
                }
            } else {
                title = actionBar.getTitle();
            }
            if (!TextUtils.isEmpty(title)) {
                setParentActivityTitle(title);
            }
        }
        Runnable runnable = this.fullyVisibleListener;
        if (runnable != null) {
            this.fullyVisibleListener = null;
            runnable.run();
        }
        updateSheetsVisibility();
        checkSystemBarColors();
    }

    public void onBeginSlide() {
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing()) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.W();
            s6 s6Var = aVar.F;
            if (s6Var != null) {
                int childCount = s6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = s6Var.getChildAt(i);
                    if (childAt instanceof t7) {
                        ((t7) childAt).p();
                    }
                }
            }
        }
    }

    public AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    public boolean onFragmentCreate() {
        return true;
    }

    public void onFragmentDestroy() {
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.isFinished = true;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setEnabled(false);
        }
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !ul.Q1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            ul.m3(getParentActivity(), svb.x0(null, svb.s8, false) == -1);
        }
        ArrayList<dh0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                dh0 dh0Var = this.sheetsStack.get(size);
                dh0Var.b(false);
                dh0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public zad onInsetsInternal(View view, zad zadVar) {
        uu5 I0 = ul.I0(zadVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            ata ataVar = this.simpleActionBar;
            hh0.i(viewGroup, (ataVar == null || !ataVar.getOccupyStatusBar()) ? this.mSystemInsets.b : Math.max(this.mSystemInsets.b, ul.m), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            int i = this.mSystemInsets.d < ul.M(40.0f) ? 8 : 0;
            this.navigationBarFadeView.getLayoutParams().height = this.mSystemInsets.d;
            this.navigationBarFadeView.setVisibility(i);
        }
        int i2 = I0.a;
        int i3 = I0.b;
        int i4 = I0.c;
        int i5 = I0.d;
        this.bottomInset = i5;
        onInsets(i2, i3, i4, i5);
        return zad.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.W();
            s6 s6Var = aVar.F;
            if (s6Var != null) {
                int childCount = s6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = s6Var.getChildAt(i);
                    if (childAt instanceof t7) {
                        ((t7) childAt).p();
                    }
                }
            }
        }
        jta jtaVar = this.simpleMenuOverlay;
        if (jtaVar != null) {
            jtaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            dkb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            ckb ckbVar = lastStoryViewer.A0;
            if (ckbVar != null) {
                ckbVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!re6.a(lastStoryViewer.B0)) {
                oe6 oe6Var = lastStoryViewer.E0;
                if (oe6Var != null) {
                    oe6Var.e(0L, null);
                }
                ne6 ne6Var = lastStoryViewer.B0;
                if (ne6Var != null) {
                    if (ne6Var.n) {
                        ne6Var.d();
                    } else {
                        ne6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            tl9 tl9Var = lastStoryViewer.u1;
            if (tl9Var != null) {
                tl9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<dh0> arrayList = this.sheetsStack;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        updateSheetsVisibility();
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = true;
            aVar.W();
        }
        if (getLastStoryViewer() != null) {
            dkb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.w() != null) {
                lastStoryViewer.w().W0(false);
            }
            tl9 tl9Var = lastStoryViewer.u1;
            if (tl9Var != null) {
                tl9Var.a(false);
            }
            getLastStoryViewer().U();
        }
    }

    public void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.inTransitionAnimation = false;
    }

    public void onTransitionAnimationStart(boolean z, boolean z2) {
        this.inTransitionAnimation = true;
        if (z) {
            this.fragmentBeginToShow = true;
        }
    }

    public void onViewCreated(View view) {
        this.glassEngine.i(view);
    }

    public View performCreateView(Context context) {
        View createView = createView(context);
        ce9 listViewForSimpleGlass = getListViewForSimpleGlass();
        q5a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        ce9 ce9Var = listViewForSimpleGlass != null ? listViewForSimpleGlass : scrollViewForSimpleGlass;
        this.listViewForSimpleGlass = ce9Var;
        if (ce9Var != null && (createView instanceof FrameLayout)) {
            hh0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            byte b = 0;
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                nvb nvbVar = this.resourceProvider;
                baseSimpleGlass.m = frameLayout;
                baseSimpleGlass.n = scrollViewForSimpleGlass;
                baseSimpleGlass.o = new gh0(scrollViewForSimpleGlass, frameLayout, b);
                t25 t25Var = baseSimpleGlass.a;
                t25Var.getClass();
                scrollViewForSimpleGlass.M.add(new n25(t25Var, scrollViewForSimpleGlass));
                o25 o25Var = new o25(t25Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(o25Var)) {
                    scrollViewForSimpleGlass.K.add(o25Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, nvbVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            ata ataVar = this.simpleActionBar;
            hh0.i(viewGroup, (ataVar == null || !ataVar.getOccupyStatusBar()) ? this.mSystemInsets.b : Math.max(this.mSystemInsets.b, ul.m), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = n0f.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        fp5 fp5Var;
        if (allowPresentFragment() && (fp5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) fp5Var;
            actionBarLayout.getClass();
            cp5 cp5Var = new cp5(eVar);
            cp5Var.b = z;
            cp5Var.c = z2;
            cp5Var.d = true;
            cp5Var.e = false;
            cp5Var.f = null;
            if (actionBarLayout.R(cp5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        fp5 fp5Var;
        if (!allowPresentFragment() || (fp5Var = this.parentLayout) == null) {
            return false;
        }
        ActionBarLayout actionBarLayout = (ActionBarLayout) fp5Var;
        actionBarLayout.getClass();
        cp5 cp5Var = new cp5(eVar);
        cp5Var.e = true;
        return actionBarLayout.R(cp5Var);
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        fp5 fp5Var;
        if (!allowPresentFragment() || (fp5Var = this.parentLayout) == null) {
            return false;
        }
        ActionBarLayout actionBarLayout = (ActionBarLayout) fp5Var;
        actionBarLayout.getClass();
        cp5 cp5Var = new cp5(eVar);
        cp5Var.e = true;
        cp5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        return actionBarLayout.R(cp5Var);
    }

    public void removeSelfFromStack(boolean z) {
        fp5 fp5Var;
        if (this.isFinished || (fp5Var = this.parentLayout) == null) {
            return;
        }
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else {
            ((ActionBarLayout) fp5Var).c0(this, z);
        }
    }

    public void removeSheet(dh0 dh0Var) {
        ArrayList<dh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(dh0Var);
        updateSheetsVisibility();
    }

    public void resetFragment() {
        if (this.isFinished) {
            clearViews();
            this.isFinished = false;
            this.finishing = false;
        }
    }

    public void resumeDelayedFragmentAnimation() {
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) fp5Var;
            actionBarLayout.Y0 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable == null || actionBarLayout.d != null) {
                return;
            }
            ul.r(runnable);
            actionBarLayout.e.run();
            actionBarLayout.e = null;
        }
    }

    public void setBulletinDelegate(v21 v21Var) {
        this.bulletinDelegate = v21Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            fpb.c("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null) {
            fp5Var.setFragmentPanTranslationOffset(i);
        }
    }

    public void setFragmentView(View view) {
        this.fragmentView = view;
    }

    public void setHasOwnBackground(boolean z) {
        this.hasOwnBackground = z;
    }

    public void setInBubbleMode(boolean z) {
        this.inBubbleMode = z;
    }

    public void setInMenuMode(boolean z) {
        this.inMenuMode = z;
    }

    public void setInPreviewMode(boolean z) {
        this.inPreviewMode = z;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setOccupyStatusBar(!z);
        }
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                dh0 dh0Var = this.sheetsStack.get(i2);
                if (dh0Var != null) {
                    dh0Var.g(i);
                }
            }
        }
    }

    public void setNavigationBarColor(int i) {
        if (isSupportEdgeToEdge()) {
            return;
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            ((LaunchActivity) parentActivity).D0(i);
        } else if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            if (Build.VERSION.SDK_INT >= 26 && window != null) {
                window.getNavigationBarColor();
            }
        }
        ul.j3(parentActivity, ul.B(i) >= 0.721f);
        fp5 fp5Var = this.parentLayout;
        if (fp5Var != null) {
            fp5Var.setNavigationBarColor(i);
        }
    }

    public void setParentActivityTitle(CharSequence charSequence) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            parentActivity.setTitle(charSequence);
        }
    }

    public void setParentFragment(e eVar) {
        setParentLayout(eVar.parentLayout);
        this.fragmentView = createView(this.parentLayout.getView().getContext());
    }

    public void setParentGlass(RectF rectF, Runnable runnable) {
        if (this.simpleGlass != null) {
            t25 t25Var = this.glassEngine;
            RectF rectF2 = t25Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    t25Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                t25Var.f = true;
            }
            this.simpleGlass.j = runnable;
        }
    }

    public void setParentLayout(fp5 fp5Var) {
        fp5 fp5Var2;
        ViewGroup viewGroup;
        if (this.parentLayout != fp5Var) {
            this.parentLayout = fp5Var;
            byte b = 0;
            this.inBubbleMode = fp5Var != null && ((ActionBarLayout) fp5Var).f;
            View view = this.fragmentView;
            if (view != null) {
                ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                if (viewGroup2 != null) {
                    try {
                        onRemoveFromParent();
                        viewGroup2.removeViewInLayout(this.fragmentView);
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                fp5 fp5Var3 = this.parentLayout;
                if (fp5Var3 != null && fp5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                fp5 fp5Var4 = this.parentLayout;
                boolean z = (fp5Var4 == null || fp5Var4.getView().getContext() == this.actionBar.getContext()) ? false : true;
                a aVar = this.actionBar;
                if ((aVar.L || z) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        if4.g(e2, true);
                    }
                }
                if (z) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (fp5Var2 = this.parentLayout) != null && fp5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                ul.D2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    ata createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new bh0(this, b));
                    return;
                }
                return;
            }
            fp5 fp5Var5 = this.parentLayout;
            if (fp5Var5 == null || this.actionBar != null) {
                return;
            }
            a createActionBar = createActionBar(fp5Var5.getView().getContext());
            this.actionBar = createActionBar;
            if (createActionBar != null) {
                createActionBar.u0 = this;
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.isPaused == z) {
            return;
        }
        if (z) {
            onPause();
        } else {
            onResume();
        }
    }

    public void setPreviewDelegate(fh0 fh0Var) {
        this.previewDelegate = fh0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(nvb nvbVar) {
        this.resourceProvider = nvbVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.S(str, i, runnable);
        }
    }

    public void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.L) {
            return;
        }
        setTitleOverlayText(str, i, runnable);
    }

    public void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public void setupBulletinGlass(z31 z31Var) {
        d31 d31Var = z31Var.e;
        if (this.simpleGlass == null || this.fragmentView == null || d31Var == null || !d31Var.canHaveGlassBackground()) {
            return;
        }
        final lm0 c = this.simpleGlass.c.c(d31Var, null, false);
        c.q(c2e.c(getResourceProvider()));
        c.s(ul.M(z31Var.l ? 24.0f : 16.0f));
        d31Var.setGlassBackground(c, new Runnable() { // from class: org.telegram.ui.ActionBar.c
            @Override // java.lang.Runnable
            public final void run() {
                t25 t25Var = e.this.glassEngine;
                ArrayList arrayList = t25Var.c;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((s25) arrayList.get(size)).b == c && ((s25) arrayList.remove(size)).i) {
                        t25Var.f = true;
                    }
                }
            }
        });
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public fp5[] showAsSheet(e eVar, eh0 eh0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        fp5[] fp5VarArr = {new zo5(getParentActivity(), new m0(r7, (byte) 28))};
        fp5VarArr[0].setIsSheet(true);
        LaunchActivity.H1.Q.add(fp5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), eh0Var, fp5VarArr, eVar, r7);
        qy0[] qy0VarArr = {dVar};
        if (eh0Var != null) {
            dVar.n0(false);
            qy0VarArr[0].T0 = eh0Var.a;
        }
        qy0 qy0Var = qy0VarArr[0];
        eVar.parentDialog = qy0Var;
        qy0Var.Q0 = true;
        qy0Var.show();
        return fp5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        fp5 fp5Var;
        if (dialog != null && (fp5Var = this.parentLayout) != null && !((ActionBarLayout) fp5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<dh0> arrayList = this.sheetsStack;
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (this.sheetsStack.get(size).t() && this.sheetsStack.get(size).u(dialog)) {
                            return dialog;
                        }
                    }
                }
                try {
                    Dialog dialog2 = this.visibleDialog;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                        this.visibleDialog = null;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new vf(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
            }
        }
        return null;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        fp5 fp5Var = this.parentLayout;
        if (fp5Var == null || (activity = (actionBarLayout = (ActionBarLayout) fp5Var).R0) == null) {
            return;
        }
        if (actionBarLayout.a0) {
            AnimatorSet animatorSet = actionBarLayout.L;
            if (animatorSet != null) {
                animatorSet.cancel();
                actionBarLayout.L = null;
            }
            if (actionBarLayout.F0 != null) {
                actionBarLayout.I();
            } else if (actionBarLayout.G0 != null) {
                actionBarLayout.L();
            }
            actionBarLayout.s.invalidate();
        }
        if (intent != null) {
            activity.startActivityForResult(intent, i);
        }
    }

    public void updateSheetsVisibility() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                dh0 dh0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                dh0Var.b(z);
            }
        }
    }

    public boolean useFadeDrawableForActionBar() {
        return true;
    }

    public boolean useSimpleActionBar() {
        return false;
    }

    public void whenFullyVisible(Runnable runnable) {
        this.fullyVisibleListener = runnable;
    }

    public void removeSelfFromStack() {
        removeSelfFromStack(false);
    }

    public void addThemeColorKeys(HashSet<Integer> hashSet) {
    }

    public void onBottomSheetCreated() {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onDialogDismiss(Dialog dialog) {
    }

    public void onFragmentClosed() {
    }

    public void onLowMemory() {
    }

    public void onPanTransitionEnd() {
    }

    public void onPanTransitionStart() {
    }

    public void onPanTranslationUpdate(float f) {
    }

    public void onPreviewOpenAnimationEnd() {
    }

    public void onThemeColorsChanged() {
    }

    public void onUserLeaveHint() {
    }

    public void restoreSelfArgs(Bundle bundle) {
    }

    public void saveKeyboardPositionBeforeTransition() {
    }

    public void saveSelfArgs(Bundle bundle) {
    }

    public void setPreviewOpenedProgress(float f) {
    }

    public void setPreviewReplaceProgress(float f) {
    }

    public boolean finishFragment(boolean z) {
        fp5 fp5Var;
        if (this.isFinished || (fp5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) fp5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        fp5 fp5Var;
        return allowPresentFragment() && (fp5Var = this.parentLayout) != null && ((ActionBarLayout) fp5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        fp5 fp5Var;
        return allowPresentFragment() && (fp5Var = this.parentLayout) != null && ((ActionBarLayout) fp5Var).S(eVar);
    }

    public boolean presentFragment(cp5 cp5Var) {
        fp5 fp5Var;
        return allowPresentFragment() && (fp5Var = this.parentLayout) != null && ((ActionBarLayout) fp5Var).R(cp5Var);
    }

    public void onSlideProgress(boolean z, float f) {
    }

    public void onTransitionAnimationProgress(boolean z, float f) {
    }

    public void prepareFragmentToSlide(boolean z, boolean z2) {
    }

    public void onActivityResultFragment(int i, int i2, Intent intent) {
    }

    public void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
    }

    public dkb getOrCreateStoryViewer() {
        ArrayList<dh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        dkb dkbVar = (arrayList.isEmpty() || !(f10.g(1, this.sheetsStack) instanceof dkb)) ? null : (dkb) f10.g(1, this.sheetsStack);
        if (dkbVar == null) {
            dkbVar = new dkb(this);
            fp5 fp5Var = this.parentLayout;
            if (fp5Var != null && ((ActionBarLayout) fp5Var).b) {
                dkbVar.r1 = true;
            }
            this.sheetsStack.add(dkbVar);
            updateSheetsVisibility();
        }
        return dkbVar;
    }

    public fp5[] showAsSheet(e eVar) {
        return showAsSheet(eVar, null);
    }

    public Dialog showDialog(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        return showDialog(dialog, false, onDismissListener);
    }

    public Dialog showDialog(Dialog dialog) {
        return showDialog(dialog, false, null);
    }

    public void onInsets(int i, int i2, int i3, int i4) {
    }
}

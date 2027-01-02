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
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class e {
    protected a actionBar;
    protected Bundle arguments;
    private int bottomInset;
    private u21 bulletinDelegate;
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
    protected hm5 parentLayout;
    private uh0 previewDelegate;
    private boolean removingFromStack;
    protected ave resourceProvider;
    public ArrayList<sh0> sheetsStack;
    protected sja simpleActionBar;
    private eka simpleButtonMenuHost;
    private wh0 simpleGlass;
    private bka simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = yhf.w0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final n15 glassEngine = new n15();
    private final ave themedColors = new xe(this, 1);
    protected wr5 mSystemInsets = wr5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new rh0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        h24 v;
        if (eVar == null) {
            return false;
        }
        if (eVar.hasShownFullyVisibleSheet()) {
            return true;
        }
        return (eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownFullyVisibleSheet();
    }

    public static boolean hasSheets(e eVar) {
        h24 v;
        if (eVar == null) {
            return false;
        }
        if (eVar.hasShownSheet()) {
            return true;
        }
        return (eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownSheet();
    }

    public void addSheet(sh0 sh0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        v9b lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.z0 = sh0Var;
            sh0Var.m(new p88(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(sh0Var);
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
                sh0 sh0Var = this.sheetsStack.get(i);
                if (sh0Var != null && sh0Var.w()) {
                    pm.F2(sh0Var.d());
                    bVar.addView(sh0Var.d());
                }
            }
        }
    }

    public boolean c0(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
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
        ArrayList<sh0> arrayList = this.sheetsStack;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.sheetsStack.size() - 1;
        while (true) {
            ArrayList<sh0> arrayList2 = this.sheetsStack;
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
                    xc4.g(e, true);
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
                    xc4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            pm.F2(sjaVar);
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
        bka bkaVar = this.simpleMenuOverlay;
        if (bkaVar == null || !bkaVar.L) {
            return false;
        }
        if (z) {
            bkaVar.a(true);
        }
        return true;
    }

    public boolean closeSheet() {
        ArrayList<sh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return false;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (this.sheetsStack.get(size).s()) {
                this.sheetsStack.get(size).p();
                return true;
            }
        }
        return false;
    }

    public a createActionBar(Context context) {
        hm5 hm5Var;
        a aVar = new a(context, getResourceProvider());
        fwe.h(eve.m8, this.themedColors, aVar);
        fwe.l(aVar, 3, eve.n8, this.themedColors);
        fwe.a(aVar, eve.t8, this.themedColors, true);
        fwe.l(aVar, 1, eve.p8, this.themedColors);
        fwe.b(aVar, eve.s8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((hm5Var = this.parentLayout) == null || !((ActionBarLayout) hm5Var).W0)) {
            return aVar;
        }
        aVar.setOccupyStatusBar(false);
        return aVar;
    }

    public l createArticleViewer(boolean z) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        if (!z) {
            if ((getLastSheet() instanceof wx) && getLastSheet().s()) {
                return ((wx) getLastSheet()).O;
            }
            hm5 hm5Var = this.parentLayout;
            if ((hm5Var instanceof ActionBarLayout) && ((ActionBarLayout) hm5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof wx)) {
                wx wxVar = (wx) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (wxVar.s()) {
                    return wxVar.O;
                }
            }
        }
        l lVar = new l(this);
        wx wxVar2 = lVar.O;
        addSheet(wxVar2);
        sy0.a(wxVar2);
        return lVar;
    }

    public v9b createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        v9b v9bVar = new v9b(this);
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).b) {
            v9bVar.u1 = true;
        }
        this.sheetsStack.add(v9bVar);
        updateSheetsVisibility();
        return v9bVar;
    }

    public sja createSimpleActionBar(Context context) {
        hm5 hm5Var;
        sja sjaVar = new sja(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((hm5Var = this.parentLayout) == null || !((ActionBarLayout) hm5Var).W0)) {
            return sjaVar;
        }
        sjaVar.setOccupyStatusBar(false);
        return sjaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                sh0 sh0Var = this.sheetsStack.get(i);
                if (sh0Var != null && sh0Var.w()) {
                    pm.F2(sh0Var.d());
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
            xc4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = pm.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        uh0 uh0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (!this.inPreviewMode || (uh0Var = this.previewDelegate) == null) {
            finishFragment(true);
        } else {
            ((aj3) ((jx8) uh0Var).b).a();
        }
    }

    public void finishPreviewFragment() {
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null) {
            ((ActionBarLayout) hm5Var).t();
        }
    }

    public l5 getAccountInstance() {
        return l5.a(this.currentAccount);
    }

    public a getActionBar() {
        return this.actionBar;
    }

    public Bundle getArguments() {
        return this.arguments;
    }

    public l getArticleViewer() {
        if ((getLastSheet() instanceof wx) && getLastSheet().s()) {
            return ((wx) getLastSheet()).O;
        }
        hm5 hm5Var = this.parentLayout;
        if (!(hm5Var instanceof ActionBarLayout) || ((ActionBarLayout) hm5Var).v() == null || !(((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof wx)) {
            return null;
        }
        wx wxVar = (wx) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
        if (wxVar.s()) {
            return wxVar.O;
        }
        return null;
    }

    public cm5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public wh0 getBaseSimpleGlass() {
        wh0 wh0Var = this.simpleGlass;
        if (wh0Var != null) {
            return wh0Var;
        }
        wh0 wh0Var2 = new wh0(this.glassEngine, new j6(this, (byte) 3));
        this.simpleGlass = wh0Var2;
        return wh0Var2;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public u21 getBulletinDelegate() {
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

    public wu2 getContactsController() {
        return wu2.r(getAccountInstance().a);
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

    public cr3 getDownloadController() {
        return cr3.q(getAccountInstance().a);
    }

    public zt3 getEdgeToEdgeSupportMode() {
        return isSupportEdgeToEdge() ? zt3.b : zt3.a;
    }

    public sc4 getFileLoader() {
        return sc4.I(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        hm5 hm5Var = this.parentLayout;
        return (hm5Var == null || hm5Var.getFragmentStack().size() <= i + 1) ? this : (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public xw4 getGiftAuctionsController() {
        return xw4.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        hm5 hm5Var = this.parentLayout;
        if (hm5Var == null) {
            return false;
        }
        ActionBarLayout actionBarLayout = (ActionBarLayout) hm5Var;
        return (actionBarLayout.h && actionBarLayout.N == null) || actionBarLayout.e0;
    }

    public rm0 getItemOptionsGlassColors() {
        return null;
    }

    public sh0 getLastSheet() {
        ArrayList<sh0> arrayList = this.sheetsStack;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
            if (this.sheetsStack.get(size).s()) {
                return this.sheetsStack.get(size);
            }
        }
        return null;
    }

    public v9b getLastStoryViewer() {
        ArrayList<sh0> arrayList = this.sheetsStack;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
            if ((this.sheetsStack.get(size) instanceof v9b) && this.sheetsStack.get(size).s()) {
                return (v9b) this.sheetsStack.get(size);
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

    public a89 getListViewForSimpleGlass() {
        return null;
    }

    public df6 getLocationController() {
        return df6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.x();
    }

    public ut6 getMediaDataController() {
        return ut6.e0(getAccountInstance().a);
    }

    public rd7 getMessagesController() {
        return rd7.w1(getAccountInstance().a);
    }

    public hg7 getMessagesStorage() {
        return hg7.c0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int u0 = eve.u0(eve.U6, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                sh0 sh0Var = this.sheetsStack.get(i);
                if (sh0Var.w()) {
                    u0 = sh0Var.e(u0);
                }
            }
        }
        return u0;
    }

    public jq7 getNotificationCenter() {
        return jq7.f(getAccountInstance().a);
    }

    public is7 getNotificationsController() {
        return is7.o(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public v9b getOrCreateStoryViewer(int i) {
        ArrayList<sh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        v9b v9bVar = null;
        v9b v9bVar2 = (arrayList.isEmpty() || !(b50.g(1, this.sheetsStack) instanceof v9b)) ? null : (v9b) b50.g(1, this.sheetsStack);
        if (v9bVar2 == null || v9bVar2.h == i) {
            v9bVar = v9bVar2;
        } else {
            v9bVar2.o(true);
            removeSheet(v9bVar2);
        }
        if (v9bVar != null) {
            return v9bVar;
        }
        v9b v9bVar3 = new v9b(this);
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null && ((ActionBarLayout) hm5Var).b) {
            v9bVar3.u1 = true;
        }
        this.sheetsStack.add(v9bVar3);
        updateSheetsVisibility();
        return v9bVar3;
    }

    public Activity getParentActivity() {
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null) {
            return hm5Var.getParentActivity();
        }
        return null;
    }

    public hm5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public ave getResourceProvider() {
        return this.resourceProvider;
    }

    public by9 getScrollViewForSimpleGlass() {
        return null;
    }

    public jx9 getSecretChatHelper() {
        return jx9.i(getAccountInstance().a);
    }

    public u6a getSendMessagesHelper() {
        return u6a.B(getAccountInstance().a);
    }

    public sja getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public int getSimpleGlassBackgroundColorKey() {
        return eve.U6;
    }

    public int getSimpleGlassTopInset() {
        sja sjaVar = this.simpleActionBar;
        return (sjaVar == null || !sjaVar.getOccupyStatusBar()) ? this.mSystemInsets.b : Math.max(this.mSystemInsets.b, pm.m);
    }

    public bka getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            sja sjaVar = this.simpleActionBar;
            if (sjaVar == null || !(sjaVar.getParent() instanceof FrameLayout)) {
                return null;
            }
            viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        }
        bka bkaVar = this.simpleMenuOverlay;
        if (bkaVar == null || bkaVar.getParent() != viewGroup) {
            bka bkaVar2 = this.simpleMenuOverlay;
            if (bkaVar2 != null) {
                bkaVar2.a(false);
                pm.F2(this.simpleMenuOverlay);
            }
            bka bkaVar3 = new bka(viewGroup.getContext());
            this.simpleMenuOverlay = bkaVar3;
            viewGroup.addView(bkaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<hwe> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return eve.u0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return eve.R0(str);
    }

    public Paint getThemedPaint(String str) {
        Paint c = getResourceProvider() != null ? getResourceProvider().c(str) : null;
        return c != null ? c : eve.W0(str);
    }

    public yhf getUserConfig() {
        return yhf.h(getAccountInstance().a);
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
        ArrayList<sh0> arrayList = this.sheetsStack;
        return (arrayList == null || arrayList.isEmpty()) ? false : true;
    }

    public boolean hasShownFullyVisibleSheet() {
        if (!hasSheet()) {
            return false;
        }
        for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
            if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).i()) {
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
            if (this.sheetsStack.get(size).s()) {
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
        hm5 hm5Var = this.parentLayout;
        return hm5Var != null && hm5Var.getLastFragment() == this;
    }

    public boolean isLightStatusBar() {
        if (getLastStoryViewer() != null && !getLastStoryViewer().K0) {
            return false;
        }
        if (!hasForceLightStatusBar() || eve.B0().o()) {
            ave resourceProvider = getResourceProvider();
            int i = eve.m8;
            a aVar = this.actionBar;
            if (aVar != null && aVar.D()) {
                i = eve.q8;
            } else if (this.simpleActionBar != null) {
                i = eve.U6;
            }
            if (im2.h(resourceProvider != null ? resourceProvider.f(i) : eve.v0(null, i, true)) <= 0.699999988079071d) {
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
                sh0 sh0Var = this.sheetsStack.get(i);
                if ((sh0Var instanceof v9b) && view == ((v9b) sh0Var).s) {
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
        if (!actionBarLayout.h || actionBarLayout.N != null || actionBarLayout.e0) {
            return;
        }
        float translationY = actionBarLayout.s.getTranslationY();
        float f2 = -f;
        if (f2 <= 0.0f) {
            if (f2 < (-pm.M(60.0f))) {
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
                sja sjaVar = this.simpleActionBar;
                if (sjaVar != null) {
                    title = sjaVar.getTitle();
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
            xc4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = false;
            aVar.X();
            t6 t6Var = aVar.I;
            if (t6Var != null) {
                int childCount = t6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = t6Var.getChildAt(i);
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
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !pm.S1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            pm.p3(getParentActivity(), eve.v0(null, eve.m8, false) == -1);
        }
        ArrayList<sh0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                sh0 sh0Var = this.sheetsStack.get(size);
                sh0Var.b(false);
                sh0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public mbg onInsetsInternal(View view, mbg mbgVar) {
        wr5 J0 = pm.J0(mbgVar, false);
        this.mSystemInsets = J0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            wh0.i(viewGroup, getSimpleGlassTopInset(), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            int i = this.mSystemInsets.d < pm.M(40.0f) ? 8 : 0;
            this.navigationBarFadeView.getLayoutParams().height = this.mSystemInsets.d;
            this.navigationBarFadeView.setVisibility(i);
        }
        int i2 = J0.a;
        int i3 = J0.b;
        int i4 = J0.c;
        int i5 = J0.d;
        this.bottomInset = i5;
        onInsets(i2, i3, i4, i5);
        return mbg.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = false;
            aVar.X();
            t6 t6Var = aVar.I;
            if (t6Var != null) {
                int childCount = t6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = t6Var.getChildAt(i);
                    if (childAt instanceof t7) {
                        ((t7) childAt).p();
                    }
                }
            }
        }
        bka bkaVar = this.simpleMenuOverlay;
        if (bkaVar != null) {
            bkaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            v9b lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.v1 = true;
            u9b u9bVar = lastStoryViewer.D0;
            if (u9bVar != null) {
                u9bVar.release(null);
                lastStoryViewer.D0 = null;
            }
            if (!kb6.a(lastStoryViewer.E0)) {
                hb6 hb6Var = lastStoryViewer.H0;
                if (hb6Var != null) {
                    hb6Var.e(0L, null);
                }
                gb6 gb6Var = lastStoryViewer.E0;
                if (gb6Var != null) {
                    if (gb6Var.n) {
                        gb6Var.d();
                    } else {
                        gb6Var.h();
                    }
                    lastStoryViewer.E0 = null;
                }
            }
            ef9 ef9Var = lastStoryViewer.x1;
            if (ef9Var != null) {
                ef9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<sh0> arrayList = this.sheetsStack;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        updateSheetsVisibility();
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = true;
            aVar.X();
        }
        if (getLastStoryViewer() != null) {
            v9b lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.v1 = false;
            if (!l.u().Z && lastStoryViewer.x() != null) {
                lastStoryViewer.x().W0(false);
            }
            ef9 ef9Var = lastStoryViewer.x1;
            if (ef9Var != null) {
                ef9Var.a(false);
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
        a89 listViewForSimpleGlass = getListViewForSimpleGlass();
        by9 scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        a89 a89Var = listViewForSimpleGlass != null ? listViewForSimpleGlass : scrollViewForSimpleGlass;
        this.listViewForSimpleGlass = a89Var;
        if (a89Var != null && (createView instanceof FrameLayout)) {
            wh0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            byte b = 0;
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                ave aveVar = this.resourceProvider;
                baseSimpleGlass.n = frameLayout;
                baseSimpleGlass.o = scrollViewForSimpleGlass;
                baseSimpleGlass.p = new vh0(scrollViewForSimpleGlass, frameLayout, b);
                n15 n15Var = baseSimpleGlass.a;
                n15Var.getClass();
                scrollViewForSimpleGlass.P.add(new h15(n15Var, scrollViewForSimpleGlass));
                i15 i15Var = new i15(n15Var);
                ArrayList arrayList = scrollViewForSimpleGlass.N;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.N = arrayList;
                }
                if (!arrayList.contains(i15Var)) {
                    scrollViewForSimpleGlass.N.add(i15Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, aveVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            wh0.i(this.listViewForSimpleGlass, getSimpleGlassTopInset(), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = f2i.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        hm5 hm5Var;
        if (allowPresentFragment() && (hm5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) hm5Var;
            actionBarLayout.getClass();
            em5 em5Var = new em5(eVar);
            em5Var.b = z;
            em5Var.c = z2;
            em5Var.d = true;
            em5Var.e = false;
            em5Var.f = null;
            if (actionBarLayout.R(em5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        hm5 hm5Var;
        if (!allowPresentFragment() || (hm5Var = this.parentLayout) == null) {
            return false;
        }
        ActionBarLayout actionBarLayout = (ActionBarLayout) hm5Var;
        actionBarLayout.getClass();
        em5 em5Var = new em5(eVar);
        em5Var.e = true;
        return actionBarLayout.R(em5Var);
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        hm5 hm5Var;
        if (!allowPresentFragment() || (hm5Var = this.parentLayout) == null) {
            return false;
        }
        ActionBarLayout actionBarLayout = (ActionBarLayout) hm5Var;
        actionBarLayout.getClass();
        em5 em5Var = new em5(eVar);
        em5Var.e = true;
        em5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
        return actionBarLayout.R(em5Var);
    }

    public void removeSelfFromStack(boolean z) {
        hm5 hm5Var;
        if (this.isFinished || (hm5Var = this.parentLayout) == null) {
            return;
        }
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else {
            ((ActionBarLayout) hm5Var).c0(this, z);
        }
    }

    public void removeSheet(sh0 sh0Var) {
        ArrayList<sh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(sh0Var);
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
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) hm5Var;
            actionBarLayout.b1 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable == null || actionBarLayout.d != null) {
                return;
            }
            pm.r(runnable);
            actionBarLayout.e.run();
            actionBarLayout.e = null;
        }
    }

    public void setBulletinDelegate(u21 u21Var) {
        this.bulletinDelegate = u21Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            fce.b("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null) {
            hm5Var.setFragmentPanTranslationOffset(i);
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
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                sh0 sh0Var = this.sheetsStack.get(i2);
                if (sh0Var != null) {
                    sh0Var.h(i);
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
            ((LaunchActivity) parentActivity).E0(i);
        } else if (parentActivity != null) {
            Window window = parentActivity.getWindow();
            if (Build.VERSION.SDK_INT >= 26 && window != null) {
                window.getNavigationBarColor();
            }
        }
        pm.m3(parentActivity, pm.B(i) >= 0.721f);
        hm5 hm5Var = this.parentLayout;
        if (hm5Var != null) {
            hm5Var.setNavigationBarColor(i);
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
            n15 n15Var = this.glassEngine;
            RectF rectF2 = n15Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    n15Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                n15Var.f = true;
            }
            this.simpleGlass.k = runnable;
        }
    }

    public void setParentLayout(hm5 hm5Var) {
        hm5 hm5Var2;
        ViewGroup viewGroup;
        if (this.parentLayout != hm5Var) {
            this.parentLayout = hm5Var;
            byte b = 0;
            this.inBubbleMode = hm5Var != null && ((ActionBarLayout) hm5Var).f;
            View view = this.fragmentView;
            if (view != null) {
                ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                if (viewGroup2 != null) {
                    try {
                        onRemoveFromParent();
                        viewGroup2.removeViewInLayout(this.fragmentView);
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                hm5 hm5Var3 = this.parentLayout;
                if (hm5Var3 != null && hm5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                hm5 hm5Var4 = this.parentLayout;
                boolean z = (hm5Var4 == null || hm5Var4.getView().getContext() == this.actionBar.getContext()) ? false : true;
                a aVar = this.actionBar;
                if ((aVar.O || z) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                    }
                }
                if (z) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (hm5Var2 = this.parentLayout) != null && hm5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                pm.F2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    sja createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new ph0(this, b));
                    return;
                }
                return;
            }
            hm5 hm5Var5 = this.parentLayout;
            if (hm5Var5 == null || this.actionBar != null) {
                return;
            }
            a createActionBar = createActionBar(hm5Var5.getView().getContext());
            this.actionBar = createActionBar;
            if (createActionBar != null) {
                createActionBar.x0 = this;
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

    public void setPreviewDelegate(uh0 uh0Var) {
        this.previewDelegate = uh0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(ave aveVar) {
        this.resourceProvider = aveVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.T(str, i, runnable);
        }
    }

    public void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar == null || !aVar.O) {
            return;
        }
        setTitleOverlayText(str, i, runnable);
    }

    public void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public void setupBulletinGlass(w31 w31Var) {
        c31 c31Var = w31Var.e;
        if (this.simpleGlass == null || this.fragmentView == null || c31Var == null || !c31Var.canHaveGlassBackground()) {
            return;
        }
        final zm0 c = this.simpleGlass.c.c(c31Var, null, false);
        c.q(n3h.c(getResourceProvider()));
        c.s(pm.M(w31Var.l ? 24.0f : 16.0f));
        c31Var.setGlassBackground(c, new Runnable() { // from class: org.telegram.ui.ActionBar.c
            @Override // java.lang.Runnable
            public final void run() {
                n15 n15Var = e.this.glassEngine;
                ArrayList arrayList = n15Var.c;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (((m15) arrayList.get(size)).b == c && ((m15) arrayList.remove(size)).i) {
                        n15Var.f = true;
                    }
                }
            }
        });
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public hm5[] showAsSheet(e eVar, th0 th0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        hm5[] hm5VarArr = {new bm5(getParentActivity(), new tf0(r8, (byte) 1))};
        hm5VarArr[0].setIsSheet(true);
        LaunchActivity.N1.T.add(hm5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), th0Var, eVar.isSupportEdgeToEdge(), eVar, hm5VarArr, r8);
        ny0[] ny0VarArr = {dVar};
        if (th0Var != null) {
            dVar.o0(false);
            ny0VarArr[0].W0 = th0Var.a;
        }
        ny0 ny0Var = ny0VarArr[0];
        eVar.parentDialog = ny0Var;
        ny0Var.T0 = true;
        ny0Var.show();
        return hm5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        hm5 hm5Var;
        if (dialog != null && (hm5Var = this.parentLayout) != null && !((ActionBarLayout) hm5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.U && (z || !actionBarLayout.i())) {
                ArrayList<sh0> arrayList = this.sheetsStack;
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).t(dialog)) {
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
                    xc4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new ch(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
            }
        }
        return null;
    }

    public boolean showSimpleMenu(View view, RectF rectF, int i, int i2, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        bka simpleMenuOverlay;
        if (this.simpleGlass == null || this.simpleActionBar == null || !view.isAttachedToWindow() || view.getWidth() <= 0 || (simpleMenuOverlay = getSimpleMenuOverlay()) == null) {
            return false;
        }
        if (simpleMenuOverlay.L) {
            return true;
        }
        eka ekaVar = this.simpleButtonMenuHost;
        if (ekaVar == null) {
            ekaVar = new eka(simpleMenuOverlay, this.simpleGlass, getResourceProvider());
            this.simpleButtonMenuHost = ekaVar;
        }
        eka ekaVar2 = ekaVar;
        if (!ekaVar.f) {
            ekaVar.e = view;
        }
        boolean z2 = ekaVar2.f;
        if (!z2) {
            ekaVar2.n = z;
        }
        if (!z2) {
            ekaVar2.r = rectF;
            ekaVar2.s = i;
            ekaVar2.w = i2;
        }
        simpleMenuOverlay.setOnClosed(runnable);
        simpleMenuOverlay.h(this.simpleButtonMenuHost, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
        return true;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        hm5 hm5Var = this.parentLayout;
        if (hm5Var == null || (activity = (actionBarLayout = (ActionBarLayout) hm5Var).U0) == null) {
            return;
        }
        if (actionBarLayout.d0) {
            AnimatorSet animatorSet = actionBarLayout.O;
            if (animatorSet != null) {
                animatorSet.cancel();
                actionBarLayout.O = null;
            }
            if (actionBarLayout.I0 != null) {
                actionBarLayout.I();
            } else if (actionBarLayout.J0 != null) {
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
                sh0 sh0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                sh0Var.b(z);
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

    public void onBottomSheetCreated() {
    }

    public void onFragmentClosed() {
    }

    public void onLowMemory() {
    }

    public void onPanTransitionEnd() {
    }

    public void onPanTransitionStart() {
    }

    public void onPreviewOpenAnimationEnd() {
    }

    public void onThemeColorsChanged() {
    }

    public void onUserLeaveHint() {
    }

    public void saveKeyboardPositionBeforeTransition() {
    }

    public void addThemeColorKeys(HashSet<Integer> hashSet) {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onDialogDismiss(Dialog dialog) {
    }

    public void onPanTranslationUpdate(float f) {
    }

    public void restoreSelfArgs(Bundle bundle) {
    }

    public void saveSelfArgs(Bundle bundle) {
    }

    public void setPreviewOpenedProgress(float f) {
    }

    public void setPreviewReplaceProgress(float f) {
    }

    public boolean finishFragment(boolean z) {
        hm5 hm5Var;
        if (this.isFinished || (hm5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) hm5Var).k(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        hm5 hm5Var;
        return allowPresentFragment() && (hm5Var = this.parentLayout) != null && ((ActionBarLayout) hm5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        hm5 hm5Var;
        return allowPresentFragment() && (hm5Var = this.parentLayout) != null && ((ActionBarLayout) hm5Var).S(eVar);
    }

    public boolean presentFragment(em5 em5Var) {
        hm5 hm5Var;
        return allowPresentFragment() && (hm5Var = this.parentLayout) != null && ((ActionBarLayout) hm5Var).R(em5Var);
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

    public v9b getOrCreateStoryViewer() {
        ArrayList<sh0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        v9b v9bVar = (arrayList.isEmpty() || !(b50.g(1, this.sheetsStack) instanceof v9b)) ? null : (v9b) b50.g(1, this.sheetsStack);
        if (v9bVar == null) {
            v9bVar = new v9b(this);
            hm5 hm5Var = this.parentLayout;
            if (hm5Var != null && ((ActionBarLayout) hm5Var).b) {
                v9bVar.u1 = true;
            }
            this.sheetsStack.add(v9bVar);
            updateSheetsVisibility();
        }
        return v9bVar;
    }

    public boolean showSimpleMenu(View view, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        return showSimpleMenu(view, null, 0, 0, actionBarPopupWindow$ActionBarPopupWindowLayout, z, runnable);
    }

    public void showSimpleMenu(View view, uv5 uv5Var, boolean z) {
        showSimpleMenu(view, uv5Var, z, 0, 0);
    }

    public void showSimpleMenu(View view, uv5 uv5Var, boolean z, int i, int i2) {
        ViewGroup viewGroup = uv5Var.H;
        if ((viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && showSimpleMenu(view, null, i, i2, (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup, z, null)) {
            uv5Var.p = new qh0(this, (byte) 0);
        } else {
            uv5Var.c0();
        }
    }

    public hm5[] showAsSheet(e eVar) {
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

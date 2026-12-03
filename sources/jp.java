// default package

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jp implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ op e;

    public jp(op opVar, Window.Callback callback) {
        this.e = opVar;
        if (callback != null) {
            this.a = callback;
        } else {
            pf6.i("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.b = true;
            callback.onContentChanged();
        } finally {
            this.b = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.a.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.a.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        d8d.a(this.a, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.c;
        Window.Callback callback = this.a;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.e.i(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (r0 == false) goto L17;
     */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        boolean z;
        e67 e67Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            op opVar = this.e;
            h8d p = opVar.p();
            if (p != null) {
                g8d g8dVar = p.i;
                if (g8dVar == null || (e67Var = g8dVar.d) == null) {
                    z = false;
                } else {
                    e67Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = e67Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            np npVar = opVar.W;
            if (npVar == null || !opVar.t(npVar, keyEvent.getKeyCode(), keyEvent)) {
                if (opVar.W == null) {
                    np o = opVar.o(0);
                    opVar.u(o, keyEvent);
                    boolean t = opVar.t(o, keyEvent.getKeyCode(), keyEvent);
                    o.k = false;
                    if (!t) {
                    }
                }
                return false;
            }
            np npVar2 = opVar.W;
            if (npVar2 != null) {
                npVar2.l = true;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.b) {
            this.a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof e67)) {
            return this.a.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        h8d p;
        b(i, menu);
        if (i == 108 && (p = this.e.p()) != null) {
            ArrayList arrayList = p.m;
            if (true != p.l) {
                p.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    rkc.c();
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.d) {
            this.a.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        op opVar = this.e;
        if (i != 108) {
            if (i == 0) {
                np o = opVar.o(i);
                if (o.m) {
                    opVar.h(o, false);
                    return;
                }
                return;
            }
            return;
        }
        h8d p = opVar.p();
        if (p != null) {
            ArrayList arrayList = p.m;
            if (p.l) {
                p.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    rkc.c();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        e8d.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        e67 e67Var = menu instanceof e67 ? (e67) menu : null;
        if (i == 0 && e67Var == null) {
            return false;
        }
        if (e67Var != null) {
            e67Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (e67Var != null) {
            e67Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        e67 e67Var = this.e.o(0).h;
        if (e67Var != null) {
            d(list, e67Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return c8d.a(this.a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a8  */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        boolean z;
        ViewGroup viewGroup;
        op opVar = this.e;
        Context context = opVar.e;
        if (!opVar.I || i != 0) {
            return c8d.b(this.a, callback, i);
        }
        hea heaVar = new hea();
        heaVar.b = context;
        heaVar.a = callback;
        heaVar.c = new ArrayList();
        boolean z2 = false;
        heaVar.d = new lra(0);
        f9 f9Var = opVar.y;
        if (f9Var != null) {
            f9Var.b();
        }
        bj2 bj2Var = new bj2(opVar, heaVar, z2, (byte) 5);
        h8d p = opVar.p();
        byte b = 1;
        if (p != null) {
            g8d g8dVar = p.i;
            if (g8dVar != null) {
                g8dVar.b();
            }
            p.c.setHideOnContentScrollEnabled(false);
            p.f.e();
            g8d g8dVar2 = new g8d(p, p.f.getContext(), bj2Var);
            e67 e67Var = g8dVar2.d;
            e67Var.w();
            try {
                if (((hea) g8dVar2.e.b).A(g8dVar2, e67Var)) {
                    p.i = g8dVar2;
                    g8dVar2.h();
                    p.f.c(g8dVar2);
                    p.a(true);
                } else {
                    g8dVar2 = null;
                }
                opVar.y = g8dVar2;
            } finally {
                e67Var.v();
            }
        }
        if (opVar.y == null) {
            bpc bpcVar = opVar.H;
            if (bpcVar != null) {
                bpcVar.b();
            }
            f9 f9Var2 = opVar.y;
            if (f9Var2 != null) {
                f9Var2.b();
            }
            if (opVar.E == null) {
                if (opVar.S) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        wy2 wy2Var = new wy2(context, 0);
                        wy2Var.getTheme().setTo(newTheme);
                        context = wy2Var;
                    }
                    opVar.E = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    opVar.F = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    opVar.F.setContentView(opVar.E);
                    opVar.F.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    opVar.E.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    opVar.F.setHeight(-2);
                    opVar.G = new dp(opVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) opVar.K.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(opVar.m()));
                        opVar.E = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (opVar.E != null) {
                bpc bpcVar2 = opVar.H;
                if (bpcVar2 != null) {
                    bpcVar2.b();
                }
                opVar.E.e();
                Context context2 = opVar.E.getContext();
                ActionBarContextView actionBarContextView = opVar.E;
                lwa lwaVar = new lwa();
                lwaVar.c = context2;
                lwaVar.d = actionBarContextView;
                lwaVar.e = bj2Var;
                e67 e67Var2 = new e67(actionBarContextView.getContext());
                e67Var2.l = true;
                lwaVar.n = e67Var2;
                e67Var2.e = lwaVar;
                if (heaVar.A(lwaVar, e67Var2)) {
                    lwaVar.h();
                    opVar.E.c(lwaVar);
                    opVar.y = lwaVar;
                    if (opVar.J && (viewGroup = opVar.K) != null) {
                        WeakHashMap weakHashMap = knc.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = opVar.E;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                opVar.E.setVisibility(0);
                                if (opVar.E.getParent() instanceof View) {
                                    View view = (View) opVar.E.getParent();
                                    WeakHashMap weakHashMap2 = knc.a;
                                    anc.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                bpc a = knc.a(opVar.E);
                                a.a(1.0f);
                                opVar.H = a;
                                a.d(new ep(opVar, b));
                            }
                            if (opVar.F != null) {
                                opVar.f.getDecorView().post(opVar.G);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = opVar.E;
                    if (z) {
                    }
                    if (opVar.F != null) {
                    }
                } else {
                    opVar.y = null;
                }
            }
            opVar.w();
            opVar.y = opVar.y;
        }
        opVar.w();
        f9 f9Var3 = opVar.y;
        if (f9Var3 != null) {
            return heaVar.o(f9Var3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}

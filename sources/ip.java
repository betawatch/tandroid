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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ip implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ np e;

    public ip(np npVar, Window.Callback callback) {
        this.e = npVar;
        if (callback != null) {
            this.a = callback;
        } else {
            of6.i("Window callback may not be null");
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
        e8d.a(this.a, list, menu, i);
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
        d67 d67Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            np npVar = this.e;
            i8d p = npVar.p();
            if (p != null) {
                h8d h8dVar = p.i;
                if (h8dVar == null || (d67Var = h8dVar.d) == null) {
                    z = false;
                } else {
                    d67Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = d67Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            mp mpVar = npVar.W;
            if (mpVar == null || !npVar.t(mpVar, keyEvent.getKeyCode(), keyEvent)) {
                if (npVar.W == null) {
                    mp o = npVar.o(0);
                    npVar.u(o, keyEvent);
                    boolean t = npVar.t(o, keyEvent.getKeyCode(), keyEvent);
                    o.k = false;
                    if (!t) {
                    }
                }
                return false;
            }
            mp mpVar2 = npVar.W;
            if (mpVar2 != null) {
                mpVar2.l = true;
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
        if (i != 0 || (menu instanceof d67)) {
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
        i8d p;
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
        np npVar = this.e;
        if (i != 108) {
            if (i == 0) {
                mp o = npVar.o(i);
                if (o.m) {
                    npVar.h(o, false);
                    return;
                }
                return;
            }
            return;
        }
        i8d p = npVar.p();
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
        f8d.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        d67 d67Var = menu instanceof d67 ? (d67) menu : null;
        if (i == 0 && d67Var == null) {
            return false;
        }
        if (d67Var != null) {
            d67Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (d67Var != null) {
            d67Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        d67 d67Var = this.e.o(0).h;
        if (d67Var != null) {
            d(list, d67Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return d8d.a(this.a, searchEvent);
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
        np npVar = this.e;
        Context context = npVar.e;
        if (!npVar.I || i != 0) {
            return d8d.b(this.a, callback, i);
        }
        hea heaVar = new hea();
        heaVar.b = context;
        heaVar.a = callback;
        heaVar.c = new ArrayList();
        boolean z2 = false;
        heaVar.d = new lra(0);
        f9 f9Var = npVar.y;
        if (f9Var != null) {
            f9Var.b();
        }
        aj2 aj2Var = new aj2(npVar, heaVar, z2, (byte) 5);
        i8d p = npVar.p();
        byte b = 1;
        if (p != null) {
            h8d h8dVar = p.i;
            if (h8dVar != null) {
                h8dVar.b();
            }
            p.c.setHideOnContentScrollEnabled(false);
            p.f.e();
            h8d h8dVar2 = new h8d(p, p.f.getContext(), aj2Var);
            d67 d67Var = h8dVar2.d;
            d67Var.w();
            try {
                if (((hea) h8dVar2.e.b).A(h8dVar2, d67Var)) {
                    p.i = h8dVar2;
                    h8dVar2.h();
                    p.f.c(h8dVar2);
                    p.a(true);
                } else {
                    h8dVar2 = null;
                }
                npVar.y = h8dVar2;
            } finally {
                d67Var.v();
            }
        }
        if (npVar.y == null) {
            bpc bpcVar = npVar.H;
            if (bpcVar != null) {
                bpcVar.b();
            }
            f9 f9Var2 = npVar.y;
            if (f9Var2 != null) {
                f9Var2.b();
            }
            if (npVar.E == null) {
                if (npVar.S) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        vy2 vy2Var = new vy2(context, 0);
                        vy2Var.getTheme().setTo(newTheme);
                        context = vy2Var;
                    }
                    npVar.E = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    npVar.F = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    npVar.F.setContentView(npVar.E);
                    npVar.F.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    npVar.E.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    npVar.F.setHeight(-2);
                    npVar.G = new cp(npVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) npVar.K.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(npVar.m()));
                        npVar.E = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (npVar.E != null) {
                bpc bpcVar2 = npVar.H;
                if (bpcVar2 != null) {
                    bpcVar2.b();
                }
                npVar.E.e();
                Context context2 = npVar.E.getContext();
                ActionBarContextView actionBarContextView = npVar.E;
                lwa lwaVar = new lwa();
                lwaVar.c = context2;
                lwaVar.d = actionBarContextView;
                lwaVar.e = aj2Var;
                d67 d67Var2 = new d67(actionBarContextView.getContext());
                d67Var2.l = true;
                lwaVar.n = d67Var2;
                d67Var2.e = lwaVar;
                if (heaVar.A(lwaVar, d67Var2)) {
                    lwaVar.h();
                    npVar.E.c(lwaVar);
                    npVar.y = lwaVar;
                    if (npVar.J && (viewGroup = npVar.K) != null) {
                        WeakHashMap weakHashMap = knc.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = npVar.E;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                npVar.E.setVisibility(0);
                                if (npVar.E.getParent() instanceof View) {
                                    View view = (View) npVar.E.getParent();
                                    WeakHashMap weakHashMap2 = knc.a;
                                    anc.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                bpc a = knc.a(npVar.E);
                                a.a(1.0f);
                                npVar.H = a;
                                a.d(new dp(npVar, b));
                            }
                            if (npVar.F != null) {
                                npVar.f.getDecorView().post(npVar.G);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = npVar.E;
                    if (z) {
                    }
                    if (npVar.F != null) {
                    }
                } else {
                    npVar.y = null;
                }
            }
            npVar.w();
            npVar.y = npVar.y;
        }
        npVar.w();
        f9 f9Var3 = npVar.y;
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

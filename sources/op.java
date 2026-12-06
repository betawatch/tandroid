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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class op implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ tp e;

    public op(tp tpVar, Window.Callback callback) {
        this.e = tpVar;
        if (callback != null) {
            this.a = callback;
        } else {
            eg6.i("Window callback may not be null");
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
        z9d.a(this.a, list, menu, i);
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
        u67 u67Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            tp tpVar = this.e;
            dad p = tpVar.p();
            if (p != null) {
                cad cadVar = p.i;
                if (cadVar == null || (u67Var = cadVar.d) == null) {
                    z = false;
                } else {
                    u67Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = u67Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            sp spVar = tpVar.W;
            if (spVar == null || !tpVar.t(spVar, keyEvent.getKeyCode(), keyEvent)) {
                if (tpVar.W == null) {
                    sp o = tpVar.o(0);
                    tpVar.u(o, keyEvent);
                    boolean t = tpVar.t(o, keyEvent.getKeyCode(), keyEvent);
                    o.k = false;
                    if (!t) {
                    }
                }
                return false;
            }
            sp spVar2 = tpVar.W;
            if (spVar2 != null) {
                spVar2.l = true;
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
        if (i != 0 || (menu instanceof u67)) {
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
        dad p;
        b(i, menu);
        if (i == 108 && (p = this.e.p()) != null) {
            ArrayList arrayList = p.m;
            if (true != p.l) {
                p.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    lec.d();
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
        tp tpVar = this.e;
        if (i != 108) {
            if (i == 0) {
                sp o = tpVar.o(i);
                if (o.m) {
                    tpVar.h(o, false);
                    return;
                }
                return;
            }
            return;
        }
        dad p = tpVar.p();
        if (p != null) {
            ArrayList arrayList = p.m;
            if (p.l) {
                p.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    lec.d();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        aad.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        u67 u67Var = menu instanceof u67 ? (u67) menu : null;
        if (i == 0 && u67Var == null) {
            return false;
        }
        if (u67Var != null) {
            u67Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (u67Var != null) {
            u67Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        u67 u67Var = this.e.o(0).h;
        if (u67Var != null) {
            d(list, u67Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return y9d.a(this.a, searchEvent);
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
        tp tpVar = this.e;
        Context context = tpVar.e;
        if (!tpVar.I || i != 0) {
            return y9d.b(this.a, callback, i);
        }
        zfa zfaVar = new zfa();
        zfaVar.b = context;
        zfaVar.a = callback;
        zfaVar.c = new ArrayList();
        boolean z2 = false;
        zfaVar.d = new kta(0);
        h9 h9Var = tpVar.y;
        if (h9Var != null) {
            h9Var.b();
        }
        fj2 fj2Var = new fj2(tpVar, zfaVar, z2, (byte) 5);
        dad p = tpVar.p();
        byte b = 1;
        if (p != null) {
            cad cadVar = p.i;
            if (cadVar != null) {
                cadVar.b();
            }
            p.c.setHideOnContentScrollEnabled(false);
            p.f.e();
            cad cadVar2 = new cad(p, p.f.getContext(), fj2Var);
            u67 u67Var = cadVar2.d;
            u67Var.w();
            try {
                if (((zfa) cadVar2.e.b).C(cadVar2, u67Var)) {
                    p.i = cadVar2;
                    cadVar2.h();
                    p.f.c(cadVar2);
                    p.a(true);
                } else {
                    cadVar2 = null;
                }
                tpVar.y = cadVar2;
            } finally {
                u67Var.v();
            }
        }
        if (tpVar.y == null) {
            xqc xqcVar = tpVar.H;
            if (xqcVar != null) {
                xqcVar.b();
            }
            h9 h9Var2 = tpVar.y;
            if (h9Var2 != null) {
                h9Var2.b();
            }
            if (tpVar.E == null) {
                if (tpVar.S) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        az2 az2Var = new az2(context, 0);
                        az2Var.getTheme().setTo(newTheme);
                        context = az2Var;
                    }
                    tpVar.E = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    tpVar.F = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    tpVar.F.setContentView(tpVar.E);
                    tpVar.F.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    tpVar.E.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    tpVar.F.setHeight(-2);
                    tpVar.G = new ip(tpVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) tpVar.K.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(tpVar.m()));
                        tpVar.E = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (tpVar.E != null) {
                xqc xqcVar2 = tpVar.H;
                if (xqcVar2 != null) {
                    xqcVar2.b();
                }
                tpVar.E.e();
                Context context2 = tpVar.E.getContext();
                ActionBarContextView actionBarContextView = tpVar.E;
                hya hyaVar = new hya();
                hyaVar.c = context2;
                hyaVar.d = actionBarContextView;
                hyaVar.e = fj2Var;
                u67 u67Var2 = new u67(actionBarContextView.getContext());
                u67Var2.l = true;
                hyaVar.n = u67Var2;
                u67Var2.e = hyaVar;
                if (zfaVar.C(hyaVar, u67Var2)) {
                    hyaVar.h();
                    tpVar.E.c(hyaVar);
                    tpVar.y = hyaVar;
                    if (tpVar.J && (viewGroup = tpVar.K) != null) {
                        WeakHashMap weakHashMap = gpc.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = tpVar.E;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                tpVar.E.setVisibility(0);
                                if (tpVar.E.getParent() instanceof View) {
                                    View view = (View) tpVar.E.getParent();
                                    WeakHashMap weakHashMap2 = gpc.a;
                                    woc.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                xqc a = gpc.a(tpVar.E);
                                a.a(1.0f);
                                tpVar.H = a;
                                a.d(new jp(tpVar, b));
                            }
                            if (tpVar.F != null) {
                                tpVar.f.getDecorView().post(tpVar.G);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = tpVar.E;
                    if (z) {
                    }
                    if (tpVar.F != null) {
                    }
                } else {
                    tpVar.y = null;
                }
            }
            tpVar.w();
            tpVar.y = tpVar.y;
        }
        tpVar.w();
        h9 h9Var3 = tpVar.y;
        if (h9Var3 != null) {
            return zfaVar.p(h9Var3);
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

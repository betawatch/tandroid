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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class iq implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ nq e;

    public iq(nq nqVar, Window.Callback callback) {
        this.e = nqVar;
        if (callback != null) {
            this.a = callback;
        } else {
            ej6.j("Window callback may not be null");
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
        a3g.a(this.a, list, menu, i);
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
        p97 p97Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            nq nqVar = this.e;
            e3g r = nqVar.r();
            if (r != null) {
                d3g d3gVar = r.i;
                if (d3gVar == null || (p97Var = d3gVar.d) == null) {
                    z = false;
                } else {
                    p97Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = p97Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            mq mqVar = nqVar.Z;
            if (mqVar == null || !nqVar.v(mqVar, keyEvent.getKeyCode(), keyEvent)) {
                if (nqVar.Z == null) {
                    mq q = nqVar.q(0);
                    nqVar.w(q, keyEvent);
                    boolean v = nqVar.v(q, keyEvent.getKeyCode(), keyEvent);
                    q.k = false;
                    if (!v) {
                    }
                }
                return false;
            }
            mq mqVar2 = nqVar.Z;
            if (mqVar2 != null) {
                mqVar2.l = true;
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
        if (i != 0 || (menu instanceof p97)) {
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
        e3g r;
        b(i, menu);
        if (i == 108 && (r = this.e.r()) != null) {
            ArrayList arrayList = r.m;
            if (true != r.l) {
                r.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    cze.e();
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
        nq nqVar = this.e;
        if (i != 108) {
            if (i == 0) {
                mq q = nqVar.q(i);
                if (q.m) {
                    nqVar.h(q, false);
                    return;
                }
                return;
            }
            return;
        }
        e3g r = nqVar.r();
        if (r != null) {
            ArrayList arrayList = r.m;
            if (r.l) {
                r.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    cze.e();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        b3g.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        p97 p97Var = menu instanceof p97 ? (p97) menu : null;
        if (i == 0 && p97Var == null) {
            return false;
        }
        if (p97Var != null) {
            p97Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (p97Var != null) {
            p97Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        p97 p97Var = this.e.q(0).h;
        if (p97Var != null) {
            d(list, p97Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return z2g.a(this.a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0196  */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        boolean z;
        ViewGroup viewGroup;
        nq nqVar = this.e;
        Context context = nqVar.e;
        if (!nqVar.L || i != 0) {
            return z2g.b(this.a, callback, i);
        }
        zzf zzfVar = new zzf(context, callback);
        g9 g9Var = nqVar.y;
        if (g9Var != null) {
            g9Var.b();
        }
        c57 c57Var = new c57(nqVar, zzfVar, false, (byte) 4);
        e3g r = nqVar.r();
        byte b = 1;
        if (r != null) {
            d3g d3gVar = r.i;
            if (d3gVar != null) {
                d3gVar.b();
            }
            r.c.setHideOnContentScrollEnabled(false);
            r.f.e();
            d3g d3gVar2 = new d3g(r, r.f.getContext(), c57Var);
            p97 p97Var = d3gVar2.d;
            p97Var.w();
            try {
                if (((zzf) d3gVar2.e.b).y(d3gVar2, p97Var)) {
                    r.i = d3gVar2;
                    d3gVar2.h();
                    r.f.c(d3gVar2);
                    r.a(true);
                } else {
                    d3gVar2 = null;
                }
                nqVar.y = d3gVar2;
            } finally {
                p97Var.v();
            }
        }
        if (nqVar.y == null) {
            ujf ujfVar = nqVar.K;
            if (ujfVar != null) {
                ujfVar.b();
            }
            g9 g9Var2 = nqVar.y;
            if (g9Var2 != null) {
                g9Var2.b();
            }
            if (nqVar.H == null) {
                if (nqVar.V) {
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
                    nqVar.H = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    nqVar.I = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    nqVar.I.setContentView(nqVar.H);
                    nqVar.I.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    nqVar.H.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    nqVar.I.setHeight(-2);
                    nqVar.J = new cq(nqVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) nqVar.N.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(nqVar.o()));
                        nqVar.H = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (nqVar.H != null) {
                ujf ujfVar2 = nqVar.K;
                if (ujfVar2 != null) {
                    ujfVar2.b();
                }
                nqVar.H.e();
                Context context2 = nqVar.H.getContext();
                ActionBarContextView actionBarContextView = nqVar.H;
                o0b o0bVar = new o0b();
                o0bVar.c = context2;
                o0bVar.d = actionBarContextView;
                o0bVar.e = c57Var;
                p97 p97Var2 = new p97(actionBarContextView.getContext());
                p97Var2.l = true;
                o0bVar.n = p97Var2;
                p97Var2.e = o0bVar;
                if (zzfVar.y(o0bVar, p97Var2)) {
                    o0bVar.h();
                    nqVar.H.c(o0bVar);
                    nqVar.y = o0bVar;
                    if (nqVar.M && (viewGroup = nqVar.N) != null) {
                        WeakHashMap weakHashMap = cif.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = nqVar.H;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                nqVar.H.setVisibility(0);
                                if (nqVar.H.getParent() instanceof View) {
                                    View view = (View) nqVar.H.getParent();
                                    WeakHashMap weakHashMap2 = cif.a;
                                    shf.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                ujf a = cif.a(nqVar.H);
                                a.a(1.0f);
                                nqVar.K = a;
                                a.d(new dq(nqVar, b));
                            }
                            if (nqVar.I != null) {
                                nqVar.f.getDecorView().post(nqVar.J);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = nqVar.H;
                    if (z) {
                    }
                    if (nqVar.I != null) {
                    }
                } else {
                    nqVar.y = null;
                }
            }
            nqVar.y();
            nqVar.y = nqVar.y;
        }
        nqVar.y();
        g9 g9Var3 = nqVar.y;
        if (g9Var3 != null) {
            return zzfVar.p(g9Var3);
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

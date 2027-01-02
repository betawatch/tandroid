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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kq implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ pq e;

    public kq(pq pqVar, Window.Callback callback) {
        this.e = pqVar;
        if (callback != null) {
            this.a = callback;
        } else {
            ld6.l("Window callback may not be null");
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
        lag.a(this.a, list, menu, i);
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
        f37 f37Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            pq pqVar = this.e;
            pag q = pqVar.q();
            if (q != null) {
                oag oagVar = q.i;
                if (oagVar == null || (f37Var = oagVar.d) == null) {
                    z = false;
                } else {
                    f37Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = f37Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            oq oqVar = pqVar.Z;
            if (oqVar == null || !pqVar.u(oqVar, keyEvent.getKeyCode(), keyEvent)) {
                if (pqVar.Z == null) {
                    oq p = pqVar.p(0);
                    pqVar.v(p, keyEvent);
                    boolean u = pqVar.u(p, keyEvent.getKeyCode(), keyEvent);
                    p.k = false;
                    if (!u) {
                    }
                }
                return false;
            }
            oq oqVar2 = pqVar.Z;
            if (oqVar2 != null) {
                oqVar2.l = true;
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
        if (i != 0 || (menu instanceof f37)) {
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
        pag q;
        b(i, menu);
        if (i == 108 && (q = this.e.q()) != null) {
            ArrayList arrayList = q.m;
            if (true != q.l) {
                q.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    o7f.e();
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
        pq pqVar = this.e;
        if (i != 108) {
            if (i == 0) {
                oq p = pqVar.p(i);
                if (p.m) {
                    pqVar.h(p, false);
                    return;
                }
                return;
            }
            return;
        }
        pag q = pqVar.q();
        if (q != null) {
            ArrayList arrayList = q.m;
            if (q.l) {
                q.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    o7f.e();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        mag.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        f37 f37Var = menu instanceof f37 ? (f37) menu : null;
        if (i == 0 && f37Var == null) {
            return false;
        }
        if (f37Var != null) {
            f37Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (f37Var != null) {
            f37Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        f37 f37Var = this.e.p(0).h;
        if (f37Var != null) {
            d(list, f37Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return kag.a(this.a, searchEvent);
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
        pq pqVar = this.e;
        Context context = pqVar.e;
        if (!pqVar.L || i != 0) {
            return kag.b(this.a, callback, i);
        }
        m7g m7gVar = new m7g(context, callback);
        i9 i9Var = pqVar.y;
        if (i9Var != null) {
            i9Var.b();
        }
        xy6 xy6Var = new xy6(pqVar, m7gVar, false, (byte) 4);
        pag q = pqVar.q();
        byte b = 1;
        if (q != null) {
            oag oagVar = q.i;
            if (oagVar != null) {
                oagVar.b();
            }
            q.c.setHideOnContentScrollEnabled(false);
            q.f.e();
            oag oagVar2 = new oag(q, q.f.getContext(), xy6Var);
            f37 f37Var = oagVar2.d;
            f37Var.w();
            try {
                if (((m7g) oagVar2.e.b).N(oagVar2, f37Var)) {
                    q.i = oagVar2;
                    oagVar2.h();
                    q.f.c(oagVar2);
                    q.a(true);
                } else {
                    oagVar2 = null;
                }
                pqVar.y = oagVar2;
            } finally {
                f37Var.v();
            }
        }
        if (pqVar.y == null) {
            wrf wrfVar = pqVar.K;
            if (wrfVar != null) {
                wrfVar.b();
            }
            i9 i9Var2 = pqVar.y;
            if (i9Var2 != null) {
                i9Var2.b();
            }
            if (pqVar.H == null) {
                if (pqVar.V) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        hw2 hw2Var = new hw2(context, 0);
                        hw2Var.getTheme().setTo(newTheme);
                        context = hw2Var;
                    }
                    pqVar.H = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    pqVar.I = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    pqVar.I.setContentView(pqVar.H);
                    pqVar.I.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    pqVar.H.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    pqVar.I.setHeight(-2);
                    pqVar.J = new eq(pqVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) pqVar.N.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(pqVar.n()));
                        pqVar.H = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (pqVar.H != null) {
                wrf wrfVar2 = pqVar.K;
                if (wrfVar2 != null) {
                    wrfVar2.b();
                }
                pqVar.H.e();
                Context context2 = pqVar.H.getContext();
                ActionBarContextView actionBarContextView = pqVar.H;
                apa apaVar = new apa();
                apaVar.c = context2;
                apaVar.d = actionBarContextView;
                apaVar.e = xy6Var;
                f37 f37Var2 = new f37(actionBarContextView.getContext());
                f37Var2.l = true;
                apaVar.n = f37Var2;
                f37Var2.e = apaVar;
                if (m7gVar.N(apaVar, f37Var2)) {
                    apaVar.h();
                    pqVar.H.c(apaVar);
                    pqVar.y = apaVar;
                    if (pqVar.M && (viewGroup = pqVar.N) != null) {
                        WeakHashMap weakHashMap = eqf.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = pqVar.H;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                pqVar.H.setVisibility(0);
                                if (pqVar.H.getParent() instanceof View) {
                                    View view = (View) pqVar.H.getParent();
                                    WeakHashMap weakHashMap2 = eqf.a;
                                    upf.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                wrf a = eqf.a(pqVar.H);
                                a.a(1.0f);
                                pqVar.K = a;
                                a.d(new fq(pqVar, b));
                            }
                            if (pqVar.I != null) {
                                pqVar.f.getDecorView().post(pqVar.J);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = pqVar.H;
                    if (z) {
                    }
                    if (pqVar.I != null) {
                    }
                } else {
                    pqVar.y = null;
                }
            }
            pqVar.x();
            pqVar.y = pqVar.y;
        }
        pqVar.x();
        i9 i9Var3 = pqVar.y;
        if (i9Var3 != null) {
            return m7gVar.E(i9Var3);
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

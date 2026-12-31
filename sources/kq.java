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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
            qf6.j("Window callback may not be null");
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
        qag.a(this.a, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.c;
        Window.Callback callback = this.a;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.e.j(keyEvent) || callback.dispatchKeyEvent(keyEvent);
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
        p57 p57Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            pq pqVar = this.e;
            uag r = pqVar.r();
            if (r != null) {
                tag tagVar = r.i;
                if (tagVar == null || (p57Var = tagVar.d) == null) {
                    z = false;
                } else {
                    p57Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = p57Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            oq oqVar = pqVar.Z;
            if (oqVar == null || !pqVar.v(oqVar, keyEvent.getKeyCode(), keyEvent)) {
                if (pqVar.Z == null) {
                    oq q = pqVar.q(0);
                    pqVar.w(q, keyEvent);
                    boolean v = pqVar.v(q, keyEvent.getKeyCode(), keyEvent);
                    q.k = false;
                    if (!v) {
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
        if (i != 0 || (menu instanceof p57)) {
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
        uag r;
        b(i, menu);
        if (i == 108 && (r = this.e.r()) != null) {
            ArrayList arrayList = r.m;
            if (true != r.l) {
                r.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    v8f.e();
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
                oq q = pqVar.q(i);
                if (q.m) {
                    pqVar.i(q, false);
                    return;
                }
                return;
            }
            return;
        }
        uag r = pqVar.r();
        if (r != null) {
            ArrayList arrayList = r.m;
            if (r.l) {
                r.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    v8f.e();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        rag.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        p57 p57Var = menu instanceof p57 ? (p57) menu : null;
        if (i == 0 && p57Var == null) {
            return false;
        }
        if (p57Var != null) {
            p57Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (p57Var != null) {
            p57Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        p57 p57Var = this.e.q(0).h;
        if (p57Var != null) {
            d(list, p57Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return pag.a(this.a, searchEvent);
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
            return pag.b(this.a, callback, i);
        }
        sca scaVar = new sca(context, callback);
        i9 i9Var = pqVar.y;
        if (i9Var != null) {
            i9Var.b();
        }
        e17 e17Var = new e17(pqVar, scaVar, false, (byte) 4);
        uag r = pqVar.r();
        byte b = 1;
        if (r != null) {
            tag tagVar = r.i;
            if (tagVar != null) {
                tagVar.b();
            }
            r.c.setHideOnContentScrollEnabled(false);
            r.f.e();
            tag tagVar2 = new tag(r, r.f.getContext(), e17Var);
            p57 p57Var = tagVar2.d;
            p57Var.w();
            try {
                if (((sca) tagVar2.e.b).y(tagVar2, p57Var)) {
                    r.i = tagVar2;
                    tagVar2.i();
                    r.f.c(tagVar2);
                    r.a(true);
                } else {
                    tagVar2 = null;
                }
                pqVar.y = tagVar2;
            } finally {
                p57Var.v();
            }
        }
        if (pqVar.y == null) {
            yrf yrfVar = pqVar.K;
            if (yrfVar != null) {
                yrfVar.b();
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
                        gx2 gx2Var = new gx2(context, 0);
                        gx2Var.getTheme().setTo(newTheme);
                        context = gx2Var;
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
                yrf yrfVar2 = pqVar.K;
                if (yrfVar2 != null) {
                    yrfVar2.b();
                }
                pqVar.H.e();
                Context context2 = pqVar.H.getContext();
                ActionBarContextView actionBarContextView = pqVar.H;
                wta wtaVar = new wta();
                wtaVar.c = context2;
                wtaVar.d = actionBarContextView;
                wtaVar.e = e17Var;
                p57 p57Var2 = new p57(actionBarContextView.getContext());
                p57Var2.l = true;
                wtaVar.n = p57Var2;
                p57Var2.e = wtaVar;
                if (scaVar.y(wtaVar, p57Var2)) {
                    wtaVar.i();
                    pqVar.H.c(wtaVar);
                    pqVar.y = wtaVar;
                    if (pqVar.M && (viewGroup = pqVar.N) != null) {
                        WeakHashMap weakHashMap = fqf.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = pqVar.H;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                pqVar.H.setVisibility(0);
                                if (pqVar.H.getParent() instanceof View) {
                                    View view = (View) pqVar.H.getParent();
                                    WeakHashMap weakHashMap2 = fqf.a;
                                    vpf.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                yrf a = fqf.a(pqVar.H);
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
            pqVar.y();
            pqVar.y = pqVar.y;
        }
        pqVar.y();
        i9 i9Var3 = pqVar.y;
        if (i9Var3 != null) {
            return scaVar.o(i9Var3);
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

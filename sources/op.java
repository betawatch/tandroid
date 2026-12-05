// default package

import android.R;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class op extends cp implements m67, LayoutInflater.Factory2 {
    public static final xsa r0 = new xsa(0);
    public static final int[] s0 = {R.attr.windowBackground};
    public static final boolean t0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView E;
    public PopupWindow F;
    public dp G;
    public qqc H;
    public final boolean I;
    public boolean J;
    public ViewGroup K;
    public TextView L;
    public View M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public np[] V;
    public np W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public Configuration b0;
    public final int c0;
    public final qp d;
    public int d0;
    public final Context e;
    public int e0;
    public Window f;
    public boolean f0;
    public kp g0;
    public jp h;
    public kp h0;
    public boolean i0;
    public int j0;
    public final dp k0;
    public boolean l0;
    public Rect m0;
    public x9d n;
    public Rect n0;
    public pr o0;
    public OnBackInvokedDispatcher p0;
    public OnBackInvokedCallback q0;
    public CharSequence r;
    public ActionBarOverlayLayout s;
    public qt9 w;
    public p35 x;
    public g9 y;

    public op(qp qpVar, qp qpVar2) {
        Context context = qpVar.getContext();
        Window window = qpVar.getWindow();
        this.H = null;
        this.I = true;
        this.c0 = -100;
        this.k0 = new dp(this, (byte) 0);
        this.e = context;
        this.d = qpVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.c0 == -100) {
            String name = this.d.getClass().getName();
            xsa xsaVar = r0;
            Integer num = (Integer) xsaVar.get(name);
            if (num != null) {
                this.c0 = num.intValue();
                xsaVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        sp.c();
    }

    @Override // m67
    public final boolean B(o67 o67Var, MenuItem menuItem) {
        np npVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            o67 k = o67Var.k();
            np[] npVarArr = this.V;
            int length = npVarArr != null ? npVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    npVar = npVarArr[i];
                    if (npVar != null && npVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    npVar = null;
                    break;
                }
            }
            if (npVar != null) {
                return callback.onMenuItemSelected(npVar.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.g() != false) goto L20;
     */
    @Override // m67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R1(o67 o67Var) {
        ActionMenuView actionMenuView;
        c9 c9Var;
        c9 c9Var2;
        c9 c9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((x4c) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.J) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((x4c) actionBarOverlayLayout2.e).a.a;
                    if (actionMenuView2 != null) {
                        c9 c9Var4 = actionMenuView2.K;
                        if (c9Var4 != null) {
                            if (c9Var4.L == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                actionBarOverlayLayout3.e();
                ActionMenuView actionMenuView3 = ((x4c) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (c9Var2 = actionMenuView3.K) != null && c9Var2.g()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((x4c) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (c9Var3 = actionMenuView4.K) != null) {
                        c9Var3.e();
                    }
                    if (this.a0) {
                        return;
                    }
                    callback.onPanelClosed(rt7.s1, o(0).h);
                    return;
                }
                if (callback == null || this.a0) {
                    return;
                }
                if (this.i0 && (this.j0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    dp dpVar = this.k0;
                    decorView.removeCallbacks(dpVar);
                    dpVar.run();
                }
                np o = o(0);
                o67 o67Var2 = o.h;
                if (o67Var2 == null || o.o || !callback.onPreparePanel(0, o.g, o67Var2)) {
                    return;
                }
                callback.onMenuOpened(rt7.s1, o.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((x4c) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (c9Var = actionMenuView5.K) == null) {
                    return;
                }
                c9Var.l();
                return;
            }
        }
        np o2 = o(0);
        o2.n = true;
        h(o2, false);
        s(o2, null);
    }

    @Override // cp
    public final void a() {
        this.Y = true;
        d(false);
        l();
        this.b0 = new Configuration(this.e.getResources().getConfiguration());
        this.Z = true;
    }

    @Override // cp
    public final boolean c(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.T && i == 108) {
            return false;
        }
        if (this.P && i == 1) {
            this.P = false;
        }
        if (i == 1) {
            v();
            this.T = true;
            return true;
        }
        if (i == 2) {
            v();
            this.N = true;
            return true;
        }
        if (i == 5) {
            v();
            this.O = true;
            return true;
        }
        if (i == 10) {
            v();
            this.R = true;
            return true;
        }
        if (i == 108) {
            v();
            this.P = true;
            return true;
        }
        if (i != 109) {
            return this.f.requestFeature(i);
        }
        v();
        this.Q = true;
        return true;
    }

    public final boolean d(boolean z) {
        Object obj;
        boolean z2 = false;
        if (this.a0) {
            return false;
        }
        int i = this.c0;
        if (i == -100) {
            i = cp.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            xob.c("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        kp kpVar = this.h0;
                        if (kpVar == null) {
                            kpVar = new kp(this, context);
                            this.h0 = kpVar;
                        }
                        i2 = kpVar.e();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    i2 = n(context).e();
                }
            }
            i2 = i;
        }
        int i3 = i2 != 1 ? i2 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration = new Configuration();
        configuration.fontScale = 0.0f;
        configuration.uiMode = i3 | (configuration.uiMode & (-49));
        this.f0 = true;
        Configuration configuration2 = this.b0;
        if (configuration2 == null) {
            configuration2 = context.getResources().getConfiguration();
        }
        int i4 = configuration2.uiMode & 48;
        int i5 = configuration.uiMode & 48;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            gp.b(configuration2);
        } else {
            cg6.b(fp.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!a6f.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            a6f.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        a6f.h = true;
                    }
                    Field field = a6f.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!a6f.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    a6f.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                a6f.b = true;
                            }
                            Field field2 = a6f.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                a6f.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!a6f.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            a6f.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        a6f.b = true;
                    }
                    Field field3 = a6f.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        a6f.a(obj2);
                    }
                }
            }
            int i7 = this.d0;
            if (i7 != 0) {
                context.setTheme(i7);
                context.getTheme().applyStyle(this.d0, true);
            }
            z2 = true;
        }
        if (i == 0) {
            n(context).l();
        } else {
            kp kpVar2 = this.g0;
            if (kpVar2 != null) {
                kpVar2.c();
            }
        }
        kp kpVar3 = this.h0;
        if (i == 3) {
            if (kpVar3 == null) {
                kpVar3 = new kp(this, context);
                this.h0 = kpVar3;
            }
            kpVar3.l();
        } else if (kpVar3 != null) {
            kpVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            xob.c("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof jp) {
            xob.c("AppCompat has already installed itself into the Window");
            return;
        }
        jp jpVar = new jp(this, callback);
        this.h = jpVar;
        window.setCallback(jpVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, s0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            sp a = sp.a();
            synchronized (a) {
                drawable = a.a.f(resourceId, context, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.f = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.p0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.q0) != null) {
            ip.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.q0 = null;
        }
        this.p0 = null;
        w();
    }

    public final void f(int i, np npVar, o67 o67Var) {
        if (o67Var == null) {
            if (npVar == null && i >= 0) {
                np[] npVarArr = this.V;
                if (i < npVarArr.length) {
                    npVar = npVarArr[i];
                }
            }
            if (npVar != null) {
                o67Var = npVar.h;
            }
        }
        if ((npVar == null || npVar.m) && !this.a0) {
            jp jpVar = this.h;
            Window.Callback callback = this.f.getCallback();
            jpVar.getClass();
            try {
                jpVar.d = true;
                callback.onPanelClosed(i, o67Var);
            } finally {
                jpVar.d = false;
            }
        }
    }

    public final void g(o67 o67Var) {
        c9 c9Var;
        if (this.U) {
            return;
        }
        this.U = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((x4c) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (c9Var = actionMenuView.K) != null) {
            c9Var.e();
            z8 z8Var = c9Var.K;
            if (z8Var != null && z8Var.b()) {
                z8Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            callback.onPanelClosed(rt7.s1, o67Var);
        }
        this.U = false;
    }

    public final void h(np npVar, boolean z) {
        mp mpVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        c9 c9Var;
        if (z && npVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((x4c) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (c9Var = actionMenuView.K) != null && c9Var.g()) {
                g(npVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && npVar.m && (mpVar = npVar.e) != null) {
            windowManager.removeView(mpVar);
            if (z) {
                f(npVar.a, npVar, null);
            }
        }
        npVar.k = false;
        npVar.l = false;
        npVar.m = false;
        npVar.f = null;
        npVar.n = true;
        if (this.W == npVar) {
            this.W = null;
        }
        if (npVar.a == 0) {
            w();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4.dispatchKeyEvent(r7) != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cf, code lost:
    
        if (r6.e() != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00f3, code lost:
    
        if (r6.l() != false) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(KeyEvent keyEvent) {
        View decorView;
        boolean z;
        boolean z2;
        ActionMenuView actionMenuView;
        c9 c9Var;
        qp qpVar = this.d;
        if ((!(qpVar instanceof v16) && !xq8.A(qpVar)) || (decorView = this.f.getDecorView()) == null || !zoc.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                jp jpVar = this.h;
                Window.Callback callback = this.f.getCallback();
                jpVar.getClass();
                try {
                    jpVar.c = true;
                } finally {
                    jpVar.c = false;
                }
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode == 4) {
                    this.X = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        np o = o(0);
                        if (!o.m) {
                            u(o, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.y == null) {
                        np o2 = o(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((x4c) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.J && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((x4c) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (c9Var = actionMenuView2.K) == null || !c9Var.g()) {
                                    if (!this.a0 && u(o2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((x4c) actionBarOverlayLayout3.e).a.a;
                                        if (actionMenuView3 != null) {
                                            c9 c9Var2 = actionMenuView3.K;
                                            if (c9Var2 != null) {
                                            }
                                        }
                                    }
                                    z = false;
                                } else {
                                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                                    actionBarOverlayLayout4.e();
                                    ActionMenuView actionMenuView4 = ((x4c) actionBarOverlayLayout4.e).a.a;
                                    if (actionMenuView4 != null) {
                                        c9 c9Var3 = actionMenuView4.K;
                                        if (c9Var3 != null) {
                                        }
                                    }
                                    z = false;
                                }
                                if (z) {
                                    AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        boolean z3 = o2.m;
                        if (z3 || o2.l) {
                            h(o2, true);
                            z = z3;
                            if (z) {
                            }
                        } else {
                            if (o2.k) {
                                if (o2.o) {
                                    o2.k = false;
                                    z2 = u(o2, keyEvent);
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    s(o2, keyEvent);
                                    z = true;
                                    if (z) {
                                    }
                                }
                            }
                            z = false;
                            if (z) {
                            }
                        }
                    }
                }
                return false;
            }
            if (!r()) {
                return false;
            }
        }
        return true;
    }

    public final void j(int i) {
        np o = o(i);
        if (o.h != null) {
            Bundle bundle = new Bundle();
            o.h.t(bundle);
            if (bundle.size() > 0) {
                o.p = bundle;
            }
            o.h.w();
            o.h.clear();
        }
        o.o = true;
        o.n = true;
        if ((i == 108 || i == 0) && this.s != null) {
            np o2 = o(0);
            o2.k = false;
            u(o2, null);
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        if (this.J) {
            return;
        }
        Context context = this.e;
        int[] iArr = p89.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(rt7.B1)) {
            obtainStyledAttributes.recycle();
            xob.c("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(rt7.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(rt7.B1, false)) {
            c(rt7.s1);
        }
        if (obtainStyledAttributes.getBoolean(rt7.C1, false)) {
            c(rt7.t1);
        }
        if (obtainStyledAttributes.getBoolean(rt7.D1, false)) {
            c(10);
        }
        this.S = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        l();
        this.f.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        byte b = 5;
        if (this.T) {
            viewGroup = this.R ? (ViewGroup) from.inflate(org.telegram.messenger.beta.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(org.telegram.messenger.beta.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.S) {
            viewGroup = (ViewGroup) from.inflate(org.telegram.messenger.beta.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.Q = false;
            this.P = false;
        } else if (this.P) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(org.telegram.messenger.beta.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new vy2(context, typedValue.resourceId) : context).inflate(org.telegram.messenger.beta.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.Q) {
                this.s.d(rt7.t1);
            }
            if (this.N) {
                this.s.d(2);
            }
            if (this.O) {
                this.s.d(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.P + ", windowActionBarOverlay: " + this.Q + ", android:windowIsFloating: " + this.S + ", windowActionModeOverlay: " + this.R + ", windowNoTitle: " + this.T + " }");
        }
        ng9 ng9Var = new ng9(this, b);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(viewGroup, ng9Var);
        if (this.s == null) {
            this.L = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = wqc.a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new ghd(this));
        this.K = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                x9d x9dVar = this.n;
                if (x9dVar != null) {
                    x4c x4cVar = (x4c) x9dVar.e;
                    if (!x4cVar.g) {
                        Toolbar toolbar = x4cVar.a;
                        x4cVar.h = charSequence;
                        if ((x4cVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (x4cVar.g) {
                                zoc.m(toolbar.getRootView(), charSequence);
                            }
                        }
                    }
                } else {
                    TextView textView = this.L;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.K.findViewById(R.id.content);
        View decorView = this.f.getDecorView();
        contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = zoc.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(rt7.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(rt7.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(rt7.G1)) {
            obtainStyledAttributes2.getValue(rt7.G1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(rt7.E1)) {
            obtainStyledAttributes2.getValue(rt7.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(rt7.F1)) {
            obtainStyledAttributes2.getValue(rt7.F1, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.J = true;
        np o = o(0);
        if (this.a0 || o.h != null) {
            return;
        }
        q(rt7.s1);
    }

    public final void l() {
        if (this.f != null) {
            return;
        }
        xob.c("We have not been given a Window");
    }

    public final Context m() {
        Context context;
        x9d p = p();
        if (p != null) {
            if (p.b == null) {
                TypedValue typedValue = new TypedValue();
                p.a.getTheme().resolveAttribute(org.telegram.messenger.beta.R.attr.actionBarWidgetTheme, typedValue, true);
                int i = typedValue.resourceId;
                if (i != 0) {
                    p.b = new ContextThemeWrapper(p.a, i);
                } else {
                    p.b = p.a;
                }
            }
            context = p.b;
        } else {
            context = null;
        }
        return context == null ? this.e : context;
    }

    public final lp n(Context context) {
        kp kpVar = this.g0;
        if (kpVar == null) {
            du9 du9Var = du9.e;
            if (du9Var == null) {
                Context applicationContext = context.getApplicationContext();
                du9Var = new du9(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                du9.e = du9Var;
            }
            kpVar = new kp(this, du9Var);
            this.g0 = kpVar;
        }
        return kpVar;
    }

    public final np o(int i) {
        np[] npVarArr = this.V;
        if (npVarArr == null || npVarArr.length <= i) {
            np[] npVarArr2 = new np[i + 1];
            if (npVarArr != null) {
                System.arraycopy(npVarArr, 0, npVarArr2, 0, npVarArr.length);
            }
            this.V = npVarArr2;
            npVarArr = npVarArr2;
        }
        np npVar = npVarArr[i];
        if (npVar != null) {
            return npVar;
        }
        np npVar2 = new np();
        npVar2.a = i;
        npVar2.n = false;
        npVarArr[i] = npVar2;
        return npVar2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00fd, code lost:
    
        if (r10.equals("ImageButton") == false) goto L66;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View cqVar;
        pr prVar = this.o0;
        View view2 = null;
        if (prVar == null) {
            int[] iArr = p89.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(rt7.A1);
            if (string == null) {
                prVar = new pr();
                this.o0 = prVar;
            } else {
                try {
                    pr prVar2 = (pr) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.o0 = prVar2;
                    prVar = prVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    prVar = new pr();
                    this.o0 = prVar;
                }
            }
        }
        int i = ilc.a;
        prVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p89.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context vy2Var = (resourceId == 0 || ((context instanceof vy2) && ((vy2) context).a == resourceId)) ? context : new vy2(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -937446323:
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                cqVar = new cq(vy2Var, attributeSet);
                break;
            case 1:
                cqVar = new ap(vy2Var, attributeSet);
                break;
            case 2:
                cqVar = new zp(vy2Var, attributeSet);
                break;
            case 3:
                cqVar = new fr(vy2Var, attributeSet);
                break;
            case 4:
                cqVar = new wp(vy2Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                cqVar = new eq(vy2Var, attributeSet);
                break;
            case 6:
                cqVar = new sq(vy2Var, attributeSet);
                break;
            case 7:
                cqVar = new bq(vy2Var, attributeSet);
                break;
            case '\b':
                cqVar = new nr(vy2Var, attributeSet);
                break;
            case '\t':
                cqVar = new yp(vy2Var, attributeSet, 0);
                break;
            case '\n':
                cqVar = new xo(vy2Var, attributeSet);
                break;
            case 11:
                cqVar = new zo(vy2Var, attributeSet);
                break;
            case '\f':
                cqVar = new up(vy2Var, attributeSet);
                break;
            case '\r':
                cqVar = new yo(vy2Var, attributeSet);
                break;
            default:
                cqVar = null;
                break;
        }
        if (cqVar == null && context != vy2Var) {
            Object[] objArr = prVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = vy2Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = pr.g;
                        if (i2 < 3) {
                            View a = prVar.a(vy2Var, str, strArr[i2]);
                            if (a != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = a;
                            } else {
                                i2++;
                            }
                        }
                    }
                } else {
                    View a2 = prVar.a(vy2Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            cqVar = view2;
        }
        if (cqVar != null) {
            Context context3 = cqVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = zoc.a;
                if (cqVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, pr.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        cqVar.setOnClickListener(new or(cqVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = vy2Var.obtainStyledAttributes(attributeSet, pr.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = zoc.a;
                    new noc(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(cqVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = vy2Var.obtainStyledAttributes(attributeSet, pr.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    zoc.m(cqVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = vy2Var.obtainStyledAttributes(attributeSet, pr.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = zoc.a;
                    new noc(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(cqVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return cqVar;
    }

    public final x9d p() {
        x9d x9dVar;
        k();
        if (this.P && (x9dVar = this.n) == null) {
            qp qpVar = this.d;
            if (xq8.A(qpVar)) {
                x9dVar = new x9d(qpVar);
                this.n = x9dVar;
            }
            if (x9dVar != null) {
                x9dVar.c(this.l0);
            }
        }
        return this.n;
    }

    public final void q(int i) {
        this.j0 |= 1 << i;
        if (this.i0) {
            return;
        }
        View decorView = this.f.getDecorView();
        WeakHashMap weakHashMap = zoc.a;
        decorView.postOnAnimation(this.k0);
        this.i0 = true;
    }

    public final boolean r() {
        yb3 yb3Var;
        s4c s4cVar;
        boolean z = this.X;
        this.X = false;
        np o = o(0);
        if (!o.m) {
            g9 g9Var = this.y;
            if (g9Var != null) {
                g9Var.b();
                return true;
            }
            x9d p = p();
            if (p == null || (yb3Var = p.e) == null || (s4cVar = ((x4c) yb3Var).a.f0) == null || s4cVar.b == null) {
                return false;
            }
            s4c s4cVar2 = ((x4c) yb3Var).a.f0;
            s67 s67Var = s4cVar2 == null ? null : s4cVar2.b;
            if (s67Var != null) {
                s67Var.collapseActionView();
            }
        } else if (!z) {
            h(o, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x014d, code lost:
    
        if (r5.getCount() > 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0132, code lost:
    
        if (r15 != null) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(np npVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = npVar.m;
        int i2 = npVar.a;
        if (z || this.a0) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, npVar.h)) {
            h(npVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !u(npVar, keyEvent)) {
            return;
        }
        mp mpVar = npVar.e;
        if (mpVar != null) {
            boolean z2 = npVar.n;
            if (!z2) {
                View view = npVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    npVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = npVar.c;
                    layoutParams2.windowAnimations = npVar.d;
                    windowManager.addView(npVar.e, layoutParams2);
                    npVar.m = true;
                    if (i2 == 0) {
                        w();
                        return;
                    }
                    return;
                }
                i = -2;
                npVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = npVar.c;
                layoutParams22.windowAnimations = npVar.d;
                windowManager.addView(npVar.e, layoutParams22);
                npVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && mpVar.getChildCount() > 0) {
                npVar.e.removeAllViews();
            }
        } else {
            Context m = m();
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = m.getResources().newTheme();
            newTheme.setTo(m.getTheme());
            newTheme.resolveAttribute(org.telegram.messenger.beta.R.attr.actionBarPopupTheme, typedValue, true);
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                newTheme.applyStyle(i3, true);
            }
            newTheme.resolveAttribute(org.telegram.messenger.beta.R.attr.panelMenuListTheme, typedValue, true);
            int i4 = typedValue.resourceId;
            if (i4 != 0) {
                newTheme.applyStyle(i4, true);
            } else {
                newTheme.applyStyle(org.telegram.messenger.beta.R.style.Theme_AppCompat_CompactMenu, true);
            }
            vy2 vy2Var = new vy2(m, 0);
            vy2Var.getTheme().setTo(newTheme);
            npVar.j = vy2Var;
            TypedArray obtainStyledAttributes = vy2Var.obtainStyledAttributes(p89.j);
            npVar.b = obtainStyledAttributes.getResourceId(86, 0);
            npVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            npVar.e = new mp(this, npVar.j);
            npVar.c = (byte) 81;
        }
        View view2 = npVar.g;
        if (view2 == null) {
            if (npVar.h != null) {
                p35 p35Var = this.x;
                if (p35Var == null) {
                    p35Var = new p35(this);
                    this.x = p35Var;
                }
                if (npVar.i == null) {
                    vb6 vb6Var = new vb6(npVar.j);
                    npVar.i = vb6Var;
                    vb6Var.e = p35Var;
                    o67 o67Var = npVar.h;
                    o67Var.b(vb6Var, o67Var.a);
                }
                vb6 vb6Var2 = npVar.i;
                mp mpVar2 = npVar.e;
                if (vb6Var2.d == null) {
                    vb6Var2.d = (ExpandedMenuView) vb6Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) mpVar2, false);
                    ub6 ub6Var = vb6Var2.f;
                    if (ub6Var == null) {
                        ub6Var = new ub6(vb6Var2);
                        vb6Var2.f = ub6Var;
                    }
                    vb6Var2.d.setAdapter((ListAdapter) ub6Var);
                    vb6Var2.d.setOnItemClickListener(vb6Var2);
                }
                ExpandedMenuView expandedMenuView = vb6Var2.d;
                npVar.f = expandedMenuView;
            }
            npVar.n = true;
        }
        npVar.f = view2;
        if (npVar.f != null) {
            if (npVar.g == null) {
                vb6 vb6Var3 = npVar.i;
                ub6 ub6Var2 = vb6Var3.f;
                if (ub6Var2 == null) {
                    ub6Var2 = new ub6(vb6Var3);
                    vb6Var3.f = ub6Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = npVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            npVar.e.setBackgroundResource(npVar.b);
            ViewParent parent = npVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(npVar.f);
            }
            npVar.e.addView(npVar.f, layoutParams3);
            if (!npVar.f.hasFocus()) {
                npVar.f.requestFocus();
            }
            i = -2;
            npVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = npVar.c;
            layoutParams222.windowAnimations = npVar.d;
            windowManager.addView(npVar.e, layoutParams222);
            npVar.m = true;
            if (i2 == 0) {
            }
        }
        npVar.n = true;
    }

    public final boolean t(np npVar, int i, KeyEvent keyEvent) {
        o67 o67Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((npVar.k || u(npVar, keyEvent)) && (o67Var = npVar.h) != null) {
            return o67Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0047, code lost:
    
        if (r13.o != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c7, code lost:
    
        if (r6 != null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(np npVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.a0) {
            boolean z = npVar.k;
            int i = npVar.a;
            if (z) {
                return true;
            }
            np npVar2 = this.W;
            if (npVar2 != null && npVar2 != npVar) {
                h(npVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                npVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((x4c) actionBarOverlayLayout4.e).l = true;
            }
            if (npVar.g == null) {
                o67 o67Var = npVar.h;
                if (o67Var == null) {
                    Context context = this.e;
                    if ((i == 0 || i == 108) && this.s != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(org.telegram.messenger.beta.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(org.telegram.messenger.beta.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(org.telegram.messenger.beta.R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            vy2 vy2Var = new vy2(context, 0);
                            vy2Var.getTheme().setTo(theme);
                            context = vy2Var;
                        }
                    }
                    o67 o67Var2 = new o67(context);
                    o67Var2.e = this;
                    o67 o67Var3 = npVar.h;
                    if (o67Var2 != o67Var3) {
                        if (o67Var3 != null) {
                            o67Var3.r(npVar.i);
                        }
                        npVar.h = o67Var2;
                        vb6 vb6Var = npVar.i;
                        if (vb6Var != null) {
                            o67Var2.b(vb6Var, o67Var2.a);
                        }
                    }
                    o67Var = npVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    qt9 qt9Var = this.w;
                    if (qt9Var == null) {
                        qt9Var = new qt9((Object) this, (byte) 5);
                        this.w = qt9Var;
                    }
                    actionBarOverlayLayout2.f(o67Var, qt9Var);
                }
                npVar.h.w();
                if (callback.onCreatePanelMenu(i, npVar.h)) {
                    npVar.o = false;
                    npVar.h.w();
                    Bundle bundle = npVar.p;
                    if (bundle != null) {
                        npVar.h.s(bundle);
                        npVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, npVar.g, npVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                            actionBarOverlayLayout3.f(null, this.w);
                        }
                        npVar.h.v();
                        return false;
                    }
                    npVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    npVar.h.v();
                } else {
                    o67 o67Var4 = npVar.h;
                    if (o67Var4 != null) {
                        if (o67Var4 != null) {
                            o67Var4.r(npVar.i);
                        }
                        npVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.s) != null) {
                        actionBarOverlayLayout.f(null, this.w);
                    }
                }
            }
            npVar.k = true;
            npVar.l = false;
            this.W = npVar;
            return true;
        }
        return false;
    }

    public final void v() {
        if (this.J) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void w() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.p0 != null && (o(0).m || this.y != null)) {
                z = true;
            }
            OnBackInvokedCallback onBackInvokedCallback = this.q0;
            if (z) {
                if (onBackInvokedCallback == null) {
                    this.q0 = ip.b(this.p0, this);
                }
            } else if (onBackInvokedCallback != null) {
                ip.c(this.p0, onBackInvokedCallback);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

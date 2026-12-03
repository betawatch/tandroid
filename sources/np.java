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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class np extends bp implements a67, LayoutInflater.Factory2 {
    public static final kra r0 = new kra(0);
    public static final int[] s0 = {R.attr.windowBackground};
    public static final boolean t0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView E;
    public PopupWindow F;
    public cp G;
    public apc H;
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
    public mp[] V;
    public mp W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public Configuration b0;
    public final int c0;
    public final pp d;
    public int d0;
    public final Context e;
    public int e0;
    public Window f;
    public boolean f0;
    public jp g0;
    public ip h;
    public jp h0;
    public boolean i0;
    public int j0;
    public final cp k0;
    public boolean l0;
    public Rect m0;
    public h8d n;
    public Rect n0;
    public or o0;
    public OnBackInvokedDispatcher p0;
    public OnBackInvokedCallback q0;
    public CharSequence r;
    public ActionBarOverlayLayout s;
    public ks9 w;
    public uu2 x;
    public f9 y;

    public np(pp ppVar, pp ppVar2) {
        Context context = ppVar.getContext();
        Window window = ppVar.getWindow();
        this.H = null;
        this.I = true;
        this.c0 = -100;
        this.k0 = new cp(this, (byte) 0);
        this.e = context;
        this.d = ppVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.c0 == -100) {
            String name = this.d.getClass().getName();
            kra kraVar = r0;
            Integer num = (Integer) kraVar.get(name);
            if (num != null) {
                this.c0 = num.intValue();
                kraVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        rp.c();
    }

    @Override // a67
    public final boolean B(c67 c67Var, MenuItem menuItem) {
        mp mpVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            c67 k = c67Var.k();
            mp[] mpVarArr = this.V;
            int length = mpVarArr != null ? mpVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    mpVar = mpVarArr[i];
                    if (mpVar != null && mpVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    mpVar = null;
                    break;
                }
            }
            if (mpVar != null) {
                return callback.onMenuItemSelected(mpVar.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.h() != false) goto L20;
     */
    @Override // a67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q1(c67 c67Var) {
        ActionMenuView actionMenuView;
        b9 b9Var;
        b9 b9Var2;
        b9 b9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((i3c) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.J) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((i3c) actionBarOverlayLayout2.e).a.a;
                    if (actionMenuView2 != null) {
                        b9 b9Var4 = actionMenuView2.K;
                        if (b9Var4 != null) {
                            if (b9Var4.L == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                actionBarOverlayLayout3.e();
                ActionMenuView actionMenuView3 = ((i3c) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (b9Var2 = actionMenuView3.K) != null && b9Var2.h()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((i3c) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (b9Var3 = actionMenuView4.K) != null) {
                        b9Var3.e();
                    }
                    if (this.a0) {
                        return;
                    }
                    callback.onPanelClosed(ds7.s1, o(0).h);
                    return;
                }
                if (callback == null || this.a0) {
                    return;
                }
                if (this.i0 && (this.j0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    cp cpVar = this.k0;
                    decorView.removeCallbacks(cpVar);
                    cpVar.run();
                }
                mp o = o(0);
                c67 c67Var2 = o.h;
                if (c67Var2 == null || o.o || !callback.onPreparePanel(0, o.g, c67Var2)) {
                    return;
                }
                callback.onMenuOpened(ds7.s1, o.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((i3c) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (b9Var = actionMenuView5.K) == null) {
                    return;
                }
                b9Var.l();
                return;
            }
        }
        mp o2 = o(0);
        o2.n = true;
        h(o2, false);
        s(o2, null);
    }

    @Override // bp
    public final void a() {
        this.Y = true;
        d(false);
        l();
        this.b0 = new Configuration(this.e.getResources().getConfiguration());
        this.Z = true;
    }

    @Override // bp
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
            i = bp.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            jnb.g("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        jp jpVar = this.h0;
                        if (jpVar == null) {
                            jpVar = new jp(this, context);
                            this.h0 = jpVar;
                        }
                        i2 = jpVar.e();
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
            fp.b(configuration2);
        } else {
            qf6.b(ep.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!d4f.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            d4f.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        d4f.h = true;
                    }
                    Field field = d4f.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!d4f.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    d4f.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                d4f.b = true;
                            }
                            Field field2 = d4f.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                d4f.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!d4f.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            d4f.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        d4f.b = true;
                    }
                    Field field3 = d4f.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        d4f.a(obj2);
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
            jp jpVar2 = this.g0;
            if (jpVar2 != null) {
                jpVar2.c();
            }
        }
        jp jpVar3 = this.h0;
        if (i == 3) {
            if (jpVar3 == null) {
                jpVar3 = new jp(this, context);
                this.h0 = jpVar3;
            }
            jpVar3.l();
        } else if (jpVar3 != null) {
            jpVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            jnb.g("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof ip) {
            jnb.g("AppCompat has already installed itself into the Window");
            return;
        }
        ip ipVar = new ip(this, callback);
        this.h = ipVar;
        window.setCallback(ipVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, s0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            rp a = rp.a();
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
            hp.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.q0 = null;
        }
        this.p0 = null;
        w();
    }

    public final void f(int i, mp mpVar, c67 c67Var) {
        if (c67Var == null) {
            if (mpVar == null && i >= 0) {
                mp[] mpVarArr = this.V;
                if (i < mpVarArr.length) {
                    mpVar = mpVarArr[i];
                }
            }
            if (mpVar != null) {
                c67Var = mpVar.h;
            }
        }
        if ((mpVar == null || mpVar.m) && !this.a0) {
            ip ipVar = this.h;
            Window.Callback callback = this.f.getCallback();
            ipVar.getClass();
            try {
                ipVar.d = true;
                callback.onPanelClosed(i, c67Var);
            } finally {
                ipVar.d = false;
            }
        }
    }

    public final void g(c67 c67Var) {
        b9 b9Var;
        if (this.U) {
            return;
        }
        this.U = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((i3c) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (b9Var = actionMenuView.K) != null) {
            b9Var.e();
            y8 y8Var = b9Var.K;
            if (y8Var != null && y8Var.b()) {
                y8Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            callback.onPanelClosed(ds7.s1, c67Var);
        }
        this.U = false;
    }

    public final void h(mp mpVar, boolean z) {
        lp lpVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        b9 b9Var;
        if (z && mpVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((i3c) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (b9Var = actionMenuView.K) != null && b9Var.h()) {
                g(mpVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && mpVar.m && (lpVar = mpVar.e) != null) {
            windowManager.removeView(lpVar);
            if (z) {
                f(mpVar.a, mpVar, null);
            }
        }
        mpVar.k = false;
        mpVar.l = false;
        mpVar.m = false;
        mpVar.f = null;
        mpVar.n = true;
        if (this.W == mpVar) {
            this.W = null;
        }
        if (mpVar.a == 0) {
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
        b9 b9Var;
        pp ppVar = this.d;
        if ((!(ppVar instanceof k16) && !np8.A(ppVar)) || (decorView = this.f.getDecorView()) == null || !jnc.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                ip ipVar = this.h;
                Window.Callback callback = this.f.getCallback();
                ipVar.getClass();
                try {
                    ipVar.c = true;
                } finally {
                    ipVar.c = false;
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
                        mp o = o(0);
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
                        mp o2 = o(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((i3c) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.J && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((i3c) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (b9Var = actionMenuView2.K) == null || !b9Var.h()) {
                                    if (!this.a0 && u(o2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((i3c) actionBarOverlayLayout3.e).a.a;
                                        if (actionMenuView3 != null) {
                                            b9 b9Var2 = actionMenuView3.K;
                                            if (b9Var2 != null) {
                                            }
                                        }
                                    }
                                    z = false;
                                } else {
                                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                                    actionBarOverlayLayout4.e();
                                    ActionMenuView actionMenuView4 = ((i3c) actionBarOverlayLayout4.e).a.a;
                                    if (actionMenuView4 != null) {
                                        b9 b9Var3 = actionMenuView4.K;
                                        if (b9Var3 != null) {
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
        mp o = o(i);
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
            mp o2 = o(0);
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
        int[] iArr = f79.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(ds7.B1)) {
            obtainStyledAttributes.recycle();
            jnb.g("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(ds7.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(ds7.B1, false)) {
            c(ds7.s1);
        }
        if (obtainStyledAttributes.getBoolean(ds7.C1, false)) {
            c(ds7.t1);
        }
        if (obtainStyledAttributes.getBoolean(ds7.D1, false)) {
            c(10);
        }
        this.S = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        l();
        this.f.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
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
                this.s.d(ds7.t1);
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
        hf9 hf9Var = new hf9(this, (byte) 4);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(viewGroup, hf9Var);
        if (this.s == null) {
            this.L = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = gpc.a;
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
        contentFrameLayout.setAttachListener(new rfd(this));
        this.K = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                h8d h8dVar = this.n;
                if (h8dVar != null) {
                    i3c i3cVar = (i3c) h8dVar.e;
                    if (!i3cVar.g) {
                        Toolbar toolbar = i3cVar.a;
                        i3cVar.h = charSequence;
                        if ((i3cVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (i3cVar.g) {
                                jnc.m(toolbar.getRootView(), charSequence);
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
        WeakHashMap weakHashMap2 = jnc.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(ds7.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(ds7.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(ds7.F1)) {
            obtainStyledAttributes2.getValue(ds7.F1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(ds7.G1)) {
            obtainStyledAttributes2.getValue(ds7.G1, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(ds7.E1)) {
            obtainStyledAttributes2.getValue(ds7.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.J = true;
        mp o = o(0);
        if (this.a0 || o.h != null) {
            return;
        }
        q(ds7.s1);
    }

    public final void l() {
        if (this.f != null) {
            return;
        }
        jnb.g("We have not been given a Window");
    }

    public final Context m() {
        Context context;
        h8d p = p();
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

    public final kp n(Context context) {
        jp jpVar = this.g0;
        if (jpVar == null) {
            xs9 xs9Var = xs9.e;
            if (xs9Var == null) {
                Context applicationContext = context.getApplicationContext();
                xs9Var = new xs9(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                xs9.e = xs9Var;
            }
            jpVar = new jp(this, xs9Var);
            this.g0 = jpVar;
        }
        return jpVar;
    }

    public final mp o(int i) {
        mp[] mpVarArr = this.V;
        if (mpVarArr == null || mpVarArr.length <= i) {
            mp[] mpVarArr2 = new mp[i + 1];
            if (mpVarArr != null) {
                System.arraycopy(mpVarArr, 0, mpVarArr2, 0, mpVarArr.length);
            }
            this.V = mpVarArr2;
            mpVarArr = mpVarArr2;
        }
        mp mpVar = mpVarArr[i];
        if (mpVar != null) {
            return mpVar;
        }
        mp mpVar2 = new mp();
        mpVar2.a = i;
        mpVar2.n = false;
        mpVarArr[i] = mpVar2;
        return mpVar2;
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
        View bqVar;
        or orVar = this.o0;
        View view2 = null;
        if (orVar == null) {
            int[] iArr = f79.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(ds7.A1);
            if (string == null) {
                orVar = new or();
                this.o0 = orVar;
            } else {
                try {
                    or orVar2 = (or) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.o0 = orVar2;
                    orVar = orVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    orVar = new or();
                    this.o0 = orVar;
                }
            }
        }
        int i = sjc.a;
        orVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f79.y, 0, 0);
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
                bqVar = new bq(vy2Var, attributeSet);
                break;
            case 1:
                bqVar = new zo(vy2Var, attributeSet);
                break;
            case 2:
                bqVar = new yp(vy2Var, attributeSet);
                break;
            case 3:
                bqVar = new er(vy2Var, attributeSet);
                break;
            case 4:
                bqVar = new vp(vy2Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                bqVar = new dq(vy2Var, attributeSet);
                break;
            case 6:
                bqVar = new rq(vy2Var, attributeSet);
                break;
            case 7:
                bqVar = new aq(vy2Var, attributeSet);
                break;
            case '\b':
                bqVar = new mr(vy2Var, attributeSet);
                break;
            case '\t':
                bqVar = new xp(vy2Var, attributeSet, 0);
                break;
            case '\n':
                bqVar = new wo(vy2Var, attributeSet);
                break;
            case 11:
                bqVar = new yo(vy2Var, attributeSet);
                break;
            case '\f':
                bqVar = new tp(vy2Var, attributeSet);
                break;
            case '\r':
                bqVar = new xo(vy2Var, attributeSet);
                break;
            default:
                bqVar = null;
                break;
        }
        if (bqVar == null && context != vy2Var) {
            Object[] objArr = orVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = vy2Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = or.g;
                        if (i2 < 3) {
                            View a = orVar.a(vy2Var, str, strArr[i2]);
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
                    View a2 = orVar.a(vy2Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            bqVar = view2;
        }
        if (bqVar != null) {
            Context context3 = bqVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = jnc.a;
                if (bqVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, or.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        bqVar.setOnClickListener(new nr(bqVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = vy2Var.obtainStyledAttributes(attributeSet, or.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = jnc.a;
                    new xmc(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(bqVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = vy2Var.obtainStyledAttributes(attributeSet, or.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    jnc.m(bqVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = vy2Var.obtainStyledAttributes(attributeSet, or.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = jnc.a;
                    new xmc(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(bqVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return bqVar;
    }

    public final h8d p() {
        h8d h8dVar;
        k();
        if (this.P && (h8dVar = this.n) == null) {
            pp ppVar = this.d;
            if (np8.A(ppVar)) {
                h8dVar = new h8d(ppVar);
                this.n = h8dVar;
            }
            if (h8dVar != null) {
                h8dVar.c(this.l0);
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
        WeakHashMap weakHashMap = jnc.a;
        decorView.postOnAnimation(this.k0);
        this.i0 = true;
    }

    public final boolean r() {
        yb3 yb3Var;
        d3c d3cVar;
        boolean z = this.X;
        this.X = false;
        mp o = o(0);
        if (!o.m) {
            f9 f9Var = this.y;
            if (f9Var != null) {
                f9Var.b();
                return true;
            }
            h8d p = p();
            if (p == null || (yb3Var = p.e) == null || (d3cVar = ((i3c) yb3Var).a.f0) == null || d3cVar.b == null) {
                return false;
            }
            d3c d3cVar2 = ((i3c) yb3Var).a.f0;
            g67 g67Var = d3cVar2 == null ? null : d3cVar2.b;
            if (g67Var != null) {
                g67Var.collapseActionView();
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
    public final void s(mp mpVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = mpVar.m;
        int i2 = mpVar.a;
        if (z || this.a0) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, mpVar.h)) {
            h(mpVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !u(mpVar, keyEvent)) {
            return;
        }
        lp lpVar = mpVar.e;
        if (lpVar != null) {
            boolean z2 = mpVar.n;
            if (!z2) {
                View view = mpVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    mpVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = mpVar.c;
                    layoutParams2.windowAnimations = mpVar.d;
                    windowManager.addView(mpVar.e, layoutParams2);
                    mpVar.m = true;
                    if (i2 == 0) {
                        w();
                        return;
                    }
                    return;
                }
                i = -2;
                mpVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = mpVar.c;
                layoutParams22.windowAnimations = mpVar.d;
                windowManager.addView(mpVar.e, layoutParams22);
                mpVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && lpVar.getChildCount() > 0) {
                mpVar.e.removeAllViews();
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
            mpVar.j = vy2Var;
            TypedArray obtainStyledAttributes = vy2Var.obtainStyledAttributes(f79.j);
            mpVar.b = obtainStyledAttributes.getResourceId(86, 0);
            mpVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            mpVar.e = new lp(this, mpVar.j);
            mpVar.c = (byte) 81;
        }
        View view2 = mpVar.g;
        if (view2 == null) {
            if (mpVar.h != null) {
                uu2 uu2Var = this.x;
                if (uu2Var == null) {
                    uu2Var = new uu2(this);
                    this.x = uu2Var;
                }
                if (mpVar.i == null) {
                    jb6 jb6Var = new jb6(mpVar.j);
                    mpVar.i = jb6Var;
                    jb6Var.e = uu2Var;
                    c67 c67Var = mpVar.h;
                    c67Var.b(jb6Var, c67Var.a);
                }
                jb6 jb6Var2 = mpVar.i;
                lp lpVar2 = mpVar.e;
                if (jb6Var2.d == null) {
                    jb6Var2.d = (ExpandedMenuView) jb6Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) lpVar2, false);
                    ib6 ib6Var = jb6Var2.f;
                    if (ib6Var == null) {
                        ib6Var = new ib6(jb6Var2);
                        jb6Var2.f = ib6Var;
                    }
                    jb6Var2.d.setAdapter((ListAdapter) ib6Var);
                    jb6Var2.d.setOnItemClickListener(jb6Var2);
                }
                ExpandedMenuView expandedMenuView = jb6Var2.d;
                mpVar.f = expandedMenuView;
            }
            mpVar.n = true;
        }
        mpVar.f = view2;
        if (mpVar.f != null) {
            if (mpVar.g == null) {
                jb6 jb6Var3 = mpVar.i;
                ib6 ib6Var2 = jb6Var3.f;
                if (ib6Var2 == null) {
                    ib6Var2 = new ib6(jb6Var3);
                    jb6Var3.f = ib6Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = mpVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            mpVar.e.setBackgroundResource(mpVar.b);
            ViewParent parent = mpVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(mpVar.f);
            }
            mpVar.e.addView(mpVar.f, layoutParams3);
            if (!mpVar.f.hasFocus()) {
                mpVar.f.requestFocus();
            }
            i = -2;
            mpVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = mpVar.c;
            layoutParams222.windowAnimations = mpVar.d;
            windowManager.addView(mpVar.e, layoutParams222);
            mpVar.m = true;
            if (i2 == 0) {
            }
        }
        mpVar.n = true;
    }

    public final boolean t(mp mpVar, int i, KeyEvent keyEvent) {
        c67 c67Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((mpVar.k || u(mpVar, keyEvent)) && (c67Var = mpVar.h) != null) {
            return c67Var.performShortcut(i, keyEvent, 1);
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
    public final boolean u(mp mpVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.a0) {
            boolean z = mpVar.k;
            int i = mpVar.a;
            if (z) {
                return true;
            }
            mp mpVar2 = this.W;
            if (mpVar2 != null && mpVar2 != mpVar) {
                h(mpVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                mpVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((i3c) actionBarOverlayLayout4.e).l = true;
            }
            if (mpVar.g == null) {
                c67 c67Var = mpVar.h;
                if (c67Var == null) {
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
                    c67 c67Var2 = new c67(context);
                    c67Var2.e = this;
                    c67 c67Var3 = mpVar.h;
                    if (c67Var2 != c67Var3) {
                        if (c67Var3 != null) {
                            c67Var3.r(mpVar.i);
                        }
                        mpVar.h = c67Var2;
                        jb6 jb6Var = mpVar.i;
                        if (jb6Var != null) {
                            c67Var2.b(jb6Var, c67Var2.a);
                        }
                    }
                    c67Var = mpVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    ks9 ks9Var = this.w;
                    if (ks9Var == null) {
                        ks9Var = new ks9((Object) this, (byte) 5);
                        this.w = ks9Var;
                    }
                    actionBarOverlayLayout2.f(c67Var, ks9Var);
                }
                mpVar.h.w();
                if (callback.onCreatePanelMenu(i, mpVar.h)) {
                    mpVar.o = false;
                    mpVar.h.w();
                    Bundle bundle = mpVar.p;
                    if (bundle != null) {
                        mpVar.h.s(bundle);
                        mpVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, mpVar.g, mpVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                            actionBarOverlayLayout3.f(null, this.w);
                        }
                        mpVar.h.v();
                        return false;
                    }
                    mpVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    mpVar.h.v();
                } else {
                    c67 c67Var4 = mpVar.h;
                    if (c67Var4 != null) {
                        if (c67Var4 != null) {
                            c67Var4.r(mpVar.i);
                        }
                        mpVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.s) != null) {
                        actionBarOverlayLayout.f(null, this.w);
                    }
                }
            }
            mpVar.k = true;
            mpVar.l = false;
            this.W = mpVar;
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
                    this.q0 = hp.b(this.p0, this);
                }
            } else if (onBackInvokedCallback != null) {
                hp.c(this.p0, onBackInvokedCallback);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

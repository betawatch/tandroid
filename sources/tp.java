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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tp extends hp implements s67, LayoutInflater.Factory2 {
    public static final kta r0 = new kta(0);
    public static final int[] s0 = {R.attr.windowBackground};
    public static final boolean t0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView E;
    public PopupWindow F;
    public ip G;
    public xqc H;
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
    public sp[] V;
    public sp W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public Configuration b0;
    public final int c0;
    public final vp d;
    public int d0;
    public final Context e;
    public int e0;
    public Window f;
    public boolean f0;
    public pp g0;
    public op h;
    public pp h0;
    public boolean i0;
    public int j0;
    public final ip k0;
    public boolean l0;
    public Rect m0;
    public dad n;
    public Rect n0;
    public ur o0;
    public OnBackInvokedDispatcher p0;
    public OnBackInvokedCallback q0;
    public CharSequence r;
    public ActionBarOverlayLayout s;
    public bu9 w;
    public v35 x;
    public h9 y;

    public tp(vp vpVar, vp vpVar2) {
        Context context = vpVar.getContext();
        Window window = vpVar.getWindow();
        this.H = null;
        this.I = true;
        this.c0 = -100;
        this.k0 = new ip(this, (byte) 0);
        this.e = context;
        this.d = vpVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.c0 == -100) {
            String name = this.d.getClass().getName();
            kta ktaVar = r0;
            Integer num = (Integer) ktaVar.get(name);
            if (num != null) {
                this.c0 = num.intValue();
                ktaVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        xp.c();
    }

    @Override // s67
    public final boolean B(u67 u67Var, MenuItem menuItem) {
        sp spVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            u67 k = u67Var.k();
            sp[] spVarArr = this.V;
            int length = spVarArr != null ? spVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    spVar = spVarArr[i];
                    if (spVar != null && spVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    spVar = null;
                    break;
                }
            }
            if (spVar != null) {
                return callback.onMenuItemSelected(spVar.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.g() != false) goto L20;
     */
    @Override // s67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P1(u67 u67Var) {
        ActionMenuView actionMenuView;
        d9 d9Var;
        d9 d9Var2;
        d9 d9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((e5c) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.J) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((e5c) actionBarOverlayLayout2.e).a.a;
                    if (actionMenuView2 != null) {
                        d9 d9Var4 = actionMenuView2.K;
                        if (d9Var4 != null) {
                            if (d9Var4.L == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                actionBarOverlayLayout3.e();
                ActionMenuView actionMenuView3 = ((e5c) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (d9Var2 = actionMenuView3.K) != null && d9Var2.g()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((e5c) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (d9Var3 = actionMenuView4.K) != null) {
                        d9Var3.d();
                    }
                    if (this.a0) {
                        return;
                    }
                    callback.onPanelClosed(yt7.s1, o(0).h);
                    return;
                }
                if (callback == null || this.a0) {
                    return;
                }
                if (this.i0 && (this.j0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    ip ipVar = this.k0;
                    decorView.removeCallbacks(ipVar);
                    ipVar.run();
                }
                sp o = o(0);
                u67 u67Var2 = o.h;
                if (u67Var2 == null || o.o || !callback.onPreparePanel(0, o.g, u67Var2)) {
                    return;
                }
                callback.onMenuOpened(yt7.s1, o.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((e5c) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (d9Var = actionMenuView5.K) == null) {
                    return;
                }
                d9Var.l();
                return;
            }
        }
        sp o2 = o(0);
        o2.n = true;
        h(o2, false);
        s(o2, null);
    }

    @Override // hp
    public final void a() {
        this.Y = true;
        d(false);
        l();
        this.b0 = new Configuration(this.e.getResources().getConfiguration());
        this.Z = true;
    }

    @Override // hp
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
            i = hp.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            fpb.c("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        pp ppVar = this.h0;
                        if (ppVar == null) {
                            ppVar = new pp(this, context);
                            this.h0 = ppVar;
                        }
                        i2 = ppVar.e();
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
            lp.b(configuration2);
        } else {
            hg6.b(kp.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!e6f.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            e6f.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        e6f.h = true;
                    }
                    Field field = e6f.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!e6f.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    e6f.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                e6f.b = true;
                            }
                            Field field2 = e6f.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                e6f.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!e6f.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            e6f.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        e6f.b = true;
                    }
                    Field field3 = e6f.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        e6f.a(obj2);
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
            pp ppVar2 = this.g0;
            if (ppVar2 != null) {
                ppVar2.c();
            }
        }
        pp ppVar3 = this.h0;
        if (i == 3) {
            if (ppVar3 == null) {
                ppVar3 = new pp(this, context);
                this.h0 = ppVar3;
            }
            ppVar3.l();
        } else if (ppVar3 != null) {
            ppVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            fpb.c("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof op) {
            fpb.c("AppCompat has already installed itself into the Window");
            return;
        }
        op opVar = new op(this, callback);
        this.h = opVar;
        window.setCallback(opVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, s0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            xp a = xp.a();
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
            np.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.q0 = null;
        }
        this.p0 = null;
        w();
    }

    public final void f(int i, sp spVar, u67 u67Var) {
        if (u67Var == null) {
            if (spVar == null && i >= 0) {
                sp[] spVarArr = this.V;
                if (i < spVarArr.length) {
                    spVar = spVarArr[i];
                }
            }
            if (spVar != null) {
                u67Var = spVar.h;
            }
        }
        if ((spVar == null || spVar.m) && !this.a0) {
            op opVar = this.h;
            Window.Callback callback = this.f.getCallback();
            opVar.getClass();
            try {
                opVar.d = true;
                callback.onPanelClosed(i, u67Var);
            } finally {
                opVar.d = false;
            }
        }
    }

    public final void g(u67 u67Var) {
        d9 d9Var;
        if (this.U) {
            return;
        }
        this.U = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((e5c) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (d9Var = actionMenuView.K) != null) {
            d9Var.d();
            a9 a9Var = d9Var.K;
            if (a9Var != null && a9Var.b()) {
                a9Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            callback.onPanelClosed(yt7.s1, u67Var);
        }
        this.U = false;
    }

    public final void h(sp spVar, boolean z) {
        rp rpVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        d9 d9Var;
        if (z && spVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((e5c) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (d9Var = actionMenuView.K) != null && d9Var.g()) {
                g(spVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && spVar.m && (rpVar = spVar.e) != null) {
            windowManager.removeView(rpVar);
            if (z) {
                f(spVar.a, spVar, null);
            }
        }
        spVar.k = false;
        spVar.l = false;
        spVar.m = false;
        spVar.f = null;
        spVar.n = true;
        if (this.W == spVar) {
            this.W = null;
        }
        if (spVar.a == 0) {
            w();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4.dispatchKeyEvent(r7) != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cf, code lost:
    
        if (r6.d() != false) goto L85;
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
        d9 d9Var;
        vp vpVar = this.d;
        if ((!(vpVar instanceof a26) && !er8.A(vpVar)) || (decorView = this.f.getDecorView()) == null || !gpc.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                op opVar = this.h;
                Window.Callback callback = this.f.getCallback();
                opVar.getClass();
                try {
                    opVar.c = true;
                } finally {
                    opVar.c = false;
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
                        sp o = o(0);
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
                        sp o2 = o(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((e5c) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.J && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((e5c) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (d9Var = actionMenuView2.K) == null || !d9Var.g()) {
                                    if (!this.a0 && u(o2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((e5c) actionBarOverlayLayout3.e).a.a;
                                        if (actionMenuView3 != null) {
                                            d9 d9Var2 = actionMenuView3.K;
                                            if (d9Var2 != null) {
                                            }
                                        }
                                    }
                                    z = false;
                                } else {
                                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                                    actionBarOverlayLayout4.e();
                                    ActionMenuView actionMenuView4 = ((e5c) actionBarOverlayLayout4.e).a.a;
                                    if (actionMenuView4 != null) {
                                        d9 d9Var3 = actionMenuView4.K;
                                        if (d9Var3 != null) {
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
        sp o = o(i);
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
            sp o2 = o(0);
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
        int[] iArr = y89.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(yt7.B1)) {
            obtainStyledAttributes.recycle();
            fpb.c("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(yt7.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(yt7.B1, false)) {
            c(yt7.s1);
        }
        if (obtainStyledAttributes.getBoolean(yt7.C1, false)) {
            c(yt7.t1);
        }
        if (obtainStyledAttributes.getBoolean(yt7.D1, false)) {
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
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new az2(context, typedValue.resourceId) : context).inflate(org.telegram.messenger.beta.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.Q) {
                this.s.d(yt7.t1);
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
        in6 in6Var = new in6(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(viewGroup, in6Var);
        if (this.s == null) {
            this.L = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = drc.a;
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
        contentFrameLayout.setAttachListener(new mhd(this));
        this.K = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                dad dadVar = this.n;
                if (dadVar != null) {
                    e5c e5cVar = (e5c) dadVar.e;
                    if (!e5cVar.g) {
                        Toolbar toolbar = e5cVar.a;
                        e5cVar.h = charSequence;
                        if ((e5cVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (e5cVar.g) {
                                gpc.m(toolbar.getRootView(), charSequence);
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
        WeakHashMap weakHashMap2 = gpc.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(yt7.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(yt7.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(yt7.G1)) {
            obtainStyledAttributes2.getValue(yt7.G1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(yt7.E1)) {
            obtainStyledAttributes2.getValue(yt7.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(yt7.F1)) {
            obtainStyledAttributes2.getValue(yt7.F1, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.J = true;
        sp o = o(0);
        if (this.a0 || o.h != null) {
            return;
        }
        q(yt7.s1);
    }

    public final void l() {
        if (this.f != null) {
            return;
        }
        fpb.c("We have not been given a Window");
    }

    public final Context m() {
        Context context;
        dad p = p();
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

    public final qp n(Context context) {
        pp ppVar = this.g0;
        if (ppVar == null) {
            ou9 ou9Var = ou9.e;
            if (ou9Var == null) {
                Context applicationContext = context.getApplicationContext();
                ou9Var = new ou9(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                ou9.e = ou9Var;
            }
            ppVar = new pp(this, ou9Var);
            this.g0 = ppVar;
        }
        return ppVar;
    }

    public final sp o(int i) {
        sp[] spVarArr = this.V;
        if (spVarArr == null || spVarArr.length <= i) {
            sp[] spVarArr2 = new sp[i + 1];
            if (spVarArr != null) {
                System.arraycopy(spVarArr, 0, spVarArr2, 0, spVarArr.length);
            }
            this.V = spVarArr2;
            spVarArr = spVarArr2;
        }
        sp spVar = spVarArr[i];
        if (spVar != null) {
            return spVar;
        }
        sp spVar2 = new sp();
        spVar2.a = i;
        spVar2.n = false;
        spVarArr[i] = spVar2;
        return spVar2;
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
        View hqVar;
        ur urVar = this.o0;
        View view2 = null;
        if (urVar == null) {
            int[] iArr = y89.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(yt7.A1);
            if (string == null) {
                urVar = new ur();
                this.o0 = urVar;
            } else {
                try {
                    ur urVar2 = (ur) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.o0 = urVar2;
                    urVar = urVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    urVar = new ur();
                    this.o0 = urVar;
                }
            }
        }
        int i = plc.a;
        urVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, y89.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context az2Var = (resourceId == 0 || ((context instanceof az2) && ((az2) context).a == resourceId)) ? context : new az2(context, resourceId);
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
                hqVar = new hq(az2Var, attributeSet);
                break;
            case 1:
                hqVar = new fp(az2Var, attributeSet);
                break;
            case 2:
                hqVar = new eq(az2Var, attributeSet);
                break;
            case 3:
                hqVar = new kr(az2Var, attributeSet);
                break;
            case 4:
                hqVar = new bq(az2Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                hqVar = new jq(az2Var, attributeSet);
                break;
            case 6:
                hqVar = new xq(az2Var, attributeSet);
                break;
            case 7:
                hqVar = new gq(az2Var, attributeSet);
                break;
            case '\b':
                hqVar = new sr(az2Var, attributeSet);
                break;
            case '\t':
                hqVar = new dq(az2Var, attributeSet, 0);
                break;
            case '\n':
                hqVar = new cp(az2Var, attributeSet);
                break;
            case 11:
                hqVar = new ep(az2Var, attributeSet);
                break;
            case '\f':
                hqVar = new zp(az2Var, attributeSet);
                break;
            case '\r':
                hqVar = new dp(az2Var, attributeSet);
                break;
            default:
                hqVar = null;
                break;
        }
        if (hqVar == null && context != az2Var) {
            Object[] objArr = urVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = az2Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = ur.g;
                        if (i2 < 3) {
                            View a = urVar.a(az2Var, str, strArr[i2]);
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
                    View a2 = urVar.a(az2Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            hqVar = view2;
        }
        if (hqVar != null) {
            Context context3 = hqVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = gpc.a;
                if (hqVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, ur.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        hqVar.setOnClickListener(new tr(hqVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = az2Var.obtainStyledAttributes(attributeSet, ur.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = gpc.a;
                    new uoc(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(hqVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = az2Var.obtainStyledAttributes(attributeSet, ur.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    gpc.m(hqVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = az2Var.obtainStyledAttributes(attributeSet, ur.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = gpc.a;
                    new uoc(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(hqVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return hqVar;
    }

    public final dad p() {
        dad dadVar;
        k();
        if (this.P && (dadVar = this.n) == null) {
            vp vpVar = this.d;
            if (er8.A(vpVar)) {
                dadVar = new dad(vpVar);
                this.n = dadVar;
            }
            if (dadVar != null) {
                dadVar.c(this.l0);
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
        WeakHashMap weakHashMap = gpc.a;
        decorView.postOnAnimation(this.k0);
        this.i0 = true;
    }

    public final boolean r() {
        dc3 dc3Var;
        z4c z4cVar;
        boolean z = this.X;
        this.X = false;
        sp o = o(0);
        if (!o.m) {
            h9 h9Var = this.y;
            if (h9Var != null) {
                h9Var.b();
                return true;
            }
            dad p = p();
            if (p == null || (dc3Var = p.e) == null || (z4cVar = ((e5c) dc3Var).a.f0) == null || z4cVar.b == null) {
                return false;
            }
            z4c z4cVar2 = ((e5c) dc3Var).a.f0;
            y67 y67Var = z4cVar2 == null ? null : z4cVar2.b;
            if (y67Var != null) {
                y67Var.collapseActionView();
            }
        } else if (!z) {
            h(o, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x014e, code lost:
    
        if (r5.getCount() > 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0133, code lost:
    
        if (r15 != null) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(sp spVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = spVar.m;
        int i2 = spVar.a;
        if (z || this.a0) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, spVar.h)) {
            h(spVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !u(spVar, keyEvent)) {
            return;
        }
        rp rpVar = spVar.e;
        if (rpVar != null) {
            boolean z2 = spVar.n;
            if (!z2) {
                View view = spVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    spVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = spVar.c;
                    layoutParams2.windowAnimations = spVar.d;
                    windowManager.addView(spVar.e, layoutParams2);
                    spVar.m = true;
                    if (i2 == 0) {
                        w();
                        return;
                    }
                    return;
                }
                i = -2;
                spVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = spVar.c;
                layoutParams22.windowAnimations = spVar.d;
                windowManager.addView(spVar.e, layoutParams22);
                spVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && rpVar.getChildCount() > 0) {
                spVar.e.removeAllViews();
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
            az2 az2Var = new az2(m, 0);
            az2Var.getTheme().setTo(newTheme);
            spVar.j = az2Var;
            TypedArray obtainStyledAttributes = az2Var.obtainStyledAttributes(y89.j);
            spVar.b = obtainStyledAttributes.getResourceId(86, 0);
            spVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            spVar.e = new rp(this, spVar.j);
            spVar.c = (byte) 81;
        }
        View view2 = spVar.g;
        if (view2 == null) {
            if (spVar.h != null) {
                v35 v35Var = this.x;
                if (v35Var == null) {
                    v35Var = new v35(this, (byte) 5);
                    this.x = v35Var;
                }
                if (spVar.i == null) {
                    ac6 ac6Var = new ac6(spVar.j);
                    spVar.i = ac6Var;
                    ac6Var.e = v35Var;
                    u67 u67Var = spVar.h;
                    u67Var.b(ac6Var, u67Var.a);
                }
                ac6 ac6Var2 = spVar.i;
                rp rpVar2 = spVar.e;
                if (ac6Var2.d == null) {
                    ac6Var2.d = (ExpandedMenuView) ac6Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) rpVar2, false);
                    zb6 zb6Var = ac6Var2.f;
                    if (zb6Var == null) {
                        zb6Var = new zb6(ac6Var2);
                        ac6Var2.f = zb6Var;
                    }
                    ac6Var2.d.setAdapter((ListAdapter) zb6Var);
                    ac6Var2.d.setOnItemClickListener(ac6Var2);
                }
                ExpandedMenuView expandedMenuView = ac6Var2.d;
                spVar.f = expandedMenuView;
            }
            spVar.n = true;
        }
        spVar.f = view2;
        if (spVar.f != null) {
            if (spVar.g == null) {
                ac6 ac6Var3 = spVar.i;
                zb6 zb6Var2 = ac6Var3.f;
                if (zb6Var2 == null) {
                    zb6Var2 = new zb6(ac6Var3);
                    ac6Var3.f = zb6Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = spVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            spVar.e.setBackgroundResource(spVar.b);
            ViewParent parent = spVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(spVar.f);
            }
            spVar.e.addView(spVar.f, layoutParams3);
            if (!spVar.f.hasFocus()) {
                spVar.f.requestFocus();
            }
            i = -2;
            spVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = spVar.c;
            layoutParams222.windowAnimations = spVar.d;
            windowManager.addView(spVar.e, layoutParams222);
            spVar.m = true;
            if (i2 == 0) {
            }
        }
        spVar.n = true;
    }

    public final boolean t(sp spVar, int i, KeyEvent keyEvent) {
        u67 u67Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((spVar.k || u(spVar, keyEvent)) && (u67Var = spVar.h) != null) {
            return u67Var.performShortcut(i, keyEvent, 1);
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
    public final boolean u(sp spVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.a0) {
            boolean z = spVar.k;
            int i = spVar.a;
            if (z) {
                return true;
            }
            sp spVar2 = this.W;
            if (spVar2 != null && spVar2 != spVar) {
                h(spVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                spVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((e5c) actionBarOverlayLayout4.e).l = true;
            }
            if (spVar.g == null) {
                u67 u67Var = spVar.h;
                if (u67Var == null) {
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
                            az2 az2Var = new az2(context, 0);
                            az2Var.getTheme().setTo(theme);
                            context = az2Var;
                        }
                    }
                    u67 u67Var2 = new u67(context);
                    u67Var2.e = this;
                    u67 u67Var3 = spVar.h;
                    if (u67Var2 != u67Var3) {
                        if (u67Var3 != null) {
                            u67Var3.r(spVar.i);
                        }
                        spVar.h = u67Var2;
                        ac6 ac6Var = spVar.i;
                        if (ac6Var != null) {
                            u67Var2.b(ac6Var, u67Var2.a);
                        }
                    }
                    u67Var = spVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    bu9 bu9Var = this.w;
                    if (bu9Var == null) {
                        bu9Var = new bu9((Object) this, (byte) 5);
                        this.w = bu9Var;
                    }
                    actionBarOverlayLayout2.f(u67Var, bu9Var);
                }
                spVar.h.w();
                if (callback.onCreatePanelMenu(i, spVar.h)) {
                    spVar.o = false;
                    spVar.h.w();
                    Bundle bundle = spVar.p;
                    if (bundle != null) {
                        spVar.h.s(bundle);
                        spVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, spVar.g, spVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                            actionBarOverlayLayout3.f(null, this.w);
                        }
                        spVar.h.v();
                        return false;
                    }
                    spVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    spVar.h.v();
                } else {
                    u67 u67Var4 = spVar.h;
                    if (u67Var4 != null) {
                        if (u67Var4 != null) {
                            u67Var4.r(spVar.i);
                        }
                        spVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.s) != null) {
                        actionBarOverlayLayout.f(null, this.w);
                    }
                }
            }
            spVar.k = true;
            spVar.l = false;
            this.W = spVar;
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
                    this.q0 = np.b(this.p0, this);
                }
            } else if (onBackInvokedCallback != null) {
                np.c(this.p0, onBackInvokedCallback);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cq extends qp implements be7, LayoutInflater.Factory2 {
    public static final j3b u0 = new j3b(0);
    public static final int[] v0 = {R.attr.windowBackground};
    public static final boolean w0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView H;
    public PopupWindow I;
    public rp J;
    public t3d K;
    public final boolean L;
    public boolean M;
    public ViewGroup N;
    public TextView O;
    public View P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public bq[] Y;
    public bq Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final eq d;
    public boolean d0;
    public final Context e;
    public Configuration e0;
    public Window f;
    public final int f0;
    public int g0;
    public xp h;
    public int h0;
    public boolean i0;
    public yp j0;
    public yp k0;
    public boolean l0;
    public int m0;
    public gnd n;
    public final rp n0;
    public boolean o0;
    public Rect p0;
    public Rect q0;
    public CharSequence r;
    public ds r0;
    public ActionBarOverlayLayout s;
    public OnBackInvokedDispatcher s0;
    public OnBackInvokedCallback t0;
    public y2a w;
    public ha5 x;
    public i9 y;

    public cq(eq eqVar, eq eqVar2) {
        Context context = eqVar.getContext();
        Window window = eqVar.getWindow();
        this.K = null;
        this.L = true;
        this.f0 = -100;
        this.n0 = new rp(this, (byte) 0);
        this.e = context;
        this.d = eqVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.f0 == -100) {
            String name = this.d.getClass().getName();
            j3b j3bVar = u0;
            Integer num = (Integer) j3bVar.get(name);
            if (num != null) {
                this.f0 = num.intValue();
                j3bVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        gq.c();
    }

    @Override // qp
    public final void a() {
        this.b0 = true;
        d(false);
        l();
        this.e0 = new Configuration(this.e.getResources().getConfiguration());
        this.c0 = true;
    }

    @Override // qp
    public final boolean c(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.W && i == 108) {
            return false;
        }
        if (this.S && i == 1) {
            this.S = false;
        }
        if (i == 1) {
            v();
            this.W = true;
            return true;
        }
        if (i == 2) {
            v();
            this.Q = true;
            return true;
        }
        if (i == 5) {
            v();
            this.R = true;
            return true;
        }
        if (i == 10) {
            v();
            this.U = true;
            return true;
        }
        if (i == 108) {
            v();
            this.S = true;
            return true;
        }
        if (i != 109) {
            return this.f.requestFeature(i);
        }
        v();
        this.T = true;
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.g() != false) goto L20;
     */
    @Override // be7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(de7 de7Var) {
        ActionMenuView actionMenuView;
        e9 e9Var;
        e9 e9Var2;
        e9 e9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((dgc) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((dgc) actionBarOverlayLayout2.e).a.a;
                    if (actionMenuView2 != null) {
                        e9 e9Var4 = actionMenuView2.N;
                        if (e9Var4 != null) {
                            if (e9Var4.O == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                actionBarOverlayLayout3.e();
                ActionMenuView actionMenuView3 = ((dgc) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (e9Var2 = actionMenuView3.N) != null && e9Var2.g()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((dgc) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (e9Var3 = actionMenuView4.N) != null) {
                        e9Var3.d();
                    }
                    if (this.d0) {
                        return;
                    }
                    callback.onPanelClosed(v18.s1, o(0).h);
                    return;
                }
                if (callback == null || this.d0) {
                    return;
                }
                if (this.l0 && (this.m0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    rp rpVar = this.n0;
                    decorView.removeCallbacks(rpVar);
                    rpVar.run();
                }
                bq o = o(0);
                de7 de7Var2 = o.h;
                if (de7Var2 == null || o.o || !callback.onPreparePanel(0, o.g, de7Var2)) {
                    return;
                }
                callback.onMenuOpened(v18.s1, o.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((dgc) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (e9Var = actionMenuView5.N) == null) {
                    return;
                }
                e9Var.l();
                return;
            }
        }
        bq o2 = o(0);
        o2.n = true;
        h(o2, false);
        s(o2, null);
    }

    public final boolean d(boolean z) {
        Object obj;
        boolean z2 = false;
        if (this.d0) {
            return false;
        }
        int i = this.f0;
        if (i == -100) {
            i = qp.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            wzb.b("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        yp ypVar = this.k0;
                        if (ypVar == null) {
                            ypVar = new yp(this, context);
                            this.k0 = ypVar;
                        }
                        i2 = ypVar.e();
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
        this.i0 = true;
        Configuration configuration2 = this.e0;
        if (configuration2 == null) {
            configuration2 = context.getResources().getConfiguration();
        }
        int i4 = configuration2.uiMode & 48;
        int i5 = configuration.uiMode & 48;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            up.b(configuration2);
        } else {
            qn6.b(tp.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!sjf.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            sjf.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        sjf.h = true;
                    }
                    Field field = sjf.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!sjf.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    sjf.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                sjf.b = true;
                            }
                            Field field2 = sjf.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                sjf.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!sjf.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            sjf.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        sjf.b = true;
                    }
                    Field field3 = sjf.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        sjf.a(obj2);
                    }
                }
            }
            int i7 = this.g0;
            if (i7 != 0) {
                context.setTheme(i7);
                context.getTheme().applyStyle(this.g0, true);
            }
            z2 = true;
        }
        if (i == 0) {
            n(context).l();
        } else {
            yp ypVar2 = this.j0;
            if (ypVar2 != null) {
                ypVar2.c();
            }
        }
        yp ypVar3 = this.k0;
        if (i == 3) {
            if (ypVar3 == null) {
                ypVar3 = new yp(this, context);
                this.k0 = ypVar3;
            }
            ypVar3.l();
        } else if (ypVar3 != null) {
            ypVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            wzb.b("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof xp) {
            wzb.b("AppCompat has already installed itself into the Window");
            return;
        }
        xp xpVar = new xp(this, callback);
        this.h = xpVar;
        window.setCallback(xpVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, v0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            gq a = gq.a();
            synchronized (a) {
                drawable = a.a.f(resourceId, context, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.f = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.s0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.t0) != null) {
            wp.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.t0 = null;
        }
        this.s0 = null;
        w();
    }

    public final void f(int i, bq bqVar, de7 de7Var) {
        if (de7Var == null) {
            if (bqVar == null && i >= 0) {
                bq[] bqVarArr = this.Y;
                if (i < bqVarArr.length) {
                    bqVar = bqVarArr[i];
                }
            }
            if (bqVar != null) {
                de7Var = bqVar.h;
            }
        }
        if ((bqVar == null || bqVar.m) && !this.d0) {
            xp xpVar = this.h;
            Window.Callback callback = this.f.getCallback();
            xpVar.getClass();
            try {
                xpVar.d = true;
                callback.onPanelClosed(i, de7Var);
            } finally {
                xpVar.d = false;
            }
        }
    }

    public final void g(de7 de7Var) {
        e9 e9Var;
        if (this.X) {
            return;
        }
        this.X = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((dgc) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
            e9Var.d();
            b9 b9Var = e9Var.N;
            if (b9Var != null && b9Var.b()) {
                b9Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            callback.onPanelClosed(v18.s1, de7Var);
        }
        this.X = false;
    }

    public final void h(bq bqVar, boolean z) {
        aq aqVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        e9 e9Var;
        if (z && bqVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((dgc) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (e9Var = actionMenuView.N) != null && e9Var.g()) {
                g(bqVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && bqVar.m && (aqVar = bqVar.e) != null) {
            windowManager.removeView(aqVar);
            if (z) {
                f(bqVar.a, bqVar, null);
            }
        }
        bqVar.k = false;
        bqVar.l = false;
        bqVar.m = false;
        bqVar.f = null;
        bqVar.n = true;
        if (this.Z == bqVar) {
            this.Z = null;
        }
        if (bqVar.a == 0) {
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
        e9 e9Var;
        eq eqVar = this.d;
        if ((!(eqVar instanceof i96) && !wz8.B(eqVar)) || (decorView = this.f.getDecorView()) == null || !c2d.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                xp xpVar = this.h;
                Window.Callback callback = this.f.getCallback();
                xpVar.getClass();
                try {
                    xpVar.c = true;
                } finally {
                    xpVar.c = false;
                }
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode == 4) {
                    this.a0 = (keyEvent.getFlags() & 128) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        bq o = o(0);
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
                        bq o2 = o(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((dgc) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((dgc) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (e9Var = actionMenuView2.N) == null || !e9Var.g()) {
                                    if (!this.d0 && u(o2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((dgc) actionBarOverlayLayout3.e).a.a;
                                        if (actionMenuView3 != null) {
                                            e9 e9Var2 = actionMenuView3.N;
                                            if (e9Var2 != null) {
                                            }
                                        }
                                    }
                                    z = false;
                                } else {
                                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                                    actionBarOverlayLayout4.e();
                                    ActionMenuView actionMenuView4 = ((dgc) actionBarOverlayLayout4.e).a.a;
                                    if (actionMenuView4 != null) {
                                        e9 e9Var3 = actionMenuView4.N;
                                        if (e9Var3 != null) {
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
        bq o = o(i);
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
            bq o2 = o(0);
            o2.k = false;
            u(o2, null);
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        if (this.M) {
            return;
        }
        Context context = this.e;
        int[] iArr = wh9.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(v18.B1)) {
            obtainStyledAttributes.recycle();
            wzb.b("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(v18.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(v18.B1, false)) {
            c(v18.s1);
        }
        if (obtainStyledAttributes.getBoolean(v18.C1, false)) {
            c(v18.t1);
        }
        if (obtainStyledAttributes.getBoolean(v18.D1, false)) {
            c(10);
        }
        this.V = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        l();
        this.f.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        byte b = 5;
        if (this.W) {
            viewGroup = this.U ? (ViewGroup) from.inflate(org.telegram.messenger.beta.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(org.telegram.messenger.beta.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.V) {
            viewGroup = (ViewGroup) from.inflate(org.telegram.messenger.beta.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.T = false;
            this.S = false;
        } else if (this.S) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(org.telegram.messenger.beta.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new u03(context, typedValue.resourceId) : context).inflate(org.telegram.messenger.beta.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.T) {
                this.s.d(v18.t1);
            }
            if (this.Q) {
                this.s.d(2);
            }
            if (this.R) {
                this.s.d(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.S + ", windowActionBarOverlay: " + this.T + ", android:windowIsFloating: " + this.V + ", windowActionModeOverlay: " + this.U + ", windowNoTitle: " + this.W + " }");
        }
        uu6 uu6Var = new uu6(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(viewGroup, uu6Var);
        if (this.s == null) {
            this.O = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = z3d.a;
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
        contentFrameLayout.setAttachListener(new sud(this, b));
        this.N = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                gnd gndVar = this.n;
                if (gndVar != null) {
                    dgc dgcVar = (dgc) gndVar.e;
                    if (!dgcVar.g) {
                        Toolbar toolbar = dgcVar.a;
                        dgcVar.h = charSequence;
                        if ((dgcVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (dgcVar.g) {
                                c2d.m(toolbar.getRootView(), charSequence);
                            }
                        }
                    }
                } else {
                    TextView textView = this.O;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.N.findViewById(R.id.content);
        View decorView = this.f.getDecorView();
        contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = c2d.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(v18.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(v18.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(v18.G1)) {
            obtainStyledAttributes2.getValue(v18.G1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(v18.E1)) {
            obtainStyledAttributes2.getValue(v18.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(v18.F1)) {
            obtainStyledAttributes2.getValue(v18.F1, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.M = true;
        bq o = o(0);
        if (this.d0 || o.h != null) {
            return;
        }
        q(v18.s1);
    }

    public final void l() {
        if (this.f != null) {
            return;
        }
        wzb.b("We have not been given a Window");
    }

    public final Context m() {
        Context context;
        gnd p = p();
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

    public final zp n(Context context) {
        yp ypVar = this.j0;
        if (ypVar == null) {
            e29 e29Var = e29.e;
            if (e29Var == null) {
                Context applicationContext = context.getApplicationContext();
                e29Var = new e29(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                e29.e = e29Var;
            }
            ypVar = new yp(this, e29Var);
            this.j0 = ypVar;
        }
        return ypVar;
    }

    public final bq o(int i) {
        bq[] bqVarArr = this.Y;
        if (bqVarArr == null || bqVarArr.length <= i) {
            bq[] bqVarArr2 = new bq[i + 1];
            if (bqVarArr != null) {
                System.arraycopy(bqVarArr, 0, bqVarArr2, 0, bqVarArr.length);
            }
            this.Y = bqVarArr2;
            bqVarArr = bqVarArr2;
        }
        bq bqVar = bqVarArr[i];
        if (bqVar != null) {
            return bqVar;
        }
        bq bqVar2 = new bq();
        bqVar2.a = i;
        bqVar2.n = false;
        bqVarArr[i] = bqVar2;
        return bqVar2;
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
        View qqVar;
        ds dsVar = this.r0;
        View view2 = null;
        if (dsVar == null) {
            int[] iArr = wh9.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(v18.A1);
            if (string == null) {
                dsVar = new ds();
                this.r0 = dsVar;
            } else {
                try {
                    ds dsVar2 = (ds) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.r0 = dsVar2;
                    dsVar = dsVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    dsVar = new ds();
                    this.r0 = dsVar;
                }
            }
        }
        int i = bxc.a;
        dsVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wh9.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context u03Var = (resourceId == 0 || ((context instanceof u03) && ((u03) context).a == resourceId)) ? context : new u03(context, resourceId);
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
                qqVar = new qq(u03Var, attributeSet);
                break;
            case 1:
                qqVar = new op(u03Var, attributeSet);
                break;
            case 2:
                qqVar = new nq(u03Var, attributeSet);
                break;
            case 3:
                qqVar = new tr(u03Var, attributeSet);
                break;
            case 4:
                qqVar = new kq(u03Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                qqVar = new sq(u03Var, attributeSet);
                break;
            case 6:
                qqVar = new gr(u03Var, attributeSet);
                break;
            case 7:
                qqVar = new pq(u03Var, attributeSet);
                break;
            case '\b':
                qqVar = new bs(u03Var, attributeSet);
                break;
            case '\t':
                qqVar = new mq(u03Var, attributeSet, 0);
                break;
            case '\n':
                qqVar = new lp(u03Var, attributeSet);
                break;
            case 11:
                qqVar = new np(u03Var, attributeSet);
                break;
            case '\f':
                qqVar = new iq(u03Var, attributeSet);
                break;
            case '\r':
                qqVar = new mp(u03Var, attributeSet);
                break;
            default:
                qqVar = null;
                break;
        }
        if (qqVar == null && context != u03Var) {
            Object[] objArr = dsVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = u03Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = ds.g;
                        if (i2 < 3) {
                            View a = dsVar.a(u03Var, str, strArr[i2]);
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
                    View a2 = dsVar.a(u03Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            qqVar = view2;
        }
        if (qqVar != null) {
            Context context3 = qqVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = c2d.a;
                if (qqVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, ds.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        qqVar.setOnClickListener(new cs(qqVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = u03Var.obtainStyledAttributes(attributeSet, ds.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = c2d.a;
                    new q1d(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(qqVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = u03Var.obtainStyledAttributes(attributeSet, ds.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    c2d.m(qqVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = u03Var.obtainStyledAttributes(attributeSet, ds.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = c2d.a;
                    new q1d(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(qqVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return qqVar;
    }

    public final gnd p() {
        gnd gndVar;
        k();
        if (this.S && (gndVar = this.n) == null) {
            eq eqVar = this.d;
            if (wz8.B(eqVar)) {
                gndVar = new gnd(eqVar);
                this.n = gndVar;
            }
            if (gndVar != null) {
                gndVar.c(this.o0);
            }
        }
        return this.n;
    }

    public final void q(int i) {
        this.m0 |= 1 << i;
        if (this.l0) {
            return;
        }
        View decorView = this.f.getDecorView();
        WeakHashMap weakHashMap = c2d.a;
        decorView.postOnAnimation(this.n0);
        this.l0 = true;
    }

    public final boolean r() {
        ee3 ee3Var;
        yfc yfcVar;
        boolean z = this.a0;
        this.a0 = false;
        bq o = o(0);
        if (!o.m) {
            i9 i9Var = this.y;
            if (i9Var != null) {
                i9Var.b();
                return true;
            }
            gnd p = p();
            if (p == null || (ee3Var = p.e) == null || (yfcVar = ((dgc) ee3Var).a.i0) == null || yfcVar.b == null) {
                return false;
            }
            yfc yfcVar2 = ((dgc) ee3Var).a.i0;
            he7 he7Var = yfcVar2 == null ? null : yfcVar2.b;
            if (he7Var != null) {
                he7Var.collapseActionView();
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
    public final void s(bq bqVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = bqVar.m;
        int i2 = bqVar.a;
        if (z || this.d0) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, bqVar.h)) {
            h(bqVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !u(bqVar, keyEvent)) {
            return;
        }
        aq aqVar = bqVar.e;
        if (aqVar != null) {
            boolean z2 = bqVar.n;
            if (!z2) {
                View view = bqVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    bqVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = bqVar.c;
                    layoutParams2.windowAnimations = bqVar.d;
                    windowManager.addView(bqVar.e, layoutParams2);
                    bqVar.m = true;
                    if (i2 == 0) {
                        w();
                        return;
                    }
                    return;
                }
                i = -2;
                bqVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = bqVar.c;
                layoutParams22.windowAnimations = bqVar.d;
                windowManager.addView(bqVar.e, layoutParams22);
                bqVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && aqVar.getChildCount() > 0) {
                bqVar.e.removeAllViews();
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
            u03 u03Var = new u03(m, 0);
            u03Var.getTheme().setTo(newTheme);
            bqVar.j = u03Var;
            TypedArray obtainStyledAttributes = u03Var.obtainStyledAttributes(wh9.j);
            bqVar.b = obtainStyledAttributes.getResourceId(86, 0);
            bqVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            bqVar.e = new aq(this, bqVar.j);
            bqVar.c = (byte) 81;
        }
        View view2 = bqVar.g;
        if (view2 == null) {
            if (bqVar.h != null) {
                ha5 ha5Var = this.x;
                if (ha5Var == null) {
                    ha5Var = new ha5(this);
                    this.x = ha5Var;
                }
                if (bqVar.i == null) {
                    jj6 jj6Var = new jj6(bqVar.j);
                    bqVar.i = jj6Var;
                    jj6Var.e = ha5Var;
                    de7 de7Var = bqVar.h;
                    de7Var.b(jj6Var, de7Var.a);
                }
                jj6 jj6Var2 = bqVar.i;
                aq aqVar2 = bqVar.e;
                if (jj6Var2.d == null) {
                    jj6Var2.d = (ExpandedMenuView) jj6Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) aqVar2, false);
                    ij6 ij6Var = jj6Var2.f;
                    if (ij6Var == null) {
                        ij6Var = new ij6(jj6Var2);
                        jj6Var2.f = ij6Var;
                    }
                    jj6Var2.d.setAdapter((ListAdapter) ij6Var);
                    jj6Var2.d.setOnItemClickListener(jj6Var2);
                }
                ExpandedMenuView expandedMenuView = jj6Var2.d;
                bqVar.f = expandedMenuView;
            }
            bqVar.n = true;
        }
        bqVar.f = view2;
        if (bqVar.f != null) {
            if (bqVar.g == null) {
                jj6 jj6Var3 = bqVar.i;
                ij6 ij6Var2 = jj6Var3.f;
                if (ij6Var2 == null) {
                    ij6Var2 = new ij6(jj6Var3);
                    jj6Var3.f = ij6Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = bqVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            bqVar.e.setBackgroundResource(bqVar.b);
            ViewParent parent = bqVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(bqVar.f);
            }
            bqVar.e.addView(bqVar.f, layoutParams3);
            if (!bqVar.f.hasFocus()) {
                bqVar.f.requestFocus();
            }
            i = -2;
            bqVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = bqVar.c;
            layoutParams222.windowAnimations = bqVar.d;
            windowManager.addView(bqVar.e, layoutParams222);
            bqVar.m = true;
            if (i2 == 0) {
            }
        }
        bqVar.n = true;
    }

    public final boolean t(bq bqVar, int i, KeyEvent keyEvent) {
        de7 de7Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((bqVar.k || u(bqVar, keyEvent)) && (de7Var = bqVar.h) != null) {
            return de7Var.performShortcut(i, keyEvent, 1);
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
    public final boolean u(bq bqVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.d0) {
            boolean z = bqVar.k;
            int i = bqVar.a;
            if (z) {
                return true;
            }
            bq bqVar2 = this.Z;
            if (bqVar2 != null && bqVar2 != bqVar) {
                h(bqVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                bqVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((dgc) actionBarOverlayLayout4.e).l = true;
            }
            if (bqVar.g == null) {
                de7 de7Var = bqVar.h;
                if (de7Var == null) {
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
                            u03 u03Var = new u03(context, 0);
                            u03Var.getTheme().setTo(theme);
                            context = u03Var;
                        }
                    }
                    de7 de7Var2 = new de7(context);
                    de7Var2.e = this;
                    de7 de7Var3 = bqVar.h;
                    if (de7Var2 != de7Var3) {
                        if (de7Var3 != null) {
                            de7Var3.r(bqVar.i);
                        }
                        bqVar.h = de7Var2;
                        jj6 jj6Var = bqVar.i;
                        if (jj6Var != null) {
                            de7Var2.b(jj6Var, de7Var2.a);
                        }
                    }
                    de7Var = bqVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    y2a y2aVar = this.w;
                    if (y2aVar == null) {
                        y2aVar = new y2a((Object) this, (byte) 5);
                        this.w = y2aVar;
                    }
                    actionBarOverlayLayout2.f(de7Var, y2aVar);
                }
                bqVar.h.w();
                if (callback.onCreatePanelMenu(i, bqVar.h)) {
                    bqVar.o = false;
                    bqVar.h.w();
                    Bundle bundle = bqVar.p;
                    if (bundle != null) {
                        bqVar.h.s(bundle);
                        bqVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, bqVar.g, bqVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                            actionBarOverlayLayout3.f(null, this.w);
                        }
                        bqVar.h.v();
                        return false;
                    }
                    bqVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    bqVar.h.v();
                } else {
                    de7 de7Var4 = bqVar.h;
                    if (de7Var4 != null) {
                        if (de7Var4 != null) {
                            de7Var4.r(bqVar.i);
                        }
                        bqVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.s) != null) {
                        actionBarOverlayLayout.f(null, this.w);
                    }
                }
            }
            bqVar.k = true;
            bqVar.l = false;
            this.Z = bqVar;
            return true;
        }
        return false;
    }

    public final void v() {
        if (this.M) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void w() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.s0 != null && (o(0).m || this.y != null)) {
                z = true;
            }
            OnBackInvokedCallback onBackInvokedCallback = this.t0;
            if (z) {
                if (onBackInvokedCallback == null) {
                    this.t0 = wp.b(this.s0, this);
                }
            } else if (onBackInvokedCallback != null) {
                wp.c(this.s0, onBackInvokedCallback);
            }
        }
    }

    @Override // be7
    public final boolean x(de7 de7Var, MenuItem menuItem) {
        bq bqVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            de7 k = de7Var.k();
            bq[] bqVarArr = this.Y;
            int length = bqVarArr != null ? bqVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    bqVar = bqVarArr[i];
                    if (bqVar != null && bqVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    bqVar = null;
                    break;
                }
            }
            if (bqVar != null) {
                return callback.onMenuItemSelected(bqVar.a, menuItem);
            }
        }
        return false;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

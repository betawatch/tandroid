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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ar extends oq implements ff7, LayoutInflater.Factory2 {
    public static final x4b u0 = new x4b(0);
    public static final int[] v0 = {R.attr.windowBackground};
    public static final boolean w0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView H;
    public PopupWindow I;
    public pq J;
    public jpe K;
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
    public zq[] Y;
    public zq Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final cr d;
    public boolean d0;
    public final Context e;
    public Configuration e0;
    public Window f;
    public final int f0;
    public int g0;
    public vq h;
    public int h0;
    public boolean i0;
    public wq j0;
    public wq k0;
    public boolean l0;
    public int m0;
    public a9f n;
    public final pq n0;
    public boolean o0;
    public Rect p0;
    public Rect q0;
    public CharSequence r;
    public bt r0;
    public ActionBarOverlayLayout s;
    public OnBackInvokedDispatcher s0;
    public OnBackInvokedCallback t0;
    public g4a w;
    public kb5 x;
    public i9 y;

    public ar(cr crVar, cr crVar2) {
        Context context = crVar.getContext();
        Window window = crVar.getWindow();
        this.K = null;
        this.L = true;
        this.f0 = -100;
        this.n0 = new pq(this, (byte) 0);
        this.e = context;
        this.d = crVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.f0 == -100) {
            String name = this.d.getClass().getName();
            x4b x4bVar = u0;
            Integer num = (Integer) x4bVar.get(name);
            if (num != null) {
                this.f0 = num.intValue();
                x4bVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        er.c();
    }

    @Override // oq
    public final void a() {
        this.b0 = true;
        d(false);
        l();
        this.e0 = new Configuration(this.e.getResources().getConfiguration());
        this.c0 = true;
    }

    @Override // oq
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
            w();
            this.W = true;
            return true;
        }
        if (i == 2) {
            w();
            this.Q = true;
            return true;
        }
        if (i == 5) {
            w();
            this.R = true;
            return true;
        }
        if (i == 10) {
            w();
            this.U = true;
            return true;
        }
        if (i == 108) {
            w();
            this.S = true;
            return true;
        }
        if (i != 109) {
            return this.f.requestFeature(i);
        }
        w();
        this.T = true;
        return true;
    }

    public final boolean d(boolean z) {
        Object obj;
        boolean z2 = false;
        if (this.d0) {
            return false;
        }
        int i = this.f0;
        if (i == -100) {
            i = oq.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            dld.b("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        wq wqVar = this.k0;
                        if (wqVar == null) {
                            wqVar = new wq(this, context);
                            this.k0 = wqVar;
                        }
                        i2 = wqVar.e();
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
            sq.b(configuration2);
        } else {
            so6.b(rq.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!m5h.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            m5h.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        m5h.h = true;
                    }
                    Field field = m5h.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!m5h.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    m5h.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                m5h.b = true;
                            }
                            Field field2 = m5h.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                m5h.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!m5h.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            m5h.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        m5h.b = true;
                    }
                    Field field3 = m5h.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        m5h.a(obj2);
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
            wq wqVar2 = this.j0;
            if (wqVar2 != null) {
                wqVar2.c();
            }
        }
        wq wqVar3 = this.k0;
        if (i == 3) {
            if (wqVar3 == null) {
                wqVar3 = new wq(this, context);
                this.k0 = wqVar3;
            }
            wqVar3.l();
        } else if (wqVar3 != null) {
            wqVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            dld.b("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof vq) {
            dld.b("AppCompat has already installed itself into the Window");
            return;
        }
        vq vqVar = new vq(this, callback);
        this.h = vqVar;
        window.setCallback(vqVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, v0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            er a = er.a();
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
            uq.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.t0 = null;
        }
        this.s0 = null;
        x();
    }

    public final void f(int i, zq zqVar, hf7 hf7Var) {
        if (hf7Var == null) {
            if (zqVar == null && i >= 0) {
                zq[] zqVarArr = this.Y;
                if (i < zqVarArr.length) {
                    zqVar = zqVarArr[i];
                }
            }
            if (zqVar != null) {
                hf7Var = zqVar.h;
            }
        }
        if ((zqVar == null || zqVar.m) && !this.d0) {
            vq vqVar = this.h;
            Window.Callback callback = this.f.getCallback();
            vqVar.getClass();
            try {
                vqVar.d = true;
                callback.onPanelClosed(i, hf7Var);
            } finally {
                vqVar.d = false;
            }
        }
    }

    public final void g(hf7 hf7Var) {
        e9 e9Var;
        if (this.X) {
            return;
        }
        this.X = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((m1e) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
            e9Var.d();
            b9 b9Var = e9Var.N;
            if (b9Var != null && b9Var.b()) {
                b9Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            callback.onPanelClosed(e38.s1, hf7Var);
        }
        this.X = false;
    }

    public final void h(zq zqVar, boolean z) {
        yq yqVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        e9 e9Var;
        if (z && zqVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((m1e) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (e9Var = actionMenuView.N) != null && e9Var.f()) {
                g(zqVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && zqVar.m && (yqVar = zqVar.e) != null) {
            windowManager.removeView(yqVar);
            if (z) {
                f(zqVar.a, zqVar, null);
            }
        }
        zqVar.k = false;
        zqVar.l = false;
        zqVar.m = false;
        zqVar.f = null;
        zqVar.n = true;
        if (this.Z == zqVar) {
            this.Z = null;
        }
        if (zqVar.a == 0) {
            x();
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
        cr crVar = this.d;
        if ((!(crVar instanceof ia6) && !g19.B(crVar)) || (decorView = this.f.getDecorView()) == null || !sne.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                vq vqVar = this.h;
                Window.Callback callback = this.f.getCallback();
                vqVar.getClass();
                try {
                    vqVar.c = true;
                } finally {
                    vqVar.c = false;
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
                        zq o = o(0);
                        if (!o.m) {
                            v(o, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.y == null) {
                        zq o2 = o(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((m1e) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((m1e) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (e9Var = actionMenuView2.N) == null || !e9Var.f()) {
                                    if (!this.d0 && v(o2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((m1e) actionBarOverlayLayout3.e).a.a;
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
                                    ActionMenuView actionMenuView4 = ((m1e) actionBarOverlayLayout4.e).a.a;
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
                                    z2 = v(o2, keyEvent);
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    t(o2, keyEvent);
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
        zq o = o(i);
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
            zq o2 = o(0);
            o2.k = false;
            v(o2, null);
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        if (this.M) {
            return;
        }
        Context context = this.e;
        int[] iArr = lj9.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(e38.B1)) {
            obtainStyledAttributes.recycle();
            dld.b("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(e38.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(e38.B1, false)) {
            c(e38.s1);
        }
        if (obtainStyledAttributes.getBoolean(e38.C1, false)) {
            c(e38.t1);
        }
        if (obtainStyledAttributes.getBoolean(e38.D1, false)) {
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
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new o13(context, typedValue.resourceId) : context).inflate(org.telegram.messenger.beta.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.T) {
                this.s.d(e38.t1);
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
        xv6 xv6Var = new xv6(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(viewGroup, xv6Var);
        if (this.s == null) {
            this.O = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = ppe.a;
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
        contentFrameLayout.setAttachListener(new mgf(this, b));
        this.N = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                a9f a9fVar = this.n;
                if (a9fVar != null) {
                    m1e m1eVar = (m1e) a9fVar.e;
                    if (!m1eVar.g) {
                        Toolbar toolbar = m1eVar.a;
                        m1eVar.h = charSequence;
                        if ((m1eVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (m1eVar.g) {
                                sne.m(toolbar.getRootView(), charSequence);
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
        WeakHashMap weakHashMap2 = sne.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(e38.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(e38.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(e38.G1)) {
            obtainStyledAttributes2.getValue(e38.G1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(e38.E1)) {
            obtainStyledAttributes2.getValue(e38.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(e38.F1)) {
            obtainStyledAttributes2.getValue(e38.F1, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.M = true;
        zq o = o(0);
        if (this.d0 || o.h != null) {
            return;
        }
        q(e38.s1);
    }

    public final void l() {
        if (this.f != null) {
            return;
        }
        dld.b("We have not been given a Window");
    }

    public final Context m() {
        Context context;
        a9f p = p();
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

    public final xq n(Context context) {
        wq wqVar = this.j0;
        if (wqVar == null) {
            sh8 sh8Var = sh8.e;
            if (sh8Var == null) {
                Context applicationContext = context.getApplicationContext();
                sh8Var = new sh8(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                sh8.e = sh8Var;
            }
            wqVar = new wq(this, sh8Var);
            this.j0 = wqVar;
        }
        return wqVar;
    }

    public final zq o(int i) {
        zq[] zqVarArr = this.Y;
        if (zqVarArr == null || zqVarArr.length <= i) {
            zq[] zqVarArr2 = new zq[i + 1];
            if (zqVarArr != null) {
                System.arraycopy(zqVarArr, 0, zqVarArr2, 0, zqVarArr.length);
            }
            this.Y = zqVarArr2;
            zqVarArr = zqVarArr2;
        }
        zq zqVar = zqVarArr[i];
        if (zqVar != null) {
            return zqVar;
        }
        zq zqVar2 = new zq();
        zqVar2.a = i;
        zqVar2.n = false;
        zqVarArr[i] = zqVar2;
        return zqVar2;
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
        View orVar;
        bt btVar = this.r0;
        View view2 = null;
        if (btVar == null) {
            int[] iArr = lj9.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(e38.A1);
            if (string == null) {
                btVar = new bt();
                this.r0 = btVar;
            } else {
                try {
                    bt btVar2 = (bt) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.r0 = btVar2;
                    btVar = btVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    btVar = new bt();
                    this.r0 = btVar;
                }
            }
        }
        int i = tie.a;
        btVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lj9.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context o13Var = (resourceId == 0 || ((context instanceof o13) && ((o13) context).a == resourceId)) ? context : new o13(context, resourceId);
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
                orVar = new or(o13Var, attributeSet);
                break;
            case 1:
                orVar = new mq(o13Var, attributeSet);
                break;
            case 2:
                orVar = new lr(o13Var, attributeSet);
                break;
            case 3:
                orVar = new rs(o13Var, attributeSet);
                break;
            case 4:
                orVar = new ir(o13Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                orVar = new qr(o13Var, attributeSet);
                break;
            case 6:
                orVar = new es(o13Var, attributeSet);
                break;
            case 7:
                orVar = new nr(o13Var, attributeSet);
                break;
            case '\b':
                orVar = new zs(o13Var, attributeSet);
                break;
            case '\t':
                orVar = new kr(o13Var, attributeSet, 0);
                break;
            case '\n':
                orVar = new jq(o13Var, attributeSet);
                break;
            case 11:
                orVar = new lq(o13Var, attributeSet);
                break;
            case '\f':
                orVar = new gr(o13Var, attributeSet);
                break;
            case '\r':
                orVar = new kq(o13Var, attributeSet);
                break;
            default:
                orVar = null;
                break;
        }
        if (orVar == null && context != o13Var) {
            Object[] objArr = btVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = o13Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = bt.g;
                        if (i2 < 3) {
                            View a = btVar.a(o13Var, str, strArr[i2]);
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
                    View a2 = btVar.a(o13Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            orVar = view2;
        }
        if (orVar != null) {
            Context context3 = orVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = sne.a;
                if (orVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, bt.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        orVar.setOnClickListener(new at(orVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = o13Var.obtainStyledAttributes(attributeSet, bt.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = sne.a;
                    new gne(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(orVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = o13Var.obtainStyledAttributes(attributeSet, bt.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    sne.m(orVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = o13Var.obtainStyledAttributes(attributeSet, bt.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = sne.a;
                    new gne(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(orVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return orVar;
    }

    public final a9f p() {
        a9f a9fVar;
        k();
        if (this.S && (a9fVar = this.n) == null) {
            cr crVar = this.d;
            if (g19.B(crVar)) {
                a9fVar = new a9f(crVar);
                this.n = a9fVar;
            }
            if (a9fVar != null) {
                a9fVar.c(this.o0);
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
        WeakHashMap weakHashMap = sne.a;
        decorView.postOnAnimation(this.n0);
        this.l0 = true;
    }

    public final boolean r() {
        af3 af3Var;
        h1e h1eVar;
        boolean z = this.a0;
        this.a0 = false;
        zq o = o(0);
        if (!o.m) {
            i9 i9Var = this.y;
            if (i9Var != null) {
                i9Var.b();
                return true;
            }
            a9f p = p();
            if (p == null || (af3Var = p.e) == null || (h1eVar = ((m1e) af3Var).a.i0) == null || h1eVar.b == null) {
                return false;
            }
            h1e h1eVar2 = ((m1e) af3Var).a.i0;
            lf7 lf7Var = h1eVar2 == null ? null : h1eVar2.b;
            if (lf7Var != null) {
                lf7Var.collapseActionView();
            }
        } else if (!z) {
            h(o, true);
            return true;
        }
        return true;
    }

    @Override // ff7
    public final boolean s(hf7 hf7Var, MenuItem menuItem) {
        zq zqVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            hf7 k = hf7Var.k();
            zq[] zqVarArr = this.Y;
            int length = zqVarArr != null ? zqVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    zqVar = zqVarArr[i];
                    if (zqVar != null && zqVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    zqVar = null;
                    break;
                }
            }
            if (zqVar != null) {
                return callback.onMenuItemSelected(zqVar.a, menuItem);
            }
        }
        return false;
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
    public final void t(zq zqVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = zqVar.m;
        int i2 = zqVar.a;
        if (z || this.d0) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, zqVar.h)) {
            h(zqVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !v(zqVar, keyEvent)) {
            return;
        }
        yq yqVar = zqVar.e;
        if (yqVar != null) {
            boolean z2 = zqVar.n;
            if (!z2) {
                View view = zqVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    zqVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = zqVar.c;
                    layoutParams2.windowAnimations = zqVar.d;
                    windowManager.addView(zqVar.e, layoutParams2);
                    zqVar.m = true;
                    if (i2 == 0) {
                        x();
                        return;
                    }
                    return;
                }
                i = -2;
                zqVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = zqVar.c;
                layoutParams22.windowAnimations = zqVar.d;
                windowManager.addView(zqVar.e, layoutParams22);
                zqVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && yqVar.getChildCount() > 0) {
                zqVar.e.removeAllViews();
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
            o13 o13Var = new o13(m, 0);
            o13Var.getTheme().setTo(newTheme);
            zqVar.j = o13Var;
            TypedArray obtainStyledAttributes = o13Var.obtainStyledAttributes(lj9.j);
            zqVar.b = obtainStyledAttributes.getResourceId(86, 0);
            zqVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            zqVar.e = new yq(this, zqVar.j);
            zqVar.c = (byte) 81;
        }
        View view2 = zqVar.g;
        if (view2 == null) {
            if (zqVar.h != null) {
                kb5 kb5Var = this.x;
                if (kb5Var == null) {
                    kb5Var = new kb5(this);
                    this.x = kb5Var;
                }
                if (zqVar.i == null) {
                    mk6 mk6Var = new mk6(zqVar.j);
                    zqVar.i = mk6Var;
                    mk6Var.e = kb5Var;
                    hf7 hf7Var = zqVar.h;
                    hf7Var.b(mk6Var, hf7Var.a);
                }
                mk6 mk6Var2 = zqVar.i;
                yq yqVar2 = zqVar.e;
                if (mk6Var2.d == null) {
                    mk6Var2.d = (ExpandedMenuView) mk6Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) yqVar2, false);
                    lk6 lk6Var = mk6Var2.f;
                    if (lk6Var == null) {
                        lk6Var = new lk6(mk6Var2);
                        mk6Var2.f = lk6Var;
                    }
                    mk6Var2.d.setAdapter((ListAdapter) lk6Var);
                    mk6Var2.d.setOnItemClickListener(mk6Var2);
                }
                ExpandedMenuView expandedMenuView = mk6Var2.d;
                zqVar.f = expandedMenuView;
            }
            zqVar.n = true;
        }
        zqVar.f = view2;
        if (zqVar.f != null) {
            if (zqVar.g == null) {
                mk6 mk6Var3 = zqVar.i;
                lk6 lk6Var2 = mk6Var3.f;
                if (lk6Var2 == null) {
                    lk6Var2 = new lk6(mk6Var3);
                    mk6Var3.f = lk6Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = zqVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            zqVar.e.setBackgroundResource(zqVar.b);
            ViewParent parent = zqVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(zqVar.f);
            }
            zqVar.e.addView(zqVar.f, layoutParams3);
            if (!zqVar.f.hasFocus()) {
                zqVar.f.requestFocus();
            }
            i = -2;
            zqVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = zqVar.c;
            layoutParams222.windowAnimations = zqVar.d;
            windowManager.addView(zqVar.e, layoutParams222);
            zqVar.m = true;
            if (i2 == 0) {
            }
        }
        zqVar.n = true;
    }

    public final boolean u(zq zqVar, int i, KeyEvent keyEvent) {
        hf7 hf7Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((zqVar.k || v(zqVar, keyEvent)) && (hf7Var = zqVar.h) != null) {
            return hf7Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.f() != false) goto L20;
     */
    @Override // ff7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0(hf7 hf7Var) {
        ActionMenuView actionMenuView;
        e9 e9Var;
        e9 e9Var2;
        e9 e9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((m1e) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((m1e) actionBarOverlayLayout2.e).a.a;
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
                ActionMenuView actionMenuView3 = ((m1e) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (e9Var2 = actionMenuView3.N) != null && e9Var2.f()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((m1e) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (e9Var3 = actionMenuView4.N) != null) {
                        e9Var3.d();
                    }
                    if (this.d0) {
                        return;
                    }
                    callback.onPanelClosed(e38.s1, o(0).h);
                    return;
                }
                if (callback == null || this.d0) {
                    return;
                }
                if (this.l0 && (this.m0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    pq pqVar = this.n0;
                    decorView.removeCallbacks(pqVar);
                    pqVar.run();
                }
                zq o = o(0);
                hf7 hf7Var2 = o.h;
                if (hf7Var2 == null || o.o || !callback.onPreparePanel(0, o.g, hf7Var2)) {
                    return;
                }
                callback.onMenuOpened(e38.s1, o.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((m1e) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (e9Var = actionMenuView5.N) == null) {
                    return;
                }
                e9Var.l();
                return;
            }
        }
        zq o2 = o(0);
        o2.n = true;
        h(o2, false);
        t(o2, null);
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
    public final boolean v(zq zqVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.d0) {
            boolean z = zqVar.k;
            int i = zqVar.a;
            if (z) {
                return true;
            }
            zq zqVar2 = this.Z;
            if (zqVar2 != null && zqVar2 != zqVar) {
                h(zqVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                zqVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((m1e) actionBarOverlayLayout4.e).l = true;
            }
            if (zqVar.g == null) {
                hf7 hf7Var = zqVar.h;
                if (hf7Var == null) {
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
                            o13 o13Var = new o13(context, 0);
                            o13Var.getTheme().setTo(theme);
                            context = o13Var;
                        }
                    }
                    hf7 hf7Var2 = new hf7(context);
                    hf7Var2.e = this;
                    hf7 hf7Var3 = zqVar.h;
                    if (hf7Var2 != hf7Var3) {
                        if (hf7Var3 != null) {
                            hf7Var3.r(zqVar.i);
                        }
                        zqVar.h = hf7Var2;
                        mk6 mk6Var = zqVar.i;
                        if (mk6Var != null) {
                            hf7Var2.b(mk6Var, hf7Var2.a);
                        }
                    }
                    hf7Var = zqVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    g4a g4aVar = this.w;
                    if (g4aVar == null) {
                        g4aVar = new g4a((Object) this, (byte) 5);
                        this.w = g4aVar;
                    }
                    actionBarOverlayLayout2.f(hf7Var, g4aVar);
                }
                zqVar.h.w();
                if (callback.onCreatePanelMenu(i, zqVar.h)) {
                    zqVar.o = false;
                    zqVar.h.w();
                    Bundle bundle = zqVar.p;
                    if (bundle != null) {
                        zqVar.h.s(bundle);
                        zqVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, zqVar.g, zqVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                            actionBarOverlayLayout3.f(null, this.w);
                        }
                        zqVar.h.v();
                        return false;
                    }
                    zqVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    zqVar.h.v();
                } else {
                    hf7 hf7Var4 = zqVar.h;
                    if (hf7Var4 != null) {
                        if (hf7Var4 != null) {
                            hf7Var4.r(zqVar.i);
                        }
                        zqVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.s) != null) {
                        actionBarOverlayLayout.f(null, this.w);
                    }
                }
            }
            zqVar.k = true;
            zqVar.l = false;
            this.Z = zqVar;
            return true;
        }
        return false;
    }

    public final void w() {
        if (this.M) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void x() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.s0 != null && (o(0).m || this.y != null)) {
                z = true;
            }
            OnBackInvokedCallback onBackInvokedCallback = this.t0;
            if (z) {
                if (onBackInvokedCallback == null) {
                    this.t0 = uq.b(this.s0, this);
                }
            } else if (onBackInvokedCallback != null) {
                uq.c(this.s0, onBackInvokedCallback);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

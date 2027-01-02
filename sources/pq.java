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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pq extends dq implements d37, LayoutInflater.Factory2 {
    public static final cka u0 = new cka(0);
    public static final int[] v0 = {R.attr.windowBackground};
    public static final boolean w0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView H;
    public PopupWindow I;
    public eq J;
    public wrf K;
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
    public oq[] Y;
    public oq Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final rq d;
    public boolean d0;
    public final Context e;
    public Configuration e0;
    public Window f;
    public final int f0;
    public int g0;
    public kq h;
    public int h0;
    public boolean i0;
    public lq j0;
    public lq k0;
    public boolean l0;
    public int m0;
    public pag n;
    public final eq n0;
    public boolean o0;
    public Rect p0;
    public Rect q0;
    public CharSequence r;
    public qs r0;
    public ActionBarOverlayLayout s;
    public OnBackInvokedDispatcher s0;
    public OnBackInvokedCallback t0;
    public mm9 w;
    public t25 x;
    public i9 y;

    public pq(rq rqVar, rq rqVar2) {
        Context context = rqVar.getContext();
        Window window = rqVar.getWindow();
        this.K = null;
        this.L = true;
        this.f0 = -100;
        this.n0 = new eq(this, (byte) 0);
        this.e = context;
        this.d = rqVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.f0 == -100) {
            String name = this.d.getClass().getName();
            cka ckaVar = u0;
            Integer num = (Integer) ckaVar.get(name);
            if (num != null) {
                this.f0 = num.intValue();
                ckaVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        tq.c();
    }

    @Override // dq
    public final void a() {
        this.b0 = true;
        d(false);
        m();
        this.e0 = new Configuration(this.e.getResources().getConfiguration());
        this.c0 = true;
    }

    @Override // dq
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
            i = dq.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            fce.b("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        lq lqVar = this.k0;
                        if (lqVar == null) {
                            lqVar = new lq(this, context);
                            this.k0 = lqVar;
                        }
                        i2 = lqVar.e();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    i2 = o(context).e();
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
            hq.b(configuration2);
        } else {
            od6.b(gq.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!b8i.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            b8i.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        b8i.h = true;
                    }
                    Field field = b8i.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!b8i.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    b8i.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                b8i.b = true;
                            }
                            Field field2 = b8i.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                b8i.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!b8i.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            b8i.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        b8i.b = true;
                    }
                    Field field3 = b8i.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        b8i.a(obj2);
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
            o(context).l();
        } else {
            lq lqVar2 = this.j0;
            if (lqVar2 != null) {
                lqVar2.c();
            }
        }
        lq lqVar3 = this.k0;
        if (i == 3) {
            if (lqVar3 == null) {
                lqVar3 = new lq(this, context);
                this.k0 = lqVar3;
            }
            lqVar3.l();
        } else if (lqVar3 != null) {
            lqVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            fce.b("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof kq) {
            fce.b("AppCompat has already installed itself into the Window");
            return;
        }
        kq kqVar = new kq(this, callback);
        this.h = kqVar;
        window.setCallback(kqVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, v0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            tq a = tq.a();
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
            jq.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.t0 = null;
        }
        this.s0 = null;
        x();
    }

    public final void f(int i, oq oqVar, f37 f37Var) {
        if (f37Var == null) {
            if (oqVar == null && i >= 0) {
                oq[] oqVarArr = this.Y;
                if (i < oqVarArr.length) {
                    oqVar = oqVarArr[i];
                }
            }
            if (oqVar != null) {
                f37Var = oqVar.h;
            }
        }
        if ((oqVar == null || oqVar.m) && !this.d0) {
            kq kqVar = this.h;
            Window.Callback callback = this.f.getCallback();
            kqVar.getClass();
            try {
                kqVar.d = true;
                callback.onPanelClosed(i, f37Var);
            } finally {
                kqVar.d = false;
            }
        }
    }

    public final void g(f37 f37Var) {
        e9 e9Var;
        if (this.X) {
            return;
        }
        this.X = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((n4f) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
            e9Var.e();
            b9 b9Var = e9Var.N;
            if (b9Var != null && b9Var.b()) {
                b9Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            callback.onPanelClosed(jq7.s1, f37Var);
        }
        this.X = false;
    }

    public final void h(oq oqVar, boolean z) {
        nq nqVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        e9 e9Var;
        if (z && oqVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((n4f) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (e9Var = actionMenuView.N) != null && e9Var.j()) {
                g(oqVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && oqVar.m && (nqVar = oqVar.e) != null) {
            windowManager.removeView(nqVar);
            if (z) {
                f(oqVar.a, oqVar, null);
            }
        }
        oqVar.k = false;
        oqVar.l = false;
        oqVar.m = false;
        oqVar.f = null;
        oqVar.n = true;
        if (this.Z == oqVar) {
            this.Z = null;
        }
        if (oqVar.a == 0) {
            x();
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
        e9 e9Var;
        rq rqVar = this.d;
        if ((!(rqVar instanceof zy5) && !qm8.B(rqVar)) || (decorView = this.f.getDecorView()) == null || !eqf.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                kq kqVar = this.h;
                Window.Callback callback = this.f.getCallback();
                kqVar.getClass();
                try {
                    kqVar.c = true;
                } finally {
                    kqVar.c = false;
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
                        oq p = p(0);
                        if (!p.m) {
                            v(p, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.y == null) {
                        oq p2 = p(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((n4f) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((n4f) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (e9Var = actionMenuView2.N) == null || !e9Var.j()) {
                                    if (!this.d0 && v(p2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((n4f) actionBarOverlayLayout3.e).a.a;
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
                                    ActionMenuView actionMenuView4 = ((n4f) actionBarOverlayLayout4.e).a.a;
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
                        boolean z3 = p2.m;
                        if (z3 || p2.l) {
                            h(p2, true);
                            z = z3;
                            if (z) {
                            }
                        } else {
                            if (p2.k) {
                                if (p2.o) {
                                    p2.k = false;
                                    z2 = v(p2, keyEvent);
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    t(p2, keyEvent);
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
            if (!s()) {
                return false;
            }
        }
        return true;
    }

    @Override // d37
    public final boolean j(f37 f37Var, MenuItem menuItem) {
        oq oqVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            f37 k = f37Var.k();
            oq[] oqVarArr = this.Y;
            int length = oqVarArr != null ? oqVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    oqVar = oqVarArr[i];
                    if (oqVar != null && oqVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    oqVar = null;
                    break;
                }
            }
            if (oqVar != null) {
                return callback.onMenuItemSelected(oqVar.a, menuItem);
            }
        }
        return false;
    }

    public final void k(int i) {
        oq p = p(i);
        if (p.h != null) {
            Bundle bundle = new Bundle();
            p.h.t(bundle);
            if (bundle.size() > 0) {
                p.p = bundle;
            }
            p.h.w();
            p.h.clear();
        }
        p.o = true;
        p.n = true;
        if ((i == 108 || i == 0) && this.s != null) {
            oq p2 = p(0);
            p2.k = false;
            v(p2, null);
        }
    }

    public final void l() {
        ViewGroup viewGroup;
        if (this.M) {
            return;
        }
        Context context = this.e;
        int[] iArr = i39.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(jq7.B1)) {
            obtainStyledAttributes.recycle();
            fce.b("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(jq7.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(jq7.B1, false)) {
            c(jq7.s1);
        }
        if (obtainStyledAttributes.getBoolean(jq7.C1, false)) {
            c(jq7.t1);
        }
        if (obtainStyledAttributes.getBoolean(jq7.D1, false)) {
            c(10);
        }
        this.V = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        m();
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
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new hw2(context, typedValue.resourceId) : context).inflate(org.telegram.messenger.beta.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.T) {
                this.s.d(jq7.t1);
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
        pk6 pk6Var = new pk6(this, (byte) 3);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(viewGroup, pk6Var);
        if (this.s == null) {
            this.O = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = csf.a;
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
        contentFrameLayout.setAttachListener(new yhg(this, b));
        this.N = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                pag pagVar = this.n;
                if (pagVar != null) {
                    n4f n4fVar = (n4f) pagVar.e;
                    if (!n4fVar.g) {
                        Toolbar toolbar = n4fVar.a;
                        n4fVar.h = charSequence;
                        if ((n4fVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (n4fVar.g) {
                                eqf.m(toolbar.getRootView(), charSequence);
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
        WeakHashMap weakHashMap2 = eqf.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(jq7.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(jq7.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(jq7.G1)) {
            obtainStyledAttributes2.getValue(jq7.G1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(jq7.E1)) {
            obtainStyledAttributes2.getValue(jq7.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(jq7.F1)) {
            obtainStyledAttributes2.getValue(jq7.F1, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.M = true;
        oq p = p(0);
        if (this.d0 || p.h != null) {
            return;
        }
        r(jq7.s1);
    }

    public final void m() {
        if (this.f != null) {
            return;
        }
        fce.b("We have not been given a Window");
    }

    public final Context n() {
        Context context;
        pag q = q();
        if (q != null) {
            if (q.b == null) {
                TypedValue typedValue = new TypedValue();
                q.a.getTheme().resolveAttribute(org.telegram.messenger.beta.R.attr.actionBarWidgetTheme, typedValue, true);
                int i = typedValue.resourceId;
                if (i != 0) {
                    q.b = new ContextThemeWrapper(q.a, i);
                } else {
                    q.b = q.a;
                }
            }
            context = q.b;
        } else {
            context = null;
        }
        return context == null ? this.e : context;
    }

    public final mq o(Context context) {
        lq lqVar = this.j0;
        if (lqVar == null) {
            lu6 lu6Var = lu6.e;
            if (lu6Var == null) {
                Context applicationContext = context.getApplicationContext();
                lu6Var = new lu6(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                lu6.e = lu6Var;
            }
            lqVar = new lq(this, lu6Var);
            this.j0 = lqVar;
        }
        return lqVar;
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
        View drVar;
        qs qsVar = this.r0;
        View view2 = null;
        if (qsVar == null) {
            int[] iArr = i39.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(jq7.A1);
            if (string == null) {
                qsVar = new qs();
                this.r0 = qsVar;
            } else {
                try {
                    qs qsVar2 = (qs) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.r0 = qsVar2;
                    qsVar = qsVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    qsVar = new qs();
                    this.r0 = qsVar;
                }
            }
        }
        int i = zkf.a;
        qsVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i39.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context hw2Var = (resourceId == 0 || ((context instanceof hw2) && ((hw2) context).a == resourceId)) ? context : new hw2(context, resourceId);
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
                drVar = new dr(hw2Var, attributeSet);
                break;
            case 1:
                drVar = new bq(hw2Var, attributeSet);
                break;
            case 2:
                drVar = new ar(hw2Var, attributeSet);
                break;
            case 3:
                drVar = new gs(hw2Var, attributeSet);
                break;
            case 4:
                drVar = new xq(hw2Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                drVar = new fr(hw2Var, attributeSet);
                break;
            case 6:
                drVar = new tr(hw2Var, attributeSet);
                break;
            case 7:
                drVar = new cr(hw2Var, attributeSet);
                break;
            case '\b':
                drVar = new os(hw2Var, attributeSet);
                break;
            case '\t':
                drVar = new zq(hw2Var, attributeSet, 0);
                break;
            case '\n':
                drVar = new yp(hw2Var, attributeSet);
                break;
            case 11:
                drVar = new aq(hw2Var, attributeSet);
                break;
            case '\f':
                drVar = new vq(hw2Var, attributeSet);
                break;
            case '\r':
                drVar = new zp(hw2Var, attributeSet);
                break;
            default:
                drVar = null;
                break;
        }
        if (drVar == null && context != hw2Var) {
            Object[] objArr = qsVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = hw2Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = qs.g;
                        if (i2 < 3) {
                            View a = qsVar.a(hw2Var, str, strArr[i2]);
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
                    View a2 = qsVar.a(hw2Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            drVar = view2;
        }
        if (drVar != null) {
            Context context3 = drVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = eqf.a;
                if (drVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, qs.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        drVar.setOnClickListener(new ps(drVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = hw2Var.obtainStyledAttributes(attributeSet, qs.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = eqf.a;
                    new spf(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(drVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = hw2Var.obtainStyledAttributes(attributeSet, qs.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    eqf.m(drVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = hw2Var.obtainStyledAttributes(attributeSet, qs.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = eqf.a;
                    new spf(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(drVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return drVar;
    }

    public final oq p(int i) {
        oq[] oqVarArr = this.Y;
        if (oqVarArr == null || oqVarArr.length <= i) {
            oq[] oqVarArr2 = new oq[i + 1];
            if (oqVarArr != null) {
                System.arraycopy(oqVarArr, 0, oqVarArr2, 0, oqVarArr.length);
            }
            this.Y = oqVarArr2;
            oqVarArr = oqVarArr2;
        }
        oq oqVar = oqVarArr[i];
        if (oqVar != null) {
            return oqVar;
        }
        oq oqVar2 = new oq();
        oqVar2.a = i;
        oqVar2.n = false;
        oqVarArr[i] = oqVar2;
        return oqVar2;
    }

    public final pag q() {
        pag pagVar;
        l();
        if (this.S && (pagVar = this.n) == null) {
            rq rqVar = this.d;
            if (qm8.B(rqVar)) {
                pagVar = new pag(rqVar);
                this.n = pagVar;
            }
            if (pagVar != null) {
                pagVar.c(this.o0);
            }
        }
        return this.n;
    }

    public final void r(int i) {
        this.m0 |= 1 << i;
        if (this.l0) {
            return;
        }
        View decorView = this.f.getDecorView();
        WeakHashMap weakHashMap = eqf.a;
        decorView.postOnAnimation(this.n0);
        this.l0 = true;
    }

    public final boolean s() {
        k93 k93Var;
        i4f i4fVar;
        boolean z = this.a0;
        this.a0 = false;
        oq p = p(0);
        if (!p.m) {
            i9 i9Var = this.y;
            if (i9Var != null) {
                i9Var.b();
                return true;
            }
            pag q = q();
            if (q == null || (k93Var = q.e) == null || (i4fVar = ((n4f) k93Var).a.i0) == null || i4fVar.b == null) {
                return false;
            }
            i4f i4fVar2 = ((n4f) k93Var).a.i0;
            j37 j37Var = i4fVar2 == null ? null : i4fVar2.b;
            if (j37Var != null) {
                j37Var.collapseActionView();
            }
        } else if (!z) {
            h(p, true);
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
    public final void t(oq oqVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = oqVar.m;
        int i2 = oqVar.a;
        if (z || this.d0) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, oqVar.h)) {
            h(oqVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !v(oqVar, keyEvent)) {
            return;
        }
        nq nqVar = oqVar.e;
        if (nqVar != null) {
            boolean z2 = oqVar.n;
            if (!z2) {
                View view = oqVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    oqVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = oqVar.c;
                    layoutParams2.windowAnimations = oqVar.d;
                    windowManager.addView(oqVar.e, layoutParams2);
                    oqVar.m = true;
                    if (i2 == 0) {
                        x();
                        return;
                    }
                    return;
                }
                i = -2;
                oqVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = oqVar.c;
                layoutParams22.windowAnimations = oqVar.d;
                windowManager.addView(oqVar.e, layoutParams22);
                oqVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && nqVar.getChildCount() > 0) {
                oqVar.e.removeAllViews();
            }
        } else {
            Context n = n();
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = n.getResources().newTheme();
            newTheme.setTo(n.getTheme());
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
            hw2 hw2Var = new hw2(n, 0);
            hw2Var.getTheme().setTo(newTheme);
            oqVar.j = hw2Var;
            TypedArray obtainStyledAttributes = hw2Var.obtainStyledAttributes(i39.j);
            oqVar.b = obtainStyledAttributes.getResourceId(86, 0);
            oqVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            oqVar.e = new nq(this, oqVar.j);
            oqVar.c = (byte) 81;
        }
        View view2 = oqVar.g;
        if (view2 == null) {
            if (oqVar.h != null) {
                t25 t25Var = this.x;
                if (t25Var == null) {
                    t25Var = new t25(this);
                    this.x = t25Var;
                }
                if (oqVar.i == null) {
                    u86 u86Var = new u86(oqVar.j);
                    oqVar.i = u86Var;
                    u86Var.e = t25Var;
                    f37 f37Var = oqVar.h;
                    f37Var.b(u86Var, f37Var.a);
                }
                u86 u86Var2 = oqVar.i;
                nq nqVar2 = oqVar.e;
                if (u86Var2.d == null) {
                    u86Var2.d = (ExpandedMenuView) u86Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) nqVar2, false);
                    t86 t86Var = u86Var2.f;
                    if (t86Var == null) {
                        t86Var = new t86(u86Var2);
                        u86Var2.f = t86Var;
                    }
                    u86Var2.d.setAdapter((ListAdapter) t86Var);
                    u86Var2.d.setOnItemClickListener(u86Var2);
                }
                ExpandedMenuView expandedMenuView = u86Var2.d;
                oqVar.f = expandedMenuView;
            }
            oqVar.n = true;
        }
        oqVar.f = view2;
        if (oqVar.f != null) {
            if (oqVar.g == null) {
                u86 u86Var3 = oqVar.i;
                t86 t86Var2 = u86Var3.f;
                if (t86Var2 == null) {
                    t86Var2 = new t86(u86Var3);
                    u86Var3.f = t86Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = oqVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            oqVar.e.setBackgroundResource(oqVar.b);
            ViewParent parent = oqVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(oqVar.f);
            }
            oqVar.e.addView(oqVar.f, layoutParams3);
            if (!oqVar.f.hasFocus()) {
                oqVar.f.requestFocus();
            }
            i = -2;
            oqVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = oqVar.c;
            layoutParams222.windowAnimations = oqVar.d;
            windowManager.addView(oqVar.e, layoutParams222);
            oqVar.m = true;
            if (i2 == 0) {
            }
        }
        oqVar.n = true;
    }

    public final boolean u(oq oqVar, int i, KeyEvent keyEvent) {
        f37 f37Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((oqVar.k || v(oqVar, keyEvent)) && (f37Var = oqVar.h) != null) {
            return f37Var.performShortcut(i, keyEvent, 1);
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
    public final boolean v(oq oqVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.d0) {
            boolean z = oqVar.k;
            int i = oqVar.a;
            if (z) {
                return true;
            }
            oq oqVar2 = this.Z;
            if (oqVar2 != null && oqVar2 != oqVar) {
                h(oqVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                oqVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((n4f) actionBarOverlayLayout4.e).l = true;
            }
            if (oqVar.g == null) {
                f37 f37Var = oqVar.h;
                if (f37Var == null) {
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
                            hw2 hw2Var = new hw2(context, 0);
                            hw2Var.getTheme().setTo(theme);
                            context = hw2Var;
                        }
                    }
                    f37 f37Var2 = new f37(context);
                    f37Var2.e = this;
                    f37 f37Var3 = oqVar.h;
                    if (f37Var2 != f37Var3) {
                        if (f37Var3 != null) {
                            f37Var3.r(oqVar.i);
                        }
                        oqVar.h = f37Var2;
                        u86 u86Var = oqVar.i;
                        if (u86Var != null) {
                            f37Var2.b(u86Var, f37Var2.a);
                        }
                    }
                    f37Var = oqVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    mm9 mm9Var = this.w;
                    if (mm9Var == null) {
                        mm9Var = new mm9((Object) this, (byte) 5);
                        this.w = mm9Var;
                    }
                    actionBarOverlayLayout2.f(f37Var, mm9Var);
                }
                oqVar.h.w();
                if (callback.onCreatePanelMenu(i, oqVar.h)) {
                    oqVar.o = false;
                    oqVar.h.w();
                    Bundle bundle = oqVar.p;
                    if (bundle != null) {
                        oqVar.h.s(bundle);
                        oqVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, oqVar.g, oqVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                            actionBarOverlayLayout3.f(null, this.w);
                        }
                        oqVar.h.v();
                        return false;
                    }
                    oqVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    oqVar.h.v();
                } else {
                    f37 f37Var4 = oqVar.h;
                    if (f37Var4 != null) {
                        if (f37Var4 != null) {
                            f37Var4.r(oqVar.i);
                        }
                        oqVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.s) != null) {
                        actionBarOverlayLayout.f(null, this.w);
                    }
                }
            }
            oqVar.k = true;
            oqVar.l = false;
            this.Z = oqVar;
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
            if (this.s0 != null && (p(0).m || this.y != null)) {
                z = true;
            }
            OnBackInvokedCallback onBackInvokedCallback = this.t0;
            if (z) {
                if (onBackInvokedCallback == null) {
                    this.t0 = jq.b(this.s0, this);
                }
            } else if (onBackInvokedCallback != null) {
                jq.c(this.s0, onBackInvokedCallback);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.j() != false) goto L20;
     */
    @Override // d37
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(f37 f37Var) {
        ActionMenuView actionMenuView;
        e9 e9Var;
        e9 e9Var2;
        e9 e9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((n4f) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((n4f) actionBarOverlayLayout2.e).a.a;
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
                ActionMenuView actionMenuView3 = ((n4f) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (e9Var2 = actionMenuView3.N) != null && e9Var2.j()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((n4f) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (e9Var3 = actionMenuView4.N) != null) {
                        e9Var3.e();
                    }
                    if (this.d0) {
                        return;
                    }
                    callback.onPanelClosed(jq7.s1, p(0).h);
                    return;
                }
                if (callback == null || this.d0) {
                    return;
                }
                if (this.l0 && (this.m0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    eq eqVar = this.n0;
                    decorView.removeCallbacks(eqVar);
                    eqVar.run();
                }
                oq p = p(0);
                f37 f37Var2 = p.h;
                if (f37Var2 == null || p.o || !callback.onPreparePanel(0, p.g, f37Var2)) {
                    return;
                }
                callback.onMenuOpened(jq7.s1, p.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((n4f) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (e9Var = actionMenuView5.N) == null) {
                    return;
                }
                e9Var.l();
                return;
            }
        }
        oq p2 = p(0);
        p2.n = true;
        h(p2, false);
        t(p2, null);
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

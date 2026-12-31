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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pq extends dq implements n57, LayoutInflater.Factory2 {
    public static final zoa u0 = new zoa(0);
    public static final int[] v0 = {R.attr.windowBackground};
    public static final boolean w0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView H;
    public PopupWindow I;
    public eq J;
    public yrf K;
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
    public uag n;
    public final eq n0;
    public boolean o0;
    public Rect p0;
    public Rect q0;
    public CharSequence r;
    public qs r0;
    public ActionBarOverlayLayout s;
    public OnBackInvokedDispatcher s0;
    public OnBackInvokedCallback t0;
    public tq9 w;
    public jt2 x;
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
            zoa zoaVar = u0;
            Integer num = (Integer) zoaVar.get(name);
            if (num != null) {
                this.f0 = num.intValue();
                zoaVar.remove(this.d.getClass().getName());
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
            x();
            this.W = true;
            return true;
        }
        if (i == 2) {
            x();
            this.Q = true;
            return true;
        }
        if (i == 5) {
            x();
            this.R = true;
            return true;
        }
        if (i == 10) {
            x();
            this.U = true;
            return true;
        }
        if (i == 108) {
            x();
            this.S = true;
            return true;
        }
        if (i != 109) {
            return this.f.requestFeature(i);
        }
        x();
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
                            une.b("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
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
            tf6.b(gq.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!v7i.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            v7i.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        v7i.h = true;
                    }
                    Field field = v7i.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!v7i.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    v7i.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                v7i.b = true;
                            }
                            Field field2 = v7i.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                v7i.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!v7i.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            v7i.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        v7i.b = true;
                    }
                    Field field3 = v7i.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        v7i.a(obj2);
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
            une.b("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof kq) {
            une.b("AppCompat has already installed itself into the Window");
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
        y();
    }

    @Override // n57
    public final boolean f(p57 p57Var, MenuItem menuItem) {
        oq oqVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            p57 k = p57Var.k();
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

    public final void g(int i, oq oqVar, p57 p57Var) {
        if (p57Var == null) {
            if (oqVar == null && i >= 0) {
                oq[] oqVarArr = this.Y;
                if (i < oqVarArr.length) {
                    oqVar = oqVarArr[i];
                }
            }
            if (oqVar != null) {
                p57Var = oqVar.h;
            }
        }
        if ((oqVar == null || oqVar.m) && !this.d0) {
            kq kqVar = this.h;
            Window.Callback callback = this.f.getCallback();
            kqVar.getClass();
            try {
                kqVar.d = true;
                callback.onPanelClosed(i, p57Var);
            } finally {
                kqVar.d = false;
            }
        }
    }

    public final void h(p57 p57Var) {
        e9 e9Var;
        if (this.X) {
            return;
        }
        this.X = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((j4f) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
            e9Var.e();
            b9 b9Var = e9Var.N;
            if (b9Var != null && b9Var.b()) {
                b9Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            callback.onPanelClosed(ws7.s1, p57Var);
        }
        this.X = false;
    }

    public final void i(oq oqVar, boolean z) {
        nq nqVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        e9 e9Var;
        if (z && oqVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((j4f) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (e9Var = actionMenuView.N) != null && e9Var.f()) {
                h(oqVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && oqVar.m && (nqVar = oqVar.e) != null) {
            windowManager.removeView(nqVar);
            if (z) {
                g(oqVar.a, oqVar, null);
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
            y();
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
    public final boolean j(KeyEvent keyEvent) {
        View decorView;
        boolean z;
        boolean z2;
        ActionMenuView actionMenuView;
        e9 e9Var;
        rq rqVar = this.d;
        if ((!(rqVar instanceof b16) && !qp8.B(rqVar)) || (decorView = this.f.getDecorView()) == null || !fqf.d(decorView, keyEvent)) {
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
                        oq q = q(0);
                        if (!q.m) {
                            w(q, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.y == null) {
                        oq q2 = q(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((j4f) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((j4f) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (e9Var = actionMenuView2.N) == null || !e9Var.f()) {
                                    if (!this.d0 && w(q2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((j4f) actionBarOverlayLayout3.e).a.a;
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
                                    ActionMenuView actionMenuView4 = ((j4f) actionBarOverlayLayout4.e).a.a;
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
                        boolean z3 = q2.m;
                        if (z3 || q2.l) {
                            i(q2, true);
                            z = z3;
                            if (z) {
                            }
                        } else {
                            if (q2.k) {
                                if (q2.o) {
                                    q2.k = false;
                                    z2 = w(q2, keyEvent);
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    u(q2, keyEvent);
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
            if (!t()) {
                return false;
            }
        }
        return true;
    }

    public final void k(int i) {
        oq q = q(i);
        if (q.h != null) {
            Bundle bundle = new Bundle();
            q.h.t(bundle);
            if (bundle.size() > 0) {
                q.p = bundle;
            }
            q.h.w();
            q.h.clear();
        }
        q.o = true;
        q.n = true;
        if ((i == 108 || i == 0) && this.s != null) {
            oq q2 = q(0);
            q2.k = false;
            w(q2, null);
        }
    }

    public final void l() {
        ViewGroup viewGroup;
        if (this.M) {
            return;
        }
        Context context = this.e;
        int[] iArr = v69.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(ws7.B1)) {
            obtainStyledAttributes.recycle();
            une.b("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(ws7.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(ws7.B1, false)) {
            c(ws7.s1);
        }
        if (obtainStyledAttributes.getBoolean(ws7.C1, false)) {
            c(ws7.t1);
        }
        if (obtainStyledAttributes.getBoolean(ws7.D1, false)) {
            c(10);
        }
        this.V = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        m();
        this.f.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.W) {
            viewGroup = this.U ? (ViewGroup) from.inflate(org.telegram.messenger.beta.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(org.telegram.messenger.beta.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.V) {
            viewGroup = (ViewGroup) from.inflate(org.telegram.messenger.beta.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.T = false;
            this.S = false;
        } else if (this.S) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(org.telegram.messenger.beta.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new gx2(context, typedValue.resourceId) : context).inflate(org.telegram.messenger.beta.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.T) {
                this.s.d(ws7.t1);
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
        tm6 tm6Var = new tm6(this, (byte) 3);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(viewGroup, tm6Var);
        if (this.s == null) {
            this.O = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = esf.a;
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
        contentFrameLayout.setAttachListener(new dig(this));
        this.N = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                uag uagVar = this.n;
                if (uagVar != null) {
                    j4f j4fVar = (j4f) uagVar.e;
                    if (!j4fVar.g) {
                        Toolbar toolbar = j4fVar.a;
                        j4fVar.h = charSequence;
                        if ((j4fVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (j4fVar.g) {
                                fqf.m(toolbar.getRootView(), charSequence);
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
        WeakHashMap weakHashMap2 = fqf.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(ws7.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(ws7.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(ws7.G1)) {
            obtainStyledAttributes2.getValue(ws7.G1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(ws7.E1)) {
            obtainStyledAttributes2.getValue(ws7.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(ws7.F1)) {
            obtainStyledAttributes2.getValue(ws7.F1, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.M = true;
        oq q = q(0);
        if (this.d0 || q.h != null) {
            return;
        }
        s(ws7.s1);
    }

    public final void m() {
        if (this.f != null) {
            return;
        }
        une.b("We have not been given a Window");
    }

    public final Context n() {
        Context context;
        uag r = r();
        if (r != null) {
            if (r.b == null) {
                TypedValue typedValue = new TypedValue();
                r.a.getTheme().resolveAttribute(org.telegram.messenger.beta.R.attr.actionBarWidgetTheme, typedValue, true);
                int i = typedValue.resourceId;
                if (i != 0) {
                    r.b = new ContextThemeWrapper(r.a, i);
                } else {
                    r.b = r.a;
                }
            }
            context = r.b;
        } else {
            context = null;
        }
        return context == null ? this.e : context;
    }

    public final mq o(Context context) {
        lq lqVar = this.j0;
        if (lqVar == null) {
            c27 c27Var = c27.e;
            if (c27Var == null) {
                Context applicationContext = context.getApplicationContext();
                c27Var = new c27(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                c27.e = c27Var;
            }
            lqVar = new lq(this, c27Var);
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
            int[] iArr = v69.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(ws7.A1);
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
        int i = alf.a;
        qsVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v69.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context gx2Var = (resourceId == 0 || ((context instanceof gx2) && ((gx2) context).a == resourceId)) ? context : new gx2(context, resourceId);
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
                drVar = new dr(gx2Var, attributeSet);
                break;
            case 1:
                drVar = new bq(gx2Var, attributeSet);
                break;
            case 2:
                drVar = new ar(gx2Var, attributeSet);
                break;
            case 3:
                drVar = new gs(gx2Var, attributeSet);
                break;
            case 4:
                drVar = new xq(gx2Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                drVar = new fr(gx2Var, attributeSet);
                break;
            case 6:
                drVar = new tr(gx2Var, attributeSet);
                break;
            case 7:
                drVar = new cr(gx2Var, attributeSet);
                break;
            case '\b':
                drVar = new os(gx2Var, attributeSet);
                break;
            case '\t':
                drVar = new zq(gx2Var, attributeSet, 0);
                break;
            case '\n':
                drVar = new yp(gx2Var, attributeSet);
                break;
            case 11:
                drVar = new aq(gx2Var, attributeSet);
                break;
            case '\f':
                drVar = new vq(gx2Var, attributeSet);
                break;
            case '\r':
                drVar = new zp(gx2Var, attributeSet);
                break;
            default:
                drVar = null;
                break;
        }
        if (drVar == null && context != gx2Var) {
            Object[] objArr = qsVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = gx2Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = qs.g;
                        if (i2 < 3) {
                            View a = qsVar.a(gx2Var, str, strArr[i2]);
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
                    View a2 = qsVar.a(gx2Var, str, null);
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
                WeakHashMap weakHashMap = fqf.a;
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
                TypedArray obtainStyledAttributes3 = gx2Var.obtainStyledAttributes(attributeSet, qs.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = fqf.a;
                    new tpf(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(drVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = gx2Var.obtainStyledAttributes(attributeSet, qs.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    fqf.m(drVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = gx2Var.obtainStyledAttributes(attributeSet, qs.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = fqf.a;
                    new tpf(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(drVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return drVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.f() != false) goto L20;
     */
    @Override // n57
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(p57 p57Var) {
        ActionMenuView actionMenuView;
        e9 e9Var;
        e9 e9Var2;
        e9 e9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((j4f) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((j4f) actionBarOverlayLayout2.e).a.a;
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
                ActionMenuView actionMenuView3 = ((j4f) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (e9Var2 = actionMenuView3.N) != null && e9Var2.f()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((j4f) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (e9Var3 = actionMenuView4.N) != null) {
                        e9Var3.e();
                    }
                    if (this.d0) {
                        return;
                    }
                    callback.onPanelClosed(ws7.s1, q(0).h);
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
                oq q = q(0);
                p57 p57Var2 = q.h;
                if (p57Var2 == null || q.o || !callback.onPreparePanel(0, q.g, p57Var2)) {
                    return;
                }
                callback.onMenuOpened(ws7.s1, q.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((j4f) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (e9Var = actionMenuView5.N) == null) {
                    return;
                }
                e9Var.l();
                return;
            }
        }
        oq q2 = q(0);
        q2.n = true;
        i(q2, false);
        u(q2, null);
    }

    public final oq q(int i) {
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

    public final uag r() {
        uag uagVar;
        l();
        if (this.S && (uagVar = this.n) == null) {
            rq rqVar = this.d;
            if (qp8.B(rqVar)) {
                uagVar = new uag(rqVar);
                this.n = uagVar;
            }
            if (uagVar != null) {
                uagVar.c(this.o0);
            }
        }
        return this.n;
    }

    public final void s(int i) {
        this.m0 |= 1 << i;
        if (this.l0) {
            return;
        }
        View decorView = this.f.getDecorView();
        WeakHashMap weakHashMap = fqf.a;
        decorView.postOnAnimation(this.n0);
        this.l0 = true;
    }

    public final boolean t() {
        pa3 pa3Var;
        e4f e4fVar;
        boolean z = this.a0;
        this.a0 = false;
        oq q = q(0);
        if (!q.m) {
            i9 i9Var = this.y;
            if (i9Var != null) {
                i9Var.b();
                return true;
            }
            uag r = r();
            if (r == null || (pa3Var = r.e) == null || (e4fVar = ((j4f) pa3Var).a.i0) == null || e4fVar.b == null) {
                return false;
            }
            e4f e4fVar2 = ((j4f) pa3Var).a.i0;
            t57 t57Var = e4fVar2 == null ? null : e4fVar2.b;
            if (t57Var != null) {
                t57Var.collapseActionView();
            }
        } else if (!z) {
            i(q, true);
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
    public final void u(oq oqVar, KeyEvent keyEvent) {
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
            i(oqVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !w(oqVar, keyEvent)) {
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
                        y();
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
            gx2 gx2Var = new gx2(n, 0);
            gx2Var.getTheme().setTo(newTheme);
            oqVar.j = gx2Var;
            TypedArray obtainStyledAttributes = gx2Var.obtainStyledAttributes(v69.j);
            oqVar.b = obtainStyledAttributes.getResourceId(86, 0);
            oqVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            oqVar.e = new nq(this, oqVar.j);
            oqVar.c = (byte) 81;
        }
        View view2 = oqVar.g;
        if (view2 == null) {
            if (oqVar.h != null) {
                jt2 jt2Var = this.x;
                if (jt2Var == null) {
                    jt2Var = new jt2((Object) this, (byte) 5);
                    this.x = jt2Var;
                }
                if (oqVar.i == null) {
                    xa6 xa6Var = new xa6(oqVar.j);
                    oqVar.i = xa6Var;
                    xa6Var.e = jt2Var;
                    p57 p57Var = oqVar.h;
                    p57Var.b(xa6Var, p57Var.a);
                }
                xa6 xa6Var2 = oqVar.i;
                nq nqVar2 = oqVar.e;
                if (xa6Var2.d == null) {
                    xa6Var2.d = (ExpandedMenuView) xa6Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) nqVar2, false);
                    wa6 wa6Var = xa6Var2.f;
                    if (wa6Var == null) {
                        wa6Var = new wa6(xa6Var2);
                        xa6Var2.f = wa6Var;
                    }
                    xa6Var2.d.setAdapter((ListAdapter) wa6Var);
                    xa6Var2.d.setOnItemClickListener(xa6Var2);
                }
                ExpandedMenuView expandedMenuView = xa6Var2.d;
                oqVar.f = expandedMenuView;
            }
            oqVar.n = true;
        }
        oqVar.f = view2;
        if (oqVar.f != null) {
            if (oqVar.g == null) {
                xa6 xa6Var3 = oqVar.i;
                wa6 wa6Var2 = xa6Var3.f;
                if (wa6Var2 == null) {
                    wa6Var2 = new wa6(xa6Var3);
                    xa6Var3.f = wa6Var2;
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

    public final boolean v(oq oqVar, int i, KeyEvent keyEvent) {
        p57 p57Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((oqVar.k || w(oqVar, keyEvent)) && (p57Var = oqVar.h) != null) {
            return p57Var.performShortcut(i, keyEvent, 1);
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
    public final boolean w(oq oqVar, KeyEvent keyEvent) {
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
                i(oqVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                oqVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((j4f) actionBarOverlayLayout4.e).l = true;
            }
            if (oqVar.g == null) {
                p57 p57Var = oqVar.h;
                if (p57Var == null) {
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
                            gx2 gx2Var = new gx2(context, 0);
                            gx2Var.getTheme().setTo(theme);
                            context = gx2Var;
                        }
                    }
                    p57 p57Var2 = new p57(context);
                    p57Var2.e = this;
                    p57 p57Var3 = oqVar.h;
                    if (p57Var2 != p57Var3) {
                        if (p57Var3 != null) {
                            p57Var3.r(oqVar.i);
                        }
                        oqVar.h = p57Var2;
                        xa6 xa6Var = oqVar.i;
                        if (xa6Var != null) {
                            p57Var2.b(xa6Var, p57Var2.a);
                        }
                    }
                    p57Var = oqVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    tq9 tq9Var = this.w;
                    if (tq9Var == null) {
                        tq9Var = new tq9((Object) this, (byte) 5);
                        this.w = tq9Var;
                    }
                    actionBarOverlayLayout2.f(p57Var, tq9Var);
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
                    p57 p57Var4 = oqVar.h;
                    if (p57Var4 != null) {
                        if (p57Var4 != null) {
                            p57Var4.r(oqVar.i);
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

    public final void x() {
        if (this.M) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void y() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.s0 != null && (q(0).m || this.y != null)) {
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

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

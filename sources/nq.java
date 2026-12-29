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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nq extends bq implements n97, LayoutInflater.Factory2 {
    public static final qva u0 = new qva(0);
    public static final int[] v0 = {R.attr.windowBackground};
    public static final boolean w0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView H;
    public PopupWindow I;
    public cq J;
    public ujf K;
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
    public mq[] Y;
    public mq Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final pq d;
    public boolean d0;
    public final Context e;
    public Configuration e0;
    public Window f;
    public final int f0;
    public int g0;
    public iq h;
    public int h0;
    public boolean i0;
    public jq j0;
    public jq k0;
    public boolean l0;
    public int m0;
    public e3g n;
    public final cq n0;
    public boolean o0;
    public Rect p0;
    public Rect q0;
    public CharSequence r;
    public os r0;
    public ActionBarOverlayLayout s;
    public OnBackInvokedDispatcher s0;
    public OnBackInvokedCallback t0;
    public sw9 w;
    public j75 x;
    public g9 y;

    public nq(pq pqVar, pq pqVar2) {
        Context context = pqVar.getContext();
        Window window = pqVar.getWindow();
        this.K = null;
        this.L = true;
        this.f0 = -100;
        this.n0 = new cq(this, (byte) 0);
        this.e = context;
        this.d = pqVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.f0 == -100) {
            String name = this.d.getClass().getName();
            qva qvaVar = u0;
            Integer num = (Integer) qvaVar.get(name);
            if (num != null) {
                this.f0 = num.intValue();
                qvaVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        rq.c();
    }

    @Override // bq
    public final void a() {
        this.b0 = true;
        d(false);
        m();
        this.e0 = new Configuration(this.e.getResources().getConfiguration());
        this.c0 = true;
    }

    @Override // bq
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
            i = bq.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            rfe.b("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        jq jqVar = this.k0;
                        if (jqVar == null) {
                            jqVar = new jq(this, context);
                            this.k0 = jqVar;
                        }
                        i2 = jqVar.e();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    i2 = p(context).e();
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
            fq.b(configuration2);
        } else {
            hj6.b(eq.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!uzh.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            uzh.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        uzh.h = true;
                    }
                    Field field = uzh.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!uzh.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    uzh.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                uzh.b = true;
                            }
                            Field field2 = uzh.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                uzh.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!uzh.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            uzh.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        uzh.b = true;
                    }
                    Field field3 = uzh.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        uzh.a(obj2);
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
            p(context).l();
        } else {
            jq jqVar2 = this.j0;
            if (jqVar2 != null) {
                jqVar2.c();
            }
        }
        jq jqVar3 = this.k0;
        if (i == 3) {
            if (jqVar3 == null) {
                jqVar3 = new jq(this, context);
                this.k0 = jqVar3;
            }
            jqVar3.l();
        } else if (jqVar3 != null) {
            jqVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            rfe.b("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof iq) {
            rfe.b("AppCompat has already installed itself into the Window");
            return;
        }
        iq iqVar = new iq(this, callback);
        this.h = iqVar;
        window.setCallback(iqVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, v0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            rq a = rq.a();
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
            hq.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.t0 = null;
        }
        this.s0 = null;
        y();
    }

    public final void f(int i, mq mqVar, p97 p97Var) {
        if (p97Var == null) {
            if (mqVar == null && i >= 0) {
                mq[] mqVarArr = this.Y;
                if (i < mqVarArr.length) {
                    mqVar = mqVarArr[i];
                }
            }
            if (mqVar != null) {
                p97Var = mqVar.h;
            }
        }
        if ((mqVar == null || mqVar.m) && !this.d0) {
            iq iqVar = this.h;
            Window.Callback callback = this.f.getCallback();
            iqVar.getClass();
            try {
                iqVar.d = true;
                callback.onPanelClosed(i, p97Var);
            } finally {
                iqVar.d = false;
            }
        }
    }

    public final void g(p97 p97Var) {
        c9 c9Var;
        if (this.X) {
            return;
        }
        this.X = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((nve) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (c9Var = actionMenuView.N) != null) {
            c9Var.f();
            z8 z8Var = c9Var.N;
            if (z8Var != null && z8Var.b()) {
                z8Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            callback.onPanelClosed(ex7.s1, p97Var);
        }
        this.X = false;
    }

    public final void h(mq mqVar, boolean z) {
        lq lqVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        c9 c9Var;
        if (z && mqVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((nve) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (c9Var = actionMenuView.N) != null && c9Var.g()) {
                g(mqVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && mqVar.m && (lqVar = mqVar.e) != null) {
            windowManager.removeView(lqVar);
            if (z) {
                f(mqVar.a, mqVar, null);
            }
        }
        mqVar.k = false;
        mqVar.l = false;
        mqVar.m = false;
        mqVar.f = null;
        mqVar.n = true;
        if (this.Z == mqVar) {
            this.Z = null;
        }
        if (mqVar.a == 0) {
            y();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4.dispatchKeyEvent(r7) != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cf, code lost:
    
        if (r6.f() != false) goto L85;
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
        pq pqVar = this.d;
        if ((!(pqVar instanceof m46) && !nu8.B(pqVar)) || (decorView = this.f.getDecorView()) == null || !cif.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                iq iqVar = this.h;
                Window.Callback callback = this.f.getCallback();
                iqVar.getClass();
                try {
                    iqVar.c = true;
                } finally {
                    iqVar.c = false;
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
                        mq q = q(0);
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
                        mq q2 = q(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((nve) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((nve) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (c9Var = actionMenuView2.N) == null || !c9Var.g()) {
                                    if (!this.d0 && w(q2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((nve) actionBarOverlayLayout3.e).a.a;
                                        if (actionMenuView3 != null) {
                                            c9 c9Var2 = actionMenuView3.N;
                                            if (c9Var2 != null) {
                                            }
                                        }
                                    }
                                    z = false;
                                } else {
                                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                                    actionBarOverlayLayout4.e();
                                    ActionMenuView actionMenuView4 = ((nve) actionBarOverlayLayout4.e).a.a;
                                    if (actionMenuView4 != null) {
                                        c9 c9Var3 = actionMenuView4.N;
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
                        boolean z3 = q2.m;
                        if (z3 || q2.l) {
                            h(q2, true);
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

    @Override // n97
    public final boolean j(p97 p97Var, MenuItem menuItem) {
        mq mqVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            p97 k = p97Var.k();
            mq[] mqVarArr = this.Y;
            int length = mqVarArr != null ? mqVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    mqVar = mqVarArr[i];
                    if (mqVar != null && mqVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    mqVar = null;
                    break;
                }
            }
            if (mqVar != null) {
                return callback.onMenuItemSelected(mqVar.a, menuItem);
            }
        }
        return false;
    }

    public final void k(int i) {
        mq q = q(i);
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
            mq q2 = q(0);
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
        int[] iArr = dc9.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(ex7.B1)) {
            obtainStyledAttributes.recycle();
            rfe.b("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(ex7.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(ex7.B1, false)) {
            c(ex7.s1);
        }
        if (obtainStyledAttributes.getBoolean(ex7.C1, false)) {
            c(ex7.t1);
        }
        if (obtainStyledAttributes.getBoolean(ex7.D1, false)) {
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
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new vy2(context, typedValue.resourceId) : context).inflate(org.telegram.messenger.beta.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.T) {
                this.s.d(ex7.t1);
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
        kq6 kq6Var = new kq6(this, (byte) 3);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(viewGroup, kq6Var);
        if (this.s == null) {
            this.O = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = akf.a;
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
        contentFrameLayout.setAttachListener(new oag(this));
        this.N = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                e3g e3gVar = this.n;
                if (e3gVar != null) {
                    nve nveVar = (nve) e3gVar.e;
                    if (!nveVar.g) {
                        Toolbar toolbar = nveVar.a;
                        nveVar.h = charSequence;
                        if ((nveVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (nveVar.g) {
                                cif.m(toolbar.getRootView(), charSequence);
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
        WeakHashMap weakHashMap2 = cif.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(ex7.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(ex7.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(ex7.G1)) {
            obtainStyledAttributes2.getValue(ex7.G1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(ex7.E1)) {
            obtainStyledAttributes2.getValue(ex7.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(ex7.F1)) {
            obtainStyledAttributes2.getValue(ex7.F1, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.M = true;
        mq q = q(0);
        if (this.d0 || q.h != null) {
            return;
        }
        s(ex7.s1);
    }

    public final void m() {
        if (this.f != null) {
            return;
        }
        rfe.b("We have not been given a Window");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.g() != false) goto L20;
     */
    @Override // n97
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(p97 p97Var) {
        ActionMenuView actionMenuView;
        c9 c9Var;
        c9 c9Var2;
        c9 c9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((nve) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((nve) actionBarOverlayLayout2.e).a.a;
                    if (actionMenuView2 != null) {
                        c9 c9Var4 = actionMenuView2.N;
                        if (c9Var4 != null) {
                            if (c9Var4.O == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                actionBarOverlayLayout3.e();
                ActionMenuView actionMenuView3 = ((nve) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (c9Var2 = actionMenuView3.N) != null && c9Var2.g()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((nve) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (c9Var3 = actionMenuView4.N) != null) {
                        c9Var3.f();
                    }
                    if (this.d0) {
                        return;
                    }
                    callback.onPanelClosed(ex7.s1, q(0).h);
                    return;
                }
                if (callback == null || this.d0) {
                    return;
                }
                if (this.l0 && (this.m0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    cq cqVar = this.n0;
                    decorView.removeCallbacks(cqVar);
                    cqVar.run();
                }
                mq q = q(0);
                p97 p97Var2 = q.h;
                if (p97Var2 == null || q.o || !callback.onPreparePanel(0, q.g, p97Var2)) {
                    return;
                }
                callback.onMenuOpened(ex7.s1, q.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((nve) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (c9Var = actionMenuView5.N) == null) {
                    return;
                }
                c9Var.l();
                return;
            }
        }
        mq q2 = q(0);
        q2.n = true;
        h(q2, false);
        u(q2, null);
    }

    public final Context o() {
        Context context;
        e3g r = r();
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
        View brVar;
        os osVar = this.r0;
        View view2 = null;
        if (osVar == null) {
            int[] iArr = dc9.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(ex7.A1);
            if (string == null) {
                osVar = new os();
                this.r0 = osVar;
            } else {
                try {
                    os osVar2 = (os) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.r0 = osVar2;
                    osVar = osVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    osVar = new os();
                    this.r0 = osVar;
                }
            }
        }
        int i = xcf.a;
        osVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dc9.y, 0, 0);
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
                brVar = new br(vy2Var, attributeSet);
                break;
            case 1:
                brVar = new zp(vy2Var, attributeSet);
                break;
            case 2:
                brVar = new yq(vy2Var, attributeSet);
                break;
            case 3:
                brVar = new es(vy2Var, attributeSet);
                break;
            case 4:
                brVar = new vq(vy2Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                brVar = new dr(vy2Var, attributeSet);
                break;
            case 6:
                brVar = new rr(vy2Var, attributeSet);
                break;
            case 7:
                brVar = new ar(vy2Var, attributeSet);
                break;
            case '\b':
                brVar = new ms(vy2Var, attributeSet);
                break;
            case '\t':
                brVar = new xq(vy2Var, attributeSet, 0);
                break;
            case '\n':
                brVar = new wp(vy2Var, attributeSet);
                break;
            case 11:
                brVar = new yp(vy2Var, attributeSet);
                break;
            case '\f':
                brVar = new tq(vy2Var, attributeSet);
                break;
            case '\r':
                brVar = new xp(vy2Var, attributeSet);
                break;
            default:
                brVar = null;
                break;
        }
        if (brVar == null && context != vy2Var) {
            Object[] objArr = osVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = vy2Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = os.g;
                        if (i2 < 3) {
                            View a = osVar.a(vy2Var, str, strArr[i2]);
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
                    View a2 = osVar.a(vy2Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            brVar = view2;
        }
        if (brVar != null) {
            Context context3 = brVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = cif.a;
                if (brVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, os.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        brVar.setOnClickListener(new ns(brVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = vy2Var.obtainStyledAttributes(attributeSet, os.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = cif.a;
                    new qhf(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(brVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = vy2Var.obtainStyledAttributes(attributeSet, os.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    cif.m(brVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = vy2Var.obtainStyledAttributes(attributeSet, os.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = cif.a;
                    new qhf(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(brVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return brVar;
    }

    public final kq p(Context context) {
        jq jqVar = this.j0;
        if (jqVar == null) {
            cc7 cc7Var = cc7.e;
            if (cc7Var == null) {
                Context applicationContext = context.getApplicationContext();
                cc7Var = new cc7(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                cc7.e = cc7Var;
            }
            jqVar = new jq(this, cc7Var);
            this.j0 = jqVar;
        }
        return jqVar;
    }

    public final mq q(int i) {
        mq[] mqVarArr = this.Y;
        if (mqVarArr == null || mqVarArr.length <= i) {
            mq[] mqVarArr2 = new mq[i + 1];
            if (mqVarArr != null) {
                System.arraycopy(mqVarArr, 0, mqVarArr2, 0, mqVarArr.length);
            }
            this.Y = mqVarArr2;
            mqVarArr = mqVarArr2;
        }
        mq mqVar = mqVarArr[i];
        if (mqVar != null) {
            return mqVar;
        }
        mq mqVar2 = new mq();
        mqVar2.a = i;
        mqVar2.n = false;
        mqVarArr[i] = mqVar2;
        return mqVar2;
    }

    public final e3g r() {
        e3g e3gVar;
        l();
        if (this.S && (e3gVar = this.n) == null) {
            pq pqVar = this.d;
            if (nu8.B(pqVar)) {
                e3gVar = new e3g(pqVar);
                this.n = e3gVar;
            }
            if (e3gVar != null) {
                e3gVar.c(this.o0);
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
        WeakHashMap weakHashMap = cif.a;
        decorView.postOnAnimation(this.n0);
        this.l0 = true;
    }

    public final boolean t() {
        ec3 ec3Var;
        ive iveVar;
        boolean z = this.a0;
        this.a0 = false;
        mq q = q(0);
        if (!q.m) {
            g9 g9Var = this.y;
            if (g9Var != null) {
                g9Var.b();
                return true;
            }
            e3g r = r();
            if (r == null || (ec3Var = r.e) == null || (iveVar = ((nve) ec3Var).a.i0) == null || iveVar.b == null) {
                return false;
            }
            ive iveVar2 = ((nve) ec3Var).a.i0;
            t97 t97Var = iveVar2 == null ? null : iveVar2.b;
            if (t97Var != null) {
                t97Var.collapseActionView();
            }
        } else if (!z) {
            h(q, true);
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
    public final void u(mq mqVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = mqVar.m;
        int i2 = mqVar.a;
        if (z || this.d0) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, mqVar.h)) {
            h(mqVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !w(mqVar, keyEvent)) {
            return;
        }
        lq lqVar = mqVar.e;
        if (lqVar != null) {
            boolean z2 = mqVar.n;
            if (!z2) {
                View view = mqVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    mqVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = mqVar.c;
                    layoutParams2.windowAnimations = mqVar.d;
                    windowManager.addView(mqVar.e, layoutParams2);
                    mqVar.m = true;
                    if (i2 == 0) {
                        y();
                        return;
                    }
                    return;
                }
                i = -2;
                mqVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = mqVar.c;
                layoutParams22.windowAnimations = mqVar.d;
                windowManager.addView(mqVar.e, layoutParams22);
                mqVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && lqVar.getChildCount() > 0) {
                mqVar.e.removeAllViews();
            }
        } else {
            Context o = o();
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = o.getResources().newTheme();
            newTheme.setTo(o.getTheme());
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
            vy2 vy2Var = new vy2(o, 0);
            vy2Var.getTheme().setTo(newTheme);
            mqVar.j = vy2Var;
            TypedArray obtainStyledAttributes = vy2Var.obtainStyledAttributes(dc9.j);
            mqVar.b = obtainStyledAttributes.getResourceId(86, 0);
            mqVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            mqVar.e = new lq(this, mqVar.j);
            mqVar.c = (byte) 81;
        }
        View view2 = mqVar.g;
        if (view2 == null) {
            if (mqVar.h != null) {
                j75 j75Var = this.x;
                if (j75Var == null) {
                    j75Var = new j75((Object) this, (byte) 6);
                    this.x = j75Var;
                }
                if (mqVar.i == null) {
                    le6 le6Var = new le6(mqVar.j);
                    mqVar.i = le6Var;
                    le6Var.e = j75Var;
                    p97 p97Var = mqVar.h;
                    p97Var.b(le6Var, p97Var.a);
                }
                le6 le6Var2 = mqVar.i;
                lq lqVar2 = mqVar.e;
                if (le6Var2.d == null) {
                    le6Var2.d = (ExpandedMenuView) le6Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) lqVar2, false);
                    ke6 ke6Var = le6Var2.f;
                    if (ke6Var == null) {
                        ke6Var = new ke6(le6Var2);
                        le6Var2.f = ke6Var;
                    }
                    le6Var2.d.setAdapter((ListAdapter) ke6Var);
                    le6Var2.d.setOnItemClickListener(le6Var2);
                }
                ExpandedMenuView expandedMenuView = le6Var2.d;
                mqVar.f = expandedMenuView;
            }
            mqVar.n = true;
        }
        mqVar.f = view2;
        if (mqVar.f != null) {
            if (mqVar.g == null) {
                le6 le6Var3 = mqVar.i;
                ke6 ke6Var2 = le6Var3.f;
                if (ke6Var2 == null) {
                    ke6Var2 = new ke6(le6Var3);
                    le6Var3.f = ke6Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = mqVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            mqVar.e.setBackgroundResource(mqVar.b);
            ViewParent parent = mqVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(mqVar.f);
            }
            mqVar.e.addView(mqVar.f, layoutParams3);
            if (!mqVar.f.hasFocus()) {
                mqVar.f.requestFocus();
            }
            i = -2;
            mqVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = mqVar.c;
            layoutParams222.windowAnimations = mqVar.d;
            windowManager.addView(mqVar.e, layoutParams222);
            mqVar.m = true;
            if (i2 == 0) {
            }
        }
        mqVar.n = true;
    }

    public final boolean v(mq mqVar, int i, KeyEvent keyEvent) {
        p97 p97Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((mqVar.k || w(mqVar, keyEvent)) && (p97Var = mqVar.h) != null) {
            return p97Var.performShortcut(i, keyEvent, 1);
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
    public final boolean w(mq mqVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.d0) {
            boolean z = mqVar.k;
            int i = mqVar.a;
            if (z) {
                return true;
            }
            mq mqVar2 = this.Z;
            if (mqVar2 != null && mqVar2 != mqVar) {
                h(mqVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                mqVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((nve) actionBarOverlayLayout4.e).l = true;
            }
            if (mqVar.g == null) {
                p97 p97Var = mqVar.h;
                if (p97Var == null) {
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
                    p97 p97Var2 = new p97(context);
                    p97Var2.e = this;
                    p97 p97Var3 = mqVar.h;
                    if (p97Var2 != p97Var3) {
                        if (p97Var3 != null) {
                            p97Var3.r(mqVar.i);
                        }
                        mqVar.h = p97Var2;
                        le6 le6Var = mqVar.i;
                        if (le6Var != null) {
                            p97Var2.b(le6Var, p97Var2.a);
                        }
                    }
                    p97Var = mqVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    sw9 sw9Var = this.w;
                    if (sw9Var == null) {
                        sw9Var = new sw9((Object) this, (byte) 5);
                        this.w = sw9Var;
                    }
                    actionBarOverlayLayout2.f(p97Var, sw9Var);
                }
                mqVar.h.w();
                if (callback.onCreatePanelMenu(i, mqVar.h)) {
                    mqVar.o = false;
                    mqVar.h.w();
                    Bundle bundle = mqVar.p;
                    if (bundle != null) {
                        mqVar.h.s(bundle);
                        mqVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, mqVar.g, mqVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                            actionBarOverlayLayout3.f(null, this.w);
                        }
                        mqVar.h.v();
                        return false;
                    }
                    mqVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    mqVar.h.v();
                } else {
                    p97 p97Var4 = mqVar.h;
                    if (p97Var4 != null) {
                        if (p97Var4 != null) {
                            p97Var4.r(mqVar.i);
                        }
                        mqVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.s) != null) {
                        actionBarOverlayLayout.f(null, this.w);
                    }
                }
            }
            mqVar.k = true;
            mqVar.l = false;
            this.Z = mqVar;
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
                    this.t0 = hq.b(this.s0, this);
                }
            } else if (onBackInvokedCallback != null) {
                hq.c(this.s0, onBackInvokedCallback);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

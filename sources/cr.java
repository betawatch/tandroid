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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cr extends qq implements ze7, LayoutInflater.Factory2 {
    public static final f4b u0 = new f4b(0);
    public static final int[] v0 = {R.attr.windowBackground};
    public static final boolean w0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView H;
    public PopupWindow I;
    public rq J;
    public s4d K;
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
    public br[] Y;
    public br Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public final er d;
    public boolean d0;
    public final Context e;
    public Configuration e0;
    public Window f;
    public final int f0;
    public int g0;
    public xq h;
    public int h0;
    public boolean i0;
    public yq j0;
    public yq k0;
    public boolean l0;
    public int m0;
    public lod n;
    public final rq n0;
    public boolean o0;
    public Rect p0;
    public Rect q0;
    public CharSequence r;
    public dt r0;
    public ActionBarOverlayLayout s;
    public OnBackInvokedDispatcher s0;
    public OnBackInvokedCallback t0;
    public m3a w;
    public ob5 x;
    public i9 y;

    public cr(er erVar, er erVar2) {
        Context context = erVar.getContext();
        Window window = erVar.getWindow();
        this.K = null;
        this.L = true;
        this.f0 = -100;
        this.n0 = new rq(this, (byte) 0);
        this.e = context;
        this.d = erVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.f0 == -100) {
            String name = this.d.getClass().getName();
            f4b f4bVar = u0;
            Integer num = (Integer) f4bVar.get(name);
            if (num != null) {
                this.f0 = num.intValue();
                f4bVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        gr.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.g() != false) goto L20;
     */
    @Override // ze7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P1(bf7 bf7Var) {
        ActionMenuView actionMenuView;
        e9 e9Var;
        e9 e9Var2;
        e9 e9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((zgc) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((zgc) actionBarOverlayLayout2.e).a.a;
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
                ActionMenuView actionMenuView3 = ((zgc) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (e9Var2 = actionMenuView3.N) != null && e9Var2.g()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((zgc) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (e9Var3 = actionMenuView4.N) != null) {
                        e9Var3.d();
                    }
                    if (this.d0) {
                        return;
                    }
                    callback.onPanelClosed(v28.s1, p(0).h);
                    return;
                }
                if (callback == null || this.d0) {
                    return;
                }
                if (this.l0 && (this.m0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    rq rqVar = this.n0;
                    decorView.removeCallbacks(rqVar);
                    rqVar.run();
                }
                br p = p(0);
                bf7 bf7Var2 = p.h;
                if (bf7Var2 == null || p.o || !callback.onPreparePanel(0, p.g, bf7Var2)) {
                    return;
                }
                callback.onMenuOpened(v28.s1, p.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((zgc) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (e9Var = actionMenuView5.N) == null) {
                    return;
                }
                e9Var.l();
                return;
            }
        }
        br p2 = p(0);
        p2.n = true;
        h(p2, false);
        t(p2, null);
    }

    @Override // qq
    public final void a() {
        this.b0 = true;
        d(false);
        l();
        this.e0 = new Configuration(this.e.getResources().getConfiguration());
        this.c0 = true;
    }

    @Override // qq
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
            i = qq.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            qac.g("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        yq yqVar = this.k0;
                        if (yqVar == null) {
                            yqVar = new yq(this, context);
                            this.k0 = yqVar;
                        }
                        i2 = yqVar.e();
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
            uq.b(configuration2);
        } else {
            wo6.b(tq.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!xkf.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            xkf.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        xkf.h = true;
                    }
                    Field field = xkf.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!xkf.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    xkf.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                xkf.b = true;
                            }
                            Field field2 = xkf.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                xkf.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!xkf.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            xkf.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        xkf.b = true;
                    }
                    Field field3 = xkf.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        xkf.a(obj2);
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
            yq yqVar2 = this.j0;
            if (yqVar2 != null) {
                yqVar2.c();
            }
        }
        yq yqVar3 = this.k0;
        if (i == 3) {
            if (yqVar3 == null) {
                yqVar3 = new yq(this, context);
                this.k0 = yqVar3;
            }
            yqVar3.l();
        } else if (yqVar3 != null) {
            yqVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            qac.g("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof xq) {
            qac.g("AppCompat has already installed itself into the Window");
            return;
        }
        xq xqVar = new xq(this, callback);
        this.h = xqVar;
        window.setCallback(xqVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, v0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            gr a = gr.a();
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
            wq.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.t0 = null;
        }
        this.s0 = null;
        x();
    }

    public final void f(int i, br brVar, bf7 bf7Var) {
        if (bf7Var == null) {
            if (brVar == null && i >= 0) {
                br[] brVarArr = this.Y;
                if (i < brVarArr.length) {
                    brVar = brVarArr[i];
                }
            }
            if (brVar != null) {
                bf7Var = brVar.h;
            }
        }
        if ((brVar == null || brVar.m) && !this.d0) {
            xq xqVar = this.h;
            Window.Callback callback = this.f.getCallback();
            xqVar.getClass();
            try {
                xqVar.d = true;
                callback.onPanelClosed(i, bf7Var);
            } finally {
                xqVar.d = false;
            }
        }
    }

    public final void g(bf7 bf7Var) {
        e9 e9Var;
        if (this.X) {
            return;
        }
        this.X = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((zgc) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
            e9Var.d();
            b9 b9Var = e9Var.N;
            if (b9Var != null && b9Var.b()) {
                b9Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            callback.onPanelClosed(v28.s1, bf7Var);
        }
        this.X = false;
    }

    public final void h(br brVar, boolean z) {
        ar arVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        e9 e9Var;
        if (z && brVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((zgc) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (e9Var = actionMenuView.N) != null && e9Var.g()) {
                g(brVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && brVar.m && (arVar = brVar.e) != null) {
            windowManager.removeView(arVar);
            if (z) {
                f(brVar.a, brVar, null);
            }
        }
        brVar.k = false;
        brVar.l = false;
        brVar.m = false;
        brVar.f = null;
        brVar.n = true;
        if (this.Z == brVar) {
            this.Z = null;
        }
        if (brVar.a == 0) {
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
        er erVar = this.d;
        if ((!(erVar instanceof na6) && !k09.B(erVar)) || (decorView = this.f.getDecorView()) == null || !b3d.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                xq xqVar = this.h;
                Window.Callback callback = this.f.getCallback();
                xqVar.getClass();
                try {
                    xqVar.c = true;
                } finally {
                    xqVar.c = false;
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
                        br p = p(0);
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
                        br p2 = p(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((zgc) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.M && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((zgc) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (e9Var = actionMenuView2.N) == null || !e9Var.g()) {
                                    if (!this.d0 && v(p2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((zgc) actionBarOverlayLayout3.e).a.a;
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
                                    ActionMenuView actionMenuView4 = ((zgc) actionBarOverlayLayout4.e).a.a;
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

    public final void j(int i) {
        br p = p(i);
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
            br p2 = p(0);
            p2.k = false;
            v(p2, null);
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        if (this.M) {
            return;
        }
        Context context = this.e;
        int[] iArr = qi9.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(v28.B1)) {
            obtainStyledAttributes.recycle();
            qac.g("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(v28.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(v28.B1, false)) {
            c(v28.s1);
        }
        if (obtainStyledAttributes.getBoolean(v28.C1, false)) {
            c(v28.t1);
        }
        if (obtainStyledAttributes.getBoolean(v28.D1, false)) {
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
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new u13(context, typedValue.resourceId) : context).inflate(org.telegram.messenger.beta.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.T) {
                this.s.d(v28.t1);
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
        bw6 bw6Var = new bw6(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(viewGroup, bw6Var);
        if (this.s == null) {
            this.O = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = y4d.a;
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
        contentFrameLayout.setAttachListener(new wvd(this, b));
        this.N = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                lod lodVar = this.n;
                if (lodVar != null) {
                    zgc zgcVar = (zgc) lodVar.e;
                    if (!zgcVar.g) {
                        Toolbar toolbar = zgcVar.a;
                        zgcVar.h = charSequence;
                        if ((zgcVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (zgcVar.g) {
                                b3d.m(toolbar.getRootView(), charSequence);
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
        WeakHashMap weakHashMap2 = b3d.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(v28.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(v28.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(v28.G1)) {
            obtainStyledAttributes2.getValue(v28.G1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(v28.E1)) {
            obtainStyledAttributes2.getValue(v28.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(v28.F1)) {
            obtainStyledAttributes2.getValue(v28.F1, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.M = true;
        br p = p(0);
        if (this.d0 || p.h != null) {
            return;
        }
        r(v28.s1);
    }

    public final void l() {
        if (this.f != null) {
            return;
        }
        qac.g("We have not been given a Window");
    }

    @Override // ze7
    public final boolean m(bf7 bf7Var, MenuItem menuItem) {
        br brVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.d0) {
            bf7 k = bf7Var.k();
            br[] brVarArr = this.Y;
            int length = brVarArr != null ? brVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    brVar = brVarArr[i];
                    if (brVar != null && brVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    brVar = null;
                    break;
                }
            }
            if (brVar != null) {
                return callback.onMenuItemSelected(brVar.a, menuItem);
            }
        }
        return false;
    }

    public final Context n() {
        Context context;
        lod q = q();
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

    public final zq o(Context context) {
        yq yqVar = this.j0;
        if (yqVar == null) {
            xg8 xg8Var = xg8.e;
            if (xg8Var == null) {
                Context applicationContext = context.getApplicationContext();
                xg8Var = new xg8(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                xg8.e = xg8Var;
            }
            yqVar = new yq(this, xg8Var);
            this.j0 = yqVar;
        }
        return yqVar;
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
        View qrVar;
        dt dtVar = this.r0;
        View view2 = null;
        if (dtVar == null) {
            int[] iArr = qi9.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(v28.A1);
            if (string == null) {
                dtVar = new dt();
                this.r0 = dtVar;
            } else {
                try {
                    dt dtVar2 = (dt) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.r0 = dtVar2;
                    dtVar = dtVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    dtVar = new dt();
                    this.r0 = dtVar;
                }
            }
        }
        int i = fyc.a;
        dtVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qi9.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context u13Var = (resourceId == 0 || ((context instanceof u13) && ((u13) context).a == resourceId)) ? context : new u13(context, resourceId);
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
                qrVar = new qr(u13Var, attributeSet);
                break;
            case 1:
                qrVar = new oq(u13Var, attributeSet);
                break;
            case 2:
                qrVar = new nr(u13Var, attributeSet);
                break;
            case 3:
                qrVar = new ts(u13Var, attributeSet);
                break;
            case 4:
                qrVar = new kr(u13Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                qrVar = new sr(u13Var, attributeSet);
                break;
            case 6:
                qrVar = new gs(u13Var, attributeSet);
                break;
            case 7:
                qrVar = new pr(u13Var, attributeSet);
                break;
            case '\b':
                qrVar = new bt(u13Var, attributeSet);
                break;
            case '\t':
                qrVar = new mr(u13Var, attributeSet, 0);
                break;
            case '\n':
                qrVar = new lq(u13Var, attributeSet);
                break;
            case 11:
                qrVar = new nq(u13Var, attributeSet);
                break;
            case '\f':
                qrVar = new ir(u13Var, attributeSet);
                break;
            case '\r':
                qrVar = new mq(u13Var, attributeSet);
                break;
            default:
                qrVar = null;
                break;
        }
        if (qrVar == null && context != u13Var) {
            Object[] objArr = dtVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = u13Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = dt.g;
                        if (i2 < 3) {
                            View a = dtVar.a(u13Var, str, strArr[i2]);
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
                    View a2 = dtVar.a(u13Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            qrVar = view2;
        }
        if (qrVar != null) {
            Context context3 = qrVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = b3d.a;
                if (qrVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, dt.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        qrVar.setOnClickListener(new ct(qrVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = u13Var.obtainStyledAttributes(attributeSet, dt.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = b3d.a;
                    new p2d(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(qrVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = u13Var.obtainStyledAttributes(attributeSet, dt.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    b3d.m(qrVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = u13Var.obtainStyledAttributes(attributeSet, dt.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = b3d.a;
                    new p2d(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(qrVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return qrVar;
    }

    public final br p(int i) {
        br[] brVarArr = this.Y;
        if (brVarArr == null || brVarArr.length <= i) {
            br[] brVarArr2 = new br[i + 1];
            if (brVarArr != null) {
                System.arraycopy(brVarArr, 0, brVarArr2, 0, brVarArr.length);
            }
            this.Y = brVarArr2;
            brVarArr = brVarArr2;
        }
        br brVar = brVarArr[i];
        if (brVar != null) {
            return brVar;
        }
        br brVar2 = new br();
        brVar2.a = i;
        brVar2.n = false;
        brVarArr[i] = brVar2;
        return brVar2;
    }

    public final lod q() {
        lod lodVar;
        k();
        if (this.S && (lodVar = this.n) == null) {
            er erVar = this.d;
            if (k09.B(erVar)) {
                lodVar = new lod(erVar);
                this.n = lodVar;
            }
            if (lodVar != null) {
                lodVar.c(this.o0);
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
        WeakHashMap weakHashMap = b3d.a;
        decorView.postOnAnimation(this.n0);
        this.l0 = true;
    }

    public final boolean s() {
        gf3 gf3Var;
        ugc ugcVar;
        boolean z = this.a0;
        this.a0 = false;
        br p = p(0);
        if (!p.m) {
            i9 i9Var = this.y;
            if (i9Var != null) {
                i9Var.b();
                return true;
            }
            lod q = q();
            if (q == null || (gf3Var = q.e) == null || (ugcVar = ((zgc) gf3Var).a.i0) == null || ugcVar.b == null) {
                return false;
            }
            ugc ugcVar2 = ((zgc) gf3Var).a.i0;
            ff7 ff7Var = ugcVar2 == null ? null : ugcVar2.b;
            if (ff7Var != null) {
                ff7Var.collapseActionView();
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
    public final void t(br brVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = brVar.m;
        int i2 = brVar.a;
        if (z || this.d0) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, brVar.h)) {
            h(brVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !v(brVar, keyEvent)) {
            return;
        }
        ar arVar = brVar.e;
        if (arVar != null) {
            boolean z2 = brVar.n;
            if (!z2) {
                View view = brVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    brVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = brVar.c;
                    layoutParams2.windowAnimations = brVar.d;
                    windowManager.addView(brVar.e, layoutParams2);
                    brVar.m = true;
                    if (i2 == 0) {
                        x();
                        return;
                    }
                    return;
                }
                i = -2;
                brVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = brVar.c;
                layoutParams22.windowAnimations = brVar.d;
                windowManager.addView(brVar.e, layoutParams22);
                brVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && arVar.getChildCount() > 0) {
                brVar.e.removeAllViews();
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
            u13 u13Var = new u13(n, 0);
            u13Var.getTheme().setTo(newTheme);
            brVar.j = u13Var;
            TypedArray obtainStyledAttributes = u13Var.obtainStyledAttributes(qi9.j);
            brVar.b = obtainStyledAttributes.getResourceId(86, 0);
            brVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            brVar.e = new ar(this, brVar.j);
            brVar.c = (byte) 81;
        }
        View view2 = brVar.g;
        if (view2 == null) {
            if (brVar.h != null) {
                ob5 ob5Var = this.x;
                if (ob5Var == null) {
                    ob5Var = new ob5(this);
                    this.x = ob5Var;
                }
                if (brVar.i == null) {
                    qk6 qk6Var = new qk6(brVar.j);
                    brVar.i = qk6Var;
                    qk6Var.e = ob5Var;
                    bf7 bf7Var = brVar.h;
                    bf7Var.b(qk6Var, bf7Var.a);
                }
                qk6 qk6Var2 = brVar.i;
                ar arVar2 = brVar.e;
                if (qk6Var2.d == null) {
                    qk6Var2.d = (ExpandedMenuView) qk6Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) arVar2, false);
                    pk6 pk6Var = qk6Var2.f;
                    if (pk6Var == null) {
                        pk6Var = new pk6(qk6Var2);
                        qk6Var2.f = pk6Var;
                    }
                    qk6Var2.d.setAdapter((ListAdapter) pk6Var);
                    qk6Var2.d.setOnItemClickListener(qk6Var2);
                }
                ExpandedMenuView expandedMenuView = qk6Var2.d;
                brVar.f = expandedMenuView;
            }
            brVar.n = true;
        }
        brVar.f = view2;
        if (brVar.f != null) {
            if (brVar.g == null) {
                qk6 qk6Var3 = brVar.i;
                pk6 pk6Var2 = qk6Var3.f;
                if (pk6Var2 == null) {
                    pk6Var2 = new pk6(qk6Var3);
                    qk6Var3.f = pk6Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = brVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            brVar.e.setBackgroundResource(brVar.b);
            ViewParent parent = brVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(brVar.f);
            }
            brVar.e.addView(brVar.f, layoutParams3);
            if (!brVar.f.hasFocus()) {
                brVar.f.requestFocus();
            }
            i = -2;
            brVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = brVar.c;
            layoutParams222.windowAnimations = brVar.d;
            windowManager.addView(brVar.e, layoutParams222);
            brVar.m = true;
            if (i2 == 0) {
            }
        }
        brVar.n = true;
    }

    public final boolean u(br brVar, int i, KeyEvent keyEvent) {
        bf7 bf7Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((brVar.k || v(brVar, keyEvent)) && (bf7Var = brVar.h) != null) {
            return bf7Var.performShortcut(i, keyEvent, 1);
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
    public final boolean v(br brVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.d0) {
            boolean z = brVar.k;
            int i = brVar.a;
            if (z) {
                return true;
            }
            br brVar2 = this.Z;
            if (brVar2 != null && brVar2 != brVar) {
                h(brVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                brVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((zgc) actionBarOverlayLayout4.e).l = true;
            }
            if (brVar.g == null) {
                bf7 bf7Var = brVar.h;
                if (bf7Var == null) {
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
                            u13 u13Var = new u13(context, 0);
                            u13Var.getTheme().setTo(theme);
                            context = u13Var;
                        }
                    }
                    bf7 bf7Var2 = new bf7(context);
                    bf7Var2.e = this;
                    bf7 bf7Var3 = brVar.h;
                    if (bf7Var2 != bf7Var3) {
                        if (bf7Var3 != null) {
                            bf7Var3.r(brVar.i);
                        }
                        brVar.h = bf7Var2;
                        qk6 qk6Var = brVar.i;
                        if (qk6Var != null) {
                            bf7Var2.b(qk6Var, bf7Var2.a);
                        }
                    }
                    bf7Var = brVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    m3a m3aVar = this.w;
                    if (m3aVar == null) {
                        m3aVar = new m3a((Object) this, (byte) 5);
                        this.w = m3aVar;
                    }
                    actionBarOverlayLayout2.f(bf7Var, m3aVar);
                }
                brVar.h.w();
                if (callback.onCreatePanelMenu(i, brVar.h)) {
                    brVar.o = false;
                    brVar.h.w();
                    Bundle bundle = brVar.p;
                    if (bundle != null) {
                        brVar.h.s(bundle);
                        brVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, brVar.g, brVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                            actionBarOverlayLayout3.f(null, this.w);
                        }
                        brVar.h.v();
                        return false;
                    }
                    brVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    brVar.h.v();
                } else {
                    bf7 bf7Var4 = brVar.h;
                    if (bf7Var4 != null) {
                        if (bf7Var4 != null) {
                            bf7Var4.r(brVar.i);
                        }
                        brVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.s) != null) {
                        actionBarOverlayLayout.f(null, this.w);
                    }
                }
            }
            brVar.k = true;
            brVar.l = false;
            this.Z = brVar;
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
                    this.t0 = wq.b(this.s0, this);
                }
            } else if (onBackInvokedCallback != null) {
                wq.c(this.s0, onBackInvokedCallback);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

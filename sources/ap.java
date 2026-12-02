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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ap extends oo implements h57, LayoutInflater.Factory2 {
    public static final vqa r0 = new vqa(0);
    public static final int[] s0 = {R.attr.windowBackground};
    public static final boolean t0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView E;
    public PopupWindow F;
    public po G;
    public goc H;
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
    public zo[] V;
    public zo W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public Configuration b0;
    public final int c0;
    public final cp d;
    public int d0;
    public final Context e;
    public int e0;
    public Window f;
    public boolean f0;
    public wo g0;
    public vo h;
    public wo h0;
    public boolean i0;
    public int j0;
    public final po k0;
    public boolean l0;
    public Rect m0;
    public j7d n;
    public Rect n0;
    public br o0;
    public OnBackInvokedDispatcher p0;
    public OnBackInvokedCallback q0;
    public CharSequence r;
    public ActionBarOverlayLayout s;
    public vr9 w;
    public l25 x;
    public f9 y;

    public ap(cp cpVar, cp cpVar2) {
        Context context = cpVar.getContext();
        Window window = cpVar.getWindow();
        this.H = null;
        this.I = true;
        this.c0 = -100;
        this.k0 = new po(this, (byte) 0);
        this.e = context;
        this.d = cpVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.c0 == -100) {
            String name = this.d.getClass().getName();
            vqa vqaVar = r0;
            Integer num = (Integer) vqaVar.get(name);
            if (num != null) {
                this.c0 = num.intValue();
                vqaVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        ep.c();
    }

    @Override // h57
    public final boolean B(j57 j57Var, MenuItem menuItem) {
        zo zoVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            j57 k = j57Var.k();
            zo[] zoVarArr = this.V;
            int length = zoVarArr != null ? zoVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    zoVar = zoVarArr[i];
                    if (zoVar != null && zoVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    zoVar = null;
                    break;
                }
            }
            if (zoVar != null) {
                return callback.onMenuItemSelected(zoVar.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.h() != false) goto L20;
     */
    @Override // h57
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T1(j57 j57Var) {
        ActionMenuView actionMenuView;
        b9 b9Var;
        b9 b9Var2;
        b9 b9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((q2c) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.J) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((q2c) actionBarOverlayLayout2.e).a.a;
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
                ActionMenuView actionMenuView3 = ((q2c) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (b9Var2 = actionMenuView3.K) != null && b9Var2.h()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((q2c) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (b9Var3 = actionMenuView4.K) != null) {
                        b9Var3.e();
                    }
                    if (this.a0) {
                        return;
                    }
                    callback.onPanelClosed(or7.s1, o(0).h);
                    return;
                }
                if (callback == null || this.a0) {
                    return;
                }
                if (this.i0 && (this.j0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    po poVar = this.k0;
                    decorView.removeCallbacks(poVar);
                    poVar.run();
                }
                zo o = o(0);
                j57 j57Var2 = o.h;
                if (j57Var2 == null || o.o || !callback.onPreparePanel(0, o.g, j57Var2)) {
                    return;
                }
                callback.onMenuOpened(or7.s1, o.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((q2c) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (b9Var = actionMenuView5.K) == null) {
                    return;
                }
                b9Var.l();
                return;
            }
        }
        zo o2 = o(0);
        o2.n = true;
        h(o2, false);
        s(o2, null);
    }

    @Override // oo
    public final void a() {
        this.Y = true;
        d(false);
        l();
        this.b0 = new Configuration(this.e.getResources().getConfiguration());
        this.Z = true;
    }

    @Override // oo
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
            i = oo.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            rmb.g("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        wo woVar = this.h0;
                        if (woVar == null) {
                            woVar = new wo(this, context);
                            this.h0 = woVar;
                        }
                        i2 = woVar.e();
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
            so.b(configuration2);
        } else {
            we6.b(ro.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!g3f.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            g3f.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        g3f.h = true;
                    }
                    Field field = g3f.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!g3f.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    g3f.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                g3f.b = true;
                            }
                            Field field2 = g3f.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                g3f.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!g3f.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            g3f.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        g3f.b = true;
                    }
                    Field field3 = g3f.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        g3f.a(obj2);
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
            wo woVar2 = this.g0;
            if (woVar2 != null) {
                woVar2.c();
            }
        }
        wo woVar3 = this.h0;
        if (i == 3) {
            if (woVar3 == null) {
                woVar3 = new wo(this, context);
                this.h0 = woVar3;
            }
            woVar3.l();
        } else if (woVar3 != null) {
            woVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            rmb.g("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof vo) {
            rmb.g("AppCompat has already installed itself into the Window");
            return;
        }
        vo voVar = new vo(this, callback);
        this.h = voVar;
        window.setCallback(voVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, s0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            ep a = ep.a();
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
            uo.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.q0 = null;
        }
        this.p0 = null;
        w();
    }

    public final void f(int i, zo zoVar, j57 j57Var) {
        if (j57Var == null) {
            if (zoVar == null && i >= 0) {
                zo[] zoVarArr = this.V;
                if (i < zoVarArr.length) {
                    zoVar = zoVarArr[i];
                }
            }
            if (zoVar != null) {
                j57Var = zoVar.h;
            }
        }
        if ((zoVar == null || zoVar.m) && !this.a0) {
            vo voVar = this.h;
            Window.Callback callback = this.f.getCallback();
            voVar.getClass();
            try {
                voVar.d = true;
                callback.onPanelClosed(i, j57Var);
            } finally {
                voVar.d = false;
            }
        }
    }

    public final void g(j57 j57Var) {
        b9 b9Var;
        if (this.U) {
            return;
        }
        this.U = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((q2c) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (b9Var = actionMenuView.K) != null) {
            b9Var.e();
            y8 y8Var = b9Var.K;
            if (y8Var != null && y8Var.b()) {
                y8Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            callback.onPanelClosed(or7.s1, j57Var);
        }
        this.U = false;
    }

    public final void h(zo zoVar, boolean z) {
        yo yoVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        b9 b9Var;
        if (z && zoVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((q2c) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (b9Var = actionMenuView.K) != null && b9Var.h()) {
                g(zoVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && zoVar.m && (yoVar = zoVar.e) != null) {
            windowManager.removeView(yoVar);
            if (z) {
                f(zoVar.a, zoVar, null);
            }
        }
        zoVar.k = false;
        zoVar.l = false;
        zoVar.m = false;
        zoVar.f = null;
        zoVar.n = true;
        if (this.W == zoVar) {
            this.W = null;
        }
        if (zoVar.a == 0) {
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
        cp cpVar = this.d;
        if ((!(cpVar instanceof q06) && !zo8.A(cpVar)) || (decorView = this.f.getDecorView()) == null || !pmc.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                vo voVar = this.h;
                Window.Callback callback = this.f.getCallback();
                voVar.getClass();
                try {
                    voVar.c = true;
                } finally {
                    voVar.c = false;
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
                        zo o = o(0);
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
                        zo o2 = o(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((q2c) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.J && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((q2c) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (b9Var = actionMenuView2.K) == null || !b9Var.h()) {
                                    if (!this.a0 && u(o2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((q2c) actionBarOverlayLayout3.e).a.a;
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
                                    ActionMenuView actionMenuView4 = ((q2c) actionBarOverlayLayout4.e).a.a;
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
        zo o = o(i);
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
            zo o2 = o(0);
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
        int[] iArr = o69.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(or7.B1)) {
            obtainStyledAttributes.recycle();
            rmb.g("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(or7.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(or7.B1, false)) {
            c(or7.s1);
        }
        if (obtainStyledAttributes.getBoolean(or7.C1, false)) {
            c(or7.t1);
        }
        if (obtainStyledAttributes.getBoolean(or7.D1, false)) {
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
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new cy2(context, typedValue.resourceId) : context).inflate(org.telegram.messenger.beta.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.Q) {
                this.s.d(or7.t1);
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
        xl6 xl6Var = new xl6(this, (byte) 4);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(viewGroup, xl6Var);
        if (this.s == null) {
            this.L = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = moc.a;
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
        contentFrameLayout.setAttachListener(new sed(this));
        this.K = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                j7d j7dVar = this.n;
                if (j7dVar != null) {
                    q2c q2cVar = (q2c) j7dVar.e;
                    if (!q2cVar.g) {
                        Toolbar toolbar = q2cVar.a;
                        q2cVar.h = charSequence;
                        if ((q2cVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (q2cVar.g) {
                                pmc.m(toolbar.getRootView(), charSequence);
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
        WeakHashMap weakHashMap2 = pmc.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(or7.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(or7.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(or7.F1)) {
            obtainStyledAttributes2.getValue(or7.F1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(or7.G1)) {
            obtainStyledAttributes2.getValue(or7.G1, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(or7.E1)) {
            obtainStyledAttributes2.getValue(or7.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.J = true;
        zo o = o(0);
        if (this.a0 || o.h != null) {
            return;
        }
        q(or7.s1);
    }

    public final void l() {
        if (this.f != null) {
            return;
        }
        rmb.g("We have not been given a Window");
    }

    public final Context m() {
        Context context;
        j7d p = p();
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

    public final xo n(Context context) {
        wo woVar = this.g0;
        if (woVar == null) {
            is9 is9Var = is9.e;
            if (is9Var == null) {
                Context applicationContext = context.getApplicationContext();
                is9Var = new is9(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                is9.e = is9Var;
            }
            woVar = new wo(this, is9Var);
            this.g0 = woVar;
        }
        return woVar;
    }

    public final zo o(int i) {
        zo[] zoVarArr = this.V;
        if (zoVarArr == null || zoVarArr.length <= i) {
            zo[] zoVarArr2 = new zo[i + 1];
            if (zoVarArr != null) {
                System.arraycopy(zoVarArr, 0, zoVarArr2, 0, zoVarArr.length);
            }
            this.V = zoVarArr2;
            zoVarArr = zoVarArr2;
        }
        zo zoVar = zoVarArr[i];
        if (zoVar != null) {
            return zoVar;
        }
        zo zoVar2 = new zo();
        zoVar2.a = i;
        zoVar2.n = false;
        zoVarArr[i] = zoVar2;
        return zoVar2;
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
        View opVar;
        br brVar = this.o0;
        View view2 = null;
        if (brVar == null) {
            int[] iArr = o69.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(or7.A1);
            if (string == null) {
                brVar = new br();
                this.o0 = brVar;
            } else {
                try {
                    br brVar2 = (br) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.o0 = brVar2;
                    brVar = brVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    brVar = new br();
                    this.o0 = brVar;
                }
            }
        }
        int i = zic.a;
        brVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o69.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context cy2Var = (resourceId == 0 || ((context instanceof cy2) && ((cy2) context).a == resourceId)) ? context : new cy2(context, resourceId);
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
                opVar = new op(cy2Var, attributeSet);
                break;
            case 1:
                opVar = new mo(cy2Var, attributeSet);
                break;
            case 2:
                opVar = new lp(cy2Var, attributeSet);
                break;
            case 3:
                opVar = new rq(cy2Var, attributeSet);
                break;
            case 4:
                opVar = new ip(cy2Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                opVar = new qp(cy2Var, attributeSet);
                break;
            case 6:
                opVar = new eq(cy2Var, attributeSet);
                break;
            case 7:
                opVar = new np(cy2Var, attributeSet);
                break;
            case '\b':
                opVar = new zq(cy2Var, attributeSet);
                break;
            case '\t':
                opVar = new kp(cy2Var, attributeSet, 0);
                break;
            case '\n':
                opVar = new jo(cy2Var, attributeSet);
                break;
            case 11:
                opVar = new lo(cy2Var, attributeSet);
                break;
            case '\f':
                opVar = new gp(cy2Var, attributeSet);
                break;
            case '\r':
                opVar = new ko(cy2Var, attributeSet);
                break;
            default:
                opVar = null;
                break;
        }
        if (opVar == null && context != cy2Var) {
            Object[] objArr = brVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = cy2Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = br.g;
                        if (i2 < 3) {
                            View a = brVar.a(cy2Var, str, strArr[i2]);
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
                    View a2 = brVar.a(cy2Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            opVar = view2;
        }
        if (opVar != null) {
            Context context3 = opVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = pmc.a;
                if (opVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, br.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        opVar.setOnClickListener(new ar(opVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = cy2Var.obtainStyledAttributes(attributeSet, br.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = pmc.a;
                    new dmc(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(opVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = cy2Var.obtainStyledAttributes(attributeSet, br.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    pmc.m(opVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = cy2Var.obtainStyledAttributes(attributeSet, br.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = pmc.a;
                    new dmc(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(opVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return opVar;
    }

    public final j7d p() {
        j7d j7dVar;
        k();
        if (this.P && (j7dVar = this.n) == null) {
            cp cpVar = this.d;
            if (zo8.A(cpVar)) {
                j7dVar = new j7d(cpVar);
                this.n = j7dVar;
            }
            if (j7dVar != null) {
                j7dVar.c(this.l0);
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
        WeakHashMap weakHashMap = pmc.a;
        decorView.postOnAnimation(this.k0);
        this.i0 = true;
    }

    public final boolean r() {
        fb3 fb3Var;
        l2c l2cVar;
        boolean z = this.X;
        this.X = false;
        zo o = o(0);
        if (!o.m) {
            f9 f9Var = this.y;
            if (f9Var != null) {
                f9Var.b();
                return true;
            }
            j7d p = p();
            if (p == null || (fb3Var = p.e) == null || (l2cVar = ((q2c) fb3Var).a.f0) == null || l2cVar.b == null) {
                return false;
            }
            l2c l2cVar2 = ((q2c) fb3Var).a.f0;
            n57 n57Var = l2cVar2 == null ? null : l2cVar2.b;
            if (n57Var != null) {
                n57Var.collapseActionView();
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
    public final void s(zo zoVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = zoVar.m;
        int i2 = zoVar.a;
        if (z || this.a0) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, zoVar.h)) {
            h(zoVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !u(zoVar, keyEvent)) {
            return;
        }
        yo yoVar = zoVar.e;
        if (yoVar != null) {
            boolean z2 = zoVar.n;
            if (!z2) {
                View view = zoVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    zoVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = zoVar.c;
                    layoutParams2.windowAnimations = zoVar.d;
                    windowManager.addView(zoVar.e, layoutParams2);
                    zoVar.m = true;
                    if (i2 == 0) {
                        w();
                        return;
                    }
                    return;
                }
                i = -2;
                zoVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = zoVar.c;
                layoutParams22.windowAnimations = zoVar.d;
                windowManager.addView(zoVar.e, layoutParams22);
                zoVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && yoVar.getChildCount() > 0) {
                zoVar.e.removeAllViews();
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
            cy2 cy2Var = new cy2(m, 0);
            cy2Var.getTheme().setTo(newTheme);
            zoVar.j = cy2Var;
            TypedArray obtainStyledAttributes = cy2Var.obtainStyledAttributes(o69.j);
            zoVar.b = obtainStyledAttributes.getResourceId(86, 0);
            zoVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            zoVar.e = new yo(this, zoVar.j);
            zoVar.c = (byte) 81;
        }
        View view2 = zoVar.g;
        if (view2 == null) {
            if (zoVar.h != null) {
                l25 l25Var = this.x;
                if (l25Var == null) {
                    l25Var = new l25(this);
                    this.x = l25Var;
                }
                if (zoVar.i == null) {
                    qa6 qa6Var = new qa6(zoVar.j);
                    zoVar.i = qa6Var;
                    qa6Var.e = l25Var;
                    j57 j57Var = zoVar.h;
                    j57Var.b(qa6Var, j57Var.a);
                }
                qa6 qa6Var2 = zoVar.i;
                yo yoVar2 = zoVar.e;
                if (qa6Var2.d == null) {
                    qa6Var2.d = (ExpandedMenuView) qa6Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) yoVar2, false);
                    pa6 pa6Var = qa6Var2.f;
                    if (pa6Var == null) {
                        pa6Var = new pa6(qa6Var2);
                        qa6Var2.f = pa6Var;
                    }
                    qa6Var2.d.setAdapter((ListAdapter) pa6Var);
                    qa6Var2.d.setOnItemClickListener(qa6Var2);
                }
                ExpandedMenuView expandedMenuView = qa6Var2.d;
                zoVar.f = expandedMenuView;
            }
            zoVar.n = true;
        }
        zoVar.f = view2;
        if (zoVar.f != null) {
            if (zoVar.g == null) {
                qa6 qa6Var3 = zoVar.i;
                pa6 pa6Var2 = qa6Var3.f;
                if (pa6Var2 == null) {
                    pa6Var2 = new pa6(qa6Var3);
                    qa6Var3.f = pa6Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = zoVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            zoVar.e.setBackgroundResource(zoVar.b);
            ViewParent parent = zoVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(zoVar.f);
            }
            zoVar.e.addView(zoVar.f, layoutParams3);
            if (!zoVar.f.hasFocus()) {
                zoVar.f.requestFocus();
            }
            i = -2;
            zoVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = zoVar.c;
            layoutParams222.windowAnimations = zoVar.d;
            windowManager.addView(zoVar.e, layoutParams222);
            zoVar.m = true;
            if (i2 == 0) {
            }
        }
        zoVar.n = true;
    }

    public final boolean t(zo zoVar, int i, KeyEvent keyEvent) {
        j57 j57Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((zoVar.k || u(zoVar, keyEvent)) && (j57Var = zoVar.h) != null) {
            return j57Var.performShortcut(i, keyEvent, 1);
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
    public final boolean u(zo zoVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.a0) {
            boolean z = zoVar.k;
            int i = zoVar.a;
            if (z) {
                return true;
            }
            zo zoVar2 = this.W;
            if (zoVar2 != null && zoVar2 != zoVar) {
                h(zoVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                zoVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((q2c) actionBarOverlayLayout4.e).l = true;
            }
            if (zoVar.g == null) {
                j57 j57Var = zoVar.h;
                if (j57Var == null) {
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
                            cy2 cy2Var = new cy2(context, 0);
                            cy2Var.getTheme().setTo(theme);
                            context = cy2Var;
                        }
                    }
                    j57 j57Var2 = new j57(context);
                    j57Var2.e = this;
                    j57 j57Var3 = zoVar.h;
                    if (j57Var2 != j57Var3) {
                        if (j57Var3 != null) {
                            j57Var3.r(zoVar.i);
                        }
                        zoVar.h = j57Var2;
                        qa6 qa6Var = zoVar.i;
                        if (qa6Var != null) {
                            j57Var2.b(qa6Var, j57Var2.a);
                        }
                    }
                    j57Var = zoVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    vr9 vr9Var = this.w;
                    if (vr9Var == null) {
                        vr9Var = new vr9((Object) this, (byte) 5);
                        this.w = vr9Var;
                    }
                    actionBarOverlayLayout2.f(j57Var, vr9Var);
                }
                zoVar.h.w();
                if (callback.onCreatePanelMenu(i, zoVar.h)) {
                    zoVar.o = false;
                    zoVar.h.w();
                    Bundle bundle = zoVar.p;
                    if (bundle != null) {
                        zoVar.h.s(bundle);
                        zoVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, zoVar.g, zoVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                            actionBarOverlayLayout3.f(null, this.w);
                        }
                        zoVar.h.v();
                        return false;
                    }
                    zoVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    zoVar.h.v();
                } else {
                    j57 j57Var4 = zoVar.h;
                    if (j57Var4 != null) {
                        if (j57Var4 != null) {
                            j57Var4.r(zoVar.i);
                        }
                        zoVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.s) != null) {
                        actionBarOverlayLayout.f(null, this.w);
                    }
                }
            }
            zoVar.k = true;
            zoVar.l = false;
            this.W = zoVar;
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
                    this.q0 = uo.b(this.p0, this);
                }
            } else if (onBackInvokedCallback != null) {
                uo.c(this.p0, onBackInvokedCallback);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

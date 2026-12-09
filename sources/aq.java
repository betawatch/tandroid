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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class aq extends op implements w77, LayoutInflater.Factory2 {
    public static final hua r0 = new hua(0);
    public static final int[] s0 = {R.attr.windowBackground};
    public static final boolean t0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView E;
    public PopupWindow F;
    public pp G;
    public qrc H;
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
    public zp[] V;
    public zp W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public Configuration b0;
    public final int c0;
    public final cq d;
    public int d0;
    public final Context e;
    public int e0;
    public Window f;
    public boolean f0;
    public wp g0;
    public vp h;
    public wp h0;
    public boolean i0;
    public int j0;
    public final pp k0;
    public boolean l0;
    public Rect m0;
    public wad n;
    public Rect n0;
    public bs o0;
    public OnBackInvokedDispatcher p0;
    public OnBackInvokedCallback q0;
    public CharSequence r;
    public ActionBarOverlayLayout s;
    public xu9 w;
    public a55 x;
    public h9 y;

    public aq(cq cqVar, cq cqVar2) {
        Context context = cqVar.getContext();
        Window window = cqVar.getWindow();
        this.H = null;
        this.I = true;
        this.c0 = -100;
        this.k0 = new pp(this, (byte) 0);
        this.e = context;
        this.d = cqVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.c0 == -100) {
            String name = this.d.getClass().getName();
            hua huaVar = r0;
            Integer num = (Integer) huaVar.get(name);
            if (num != null) {
                this.c0 = num.intValue();
                huaVar.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            e(window);
        }
        eq.c();
    }

    @Override // w77
    public final boolean A(y77 y77Var, MenuItem menuItem) {
        zp zpVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            y77 k = y77Var.k();
            zp[] zpVarArr = this.V;
            int length = zpVarArr != null ? zpVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    zpVar = zpVarArr[i];
                    if (zpVar != null && zpVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    zpVar = null;
                    break;
                }
            }
            if (zpVar != null) {
                return callback.onMenuItemSelected(zpVar.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r6.g() != false) goto L20;
     */
    @Override // w77
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R1(y77 y77Var) {
        ActionMenuView actionMenuView;
        d9 d9Var;
        d9 d9Var2;
        d9 d9Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((y5c) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.J) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((y5c) actionBarOverlayLayout2.e).a.a;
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
                ActionMenuView actionMenuView3 = ((y5c) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (d9Var2 = actionMenuView3.K) != null && d9Var2.g()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.s;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((y5c) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (d9Var3 = actionMenuView4.K) != null) {
                        d9Var3.d();
                    }
                    if (this.a0) {
                        return;
                    }
                    callback.onPanelClosed(dv7.s1, o(0).h);
                    return;
                }
                if (callback == null || this.a0) {
                    return;
                }
                if (this.i0 && (this.j0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    pp ppVar = this.k0;
                    decorView.removeCallbacks(ppVar);
                    ppVar.run();
                }
                zp o = o(0);
                y77 y77Var2 = o.h;
                if (y77Var2 == null || o.o || !callback.onPreparePanel(0, o.g, y77Var2)) {
                    return;
                }
                callback.onMenuOpened(dv7.s1, o.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.s;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((y5c) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (d9Var = actionMenuView5.K) == null) {
                    return;
                }
                d9Var.l();
                return;
            }
        }
        zp o2 = o(0);
        o2.n = true;
        h(o2, false);
        s(o2, null);
    }

    @Override // op
    public final void a() {
        this.Y = true;
        d(false);
        l();
        this.b0 = new Configuration(this.e.getResources().getConfiguration());
        this.Z = true;
    }

    @Override // op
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
            i = op.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            bqb.d("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        wp wpVar = this.h0;
                        if (wpVar == null) {
                            wpVar = new wp(this, context);
                            this.h0 = wpVar;
                        }
                        i2 = wpVar.e();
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
            sp.b(configuration2);
        } else {
            mh6.b(rp.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!z6f.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            z6f.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        z6f.h = true;
                    }
                    Field field = z6f.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!z6f.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    z6f.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                z6f.b = true;
                            }
                            Field field2 = z6f.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                z6f.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!z6f.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            z6f.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        z6f.b = true;
                    }
                    Field field3 = z6f.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        z6f.a(obj2);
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
            wp wpVar2 = this.g0;
            if (wpVar2 != null) {
                wpVar2.c();
            }
        }
        wp wpVar3 = this.h0;
        if (i == 3) {
            if (wpVar3 == null) {
                wpVar3 = new wp(this, context);
                this.h0 = wpVar3;
            }
            wpVar3.l();
        } else if (wpVar3 != null) {
            wpVar3.c();
        }
        return z2;
    }

    public final void e(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            bqb.d("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof vp) {
            bqb.d("AppCompat has already installed itself into the Window");
            return;
        }
        vp vpVar = new vp(this, callback);
        this.h = vpVar;
        window.setCallback(vpVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, s0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            eq a = eq.a();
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
            up.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.q0 = null;
        }
        this.p0 = null;
        w();
    }

    public final void f(int i, zp zpVar, y77 y77Var) {
        if (y77Var == null) {
            if (zpVar == null && i >= 0) {
                zp[] zpVarArr = this.V;
                if (i < zpVarArr.length) {
                    zpVar = zpVarArr[i];
                }
            }
            if (zpVar != null) {
                y77Var = zpVar.h;
            }
        }
        if ((zpVar == null || zpVar.m) && !this.a0) {
            vp vpVar = this.h;
            Window.Callback callback = this.f.getCallback();
            vpVar.getClass();
            try {
                vpVar.d = true;
                callback.onPanelClosed(i, y77Var);
            } finally {
                vpVar.d = false;
            }
        }
    }

    public final void g(y77 y77Var) {
        d9 d9Var;
        if (this.U) {
            return;
        }
        this.U = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((y5c) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (d9Var = actionMenuView.K) != null) {
            d9Var.d();
            a9 a9Var = d9Var.K;
            if (a9Var != null && a9Var.b()) {
                a9Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.a0) {
            callback.onPanelClosed(dv7.s1, y77Var);
        }
        this.U = false;
    }

    public final void h(zp zpVar, boolean z) {
        yp ypVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        d9 d9Var;
        if (z && zpVar.a == 0 && (actionBarOverlayLayout = this.s) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((y5c) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (d9Var = actionMenuView.K) != null && d9Var.g()) {
                g(zpVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && zpVar.m && (ypVar = zpVar.e) != null) {
            windowManager.removeView(ypVar);
            if (z) {
                f(zpVar.a, zpVar, null);
            }
        }
        zpVar.k = false;
        zpVar.l = false;
        zpVar.m = false;
        zpVar.f = null;
        zpVar.n = true;
        if (this.W == zpVar) {
            this.W = null;
        }
        if (zpVar.a == 0) {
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
        cq cqVar = this.d;
        if ((!(cqVar instanceof f36) && !js8.A(cqVar)) || (decorView = this.f.getDecorView()) == null || !aqc.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                vp vpVar = this.h;
                Window.Callback callback = this.f.getCallback();
                vpVar.getClass();
                try {
                    vpVar.c = true;
                } finally {
                    vpVar.c = false;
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
                        zp o = o(0);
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
                        zp o2 = o(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.s;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((y5c) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.J && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((y5c) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (d9Var = actionMenuView2.K) == null || !d9Var.g()) {
                                    if (!this.a0 && u(o2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.s;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((y5c) actionBarOverlayLayout3.e).a.a;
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
                                    ActionMenuView actionMenuView4 = ((y5c) actionBarOverlayLayout4.e).a.a;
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
        zp o = o(i);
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
            zp o2 = o(0);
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
        int[] iArr = da9.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(dv7.B1)) {
            obtainStyledAttributes.recycle();
            bqb.d("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(dv7.J1, false)) {
            c(1);
        } else if (obtainStyledAttributes.getBoolean(dv7.B1, false)) {
            c(dv7.s1);
        }
        if (obtainStyledAttributes.getBoolean(dv7.C1, false)) {
            c(dv7.t1);
        }
        if (obtainStyledAttributes.getBoolean(dv7.D1, false)) {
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
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new fz2(context, typedValue.resourceId) : context).inflate(org.telegram.messenger.beta.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(org.telegram.messenger.beta.R.id.decor_content_parent);
            this.s = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.Q) {
                this.s.d(dv7.t1);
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
        oo6 oo6Var = new oo6(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(viewGroup, oo6Var);
        if (this.s == null) {
            this.L = (TextView) viewGroup.findViewById(org.telegram.messenger.beta.R.id.title);
        }
        Method method = wrc.a;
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
        contentFrameLayout.setAttachListener(new fid(this, (byte) 4));
        this.K = viewGroup;
        CharSequence charSequence = this.r;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.s;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                wad wadVar = this.n;
                if (wadVar != null) {
                    y5c y5cVar = (y5c) wadVar.e;
                    if (!y5cVar.g) {
                        Toolbar toolbar = y5cVar.a;
                        y5cVar.h = charSequence;
                        if ((y5cVar.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (y5cVar.g) {
                                aqc.m(toolbar.getRootView(), charSequence);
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
        WeakHashMap weakHashMap2 = aqc.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(dv7.H1, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(dv7.I1, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(dv7.G1)) {
            obtainStyledAttributes2.getValue(dv7.G1, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(dv7.E1)) {
            obtainStyledAttributes2.getValue(dv7.E1, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(dv7.F1)) {
            obtainStyledAttributes2.getValue(dv7.F1, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.J = true;
        zp o = o(0);
        if (this.a0 || o.h != null) {
            return;
        }
        q(dv7.s1);
    }

    public final void l() {
        if (this.f != null) {
            return;
        }
        bqb.d("We have not been given a Window");
    }

    public final Context m() {
        Context context;
        wad p = p();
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

    public final xp n(Context context) {
        wp wpVar = this.g0;
        if (wpVar == null) {
            kv9 kv9Var = kv9.e;
            if (kv9Var == null) {
                Context applicationContext = context.getApplicationContext();
                kv9Var = new kv9(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                kv9.e = kv9Var;
            }
            wpVar = new wp(this, kv9Var);
            this.g0 = wpVar;
        }
        return wpVar;
    }

    public final zp o(int i) {
        zp[] zpVarArr = this.V;
        if (zpVarArr == null || zpVarArr.length <= i) {
            zp[] zpVarArr2 = new zp[i + 1];
            if (zpVarArr != null) {
                System.arraycopy(zpVarArr, 0, zpVarArr2, 0, zpVarArr.length);
            }
            this.V = zpVarArr2;
            zpVarArr = zpVarArr2;
        }
        zp zpVar = zpVarArr[i];
        if (zpVar != null) {
            return zpVar;
        }
        zp zpVar2 = new zp();
        zpVar2.a = i;
        zpVar2.n = false;
        zpVarArr[i] = zpVar2;
        return zpVar2;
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
        View oqVar;
        bs bsVar = this.o0;
        View view2 = null;
        if (bsVar == null) {
            int[] iArr = da9.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(dv7.A1);
            if (string == null) {
                bsVar = new bs();
                this.o0 = bsVar;
            } else {
                try {
                    bs bsVar2 = (bs) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.o0 = bsVar2;
                    bsVar = bsVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    bsVar = new bs();
                    this.o0 = bsVar;
                }
            }
        }
        int i = jmc.a;
        bsVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, da9.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context fz2Var = (resourceId == 0 || ((context instanceof fz2) && ((fz2) context).a == resourceId)) ? context : new fz2(context, resourceId);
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
                oqVar = new oq(fz2Var, attributeSet);
                break;
            case 1:
                oqVar = new mp(fz2Var, attributeSet);
                break;
            case 2:
                oqVar = new lq(fz2Var, attributeSet);
                break;
            case 3:
                oqVar = new rr(fz2Var, attributeSet);
                break;
            case 4:
                oqVar = new iq(fz2Var, attributeSet, org.telegram.messenger.beta.R.attr.imageButtonStyle);
                break;
            case 5:
                oqVar = new qq(fz2Var, attributeSet);
                break;
            case 6:
                oqVar = new er(fz2Var, attributeSet);
                break;
            case 7:
                oqVar = new nq(fz2Var, attributeSet);
                break;
            case '\b':
                oqVar = new zr(fz2Var, attributeSet);
                break;
            case '\t':
                oqVar = new kq(fz2Var, attributeSet, 0);
                break;
            case '\n':
                oqVar = new jp(fz2Var, attributeSet);
                break;
            case 11:
                oqVar = new lp(fz2Var, attributeSet);
                break;
            case '\f':
                oqVar = new gq(fz2Var, attributeSet);
                break;
            case '\r':
                oqVar = new kp(fz2Var, attributeSet);
                break;
            default:
                oqVar = null;
                break;
        }
        if (oqVar == null && context != fz2Var) {
            Object[] objArr = bsVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = fz2Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = bs.g;
                        if (i2 < 3) {
                            View a = bsVar.a(fz2Var, str, strArr[i2]);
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
                    View a2 = bsVar.a(fz2Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            oqVar = view2;
        }
        if (oqVar != null) {
            Context context3 = oqVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = aqc.a;
                if (oqVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, bs.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        oqVar.setOnClickListener(new as(oqVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = fz2Var.obtainStyledAttributes(attributeSet, bs.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = aqc.a;
                    new opc(org.telegram.messenger.beta.R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(oqVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = fz2Var.obtainStyledAttributes(attributeSet, bs.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    aqc.m(oqVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = fz2Var.obtainStyledAttributes(attributeSet, bs.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = aqc.a;
                    new opc(org.telegram.messenger.beta.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, (byte) 0).a(oqVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return oqVar;
    }

    public final wad p() {
        wad wadVar;
        k();
        if (this.P && (wadVar = this.n) == null) {
            cq cqVar = this.d;
            if (js8.A(cqVar)) {
                wadVar = new wad(cqVar);
                this.n = wadVar;
            }
            if (wadVar != null) {
                wadVar.c(this.l0);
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
        WeakHashMap weakHashMap = aqc.a;
        decorView.postOnAnimation(this.k0);
        this.i0 = true;
    }

    public final boolean r() {
        ic3 ic3Var;
        t5c t5cVar;
        boolean z = this.X;
        this.X = false;
        zp o = o(0);
        if (!o.m) {
            h9 h9Var = this.y;
            if (h9Var != null) {
                h9Var.b();
                return true;
            }
            wad p = p();
            if (p == null || (ic3Var = p.e) == null || (t5cVar = ((y5c) ic3Var).a.f0) == null || t5cVar.b == null) {
                return false;
            }
            t5c t5cVar2 = ((y5c) ic3Var).a.f0;
            c87 c87Var = t5cVar2 == null ? null : t5cVar2.b;
            if (c87Var != null) {
                c87Var.collapseActionView();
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
    public final void s(zp zpVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = zpVar.m;
        int i2 = zpVar.a;
        if (z || this.a0) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, zpVar.h)) {
            h(zpVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !u(zpVar, keyEvent)) {
            return;
        }
        yp ypVar = zpVar.e;
        if (ypVar != null) {
            boolean z2 = zpVar.n;
            if (!z2) {
                View view = zpVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    zpVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = zpVar.c;
                    layoutParams2.windowAnimations = zpVar.d;
                    windowManager.addView(zpVar.e, layoutParams2);
                    zpVar.m = true;
                    if (i2 == 0) {
                        w();
                        return;
                    }
                    return;
                }
                i = -2;
                zpVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = zpVar.c;
                layoutParams22.windowAnimations = zpVar.d;
                windowManager.addView(zpVar.e, layoutParams22);
                zpVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && ypVar.getChildCount() > 0) {
                zpVar.e.removeAllViews();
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
            fz2 fz2Var = new fz2(m, 0);
            fz2Var.getTheme().setTo(newTheme);
            zpVar.j = fz2Var;
            TypedArray obtainStyledAttributes = fz2Var.obtainStyledAttributes(da9.j);
            zpVar.b = obtainStyledAttributes.getResourceId(86, 0);
            zpVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            zpVar.e = new yp(this, zpVar.j);
            zpVar.c = (byte) 81;
        }
        View view2 = zpVar.g;
        if (view2 == null) {
            if (zpVar.h != null) {
                a55 a55Var = this.x;
                if (a55Var == null) {
                    a55Var = new a55(this, (byte) 5);
                    this.x = a55Var;
                }
                if (zpVar.i == null) {
                    fd6 fd6Var = new fd6(zpVar.j);
                    zpVar.i = fd6Var;
                    fd6Var.e = a55Var;
                    y77 y77Var = zpVar.h;
                    y77Var.b(fd6Var, y77Var.a);
                }
                fd6 fd6Var2 = zpVar.i;
                yp ypVar2 = zpVar.e;
                if (fd6Var2.d == null) {
                    fd6Var2.d = (ExpandedMenuView) fd6Var2.b.inflate(org.telegram.messenger.beta.R.layout.abc_expanded_menu_layout, (ViewGroup) ypVar2, false);
                    ed6 ed6Var = fd6Var2.f;
                    if (ed6Var == null) {
                        ed6Var = new ed6(fd6Var2);
                        fd6Var2.f = ed6Var;
                    }
                    fd6Var2.d.setAdapter((ListAdapter) ed6Var);
                    fd6Var2.d.setOnItemClickListener(fd6Var2);
                }
                ExpandedMenuView expandedMenuView = fd6Var2.d;
                zpVar.f = expandedMenuView;
            }
            zpVar.n = true;
        }
        zpVar.f = view2;
        if (zpVar.f != null) {
            if (zpVar.g == null) {
                fd6 fd6Var3 = zpVar.i;
                ed6 ed6Var2 = fd6Var3.f;
                if (ed6Var2 == null) {
                    ed6Var2 = new ed6(fd6Var3);
                    fd6Var3.f = ed6Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = zpVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            zpVar.e.setBackgroundResource(zpVar.b);
            ViewParent parent = zpVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(zpVar.f);
            }
            zpVar.e.addView(zpVar.f, layoutParams3);
            if (!zpVar.f.hasFocus()) {
                zpVar.f.requestFocus();
            }
            i = -2;
            zpVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = zpVar.c;
            layoutParams222.windowAnimations = zpVar.d;
            windowManager.addView(zpVar.e, layoutParams222);
            zpVar.m = true;
            if (i2 == 0) {
            }
        }
        zpVar.n = true;
    }

    public final boolean t(zp zpVar, int i, KeyEvent keyEvent) {
        y77 y77Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((zpVar.k || u(zpVar, keyEvent)) && (y77Var = zpVar.h) != null) {
            return y77Var.performShortcut(i, keyEvent, 1);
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
    public final boolean u(zp zpVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.a0) {
            boolean z = zpVar.k;
            int i = zpVar.a;
            if (z) {
                return true;
            }
            zp zpVar2 = this.W;
            if (zpVar2 != null && zpVar2 != zpVar) {
                h(zpVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                zpVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.s) != null) {
                actionBarOverlayLayout4.e();
                ((y5c) actionBarOverlayLayout4.e).l = true;
            }
            if (zpVar.g == null) {
                y77 y77Var = zpVar.h;
                if (y77Var == null) {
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
                            fz2 fz2Var = new fz2(context, 0);
                            fz2Var.getTheme().setTo(theme);
                            context = fz2Var;
                        }
                    }
                    y77 y77Var2 = new y77(context);
                    y77Var2.e = this;
                    y77 y77Var3 = zpVar.h;
                    if (y77Var2 != y77Var3) {
                        if (y77Var3 != null) {
                            y77Var3.r(zpVar.i);
                        }
                        zpVar.h = y77Var2;
                        fd6 fd6Var = zpVar.i;
                        if (fd6Var != null) {
                            y77Var2.b(fd6Var, y77Var2.a);
                        }
                    }
                    y77Var = zpVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.s) != null) {
                    xu9 xu9Var = this.w;
                    if (xu9Var == null) {
                        xu9Var = new xu9((Object) this, (byte) 5);
                        this.w = xu9Var;
                    }
                    actionBarOverlayLayout2.f(y77Var, xu9Var);
                }
                zpVar.h.w();
                if (callback.onCreatePanelMenu(i, zpVar.h)) {
                    zpVar.o = false;
                    zpVar.h.w();
                    Bundle bundle = zpVar.p;
                    if (bundle != null) {
                        zpVar.h.s(bundle);
                        zpVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, zpVar.g, zpVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.s) != null) {
                            actionBarOverlayLayout3.f(null, this.w);
                        }
                        zpVar.h.v();
                        return false;
                    }
                    zpVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    zpVar.h.v();
                } else {
                    y77 y77Var4 = zpVar.h;
                    if (y77Var4 != null) {
                        if (y77Var4 != null) {
                            y77Var4.r(zpVar.i);
                        }
                        zpVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.s) != null) {
                        actionBarOverlayLayout.f(null, this.w);
                    }
                }
            }
            zpVar.k = true;
            zpVar.l = false;
            this.W = zpVar;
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
                    this.q0 = up.b(this.p0, this);
                }
            } else if (onBackInvokedCallback != null) {
                up.c(this.p0, onBackInvokedCallback);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}

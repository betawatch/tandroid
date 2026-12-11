// default package

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class js2 implements w86 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final /* synthetic */ byte a;
    public os2 b;

    public /* synthetic */ js2(os2 os2Var, byte b) {
        this.a = b;
        this.b = os2Var;
    }

    @Override // w86
    public final void b(z86 z86Var, p86 p86Var) {
        switch (this.a) {
            case 0:
                if (p86Var == p86.ON_STOP) {
                    Window window = this.b.getWindow();
                    View peekDecorView = window != null ? window.peekDecorView() : null;
                    if (peekDecorView != null) {
                        peekDecorView.cancelPendingInputEvents();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (p86Var == p86.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    ms2 ms2Var = this.b.r;
                    os2 os2Var = ms2Var.d;
                    os2Var.getWindow().getDecorView().removeCallbacks(ms2Var);
                    os2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ms2Var);
                    return;
                }
                return;
            case 2:
                os2 os2Var2 = this.b;
                if (os2Var2.f == null) {
                    ls2 ls2Var = (ls2) os2Var2.getLastNonConfigurationInstance();
                    if (ls2Var != null) {
                        os2Var2.f = ls2Var.a;
                    }
                    if (os2Var2.f == null) {
                        os2Var2.f = new zpc();
                    }
                }
                os2Var2.d.b(this);
                return;
            case 3:
                if (p86Var != p86.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                    return;
                }
                bz7 bz7Var = this.b.n;
                OnBackInvokedDispatcher a = ks2.a((os2) z86Var);
                bz7Var.getClass();
                a.getClass();
                bz7Var.e = a;
                bz7Var.b(bz7Var.g);
                return;
            default:
                if (p86Var == p86.ON_DESTROY) {
                    if (c == 0) {
                        try {
                            c = (byte) 2;
                            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                            e = declaredField;
                            declaredField.setAccessible(true);
                            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                            f = declaredField2;
                            declaredField2.setAccessible(true);
                            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                            d = declaredField3;
                            declaredField3.setAccessible(true);
                            c = (byte) 1;
                        } catch (NoSuchFieldException unused) {
                        }
                    }
                    if (c == 1) {
                        InputMethodManager inputMethodManager = (InputMethodManager) this.b.getSystemService("input_method");
                        try {
                            Object obj = d.get(inputMethodManager);
                            if (obj != null) {
                                synchronized (obj) {
                                    try {
                                        try {
                                            View view = (View) e.get(inputMethodManager);
                                            if (view != null) {
                                                if (!view.isAttachedToWindow()) {
                                                    try {
                                                        f.set(inputMethodManager, null);
                                                        inputMethodManager.isActive();
                                                    } catch (IllegalAccessException unused2) {
                                                    }
                                                }
                                            }
                                        } catch (IllegalAccessException unused3) {
                                        }
                                    } catch (ClassCastException unused4) {
                                    }
                                }
                                return;
                            }
                            return;
                        } catch (IllegalAccessException unused5) {
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ js2() {
        this.a = (byte) 4;
    }
}

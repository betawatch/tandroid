// default package

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class uu2 implements ag6 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final /* synthetic */ byte a;
    public zu2 b;

    public /* synthetic */ uu2(zu2 zu2Var, byte b) {
        this.a = b;
        this.b = zu2Var;
    }

    @Override // ag6
    public final void b(dg6 dg6Var, tf6 tf6Var) {
        switch (this.a) {
            case 0:
                if (tf6Var == tf6.ON_STOP) {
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
                if (tf6Var == tf6.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    xu2 xu2Var = this.b.r;
                    zu2 zu2Var = xu2Var.d;
                    zu2Var.getWindow().getDecorView().removeCallbacks(xu2Var);
                    zu2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(xu2Var);
                    return;
                }
                return;
            case 2:
                zu2 zu2Var2 = this.b;
                if (zu2Var2.f == null) {
                    wu2 wu2Var = (wu2) zu2Var2.getLastNonConfigurationInstance();
                    if (wu2Var != null) {
                        zu2Var2.f = wu2Var.a;
                    }
                    if (zu2Var2.f == null) {
                        zu2Var2.f = new nme();
                    }
                }
                zu2Var2.d.b(this);
                return;
            case 3:
                if (tf6Var != tf6.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                    return;
                }
                d78 d78Var = this.b.n;
                OnBackInvokedDispatcher a = vu2.a((zu2) dg6Var);
                d78Var.getClass();
                a.getClass();
                d78Var.e = a;
                d78Var.b(d78Var.g);
                return;
            default:
                if (tf6Var == tf6.ON_DESTROY) {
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

    public /* synthetic */ uu2() {
        this.a = (byte) 4;
    }
}

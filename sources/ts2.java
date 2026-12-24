// default package

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ts2 implements ja6 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final /* synthetic */ byte a;
    public ys2 b;

    public /* synthetic */ ts2(ys2 ys2Var, byte b) {
        this.a = b;
        this.b = ys2Var;
    }

    @Override // ja6
    public final void b(ma6 ma6Var, ca6 ca6Var) {
        switch (this.a) {
            case 0:
                if (ca6Var == ca6.ON_STOP) {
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
                if (ca6Var == ca6.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    ws2 ws2Var = this.b.r;
                    ys2 ys2Var = ws2Var.d;
                    ys2Var.getWindow().getDecorView().removeCallbacks(ws2Var);
                    ys2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(ws2Var);
                    return;
                }
                return;
            case 2:
                ys2 ys2Var2 = this.b;
                if (ys2Var2.f == null) {
                    vs2 vs2Var = (vs2) ys2Var2.getLastNonConfigurationInstance();
                    if (vs2Var != null) {
                        ys2Var2.f = vs2Var.a;
                    }
                    if (ys2Var2.f == null) {
                        ys2Var2.f = new lvc();
                    }
                }
                ys2Var2.d.b(this);
                return;
            case 3:
                if (ca6Var != ca6.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                    return;
                }
                t18 t18Var = this.b.n;
                OnBackInvokedDispatcher a = us2.a((ys2) ma6Var);
                t18Var.getClass();
                a.getClass();
                t18Var.e = a;
                t18Var.b(t18Var.g);
                return;
            default:
                if (ca6Var == ca6.ON_DESTROY) {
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

    public /* synthetic */ ts2() {
        this.a = (byte) 4;
    }
}

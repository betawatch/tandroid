// default package

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gs2 implements aa6 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final /* synthetic */ byte a;
    public ls2 b;

    public /* synthetic */ gs2(ls2 ls2Var, byte b) {
        this.a = b;
        this.b = ls2Var;
    }

    @Override // aa6
    public final void b(da6 da6Var, t96 t96Var) {
        switch (this.a) {
            case 0:
                if (t96Var == t96.ON_STOP) {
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
                if (t96Var == t96.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    js2 js2Var = this.b.r;
                    ls2 ls2Var = js2Var.d;
                    ls2Var.getWindow().getDecorView().removeCallbacks(js2Var);
                    ls2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(js2Var);
                    return;
                }
                return;
            case 2:
                ls2 ls2Var2 = this.b;
                if (ls2Var2.f == null) {
                    is2 is2Var = (is2) ls2Var2.getLastNonConfigurationInstance();
                    if (is2Var != null) {
                        ls2Var2.f = is2Var.a;
                    }
                    if (ls2Var2.f == null) {
                        ls2Var2.f = new qef();
                    }
                }
                ls2Var2.d.b(this);
                return;
            case 3:
                if (t96Var != t96.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                    return;
                }
                k08 k08Var = this.b.n;
                OnBackInvokedDispatcher a = hs2.a((ls2) da6Var);
                k08Var.getClass();
                a.getClass();
                k08Var.e = a;
                k08Var.b(k08Var.g);
                return;
            default:
                if (t96Var == t96.ON_DESTROY) {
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

    public /* synthetic */ gs2() {
        this.a = (byte) 4;
    }
}

// default package

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class bs2 implements d76 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final /* synthetic */ byte a;
    public gs2 b;

    public /* synthetic */ bs2(gs2 gs2Var, byte b) {
        this.a = b;
        this.b = gs2Var;
    }

    @Override // d76
    public final void b(g76 g76Var, w66 w66Var) {
        switch (this.a) {
            case 0:
                if (w66Var == w66.ON_STOP) {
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
                if (w66Var == w66.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    es2 es2Var = this.b.r;
                    gs2 gs2Var = es2Var.d;
                    gs2Var.getWindow().getDecorView().removeCallbacks(es2Var);
                    gs2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(es2Var);
                    return;
                }
                return;
            case 2:
                gs2 gs2Var2 = this.b;
                if (gs2Var2.f == null) {
                    ds2 ds2Var = (ds2) gs2Var2.getLastNonConfigurationInstance();
                    if (ds2Var != null) {
                        gs2Var2.f = ds2Var.a;
                    }
                    if (gs2Var2.f == null) {
                        gs2Var2.f = new tnc();
                    }
                }
                gs2Var2.d.b(this);
                return;
            case 3:
                if (w66Var != w66.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                    return;
                }
                tw7 tw7Var = this.b.n;
                OnBackInvokedDispatcher a = cs2.a((gs2) g76Var);
                tw7Var.getClass();
                a.getClass();
                tw7Var.e = a;
                tw7Var.b(tw7Var.g);
                return;
            default:
                if (w66Var == w66.ON_DESTROY) {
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

    public /* synthetic */ bs2() {
        this.a = (byte) 4;
    }
}

// default package

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qr2 implements c56 {
    public static byte c = 0;
    public static Field d;
    public static Field e;
    public static Field f;
    public final /* synthetic */ byte a;
    public vr2 b;

    public /* synthetic */ qr2(vr2 vr2Var, byte b) {
        this.a = b;
        this.b = vr2Var;
    }

    @Override // c56
    public final void b(f56 f56Var, v46 v46Var) {
        switch (this.a) {
            case 0:
                if (v46Var == v46.ON_STOP) {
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
                if (v46Var == v46.ON_DESTROY) {
                    this.b.b.c = null;
                    if (!this.b.isChangingConfigurations()) {
                        this.b.f().a();
                    }
                    tr2 tr2Var = this.b.r;
                    vr2 vr2Var = tr2Var.d;
                    vr2Var.getWindow().getDecorView().removeCallbacks(tr2Var);
                    vr2Var.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(tr2Var);
                    return;
                }
                return;
            case 2:
                vr2 vr2Var2 = this.b;
                if (vr2Var2.f == null) {
                    sr2 sr2Var = (sr2) vr2Var2.getLastNonConfigurationInstance();
                    if (sr2Var != null) {
                        vr2Var2.f = sr2Var.a;
                    }
                    if (vr2Var2.f == null) {
                        vr2Var2.f = new ukc();
                    }
                }
                vr2Var2.d.b(this);
                return;
            case 3:
                if (v46Var != v46.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                    return;
                }
                au7 au7Var = this.b.n;
                OnBackInvokedDispatcher a = rr2.a((vr2) f56Var);
                au7Var.getClass();
                a.getClass();
                au7Var.e = a;
                au7Var.b(au7Var.g);
                return;
            default:
                if (v46Var == v46.ON_DESTROY) {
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

    public /* synthetic */ qr2() {
        this.a = (byte) 4;
    }
}

// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d57 extends y96 implements o47 {
    public static final Method U;
    public rq9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // o47
    public final void B(l47 l47Var, p47 p47Var) {
        rq9 rq9Var = this.T;
        if (rq9Var != null) {
            rq9Var.B(l47Var, p47Var);
        }
    }

    @Override // o47
    public final void f0(l47 l47Var, p47 p47Var) {
        rq9 rq9Var = this.T;
        if (rq9Var != null) {
            rq9Var.f0(l47Var, p47Var);
        }
    }

    @Override // y96
    public final is3 o(Context context, boolean z) {
        c57 c57Var = new c57(context, z);
        c57Var.setHoverListener(this);
        return c57Var;
    }
}

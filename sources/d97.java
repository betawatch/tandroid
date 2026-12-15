// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class d97 extends je6 implements o87 {
    public static final Method U;
    public zv9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // o87
    public final void j(l87 l87Var, p87 p87Var) {
        zv9 zv9Var = this.T;
        if (zv9Var != null) {
            zv9Var.j(l87Var, p87Var);
        }
    }

    @Override // je6
    public final vu3 p(Context context, boolean z) {
        c97 c97Var = new c97(context, z);
        c97Var.setHoverListener(this);
        return c97Var;
    }

    @Override // o87
    public final void t(l87 l87Var, p87 p87Var) {
        zv9 zv9Var = this.T;
        if (zv9Var != null) {
            zv9Var.t(l87Var, p87Var);
        }
    }
}

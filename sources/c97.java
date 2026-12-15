// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class c97 extends ie6 implements n87 {
    public static final Method U;
    public yv9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // n87
    public final void j(k87 k87Var, o87 o87Var) {
        yv9 yv9Var = this.T;
        if (yv9Var != null) {
            yv9Var.j(k87Var, o87Var);
        }
    }

    @Override // ie6
    public final uu3 p(Context context, boolean z) {
        b97 b97Var = new b97(context, z);
        b97Var.setHoverListener(this);
        return b97Var;
    }

    @Override // n87
    public final void t(k87 k87Var, o87 o87Var) {
        yv9 yv9Var = this.T;
        if (yv9Var != null) {
            yv9Var.t(k87Var, o87Var);
        }
    }
}

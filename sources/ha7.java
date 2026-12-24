// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ha7 extends xe6 implements s97 {
    public static final Method U;
    public vx9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // s97
    public final void K(p97 p97Var, t97 t97Var) {
        vx9 vx9Var = this.T;
        if (vx9Var != null) {
            vx9Var.K(p97Var, t97Var);
        }
    }

    @Override // xe6
    public final wu3 o(Context context, boolean z) {
        ga7 ga7Var = new ga7(context, z);
        ga7Var.setHoverListener(this);
        return ga7Var;
    }

    @Override // s97
    public final void r(p97 p97Var, t97 t97Var) {
        vx9 vx9Var = this.T;
        if (vx9Var != null) {
            vx9Var.r(p97Var, t97Var);
        }
    }
}

// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class u67 extends pb6 implements f67 {
    public static final Method U;
    public ks9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // f67
    public final void g(c67 c67Var, g67 g67Var) {
        ks9 ks9Var = this.T;
        if (ks9Var != null) {
            ks9Var.g(c67Var, g67Var);
        }
    }

    @Override // f67
    public final void o(c67 c67Var, g67 g67Var) {
        ks9 ks9Var = this.T;
        if (ks9Var != null) {
            ks9Var.o(c67Var, g67Var);
        }
    }

    @Override // pb6
    public final wt3 q(Context context, boolean z) {
        t67 t67Var = new t67(context, z);
        t67Var.setHoverListener(this);
        return t67Var;
    }
}

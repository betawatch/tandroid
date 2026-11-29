// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class v47 extends q96 implements g47 {
    public static final Method U;
    public tp9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // g47
    public final void B(d47 d47Var, h47 h47Var) {
        tp9 tp9Var = this.T;
        if (tp9Var != null) {
            tp9Var.B(d47Var, h47Var);
        }
    }

    @Override // g47
    public final void f0(d47 d47Var, h47 h47Var) {
        tp9 tp9Var = this.T;
        if (tp9Var != null) {
            tp9Var.f0(d47Var, h47Var);
        }
    }

    @Override // q96
    public final dt3 o(Context context, boolean z) {
        u47 u47Var = new u47(context, z);
        u47Var.setHoverListener(this);
        return u47Var;
    }
}

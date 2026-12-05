// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g77 extends bc6 implements r67 {
    public static final Method U;
    public qt9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // r67
    public final void d(o67 o67Var, s67 s67Var) {
        qt9 qt9Var = this.T;
        if (qt9Var != null) {
            qt9Var.d(o67Var, s67Var);
        }
    }

    @Override // r67
    public final void o(o67 o67Var, s67 s67Var) {
        qt9 qt9Var = this.T;
        if (qt9Var != null) {
            qt9Var.o(o67Var, s67Var);
        }
    }

    @Override // bc6
    public final yt3 q(Context context, boolean z) {
        f77 f77Var = new f77(context, z);
        f77Var.setHoverListener(this);
        return f77Var;
    }
}

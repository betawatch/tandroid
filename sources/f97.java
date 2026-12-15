// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class f97 extends le6 implements q87 {
    public static final Method U;
    public bw9 T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // q87
    public final void j(n87 n87Var, r87 r87Var) {
        bw9 bw9Var = this.T;
        if (bw9Var != null) {
            bw9Var.j(n87Var, r87Var);
        }
    }

    @Override // le6
    public final vu3 p(Context context, boolean z) {
        e97 e97Var = new e97(context, z);
        e97Var.setHoverListener(this);
        return e97Var;
    }

    @Override // q87
    public final void t(n87 n87Var, r87 r87Var) {
        bw9 bw9Var = this.T;
        if (bw9Var != null) {
            bw9Var.t(n87Var, r87Var);
        }
    }
}

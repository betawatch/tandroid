// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ig7 extends yk6 implements tf7 {
    public static final Method X;
    public n4a W;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                X = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // tf7
    public final void G(qf7 qf7Var, uf7 uf7Var) {
        n4a n4aVar = this.W;
        if (n4aVar != null) {
            n4aVar.G(qf7Var, uf7Var);
        }
    }

    @Override // tf7
    public final void i(qf7 qf7Var, uf7 uf7Var) {
        n4a n4aVar = this.W;
        if (n4aVar != null) {
            n4aVar.i(qf7Var, uf7Var);
        }
    }

    @Override // yk6
    public final ry3 p(Context context, boolean z) {
        hg7 hg7Var = new hg7(context, z);
        hg7Var.setHoverListener(this);
        return hg7Var;
    }
}

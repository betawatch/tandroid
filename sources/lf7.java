// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lf7 extends qk6 implements we7 {
    public static final Method X;
    public h3a W;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                X = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // we7
    public final void j(te7 te7Var, xe7 xe7Var) {
        h3a h3aVar = this.W;
        if (h3aVar != null) {
            h3aVar.j(te7Var, xe7Var);
        }
    }

    @Override // qk6
    public final ky3 p(Context context, boolean z) {
        kf7 kf7Var = new kf7(context, z);
        kf7Var.setHoverListener(this);
        return kf7Var;
    }

    @Override // we7
    public final void t(te7 te7Var, xe7 xe7Var) {
        h3a h3aVar = this.W;
        if (h3aVar != null) {
            h3aVar.t(te7Var, xe7Var);
        }
    }
}

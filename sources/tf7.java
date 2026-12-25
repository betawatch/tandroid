// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class tf7 extends wk6 implements ef7 {
    public static final Method X;
    public m3a W;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                X = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // ef7
    public final void G(bf7 bf7Var, ff7 ff7Var) {
        m3a m3aVar = this.W;
        if (m3aVar != null) {
            m3aVar.G(bf7Var, ff7Var);
        }
    }

    @Override // ef7
    public final void i(bf7 bf7Var, ff7 ff7Var) {
        m3a m3aVar = this.W;
        if (m3aVar != null) {
            m3aVar.i(bf7Var, ff7Var);
        }
    }

    @Override // wk6
    public final py3 p(Context context, boolean z) {
        sf7 sf7Var = new sf7(context, z);
        sf7Var.setHoverListener(this);
        return sf7Var;
    }
}

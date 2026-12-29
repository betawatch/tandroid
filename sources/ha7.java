// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ha7 extends re6 implements s97 {
    public static final Method X;
    public kq6 W;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                X = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // s97
    public final void c(p97 p97Var, t97 t97Var) {
        kq6 kq6Var = this.W;
        if (kq6Var != null) {
            kq6Var.c(p97Var, t97Var);
        }
    }

    @Override // s97
    public final void k(p97 p97Var, t97 t97Var) {
        kq6 kq6Var = this.W;
        if (kq6Var != null) {
            kq6Var.k(p97Var, t97Var);
        }
    }

    @Override // re6
    public final lv3 q(Context context, boolean z) {
        ga7 ga7Var = new ga7(context, z);
        ga7Var.setHoverListener(this);
        return ga7Var;
    }
}

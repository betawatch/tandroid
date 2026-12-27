// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l42 extends iz4 {
    public final t42 O;

    public l42(t42 t42Var, krd krdVar, Context context) {
        super(context, krdVar);
        this.O = t42Var;
    }

    public final boolean h() {
        n7 n7Var = this.r;
        boolean isFocused = n7Var.isFocused();
        t42 t42Var = this.O;
        boolean z = isFocused && t42Var.J;
        if (n7Var.length() == 0 && !z) {
            t42Var.getClass();
            if (!n7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                t42Var.c.requestFocus();
                return false;
            }
            n7Var.clearFocus();
            return false;
        }
        if (n7Var.length() > 0) {
            n7Var.setText("");
        }
        t42Var.j(n7Var);
        if (!n7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            t42Var.c.requestFocus();
            return true;
        }
        n7Var.clearFocus();
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.O.A0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}

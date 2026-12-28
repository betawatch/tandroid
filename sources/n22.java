// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n22 extends iv4 {
    public final v22 O;

    public n22(v22 v22Var, wie wieVar, Context context) {
        super(context, wieVar);
        this.O = v22Var;
    }

    public final boolean h() {
        l7 l7Var = this.r;
        boolean isFocused = l7Var.isFocused();
        v22 v22Var = this.O;
        boolean z = isFocused && v22Var.J;
        if (l7Var.length() == 0 && !z) {
            v22Var.getClass();
            if (!l7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                v22Var.c.requestFocus();
                return false;
            }
            l7Var.clearFocus();
            return false;
        }
        if (l7Var.length() > 0) {
            l7Var.setText("");
        }
        v22Var.j(l7Var);
        if (!l7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            v22Var.c.requestFocus();
            return true;
        }
        l7Var.clearFocus();
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.O.A0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}

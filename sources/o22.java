// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o22 extends st4 {
    public final w22 L;

    public o22(w22 w22Var, hvb hvbVar, Context context) {
        super(context, hvbVar);
        this.L = w22Var;
    }

    public final boolean h() {
        m7 m7Var = this.r;
        boolean isFocused = m7Var.isFocused();
        w22 w22Var = this.L;
        boolean z = isFocused && w22Var.G;
        if (m7Var.length() == 0 && !z) {
            w22Var.getClass();
            if (!m7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                w22Var.c.requestFocus();
                return false;
            }
            m7Var.clearFocus();
            return false;
        }
        if (m7Var.length() > 0) {
            m7Var.setText("");
        }
        w22Var.j(m7Var);
        if (!m7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            w22Var.c.requestFocus();
            return true;
        }
        m7Var.clearFocus();
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.L.A0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}

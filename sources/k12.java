// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k12 extends vs4 {
    public final s12 O;

    public k12(s12 s12Var, wue wueVar, Context context) {
        super(context, wueVar);
        this.O = s12Var;
    }

    public final boolean h() {
        n7 n7Var = this.r;
        boolean isFocused = n7Var.isFocused();
        s12 s12Var = this.O;
        boolean z = isFocused && s12Var.J;
        if (n7Var.length() == 0 && !z) {
            s12Var.getClass();
            if (!n7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                s12Var.c.requestFocus();
                return false;
            }
            n7Var.clearFocus();
            return false;
        }
        if (n7Var.length() > 0) {
            n7Var.setText("");
        }
        s12Var.j(n7Var);
        if (!n7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            s12Var.c.requestFocus();
            return true;
        }
        n7Var.clearFocus();
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.O.z0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}

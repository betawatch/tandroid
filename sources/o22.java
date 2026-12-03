// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class o22 extends jt4 {
    public final w22 L;

    public o22(w22 w22Var, stb stbVar, Context context) {
        super(context, stbVar);
        this.L = w22Var;
    }

    public final boolean h() {
        l7 l7Var = this.r;
        boolean isFocused = l7Var.isFocused();
        w22 w22Var = this.L;
        boolean z = isFocused && w22Var.G;
        if (l7Var.length() == 0 && !z) {
            w22Var.getClass();
            if (!l7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                w22Var.c.requestFocus();
                return false;
            }
            l7Var.clearFocus();
            return false;
        }
        if (l7Var.length() > 0) {
            l7Var.setText("");
        }
        w22Var.j(l7Var);
        if (!l7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            w22Var.c.requestFocus();
            return true;
        }
        l7Var.clearFocus();
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.L.A0(this.r, true);
        return super.onInterceptTouchEvent(motionEvent);
    }
}

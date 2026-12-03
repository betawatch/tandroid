// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class p22 extends kt4 {
    public final x22 L;

    public p22(x22 x22Var, stb stbVar, Context context) {
        super(context, stbVar);
        this.L = x22Var;
    }

    public final boolean h() {
        l7 l7Var = this.r;
        boolean isFocused = l7Var.isFocused();
        x22 x22Var = this.L;
        boolean z = isFocused && x22Var.G;
        if (l7Var.length() == 0 && !z) {
            x22Var.getClass();
            if (!l7Var.hasFocus()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 28) {
                x22Var.c.requestFocus();
                return false;
            }
            l7Var.clearFocus();
            return false;
        }
        if (l7Var.length() > 0) {
            l7Var.setText("");
        }
        x22Var.j(l7Var);
        if (!l7Var.hasFocus()) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 28) {
            x22Var.c.requestFocus();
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

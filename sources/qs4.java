// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qs4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rs4 b;

    public /* synthetic */ qs4(rs4 rs4Var, byte b) {
        this.a = b;
        this.b = rs4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rs4 rs4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = rs4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                rs4Var.a();
                View view = rs4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && rs4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    rs4Var.h = true;
                    break;
                }
                break;
        }
    }
}

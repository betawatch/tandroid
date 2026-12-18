// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow4 b;

    public /* synthetic */ nw4(ow4 ow4Var, byte b) {
        this.a = b;
        this.b = ow4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ow4 ow4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = ow4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                ow4Var.a();
                View view = ow4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ow4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    ow4Var.h = true;
                    break;
                }
                break;
        }
    }
}

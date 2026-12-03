// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr4 b;

    public /* synthetic */ lr4(mr4 mr4Var, byte b) {
        this.a = b;
        this.b = mr4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mr4 mr4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = mr4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                mr4Var.a();
                View view = mr4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && mr4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    mr4Var.h = true;
                    break;
                }
                break;
        }
    }
}

// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class os4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps4 b;

    public /* synthetic */ os4(ps4 ps4Var, byte b) {
        this.a = b;
        this.b = ps4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ps4 ps4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = ps4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                ps4Var.a();
                View view = ps4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ps4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    ps4Var.h = true;
                    break;
                }
                break;
        }
    }
}

// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class nr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ or4 b;

    public /* synthetic */ nr4(or4 or4Var, byte b) {
        this.a = b;
        this.b = or4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        or4 or4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = or4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                or4Var.a();
                View view = or4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && or4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    or4Var.h = true;
                    break;
                }
                break;
        }
    }
}

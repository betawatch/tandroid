// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bs4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cs4 b;

    public /* synthetic */ bs4(cs4 cs4Var, byte b) {
        this.a = b;
        this.b = cs4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cs4 cs4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = cs4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                cs4Var.a();
                View view = cs4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && cs4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    cs4Var.h = true;
                    break;
                }
                break;
        }
    }
}

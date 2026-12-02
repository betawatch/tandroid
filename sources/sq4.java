// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class sq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tq4 b;

    public /* synthetic */ sq4(tq4 tq4Var, byte b) {
        this.a = b;
        this.b = tq4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tq4 tq4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = tq4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                tq4Var.a();
                View view = tq4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && tq4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    tq4Var.h = true;
                    break;
                }
                break;
        }
    }
}

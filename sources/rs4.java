// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rs4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss4 b;

    public /* synthetic */ rs4(ss4 ss4Var, byte b) {
        this.a = b;
        this.b = ss4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ss4 ss4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = ss4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                ss4Var.a();
                View view = ss4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ss4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    ss4Var.h = true;
                    break;
                }
                break;
        }
    }
}

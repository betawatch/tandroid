// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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

// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot4 b;

    public /* synthetic */ nt4(ot4 ot4Var, byte b) {
        this.a = b;
        this.b = ot4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ot4 ot4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = ot4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                ot4Var.a();
                View view = ot4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ot4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    ot4Var.h = true;
                    break;
                }
                break;
        }
    }
}

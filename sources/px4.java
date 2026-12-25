// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class px4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx4 b;

    public /* synthetic */ px4(qx4 qx4Var, byte b) {
        this.a = b;
        this.b = qx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qx4 qx4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = qx4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                qx4Var.a();
                View view = qx4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && qx4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    qx4Var.h = true;
                    break;
                }
                break;
        }
    }
}

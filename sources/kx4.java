// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lx4 b;

    public /* synthetic */ kx4(lx4 lx4Var, byte b) {
        this.a = b;
        this.b = lx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lx4 lx4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = lx4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                lx4Var.a();
                View view = lx4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && lx4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    lx4Var.h = true;
                    break;
                }
                break;
        }
    }
}

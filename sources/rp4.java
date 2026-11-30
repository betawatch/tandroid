// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp4 b;

    public /* synthetic */ rp4(sp4 sp4Var, byte b) {
        this.a = b;
        this.b = sp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sp4 sp4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = sp4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                sp4Var.a();
                View view = sp4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && sp4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    sp4Var.h = true;
                    break;
                }
                break;
        }
    }
}

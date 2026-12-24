// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx4 b;

    public /* synthetic */ rx4(sx4 sx4Var, byte b) {
        this.a = b;
        this.b = sx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sx4 sx4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = sx4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                sx4Var.a();
                View view = sx4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && sx4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    sx4Var.h = true;
                    break;
                }
                break;
        }
    }
}

// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class mr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr4 b;

    public /* synthetic */ mr4(nr4 nr4Var, byte b) {
        this.a = b;
        this.b = nr4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nr4 nr4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = nr4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                nr4Var.a();
                View view = nr4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && nr4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    nr4Var.h = true;
                    break;
                }
                break;
        }
    }
}

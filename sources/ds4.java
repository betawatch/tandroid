// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ds4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es4 b;

    public /* synthetic */ ds4(es4 es4Var, byte b) {
        this.a = b;
        this.b = es4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        es4 es4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = es4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                es4Var.a();
                View view = es4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && es4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    es4Var.h = true;
                    break;
                }
                break;
        }
    }
}

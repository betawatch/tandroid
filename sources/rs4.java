// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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

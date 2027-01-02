// default package

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp4 b;

    public /* synthetic */ fp4(gp4 gp4Var, byte b) {
        this.a = b;
        this.b = gp4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gp4 gp4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = gp4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                gp4Var.a();
                View view = gp4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && gp4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    gp4Var.h = true;
                    break;
                }
                break;
        }
    }
}

// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gp4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ ip4 c;

    public gp4(ip4 ip4Var) {
        this.c = ip4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        ip4 ip4Var = this.c;
        if (!ip4Var.f || ip4Var.n) {
            return false;
        }
        nza nzaVar = ip4Var.c.m;
        if ((f / 7.0f) + ((float) nzaVar.i) >= ip4Var.getWidth() / 2.0f) {
            displayMetrics = ip4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = ip4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        nzaVar.i = ip4.a(displayMetrics, f3);
        ip4Var.d.m.i = ip4.b(ip4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) ip4Var.d.m.i));
        ip4Var.c.h();
        ip4Var.d.h();
        ip4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ip4 ip4Var = this.c;
        int i = ip4Var.G;
        if (!ip4Var.n) {
            bm.r(ip4Var.r);
        }
        if (!ip4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) ip4Var.c.m.i;
            this.b = (float) ip4Var.d.m.i;
            ip4Var.f = true;
        }
        if (ip4Var.f && !ip4Var.n) {
            ip4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            ip4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            ip4Var.c.h();
            ip4Var.d.h();
        }
        return ip4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ip4 ip4Var = this.c;
        if (ip4Var.n || ip4Var.s) {
            return false;
        }
        ip4Var.c(true);
        return true;
    }
}

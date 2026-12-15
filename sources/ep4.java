// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ep4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ gp4 c;

    public ep4(gp4 gp4Var) {
        this.c = gp4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        gp4 gp4Var = this.c;
        if (!gp4Var.f || gp4Var.n) {
            return false;
        }
        kza kzaVar = gp4Var.c.m;
        if ((f / 7.0f) + ((float) kzaVar.i) >= gp4Var.getWidth() / 2.0f) {
            displayMetrics = gp4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = gp4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        kzaVar.i = gp4.a(displayMetrics, f3);
        gp4Var.d.m.i = gp4.b(gp4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) gp4Var.d.m.i));
        gp4Var.c.h();
        gp4Var.d.h();
        gp4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        gp4 gp4Var = this.c;
        int i = gp4Var.G;
        if (!gp4Var.n) {
            bm.r(gp4Var.r);
        }
        if (!gp4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) gp4Var.c.m.i;
            this.b = (float) gp4Var.d.m.i;
            gp4Var.f = true;
        }
        if (gp4Var.f && !gp4Var.n) {
            gp4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            gp4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            gp4Var.c.h();
            gp4Var.d.h();
        }
        return gp4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        gp4 gp4Var = this.c;
        if (gp4Var.n || gp4Var.s) {
            return false;
        }
        gp4Var.c(true);
        return true;
    }
}

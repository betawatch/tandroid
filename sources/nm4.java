// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nm4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ pm4 c;

    public nm4(pm4 pm4Var) {
        this.c = pm4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        pm4 pm4Var = this.c;
        if (!pm4Var.f || pm4Var.n) {
            return false;
        }
        rsa rsaVar = pm4Var.c.m;
        if ((f / 7.0f) + ((float) rsaVar.i) >= pm4Var.getWidth() / 2.0f) {
            displayMetrics = pm4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = pm4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        rsaVar.i = pm4.a(displayMetrics, f3);
        pm4Var.d.m.i = pm4.b(pm4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) pm4Var.d.m.i));
        pm4Var.c.h();
        pm4Var.d.h();
        pm4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        pm4 pm4Var = this.c;
        int i = pm4Var.G;
        if (!pm4Var.n) {
            hm.r(pm4Var.r);
        }
        if (!pm4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) pm4Var.c.m.i;
            this.b = (float) pm4Var.d.m.i;
            pm4Var.f = true;
        }
        if (pm4Var.f && !pm4Var.n) {
            pm4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            pm4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            pm4Var.c.h();
            pm4Var.d.h();
        }
        return pm4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        pm4 pm4Var = this.c;
        if (pm4Var.n || pm4Var.s) {
            return false;
        }
        pm4Var.c(true);
        return true;
    }
}

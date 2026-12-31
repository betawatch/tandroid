// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pn4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ rn4 c;

    public pn4(rn4 rn4Var) {
        this.c = rn4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        rn4 rn4Var = this.c;
        if (!rn4Var.f || rn4Var.n) {
            return false;
        }
        bta btaVar = rn4Var.c.m;
        if ((f / 7.0f) + ((float) btaVar.i) >= rn4Var.getWidth() / 2.0f) {
            displayMetrics = rn4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = rn4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        btaVar.i = rn4.a(displayMetrics, f3);
        rn4Var.d.m.i = rn4.b(rn4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) rn4Var.d.m.i));
        rn4Var.c.h();
        rn4Var.d.h();
        rn4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        rn4 rn4Var = this.c;
        int i = rn4Var.J;
        if (!rn4Var.n) {
            pm.r(rn4Var.r);
        }
        if (!rn4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) rn4Var.c.m.i;
            this.b = (float) rn4Var.d.m.i;
            rn4Var.f = true;
        }
        if (rn4Var.f && !rn4Var.n) {
            rn4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            rn4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            rn4Var.c.h();
            rn4Var.d.h();
        }
        return rn4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        rn4 rn4Var = this.c;
        if (rn4Var.n || rn4Var.s) {
            return false;
        }
        rn4Var.c(true);
        return true;
    }
}

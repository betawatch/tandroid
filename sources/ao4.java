// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ao4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ do4 c;

    public ao4(do4 do4Var) {
        this.c = do4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        do4 do4Var = this.c;
        if (!do4Var.f || do4Var.n) {
            return false;
        }
        nva nvaVar = do4Var.c.m;
        if ((f / 7.0f) + ((float) nvaVar.i) >= do4Var.getWidth() / 2.0f) {
            displayMetrics = do4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = do4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        nvaVar.i = do4.a(displayMetrics, f3);
        do4Var.d.m.i = do4.b(do4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) do4Var.d.m.i));
        do4Var.c.h();
        do4Var.d.h();
        do4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        do4 do4Var = this.c;
        int i = do4Var.G;
        if (!do4Var.n) {
            ol.r(do4Var.r);
        }
        if (!do4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) do4Var.c.m.i;
            this.b = (float) do4Var.d.m.i;
            do4Var.f = true;
        }
        if (do4Var.f && !do4Var.n) {
            do4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            do4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            do4Var.c.h();
            do4Var.d.h();
        }
        return do4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        do4 do4Var = this.c;
        if (do4Var.n || do4Var.s) {
            return false;
        }
        do4Var.c(true);
        return true;
    }
}

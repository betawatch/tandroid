// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class bo4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ eo4 c;

    public bo4(eo4 eo4Var) {
        this.c = eo4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        eo4 eo4Var = this.c;
        if (!eo4Var.f || eo4Var.n) {
            return false;
        }
        ova ovaVar = eo4Var.c.m;
        if ((f / 7.0f) + ((float) ovaVar.i) >= eo4Var.getWidth() / 2.0f) {
            displayMetrics = eo4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = eo4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        ovaVar.i = eo4.a(displayMetrics, f3);
        eo4Var.d.m.i = eo4.b(eo4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) eo4Var.d.m.i));
        eo4Var.c.h();
        eo4Var.d.h();
        eo4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        eo4 eo4Var = this.c;
        int i = eo4Var.G;
        if (!eo4Var.n) {
            ol.r(eo4Var.r);
        }
        if (!eo4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) eo4Var.c.m.i;
            this.b = (float) eo4Var.d.m.i;
            eo4Var.f = true;
        }
        if (eo4Var.f && !eo4Var.n) {
            eo4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            eo4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            eo4Var.c.h();
            eo4Var.d.h();
        }
        return eo4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        eo4 eo4Var = this.c;
        if (eo4Var.n || eo4Var.s) {
            return false;
        }
        eo4Var.c(true);
        return true;
    }
}

// default package

import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hn4 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public float b;
    public final /* synthetic */ jn4 c;

    public hn4(jn4 jn4Var) {
        this.c = jn4Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        DisplayMetrics displayMetrics;
        float f3;
        jn4 jn4Var = this.c;
        if (!jn4Var.f || jn4Var.n) {
            return false;
        }
        vua vuaVar = jn4Var.c.m;
        if ((f / 7.0f) + ((float) vuaVar.i) >= jn4Var.getWidth() / 2.0f) {
            displayMetrics = jn4Var.getResources().getDisplayMetrics();
            f3 = 2.1474836E9f;
        } else {
            displayMetrics = jn4Var.getResources().getDisplayMetrics();
            f3 = -2.1474836E9f;
        }
        vuaVar.i = jn4.a(displayMetrics, f3);
        jn4Var.d.m.i = jn4.b(jn4Var.getResources().getDisplayMetrics(), (f2 / 10.0f) + ((float) jn4Var.d.m.i));
        jn4Var.c.h();
        jn4Var.d.h();
        jn4Var.h = true;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jn4 jn4Var = this.c;
        int i = jn4Var.G;
        if (!jn4Var.n) {
            gl.r(jn4Var.r);
        }
        if (!jn4Var.f && (Math.abs(f) >= i || Math.abs(f2) >= i)) {
            this.a = (float) jn4Var.c.m.i;
            this.b = (float) jn4Var.d.m.i;
            jn4Var.f = true;
        }
        if (jn4Var.f && !jn4Var.n) {
            jn4Var.c.m.i = (motionEvent2.getRawX() + this.a) - motionEvent.getRawX();
            jn4Var.d.m.i = (motionEvent2.getRawY() + this.b) - motionEvent.getRawY();
            jn4Var.c.h();
            jn4Var.d.h();
        }
        return jn4Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        jn4 jn4Var = this.c;
        if (jn4Var.n || jn4Var.s) {
            return false;
        }
        jn4Var.c(true);
        return true;
    }
}

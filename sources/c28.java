// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c28 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ e28 d;

    public c28(e28 e28Var) {
        this.d = e28Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        e28 e28Var = this.d;
        boolean contains = e28Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (e28Var.f != contains) {
            e28Var.f = contains;
            e28Var.invalidate();
            if (contains) {
                d28 d28Var = e28Var.L;
                this.a = d28Var != null ? d28Var.get() : e28Var.I.c;
                this.b = false;
            }
        }
        return e28Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        e28 e28Var = this.d;
        if (e28Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / e28Var.e.height();
            float f4 = e28Var.H;
            float f5 = e28Var.G;
            float a = yze.a(ig4.A(f4, f5, y, f3), f5, f4);
            d28 d28Var = e28Var.L;
            if (d28Var != null) {
                d28Var.M(a);
            } else {
                e28Var.I.c = a;
            }
            e28Var.x.e(true, a);
            Runnable runnable = e28Var.J;
            if (runnable != null) {
                runnable.run();
            }
            e28Var.invalidate();
        }
        return e28Var.f;
    }
}

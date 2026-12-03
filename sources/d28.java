// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class d28 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ f28 d;

    public d28(f28 f28Var) {
        this.d = f28Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        f28 f28Var = this.d;
        boolean contains = f28Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (f28Var.f != contains) {
            f28Var.f = contains;
            f28Var.invalidate();
            if (contains) {
                e28 e28Var = f28Var.L;
                this.a = e28Var != null ? e28Var.get() : f28Var.I.c;
                this.b = false;
            }
        }
        return f28Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f28 f28Var = this.d;
        if (f28Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / f28Var.e.height();
            float f4 = f28Var.H;
            float f5 = f28Var.G;
            float a = yze.a(en4.z(f4, f5, y, f3), f5, f4);
            e28 e28Var = f28Var.L;
            if (e28Var != null) {
                e28Var.M(a);
            } else {
                f28Var.I.c = a;
            }
            f28Var.x.e(true, a);
            Runnable runnable = f28Var.J;
            if (runnable != null) {
                runnable.run();
            }
            f28Var.invalidate();
        }
        return f28Var.f;
    }
}

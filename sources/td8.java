// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class td8 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ vd8 d;

    public td8(vd8 vd8Var) {
        this.d = vd8Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        vd8 vd8Var = this.d;
        boolean contains = vd8Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (vd8Var.f != contains) {
            vd8Var.f = contains;
            vd8Var.invalidate();
            if (contains) {
                ud8 ud8Var = vd8Var.O;
                this.a = ud8Var != null ? ud8Var.get() : vd8Var.L.c;
                this.b = false;
            }
        }
        return vd8Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        vd8 vd8Var = this.d;
        if (vd8Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / vd8Var.e.height();
            float f4 = vd8Var.K;
            float f5 = vd8Var.J;
            float a = x0h.a(kl4.z(f4, f5, y, f3), f5, f4);
            ud8 ud8Var = vd8Var.O;
            if (ud8Var != null) {
                ud8Var.N1(a);
            } else {
                vd8Var.L.c = a;
            }
            vd8Var.x.f(true, a);
            Runnable runnable = vd8Var.M;
            if (runnable != null) {
                runnable.run();
            }
            vd8Var.invalidate();
        }
        return vd8Var.f;
    }
}

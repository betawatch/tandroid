// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tc8 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ vc8 d;

    public tc8(vc8 vc8Var) {
        this.d = vc8Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        vc8 vc8Var = this.d;
        boolean contains = vc8Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (vc8Var.f != contains) {
            vc8Var.f = contains;
            vc8Var.invalidate();
            if (contains) {
                uc8 uc8Var = vc8Var.O;
                this.a = uc8Var != null ? uc8Var.get() : vc8Var.L.c;
                this.b = false;
            }
        }
        return vc8Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        vc8 vc8Var = this.d;
        if (vc8Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / vc8Var.e.height();
            float f4 = vc8Var.K;
            float f5 = vc8Var.J;
            float a = lzg.a(jl4.z(f4, f5, y, f3), f5, f4);
            uc8 uc8Var = vc8Var.O;
            if (uc8Var != null) {
                uc8Var.M1(a);
            } else {
                vc8Var.L.c = a;
            }
            vc8Var.x.f(true, a);
            Runnable runnable = vc8Var.M;
            if (runnable != null) {
                runnable.run();
            }
            vc8Var.invalidate();
        }
        return vc8Var.f;
    }
}

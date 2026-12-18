// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jc8 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ lc8 d;

    public jc8(lc8 lc8Var) {
        this.d = lc8Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        lc8 lc8Var = this.d;
        boolean contains = lc8Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (lc8Var.f != contains) {
            lc8Var.f = contains;
            lc8Var.invalidate();
            if (contains) {
                kc8 kc8Var = lc8Var.O;
                this.a = kc8Var != null ? kc8Var.get() : lc8Var.L.c;
                this.b = false;
            }
        }
        return lc8Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        lc8 lc8Var = this.d;
        if (lc8Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / lc8Var.e.height();
            float f4 = lc8Var.K;
            float f5 = lc8Var.J;
            float a = dff.a(nk4.z(f4, f5, y, f3), f5, f4);
            kc8 kc8Var = lc8Var.O;
            if (kc8Var != null) {
                kc8Var.d1(a);
            } else {
                lc8Var.L.c = a;
            }
            lc8Var.x.e(true, a);
            Runnable runnable = lc8Var.M;
            if (runnable != null) {
                runnable.run();
            }
            lc8Var.invalidate();
        }
        return lc8Var.f;
    }
}

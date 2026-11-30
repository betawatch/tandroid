// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class i08 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ k08 d;

    public i08(k08 k08Var) {
        this.d = k08Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        k08 k08Var = this.d;
        boolean contains = k08Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (k08Var.f != contains) {
            k08Var.f = contains;
            k08Var.invalidate();
            if (contains) {
                j08 j08Var = k08Var.L;
                this.a = j08Var != null ? j08Var.get() : k08Var.I.c;
                this.b = false;
            }
        }
        return k08Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        k08 k08Var = this.d;
        if (k08Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / k08Var.e.height();
            float f4 = k08Var.H;
            float f5 = k08Var.G;
            float a = xxe.a(se4.A(f4, f5, y, f3), f5, f4);
            j08 j08Var = k08Var.L;
            if (j08Var != null) {
                j08Var.E(a);
            } else {
                k08Var.I.c = a;
            }
            k08Var.x.e(true, a);
            Runnable runnable = k08Var.J;
            if (runnable != null) {
                runnable.run();
            }
            k08Var.invalidate();
        }
        return k08Var.f;
    }
}

// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nz7 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ pz7 d;

    public nz7(pz7 pz7Var) {
        this.d = pz7Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        pz7 pz7Var = this.d;
        boolean contains = pz7Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (pz7Var.f != contains) {
            pz7Var.f = contains;
            pz7Var.invalidate();
            if (contains) {
                oz7 oz7Var = pz7Var.L;
                this.a = oz7Var != null ? oz7Var.get() : pz7Var.I.c;
                this.b = false;
            }
        }
        return pz7Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        pz7 pz7Var = this.d;
        if (pz7Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / pz7Var.e.height();
            float f4 = pz7Var.H;
            float f5 = pz7Var.G;
            float a = owe.a(te4.A(f4, f5, y, f3), f5, f4);
            oz7 oz7Var = pz7Var.L;
            if (oz7Var != null) {
                oz7Var.A(a);
            } else {
                pz7Var.I.c = a;
            }
            pz7Var.x.e(true, a);
            Runnable runnable = pz7Var.J;
            if (runnable != null) {
                runnable.run();
            }
            pz7Var.invalidate();
        }
        return pz7Var.f;
    }
}

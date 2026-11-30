// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bz7 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ dz7 d;

    public bz7(dz7 dz7Var) {
        this.d = dz7Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        dz7 dz7Var = this.d;
        boolean contains = dz7Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (dz7Var.f != contains) {
            dz7Var.f = contains;
            dz7Var.invalidate();
            if (contains) {
                cz7 cz7Var = dz7Var.L;
                this.a = cz7Var != null ? cz7Var.get() : dz7Var.I.c;
                this.b = false;
            }
        }
        return dz7Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        dz7 dz7Var = this.d;
        if (dz7Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / dz7Var.e.height();
            float f4 = dz7Var.H;
            float f5 = dz7Var.G;
            float a = bwe.a(me4.A(f4, f5, y, f3), f5, f4);
            cz7 cz7Var = dz7Var.L;
            if (cz7Var != null) {
                cz7Var.G(a);
            } else {
                dz7Var.I.c = a;
            }
            dz7Var.x.e(true, a);
            Runnable runnable = dz7Var.J;
            if (runnable != null) {
                runnable.run();
            }
            dz7Var.invalidate();
        }
        return dz7Var.f;
    }
}

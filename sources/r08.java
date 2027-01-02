// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r08 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ t08 d;

    public r08(t08 t08Var) {
        this.d = t08Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        t08 t08Var = this.d;
        boolean contains = t08Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (t08Var.f != contains) {
            t08Var.f = contains;
            t08Var.invalidate();
            if (contains) {
                s08 s08Var = t08Var.O;
                this.a = s08Var != null ? s08Var.get() : t08Var.L.c;
                this.b = false;
            }
        }
        return t08Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        t08 t08Var = this.d;
        if (t08Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / t08Var.e.height();
            float f4 = t08Var.K;
            float f5 = t08Var.J;
            float a = s3i.a(vd4.A(f4, f5, y, f3), f5, f4);
            s08 s08Var = t08Var.O;
            if (s08Var != null) {
                s08Var.n1(a);
            } else {
                t08Var.L.c = a;
            }
            t08Var.x.f(true, a);
            Runnable runnable = t08Var.M;
            if (runnable != null) {
                runnable.run();
            }
            t08Var.invalidate();
        }
        return t08Var.f;
    }
}

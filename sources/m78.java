// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class m78 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ o78 d;

    public m78(o78 o78Var) {
        this.d = o78Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        o78 o78Var = this.d;
        boolean contains = o78Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (o78Var.f != contains) {
            o78Var.f = contains;
            o78Var.invalidate();
            if (contains) {
                n78 n78Var = o78Var.L;
                this.a = n78Var != null ? n78Var.get() : o78Var.I.c;
                this.b = false;
            }
        }
        return o78Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        o78 o78Var = this.d;
        if (o78Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / o78Var.e.height();
            float f4 = o78Var.H;
            float f5 = o78Var.G;
            float a = u7f.a(ho4.z(f4, f5, y, f3), f5, f4);
            n78 n78Var = o78Var.L;
            if (n78Var != null) {
                n78Var.Y1(a);
            } else {
                o78Var.I.c = a;
            }
            o78Var.x.f(true, a);
            Runnable runnable = o78Var.J;
            if (runnable != null) {
                runnable.run();
            }
            o78Var.invalidate();
        }
        return o78Var.f;
    }
}

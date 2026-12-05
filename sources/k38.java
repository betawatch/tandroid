// default package

import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k38 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final /* synthetic */ m38 d;

    public k38(m38 m38Var) {
        this.d = m38Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        m38 m38Var = this.d;
        boolean contains = m38Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (m38Var.f != contains) {
            m38Var.f = contains;
            m38Var.invalidate();
            if (contains) {
                l38 l38Var = m38Var.L;
                this.a = l38Var != null ? l38Var.get() : m38Var.I.c;
                this.b = false;
            }
        }
        return m38Var.f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        m38 m38Var = this.d;
        if (m38Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / m38Var.e.height();
            float f4 = m38Var.H;
            float f5 = m38Var.G;
            float a = p1f.a(tg4.A(f4, f5, y, f3), f5, f4);
            l38 l38Var = m38Var.L;
            if (l38Var != null) {
                l38Var.N(a);
            } else {
                m38Var.I.c = a;
            }
            m38Var.x.e(true, a);
            Runnable runnable = m38Var.J;
            if (runnable != null) {
                runnable.run();
            }
            m38Var.invalidate();
        }
        return m38Var.f;
    }
}

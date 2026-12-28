// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k16 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ m16 b;

    public k16(m16 m16Var) {
        this.b = m16Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        kg9 W;
        if (this.a) {
            m16 m16Var = this.b;
            View m = m16Var.m(motionEvent);
            j16 j16Var = m16Var.y;
            if (m == null || (W = m16Var.L.W(m)) == null) {
                return;
            }
            RecyclerView recyclerView = m16Var.L;
            int f = j16Var.f(recyclerView, W);
            WeakHashMap weakHashMap = fef.a;
            if ((j16Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = m16Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    m16Var.d = x;
                    m16Var.e = y;
                    m16Var.r = 0.0f;
                    m16Var.n = 0.0f;
                    if (j16Var.l()) {
                        m16Var.q(W, 2);
                    }
                }
            }
        }
    }
}

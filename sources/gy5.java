// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class gy5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ iy5 b;

    public gy5(iy5 iy5Var) {
        this.b = iy5Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        pd9 U;
        if (this.a) {
            iy5 iy5Var = this.b;
            View m = iy5Var.m(motionEvent);
            fy5 fy5Var = iy5Var.y;
            if (m == null || (U = iy5Var.I.U(m)) == null) {
                return;
            }
            RecyclerView recyclerView = iy5Var.I;
            int f = fy5Var.f(recyclerView, U);
            WeakHashMap weakHashMap = knc.a;
            if ((fy5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = iy5Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    iy5Var.d = x;
                    iy5Var.e = y;
                    iy5Var.r = 0.0f;
                    iy5Var.n = 0.0f;
                    if (fy5Var.l()) {
                        iy5Var.q(U, 2);
                    }
                }
            }
        }
    }
}

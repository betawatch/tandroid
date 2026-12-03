// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mx5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ ox5 b;

    public mx5(ox5 ox5Var) {
        this.b = ox5Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        yc9 U;
        if (this.a) {
            ox5 ox5Var = this.b;
            View m = ox5Var.m(motionEvent);
            lx5 lx5Var = ox5Var.y;
            if (m == null || (U = ox5Var.I.U(m)) == null) {
                return;
            }
            RecyclerView recyclerView = ox5Var.I;
            int f = lx5Var.f(recyclerView, U);
            WeakHashMap weakHashMap = lmc.a;
            if ((lx5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = ox5Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    ox5Var.d = x;
                    ox5Var.e = y;
                    ox5Var.r = 0.0f;
                    ox5Var.n = 0.0f;
                    if (lx5Var.l()) {
                        ox5Var.q(U, 2);
                    }
                }
            }
        }
    }
}

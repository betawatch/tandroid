// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class lx5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ nx5 b;

    public lx5(nx5 nx5Var) {
        this.b = nx5Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        zc9 U;
        if (this.a) {
            nx5 nx5Var = this.b;
            View m = nx5Var.m(motionEvent);
            kx5 kx5Var = nx5Var.y;
            if (m == null || (U = nx5Var.I.U(m)) == null) {
                return;
            }
            RecyclerView recyclerView = nx5Var.I;
            int f = kx5Var.f(recyclerView, U);
            WeakHashMap weakHashMap = pmc.a;
            if ((kx5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = nx5Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    nx5Var.d = x;
                    nx5Var.e = y;
                    nx5Var.r = 0.0f;
                    nx5Var.n = 0.0f;
                    if (kx5Var.l()) {
                        nx5Var.q(U, 2);
                    }
                }
            }
        }
    }
}

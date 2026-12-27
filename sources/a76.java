// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a76 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ c76 b;

    public a76(c76 c76Var) {
        this.b = c76Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        qo9 W;
        if (this.a) {
            c76 c76Var = this.b;
            View m = c76Var.m(motionEvent);
            z66 z66Var = c76Var.y;
            if (m == null || (W = c76Var.L.W(m)) == null) {
                return;
            }
            RecyclerView recyclerView = c76Var.L;
            int f = z66Var.f(recyclerView, W);
            WeakHashMap weakHashMap = dme.a;
            if ((z66Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = c76Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    c76Var.d = x;
                    c76Var.e = y;
                    c76Var.r = 0.0f;
                    c76Var.n = 0.0f;
                    if (z66Var.l()) {
                        c76Var.q(W, 2);
                    }
                }
            }
        }
    }
}

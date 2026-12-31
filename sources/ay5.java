// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ay5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ cy5 b;

    public ay5(cy5 cy5Var) {
        this.b = cy5Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        rc9 W;
        if (this.a) {
            cy5 cy5Var = this.b;
            View m = cy5Var.m(motionEvent);
            zx5 zx5Var = cy5Var.y;
            if (m == null || (W = cy5Var.L.W(m)) == null) {
                return;
            }
            RecyclerView recyclerView = cy5Var.L;
            int f = zx5Var.f(recyclerView, W);
            WeakHashMap weakHashMap = fqf.a;
            if ((zx5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = cy5Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    cy5Var.d = x;
                    cy5Var.e = y;
                    cy5Var.r = 0.0f;
                    cy5Var.n = 0.0f;
                    if (zx5Var.l()) {
                        cy5Var.q(W, 2);
                    }
                }
            }
        }
    }
}

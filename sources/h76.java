// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class h76 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ j76 b;

    public h76(j76 j76Var) {
        this.b = j76Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        vo9 W;
        if (this.a) {
            j76 j76Var = this.b;
            View m = j76Var.m(motionEvent);
            g76 g76Var = j76Var.y;
            if (m == null || (W = j76Var.L.W(m)) == null) {
                return;
            }
            RecyclerView recyclerView = j76Var.L;
            int f = g76Var.f(recyclerView, W);
            WeakHashMap weakHashMap = b3d.a;
            if ((g76Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = j76Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    j76Var.d = x;
                    j76Var.e = y;
                    j76Var.r = 0.0f;
                    j76Var.n = 0.0f;
                    if (g76Var.l()) {
                        j76Var.q(W, 2);
                    }
                }
            }
        }
    }
}

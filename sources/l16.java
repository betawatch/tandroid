// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class l16 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ n16 b;

    public l16(n16 n16Var) {
        this.b = n16Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        ci9 W;
        if (this.a) {
            n16 n16Var = this.b;
            View m = n16Var.m(motionEvent);
            k16 k16Var = n16Var.y;
            if (m == null || (W = n16Var.L.W(m)) == null) {
                return;
            }
            RecyclerView recyclerView = n16Var.L;
            int f = k16Var.f(recyclerView, W);
            WeakHashMap weakHashMap = cif.a;
            if ((k16Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = n16Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    n16Var.d = x;
                    n16Var.e = y;
                    n16Var.r = 0.0f;
                    n16Var.n = 0.0f;
                    if (k16Var.l()) {
                        n16Var.q(W, 2);
                    }
                }
            }
        }
    }
}

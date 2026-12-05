// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ry5 extends GestureDetector.SimpleOnGestureListener {
    public boolean a = true;
    public final /* synthetic */ ty5 b;

    public ry5(ty5 ty5Var) {
        this.b = ty5Var;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        ue9 U;
        if (this.a) {
            ty5 ty5Var = this.b;
            View m = ty5Var.m(motionEvent);
            qy5 qy5Var = ty5Var.y;
            if (m == null || (U = ty5Var.I.U(m)) == null) {
                return;
            }
            RecyclerView recyclerView = ty5Var.I;
            int f = qy5Var.f(recyclerView, U);
            WeakHashMap weakHashMap = zoc.a;
            if ((qy5Var.b(f, recyclerView.getLayoutDirection()) & 16711680) != 0) {
                int pointerId = motionEvent.getPointerId(0);
                int i = ty5Var.x;
                if (pointerId == i) {
                    int findPointerIndex = motionEvent.findPointerIndex(i);
                    float x = motionEvent.getX(findPointerIndex);
                    float y = motionEvent.getY(findPointerIndex);
                    ty5Var.d = x;
                    ty5Var.e = y;
                    ty5Var.r = 0.0f;
                    ty5Var.n = 0.0f;
                    if (qy5Var.l()) {
                        ty5Var.q(U, 2);
                    }
                }
            }
        }
    }
}

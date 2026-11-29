// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p24 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t34 t34Var = ((t24) obj).G;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        t34Var.f = false;
                        break;
                    }
                } else {
                    t34Var.f = true;
                    break;
                }
                break;
            case 1:
                t34 t34Var2 = ((h34) obj).H;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        t34Var2.f = false;
                        break;
                    }
                } else {
                    t34Var2.f = true;
                    break;
                }
                break;
            case 2:
                t34 t34Var3 = ((o34) obj).R;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        t34Var3.f = false;
                        break;
                    }
                } else {
                    t34Var3.f = true;
                    break;
                }
                break;
            default:
                q96 q96Var = (q96) obj;
                o96 o96Var = q96Var.H;
                Handler handler = q96Var.L;
                nq nqVar = q96Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && nqVar != null && nqVar.isShowing() && x >= 0 && x < nqVar.getWidth() && y >= 0 && y < nqVar.getHeight()) {
                    handler.postDelayed(o96Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(o96Var);
                    break;
                }
                break;
        }
        return false;
    }
}

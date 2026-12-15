// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class i44 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m54 m54Var = ((m44) obj).G;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        m54Var.f = false;
                        break;
                    }
                } else {
                    m54Var.f = true;
                    break;
                }
                break;
            case 1:
                m54 m54Var2 = ((a54) obj).H;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        m54Var2.f = false;
                        break;
                    }
                } else {
                    m54Var2.f = true;
                    break;
                }
                break;
            case 2:
                m54 m54Var3 = ((h54) obj).R;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        m54Var3.f = false;
                        break;
                    }
                } else {
                    m54Var3.f = true;
                    break;
                }
                break;
            default:
                ge6 ge6Var = (ge6) obj;
                ee6 ee6Var = ge6Var.H;
                Handler handler = ge6Var.L;
                nq nqVar = ge6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && nqVar != null && nqVar.isShowing() && x >= 0 && x < nqVar.getWidth() && y >= 0 && y < nqVar.getHeight()) {
                    handler.postDelayed(ee6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(ee6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e74 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e74(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i84 i84Var = ((i74) obj).J;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        i84Var.f = false;
                        break;
                    }
                } else {
                    i84Var.f = true;
                    break;
                }
                break;
            case 1:
                i84 i84Var2 = ((w74) obj).K;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        i84Var2.f = false;
                        break;
                    }
                } else {
                    i84Var2.f = true;
                    break;
                }
                break;
            case 2:
                i84 i84Var3 = ((d84) obj).U;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        i84Var3.f = false;
                        break;
                    }
                } else {
                    i84Var3.f = true;
                    break;
                }
                break;
            default:
                pj6 pj6Var = (pj6) obj;
                nj6 nj6Var = pj6Var.K;
                Handler handler = pj6Var.O;
                oq oqVar = pj6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && oqVar != null && oqVar.isShowing() && x >= 0 && x < oqVar.getWidth() && y >= 0 && y < oqVar.getHeight()) {
                    handler.postDelayed(nj6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(nj6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

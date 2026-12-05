// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o34 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s44 s44Var = ((s34) obj).G;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        s44Var.f = false;
                        break;
                    }
                } else {
                    s44Var.f = true;
                    break;
                }
                break;
            case 1:
                s44 s44Var2 = ((g44) obj).H;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        s44Var2.f = false;
                        break;
                    }
                } else {
                    s44Var2.f = true;
                    break;
                }
                break;
            case 2:
                s44 s44Var3 = ((n44) obj).R;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        s44Var3.f = false;
                        break;
                    }
                } else {
                    s44Var3.f = true;
                    break;
                }
                break;
            default:
                bc6 bc6Var = (bc6) obj;
                zb6 zb6Var = bc6Var.H;
                Handler handler = bc6Var.L;
                aq aqVar = bc6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && aqVar != null && aqVar.isShowing() && x >= 0 && x < aqVar.getWidth() && y >= 0 && y < aqVar.getHeight()) {
                    handler.postDelayed(zb6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(zb6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j84 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j84(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                n94 n94Var = ((n84) obj).J;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        n94Var.f = false;
                        break;
                    }
                } else {
                    n94Var.f = true;
                    break;
                }
                break;
            case 1:
                n94 n94Var2 = ((b94) obj).K;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        n94Var2.f = false;
                        break;
                    }
                } else {
                    n94Var2.f = true;
                    break;
                }
                break;
            case 2:
                n94 n94Var3 = ((i94) obj).U;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        n94Var3.f = false;
                        break;
                    }
                } else {
                    n94Var3.f = true;
                    break;
                }
                break;
            default:
                wk6 wk6Var = (wk6) obj;
                uk6 uk6Var = wk6Var.K;
                Handler handler = wk6Var.O;
                or orVar = wk6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && orVar != null && orVar.isShowing() && x >= 0 && x < orVar.getWidth() && y >= 0 && y < orVar.getHeight()) {
                    handler.postDelayed(uk6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(uk6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

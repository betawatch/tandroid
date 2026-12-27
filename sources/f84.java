// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f84 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f84(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j94 j94Var = ((j84) obj).J;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        j94Var.f = false;
                        break;
                    }
                } else {
                    j94Var.f = true;
                    break;
                }
                break;
            case 1:
                j94 j94Var2 = ((x84) obj).K;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        j94Var2.f = false;
                        break;
                    }
                } else {
                    j94Var2.f = true;
                    break;
                }
                break;
            case 2:
                j94 j94Var3 = ((e94) obj).U;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        j94Var3.f = false;
                        break;
                    }
                } else {
                    j94Var3.f = true;
                    break;
                }
                break;
            default:
                sk6 sk6Var = (sk6) obj;
                qk6 qk6Var = sk6Var.K;
                Handler handler = sk6Var.O;
                mr mrVar = sk6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && mrVar != null && mrVar.isShowing() && x >= 0 && x < mrVar.getWidth() && y >= 0 && y < mrVar.getHeight()) {
                    handler.postDelayed(qk6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(qk6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

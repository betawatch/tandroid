// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e84 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e84(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i94 i94Var = ((i84) obj).J;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        i94Var.f = false;
                        break;
                    }
                } else {
                    i94Var.f = true;
                    break;
                }
                break;
            case 1:
                i94 i94Var2 = ((w84) obj).K;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        i94Var2.f = false;
                        break;
                    }
                } else {
                    i94Var2.f = true;
                    break;
                }
                break;
            case 2:
                i94 i94Var3 = ((d94) obj).U;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        i94Var3.f = false;
                        break;
                    }
                } else {
                    i94Var3.f = true;
                    break;
                }
                break;
            default:
                qk6 qk6Var = (qk6) obj;
                ok6 ok6Var = qk6Var.K;
                Handler handler = qk6Var.O;
                mr mrVar = qk6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && mrVar != null && mrVar.isShowing() && x >= 0 && x < mrVar.getWidth() && y >= 0 && y < mrVar.getHeight()) {
                    handler.postDelayed(ok6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(ok6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

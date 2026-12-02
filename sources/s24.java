// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class s24 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                w34 w34Var = ((w24) obj).G;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        w34Var.f = false;
                        break;
                    }
                } else {
                    w34Var.f = true;
                    break;
                }
                break;
            case 1:
                w34 w34Var2 = ((k34) obj).H;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        w34Var2.f = false;
                        break;
                    }
                } else {
                    w34Var2.f = true;
                    break;
                }
                break;
            case 2:
                w34 w34Var3 = ((r34) obj).R;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        w34Var3.f = false;
                        break;
                    }
                } else {
                    w34Var3.f = true;
                    break;
                }
                break;
            default:
                wa6 wa6Var = (wa6) obj;
                ua6 ua6Var = wa6Var.H;
                Handler handler = wa6Var.L;
                mp mpVar = wa6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && mpVar != null && mpVar.isShowing() && x >= 0 && x < mpVar.getWidth() && y >= 0 && y < mpVar.getHeight()) {
                    handler.postDelayed(ua6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(ua6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

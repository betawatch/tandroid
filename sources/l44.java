// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class l44 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p54 p54Var = ((p44) obj).G;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        p54Var.f = false;
                        break;
                    }
                } else {
                    p54Var.f = true;
                    break;
                }
                break;
            case 1:
                p54 p54Var2 = ((d54) obj).H;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        p54Var2.f = false;
                        break;
                    }
                } else {
                    p54Var2.f = true;
                    break;
                }
                break;
            case 2:
                p54 p54Var3 = ((k54) obj).R;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        p54Var3.f = false;
                        break;
                    }
                } else {
                    p54Var3.f = true;
                    break;
                }
                break;
            default:
                le6 le6Var = (le6) obj;
                je6 je6Var = le6Var.H;
                Handler handler = le6Var.L;
                nq nqVar = le6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && nqVar != null && nqVar.isShowing() && x >= 0 && x < nqVar.getWidth() && y >= 0 && y < nqVar.getHeight()) {
                    handler.postDelayed(je6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(je6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

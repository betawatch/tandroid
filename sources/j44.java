// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class j44 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                n54 n54Var = ((n44) obj).G;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        n54Var.f = false;
                        break;
                    }
                } else {
                    n54Var.f = true;
                    break;
                }
                break;
            case 1:
                n54 n54Var2 = ((b54) obj).H;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        n54Var2.f = false;
                        break;
                    }
                } else {
                    n54Var2.f = true;
                    break;
                }
                break;
            case 2:
                n54 n54Var3 = ((i54) obj).R;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        n54Var3.f = false;
                        break;
                    }
                } else {
                    n54Var3.f = true;
                    break;
                }
                break;
            default:
                xe6 xe6Var = (xe6) obj;
                ve6 ve6Var = xe6Var.H;
                Handler handler = xe6Var.L;
                nq nqVar = xe6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && nqVar != null && nqVar.isShowing() && x >= 0 && x < nqVar.getWidth() && y >= 0 && y < nqVar.getHeight()) {
                    handler.postDelayed(ve6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(ve6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q44 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t54 t54Var = ((u44) obj).J;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        t54Var.f = false;
                        break;
                    }
                } else {
                    t54Var.f = true;
                    break;
                }
                break;
            case 1:
                t54 t54Var2 = ((h34) obj).K;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        t54Var2.f = false;
                        break;
                    }
                } else {
                    t54Var2.f = true;
                    break;
                }
                break;
            case 2:
                t54 t54Var3 = ((o54) obj).U;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        t54Var3.f = false;
                        break;
                    }
                } else {
                    t54Var3.f = true;
                    break;
                }
                break;
            default:
                ne6 ne6Var = (ne6) obj;
                le6 le6Var = ne6Var.K;
                Handler handler = ne6Var.O;
                zq zqVar = ne6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && zqVar != null && zqVar.isShowing() && x >= 0 && x < zqVar.getWidth() && y >= 0 && y < zqVar.getHeight()) {
                    handler.postDelayed(le6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(le6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

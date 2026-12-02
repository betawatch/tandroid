// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n34 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r44 r44Var = ((r34) obj).G;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        r44Var.f = false;
                        break;
                    }
                } else {
                    r44Var.f = true;
                    break;
                }
                break;
            case 1:
                r44 r44Var2 = ((f44) obj).H;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        r44Var2.f = false;
                        break;
                    }
                } else {
                    r44Var2.f = true;
                    break;
                }
                break;
            case 2:
                r44 r44Var3 = ((m44) obj).R;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        r44Var3.f = false;
                        break;
                    }
                } else {
                    r44Var3.f = true;
                    break;
                }
                break;
            default:
                qb6 qb6Var = (qb6) obj;
                ob6 ob6Var = qb6Var.H;
                Handler handler = qb6Var.L;
                zp zpVar = qb6Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && zpVar != null && zpVar.isShowing() && x >= 0 && x < zpVar.getWidth() && y >= 0 && y < zpVar.getHeight()) {
                    handler.postDelayed(ob6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(ob6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

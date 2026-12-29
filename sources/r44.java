// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r44 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                u54 u54Var = ((v44) obj).J;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        u54Var.f = false;
                        break;
                    }
                } else {
                    u54Var.f = true;
                    break;
                }
                break;
            case 1:
                u54 u54Var2 = ((i34) obj).K;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        u54Var2.f = false;
                        break;
                    }
                } else {
                    u54Var2.f = true;
                    break;
                }
                break;
            case 2:
                u54 u54Var3 = ((p54) obj).U;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        u54Var3.f = false;
                        break;
                    }
                } else {
                    u54Var3.f = true;
                    break;
                }
                break;
            default:
                re6 re6Var = (re6) obj;
                pe6 pe6Var = re6Var.K;
                Handler handler = re6Var.O;
                zq zqVar = re6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && zqVar != null && zqVar.isShowing() && x >= 0 && x < zqVar.getWidth() && y >= 0 && y < zqVar.getHeight()) {
                    handler.postDelayed(pe6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(pe6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

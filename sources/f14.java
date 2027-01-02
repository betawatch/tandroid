// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f14 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f14(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                d24 d24Var = ((h14) obj).J;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        d24Var.f = false;
                        break;
                    }
                } else {
                    d24Var.f = true;
                    break;
                }
                break;
            case 1:
                d24 d24Var2 = ((yz3) obj).K;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        d24Var2.f = false;
                        break;
                    }
                } else {
                    d24Var2.f = true;
                    break;
                }
                break;
            case 2:
                d24 d24Var3 = ((z14) obj).U;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        d24Var3.f = false;
                        break;
                    }
                } else {
                    d24Var3.f = true;
                    break;
                }
                break;
            default:
                a96 a96Var = (a96) obj;
                y86 y86Var = a96Var.K;
                Handler handler = a96Var.O;
                br brVar = a96Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && brVar != null && brVar.isShowing() && x >= 0 && x < brVar.getWidth() && y >= 0 && y < brVar.getHeight()) {
                    handler.postDelayed(y86Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(y86Var);
                    break;
                }
                break;
        }
        return false;
    }
}

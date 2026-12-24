// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l84 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l84(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p94 p94Var = ((p84) obj).J;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        p94Var.f = false;
                        break;
                    }
                } else {
                    p94Var.f = true;
                    break;
                }
                break;
            case 1:
                p94 p94Var2 = ((d94) obj).K;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        p94Var2.f = false;
                        break;
                    }
                } else {
                    p94Var2.f = true;
                    break;
                }
                break;
            case 2:
                p94 p94Var3 = ((k94) obj).U;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        p94Var3.f = false;
                        break;
                    }
                } else {
                    p94Var3.f = true;
                    break;
                }
                break;
            default:
                yk6 yk6Var = (yk6) obj;
                wk6 wk6Var = yk6Var.K;
                Handler handler = yk6Var.O;
                or orVar = yk6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && orVar != null && orVar.isShowing() && x >= 0 && x < orVar.getWidth() && y >= 0 && y < orVar.getHeight()) {
                    handler.postDelayed(wk6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(wk6Var);
                    break;
                }
                break;
        }
        return false;
    }
}

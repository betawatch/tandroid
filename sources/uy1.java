// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uy1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 2;
    public final Rect b = new Rect();
    public final /* synthetic */ ov7 c;

    public uy1(ng8 ng8Var) {
        this.c = ng8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        vy1 vy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        ov7 ov7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ov7Var;
                if (motionEvent.getActionMasked() == 0 && (vy1Var = chatActivityEnterView.O0) != null && vy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                ng8 ng8Var = (ng8) ov7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = ng8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ng8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                ai8 ai8Var = (ai8) ov7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = ai8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ai8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public uy1(ai8 ai8Var) {
        this.c = ai8Var;
    }

    public uy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

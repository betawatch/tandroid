// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oy1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 1;
    public final Rect b = new Rect();
    public final /* synthetic */ nt7 c;

    public oy1(ee8 ee8Var) {
        this.c = ee8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        py1 py1Var;
        n8 n8Var;
        n8 n8Var2;
        byte b = this.a;
        nt7 nt7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) nt7Var;
                if (motionEvent.getActionMasked() == 0 && (py1Var = chatActivityEnterView.O0) != null && py1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                ee8 ee8Var = (ee8) nt7Var;
                if (motionEvent.getActionMasked() == 0 && (n8Var = ee8Var.L) != null && n8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ee8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                sf8 sf8Var = (sf8) nt7Var;
                if (motionEvent.getActionMasked() == 0 && (n8Var2 = sf8Var.n0) != null && n8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        sf8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public oy1(sf8 sf8Var) {
        this.c = sf8Var;
    }

    public oy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

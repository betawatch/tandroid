// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uy1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 1;
    public final Rect b = new Rect();
    public final /* synthetic */ kv7 c;

    public uy1(jg8 jg8Var) {
        this.c = jg8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        vy1 vy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        kv7 kv7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kv7Var;
                if (motionEvent.getActionMasked() == 0 && (vy1Var = chatActivityEnterView.O0) != null && vy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                jg8 jg8Var = (jg8) kv7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = jg8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        jg8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                wh8 wh8Var = (wh8) kv7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = wh8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        wh8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public uy1(wh8 wh8Var) {
        this.c = wh8Var;
    }

    public uy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

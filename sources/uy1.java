// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uy1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 1;
    public final Rect b = new Rect();
    public final /* synthetic */ nv7 c;

    public uy1(mg8 mg8Var) {
        this.c = mg8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        vy1 vy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        nv7 nv7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) nv7Var;
                if (motionEvent.getActionMasked() == 0 && (vy1Var = chatActivityEnterView.O0) != null && vy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                mg8 mg8Var = (mg8) nv7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = mg8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        mg8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                zh8 zh8Var = (zh8) nv7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = zh8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        zh8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public uy1(zh8 zh8Var) {
        this.c = zh8Var;
    }

    public uy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

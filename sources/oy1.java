// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class oy1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 2;
    public final Rect b = new Rect();
    public final /* synthetic */ zr7 c;

    public oy1(vc8 vc8Var) {
        this.c = vc8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        py1 py1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        zr7 zr7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) zr7Var;
                if (motionEvent.getActionMasked() == 0 && (py1Var = chatActivityEnterView.O0) != null && py1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                vc8 vc8Var = (vc8) zr7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = vc8Var.L) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        vc8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                je8 je8Var = (je8) zr7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = je8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        je8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public oy1(je8 je8Var) {
        this.c = je8Var;
    }

    public oy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

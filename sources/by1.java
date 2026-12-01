// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class by1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 1;
    public final Rect b = new Rect();
    public final /* synthetic */ jr7 c;

    public by1(fc8 fc8Var) {
        this.c = fc8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        cy1 cy1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        jr7 jr7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) jr7Var;
                if (motionEvent.getActionMasked() == 0 && (cy1Var = chatActivityEnterView.O0) != null && cy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                fc8 fc8Var = (fc8) jr7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = fc8Var.L) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        fc8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                td8 td8Var = (td8) jr7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = td8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        td8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public by1(td8 td8Var) {
        this.c = td8Var;
    }

    public by1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

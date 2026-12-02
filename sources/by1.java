// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class by1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 1;
    public final Rect b = new Rect();
    public final /* synthetic */ kr7 c;

    public by1(gc8 gc8Var) {
        this.c = gc8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        cy1 cy1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        kr7 kr7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) kr7Var;
                if (motionEvent.getActionMasked() == 0 && (cy1Var = chatActivityEnterView.O0) != null && cy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                gc8 gc8Var = (gc8) kr7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = gc8Var.L) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        gc8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                ud8 ud8Var = (ud8) kr7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = ud8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ud8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public by1(ud8 ud8Var) {
        this.c = ud8Var;
    }

    public by1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

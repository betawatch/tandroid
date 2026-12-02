// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class oy1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 2;
    public final Rect b = new Rect();
    public final /* synthetic */ as7 c;

    public oy1(wc8 wc8Var) {
        this.c = wc8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        py1 py1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        as7 as7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) as7Var;
                if (motionEvent.getActionMasked() == 0 && (py1Var = chatActivityEnterView.O0) != null && py1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                wc8 wc8Var = (wc8) as7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = wc8Var.L) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        wc8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                ke8 ke8Var = (ke8) as7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = ke8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ke8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public oy1(ke8 ke8Var) {
        this.c = ke8Var;
    }

    public oy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

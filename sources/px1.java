// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class px1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 1;
    public final Rect b = new Rect();
    public final /* synthetic */ hq7 c;

    public px1(bb8 bb8Var) {
        this.c = bb8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        qx1 qx1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        hq7 hq7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) hq7Var;
                if (motionEvent.getActionMasked() == 0 && (qx1Var = chatActivityEnterView.O0) != null && qx1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                bb8 bb8Var = (bb8) hq7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = bb8Var.L) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        bb8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                qc8 qc8Var = (qc8) hq7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = qc8Var.n0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        qc8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public px1(qc8 qc8Var) {
        this.c = qc8Var;
    }

    public px1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

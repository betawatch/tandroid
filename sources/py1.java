// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class py1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 2;
    public final Rect b = new Rect();
    public final /* synthetic */ ax7 c;

    public py1(wh8 wh8Var) {
        this.c = wh8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        qy1 qy1Var;
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        ax7 ax7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ax7Var;
                if (motionEvent.getActionMasked() == 0 && (qy1Var = chatActivityEnterView.R0) != null && qy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.R0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                wh8 wh8Var = (wh8) ax7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var = wh8Var.O) != null && m8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        wh8Var.O.d(true);
                        break;
                    }
                }
                break;
            default:
                kj8 kj8Var = (kj8) ax7Var;
                if (motionEvent.getActionMasked() == 0 && (m8Var2 = kj8Var.q0) != null && m8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        kj8Var.q0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public py1(kj8 kj8Var) {
        this.c = kj8Var;
    }

    public py1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sz1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 1;
    public final Rect b = new Rect();
    public final /* synthetic */ r18 c;

    public sz1(fn8 fn8Var) {
        this.c = fn8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        tz1 tz1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        r18 r18Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) r18Var;
                if (motionEvent.getActionMasked() == 0 && (tz1Var = chatActivityEnterView.R0) != null && tz1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.R0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                fn8 fn8Var = (fn8) r18Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = fn8Var.O) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        fn8Var.O.d(true);
                        break;
                    }
                }
                break;
            default:
                so8 so8Var = (so8) r18Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = so8Var.q0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        so8Var.q0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public sz1(so8 so8Var) {
        this.c = so8Var;
    }

    public sz1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

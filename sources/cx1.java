// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cx1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 1;
    public final Rect b = new Rect();
    public final /* synthetic */ fq7 c;

    public cx1(ja8 ja8Var) {
        this.c = ja8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        dx1 dx1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        fq7 fq7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) fq7Var;
                if (motionEvent.getActionMasked() == 0 && (dx1Var = chatActivityEnterView.R0) != null && dx1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.R0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                ja8 ja8Var = (ja8) fq7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = ja8Var.O) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ja8Var.O.d(true);
                        break;
                    }
                }
                break;
            default:
                wb8 wb8Var = (wb8) fq7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = wb8Var.q0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        wb8Var.q0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public cx1(wb8 wb8Var) {
        this.c = wb8Var;
    }

    public cx1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

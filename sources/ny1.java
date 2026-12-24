// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ny1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 1;
    public final Rect b = new Rect();
    public final /* synthetic */ tw7 c;

    public ny1(ei8 ei8Var) {
        this.c = ei8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        oy1 oy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        tw7 tw7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) tw7Var;
                if (motionEvent.getActionMasked() == 0 && (oy1Var = chatActivityEnterView.O0) != null && oy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                ei8 ei8Var = (ei8) tw7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = ei8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        ei8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                rj8 rj8Var = (rj8) tw7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = rj8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        rj8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public ny1(rj8 rj8Var) {
        this.c = rj8Var;
    }

    public ny1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ty1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 1;
    public final Rect b = new Rect();
    public final /* synthetic */ ut7 c;

    public ty1(le8 le8Var) {
        this.c = le8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        uy1 uy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        ut7 ut7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ut7Var;
                if (motionEvent.getActionMasked() == 0 && (uy1Var = chatActivityEnterView.O0) != null && uy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                le8 le8Var = (le8) ut7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = le8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        le8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                zf8 zf8Var = (zf8) ut7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = zf8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        zf8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public ty1(zf8 zf8Var) {
        this.c = zf8Var;
    }

    public ty1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i02 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 2;
    public final Rect b = new Rect();
    public final /* synthetic */ m28 c;

    public i02(nn8 nn8Var) {
        this.c = nn8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        j02 j02Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        m28 m28Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) m28Var;
                if (motionEvent.getActionMasked() == 0 && (j02Var = chatActivityEnterView.R0) != null && j02Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.R0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                nn8 nn8Var = (nn8) m28Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = nn8Var.O) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        nn8Var.O.d(true);
                        break;
                    }
                }
                break;
            default:
                bp8 bp8Var = (bp8) m28Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = bp8Var.q0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        bp8Var.q0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public i02(bp8 bp8Var) {
        this.c = bp8Var;
    }

    public i02(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}

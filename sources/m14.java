// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class m14 extends ImageView {
    public final /* synthetic */ w34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m14(w34 w34Var, Context context) {
        super(context);
        this.a = w34Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x24 x24Var;
        int action = motionEvent.getAction();
        w34 w34Var = this.a;
        if (action == 0) {
            w34Var.Q1 = true;
            w34Var.R1 = false;
            gl.e3(new lm3((Object) w34Var, or7.U5, (byte) 4), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            w34Var.Q1 = false;
            if (!w34Var.R1 && (x24Var = w34Var.u1) != null && x24Var.l()) {
                try {
                    w34Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j14 extends ImageView {
    public final /* synthetic */ t34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j14(t34 t34Var, Context context) {
        super(context);
        this.a = t34Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u24 u24Var;
        int action = motionEvent.getAction();
        t34 t34Var = this.a;
        if (action == 0) {
            t34Var.Q1 = true;
            t34Var.R1 = false;
            hm.d3(new om3((Object) t34Var, op7.U5, (byte) 4), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            t34Var.Q1 = false;
            if (!t34Var.R1 && (u24Var = t34Var.u1) != null && u24Var.l()) {
                try {
                    t34Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

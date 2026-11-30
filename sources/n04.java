// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n04 extends ImageView {
    public final /* synthetic */ x24 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n04(x24 x24Var, Context context) {
        super(context);
        this.a = x24Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y14 y14Var;
        int action = motionEvent.getAction();
        x24 x24Var = this.a;
        if (action == 0) {
            x24Var.Q1 = true;
            x24Var.R1 = false;
            gl.e3(new rl3((Object) x24Var, ep7.U5, (byte) 4), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            x24Var.Q1 = false;
            if (!x24Var.R1 && (y14Var = x24Var.u1) != null && y14Var.l()) {
                try {
                    x24Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

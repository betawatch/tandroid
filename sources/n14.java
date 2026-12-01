// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class n14 extends ImageView {
    public final /* synthetic */ x34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n14(x34 x34Var, Context context) {
        super(context);
        this.a = x34Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y24 y24Var;
        int action = motionEvent.getAction();
        x34 x34Var = this.a;
        if (action == 0) {
            x34Var.Q1 = true;
            x34Var.R1 = false;
            gl.e3(new lm3((Object) x34Var, nr7.U5, (byte) 4), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            x34Var.Q1 = false;
            if (!x34Var.R1 && (y24Var = x34Var.u1) != null && y24Var.l()) {
                try {
                    x34Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

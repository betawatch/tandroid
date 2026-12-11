// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class o24 extends ImageView {
    public final /* synthetic */ y44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o24(y44 y44Var, Context context) {
        super(context);
        this.a = y44Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        z34 z34Var;
        int action = motionEvent.getAction();
        y44 y44Var = this.a;
        if (action == 0) {
            y44Var.Q1 = true;
            y44Var.R1 = false;
            am.g3(new t23((Object) y44Var, ru7.U5, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            y44Var.Q1 = false;
            if (!y44Var.R1 && (z34Var = y44Var.u1) != null && z34Var.l()) {
                try {
                    y44Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

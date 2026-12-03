// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h24 extends ImageView {
    public final /* synthetic */ r44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h24(r44 r44Var, Context context) {
        super(context);
        this.a = r44Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s34 s34Var;
        int action = motionEvent.getAction();
        r44 r44Var = this.a;
        if (action == 0) {
            r44Var.Q1 = true;
            r44Var.R1 = false;
            ol.e3(new en3((Object) r44Var, ds7.U5, (byte) 5), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            r44Var.Q1 = false;
            if (!r44Var.R1 && (s34Var = r44Var.u1) != null && s34Var.l()) {
                try {
                    r44Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

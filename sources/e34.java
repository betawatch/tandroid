// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e34 extends ImageView {
    public final /* synthetic */ o54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e34(o54 o54Var, Context context) {
        super(context);
        this.a = o54Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        p44 p44Var;
        int action = motionEvent.getAction();
        o54 o54Var = this.a;
        if (action == 0) {
            o54Var.Q1 = true;
            o54Var.R1 = false;
            bm.g3(new f33((Object) o54Var, rv7.U5, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            o54Var.Q1 = false;
            if (!o54Var.R1 && (p44Var = o54Var.u1) != null && p44Var.l()) {
                try {
                    o54Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

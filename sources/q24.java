// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q24 extends ImageView {
    public final /* synthetic */ a54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q24(a54 a54Var, Context context) {
        super(context);
        this.a = a54Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b44 b44Var;
        int action = motionEvent.getAction();
        a54 a54Var = this.a;
        if (action == 0) {
            a54Var.Q1 = true;
            a54Var.R1 = false;
            bm.g3(new v23((Object) a54Var, dv7.U5, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            a54Var.Q1 = false;
            if (!a54Var.R1 && (b44Var = a54Var.u1) != null && b44Var.l()) {
                try {
                    a54Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

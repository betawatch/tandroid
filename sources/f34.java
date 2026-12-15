// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f34 extends ImageView {
    public final /* synthetic */ p54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f34(p54 p54Var, Context context) {
        super(context);
        this.a = p54Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        q44 q44Var;
        int action = motionEvent.getAction();
        p54 p54Var = this.a;
        if (action == 0) {
            p54Var.Q1 = true;
            p54Var.R1 = false;
            bm.g3(new f33((Object) p54Var, uv7.U5, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            p54Var.Q1 = false;
            if (!p54Var.R1 && (q44Var = p54Var.u1) != null && q44Var.l()) {
                try {
                    p54Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

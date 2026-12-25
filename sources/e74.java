// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e74 extends ImageView {
    public final /* synthetic */ n94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e74(n94 n94Var, Context context) {
        super(context);
        this.a = n94Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        o84 o84Var;
        int action = motionEvent.getAction();
        n94 n94Var = this.a;
        if (action == 0) {
            n94Var.T1 = true;
            n94Var.U1 = false;
            cn.h3(new l53((Object) n94Var, v28.U5, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            n94Var.T1 = false;
            if (!n94Var.U1 && (o84Var = n94Var.x1) != null && o84Var.l()) {
                try {
                    n94Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

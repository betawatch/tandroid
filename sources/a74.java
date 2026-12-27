// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a74 extends ImageView {
    public final /* synthetic */ j94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a74(j94 j94Var, Context context) {
        super(context);
        this.a = j94Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k84 k84Var;
        int action = motionEvent.getAction();
        j94 j94Var = this.a;
        if (action == 0) {
            j94Var.T1 = true;
            j94Var.U1 = false;
            an.i3(new f53((Object) j94Var, e38.U5, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            j94Var.T1 = false;
            if (!j94Var.U1 && (k84Var = j94Var.x1) != null && k84Var.l()) {
                try {
                    j94Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

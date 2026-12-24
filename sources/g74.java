// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g74 extends ImageView {
    public final /* synthetic */ p94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g74(p94 p94Var, Context context) {
        super(context);
        this.a = p94Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        q84 q84Var;
        int action = motionEvent.getAction();
        p94 p94Var = this.a;
        if (action == 0) {
            p94Var.T1 = true;
            p94Var.U1 = false;
            cn.h3(new n53((Object) p94Var, j38.U5, (byte) 6), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            p94Var.T1 = false;
            if (!p94Var.U1 && (q84Var = p94Var.x1) != null && q84Var.l()) {
                try {
                    p94Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

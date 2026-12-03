// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class i24 extends ImageView {
    public final /* synthetic */ s44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i24(s44 s44Var, Context context) {
        super(context);
        this.a = s44Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t34 t34Var;
        int action = motionEvent.getAction();
        s44 s44Var = this.a;
        if (action == 0) {
            s44Var.Q1 = true;
            s44Var.R1 = false;
            pl.f3(new fn3((Object) s44Var, es7.U5, (byte) 5), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            s44Var.Q1 = false;
            if (!s44Var.R1 && (t34Var = s44Var.u1) != null && t34Var.l()) {
                try {
                    s44Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

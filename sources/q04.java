// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q04 extends ImageView {
    public final /* synthetic */ a34 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q04(a34 a34Var, Context context) {
        super(context);
        this.a = a34Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b24 b24Var;
        int action = motionEvent.getAction();
        a34 a34Var = this.a;
        if (action == 0) {
            a34Var.Q1 = true;
            a34Var.R1 = false;
            hl.e3(new tl3((Object) a34Var, lq7.U5, (byte) 4), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            a34Var.Q1 = false;
            if (!a34Var.R1 && (b24Var = a34Var.u1) != null && b24Var.l()) {
                try {
                    a34Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

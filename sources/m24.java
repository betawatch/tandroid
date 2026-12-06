// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m24 extends ImageView {
    public final /* synthetic */ w44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m24(w44 w44Var, Context context) {
        super(context);
        this.a = w44Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x34 x34Var;
        int action = motionEvent.getAction();
        w44 w44Var = this.a;
        if (action == 0) {
            w44Var.Q1 = true;
            w44Var.R1 = false;
            ul.f3(new kn3((Object) w44Var, yt7.U5, (byte) 5), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            w44Var.Q1 = false;
            if (!w44Var.R1 && (x34Var = w44Var.u1) != null && x34Var.l()) {
                try {
                    w44Var.y.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

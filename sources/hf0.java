// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hf0 extends ImageView {
    public long a;
    public final /* synthetic */ if0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf0(if0 if0Var, Activity activity) {
        super(activity);
        this.b = if0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d8f d8fVar;
        int action = motionEvent.getAction();
        if0 if0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            if0Var.b = true;
            if0Var.c = false;
            nm.i3(new xe(if0Var, yv7.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            if0Var.b = false;
            if (!if0Var.c && (d8fVar = if0Var.d) != null) {
                d8fVar.a(Boolean.FALSE);
                try {
                    if0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

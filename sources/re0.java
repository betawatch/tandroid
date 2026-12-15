// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class re0 extends ImageView {
    public long a;
    public final /* synthetic */ se0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re0(se0 se0Var, Activity activity) {
        super(activity);
        this.b = se0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qmc qmcVar;
        int action = motionEvent.getAction();
        se0 se0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            se0Var.b = true;
            se0Var.c = false;
            bm.g3(new be(se0Var, ov7.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            se0Var.b = false;
            if (!se0Var.c && (qmcVar = se0Var.d) != null) {
                qmcVar.a(Boolean.FALSE);
                try {
                    se0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

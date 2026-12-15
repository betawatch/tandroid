// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        xmc xmcVar;
        int action = motionEvent.getAction();
        se0 se0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            se0Var.b = true;
            se0Var.c = false;
            bm.g3(new be(se0Var, rv7.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            se0Var.b = false;
            if (!se0Var.c && (xmcVar = se0Var.d) != null) {
                xmcVar.a(Boolean.FALSE);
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

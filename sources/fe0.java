// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fe0 extends ImageView {
    public long a;
    public final /* synthetic */ ge0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe0(ge0 ge0Var, Activity activity) {
        super(activity);
        this.b = ge0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pic picVar;
        int action = motionEvent.getAction();
        ge0 ge0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            ge0Var.b = true;
            ge0Var.c = false;
            ol.e3(new ge(ge0Var, ds7.U5, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            ge0Var.b = false;
            if (!ge0Var.c && (picVar = ge0Var.d) != null) {
                picVar.a(Boolean.FALSE);
                try {
                    ge0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

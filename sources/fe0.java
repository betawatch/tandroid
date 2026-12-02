// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        qic qicVar;
        int action = motionEvent.getAction();
        ge0 ge0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            ge0Var.b = true;
            ge0Var.c = false;
            ol.e3(new ge(ge0Var, es7.U5, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            ge0Var.b = false;
            if (!ge0Var.c && (qicVar = ge0Var.d) != null) {
                qicVar.a(Boolean.FALSE);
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

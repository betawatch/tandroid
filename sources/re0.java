// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        cnc cncVar;
        int action = motionEvent.getAction();
        se0 se0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            se0Var.b = true;
            se0Var.c = false;
            bm.g3(new be(se0Var, uv7.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            se0Var.b = false;
            if (!se0Var.c && (cncVar = se0Var.d) != null) {
                cncVar.a(Boolean.FALSE);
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

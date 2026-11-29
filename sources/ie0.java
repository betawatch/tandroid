// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ie0 extends ImageView {
    public long a;
    public final /* synthetic */ je0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie0(je0 je0Var, Activity activity) {
        super(activity);
        this.b = je0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        rfc rfcVar;
        int action = motionEvent.getAction();
        je0 je0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            je0Var.b = true;
            je0Var.c = false;
            hm.d3(new ze(je0Var, op7.U5, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            je0Var.b = false;
            if (!je0Var.c && (rfcVar = je0Var.d) != null) {
                rfcVar.a(Boolean.FALSE);
                try {
                    je0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

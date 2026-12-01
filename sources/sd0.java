// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sd0 extends ImageView {
    public long a;
    public final /* synthetic */ td0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd0(td0 td0Var, Activity activity) {
        super(activity);
        this.b = td0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        shc shcVar;
        int action = motionEvent.getAction();
        td0 td0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            td0Var.b = true;
            td0Var.c = false;
            gl.e3(new yd(td0Var, nr7.U5, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            td0Var.b = false;
            if (!td0Var.c && (shcVar = td0Var.d) != null) {
                shcVar.a(Boolean.FALSE);
                try {
                    td0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

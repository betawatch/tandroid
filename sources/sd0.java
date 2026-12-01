// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
        vhc vhcVar;
        int action = motionEvent.getAction();
        td0 td0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            td0Var.b = true;
            td0Var.c = false;
            gl.e3(new yd(td0Var, or7.U5, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            td0Var.b = false;
            if (!td0Var.c && (vhcVar = td0Var.d) != null) {
                vhcVar.a(Boolean.FALSE);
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

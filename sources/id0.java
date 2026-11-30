// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class id0 extends ImageView {
    public long a;
    public final /* synthetic */ jd0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id0(jd0 jd0Var, Activity activity) {
        super(activity);
        this.b = jd0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gfc gfcVar;
        int action = motionEvent.getAction();
        jd0 jd0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            jd0Var.b = true;
            jd0Var.c = false;
            gl.e3(new yd(jd0Var, ep7.U5, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            jd0Var.b = false;
            if (!jd0Var.c && (gfcVar = jd0Var.d) != null) {
                gfcVar.a(Boolean.FALSE);
                try {
                    jd0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

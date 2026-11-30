// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        ngc ngcVar;
        int action = motionEvent.getAction();
        jd0 jd0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            jd0Var.b = true;
            jd0Var.c = false;
            hl.e3(new zd(jd0Var, lq7.U5, (byte) 8), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            jd0Var.b = false;
            if (!jd0Var.c && (ngcVar = jd0Var.d) != null) {
                ngcVar.a(Boolean.FALSE);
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

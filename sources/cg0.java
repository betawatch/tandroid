// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cg0 extends ImageView {
    public long a;
    public final /* synthetic */ dg0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg0(dg0 dg0Var, Activity activity) {
        super(activity);
        this.b = dg0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kyc kycVar;
        int action = motionEvent.getAction();
        dg0 dg0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            dg0Var.b = true;
            dg0Var.c = false;
            cn.h3(new cf(dg0Var, j38.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            dg0Var.b = false;
            if (!dg0Var.c && (kycVar = dg0Var.d) != null) {
                kycVar.a(Boolean.FALSE);
                try {
                    dg0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}

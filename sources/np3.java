// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class np3 extends so4 {
    public final /* synthetic */ zp3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np3(zp3 zp3Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.L0 = zp3Var;
    }

    @Override // so4
    public final void g() {
        zp3 zp3Var = this.L0;
        if (zp3Var.getMessagesController().T3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        q51 J = x51.b0(zp3Var).J(R.raw.filter_reorder, an.X2(qo6.a0(null, null, 2131748583, qo6.M0(2131750730, null))), qo6.M0(2131746599, null), 5000, false, new bg3(this, (byte) 13));
        J.k(true);
        zp3Var.t3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

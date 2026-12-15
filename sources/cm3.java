// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cm3 extends gk4 {
    public final /* synthetic */ om3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm3(om3 om3Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.I0 = om3Var;
    }

    @Override // gk4
    public final void g() {
        om3 om3Var = this.I0;
        if (om3Var.getMessagesController().N3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        e41 J = m41.b0(om3Var).J(R.raw.filter_reorder, bm.V2(ii6.a0(null, null, 2131748662, ii6.M0(2131750766, null))), ii6.M0(2131746677, null), 5000, false, new xf3(this, (byte) 9));
        J.k(true);
        om3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

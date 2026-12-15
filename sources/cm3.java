// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cm3 extends gk4 {
    public final /* synthetic */ om3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm3(om3 om3Var, Context context, cyb cybVar) {
        super(context, cybVar);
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
        e41 J = m41.b0(om3Var).J(R.raw.filter_reorder, bm.V2(ki6.a0(null, null, 2131748662, ki6.M0(2131750766, null))), ki6.M0(2131746677, null), 5000, false, new xf3(this, (byte) 9));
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

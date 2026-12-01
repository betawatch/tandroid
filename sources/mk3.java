// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mk3 extends fi4 {
    public final /* synthetic */ yk3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk3(yk3 yk3Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.I0 = yk3Var;
    }

    @Override // fi4
    public final void g() {
        yk3 yk3Var = this.I0;
        if (yk3Var.getMessagesController().M3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        h31 J = p31.b0(yk3Var).J(R.raw.filter_reorder, gl.T2(ue6.a0(null, null, 2131748690, ue6.M0(2131750764, null))), ue6.M0(2131746752, null), 5000, false, new ie3(this, (byte) 9));
        J.k(true);
        yk3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fl3 extends kj4 {
    public final /* synthetic */ rl3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl3(rl3 rl3Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.I0 = rl3Var;
    }

    @Override // kj4
    public final void g() {
        rl3 rl3Var = this.I0;
        if (rl3Var.getMessagesController().N3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        u31 J = c41.b0(rl3Var).J(R.raw.filter_reorder, pl.U2(ag6.a0(null, null, 2131748687, ag6.M0(2131750764, null))), ag6.M0(2131746709, null), 5000, false, new bf3(this, (byte) 9));
        J.k(true);
        rl3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mk3 extends gi4 {
    public final /* synthetic */ yk3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk3(yk3 yk3Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.I0 = yk3Var;
    }

    @Override // gi4
    public final void g() {
        yk3 yk3Var = this.I0;
        if (yk3Var.getMessagesController().M3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        h31 J = p31.b0(yk3Var).J(R.raw.filter_reorder, gl.T2(ve6.a0(null, null, 2131748690, ve6.M0(2131750764, null))), ve6.M0(2131746754, null), 5000, false, new ie3(this, (byte) 9));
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

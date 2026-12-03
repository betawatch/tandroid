// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gl3 extends aj4 {
    public final /* synthetic */ sl3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl3(sl3 sl3Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.I0 = sl3Var;
    }

    @Override // aj4
    public final void g() {
        sl3 sl3Var = this.I0;
        if (sl3Var.getMessagesController().N3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        u31 J = c41.b0(sl3Var).J(R.raw.filter_reorder, pl.U2(qf6.a0(null, null, 2131748687, qf6.M0(2131750764, null))), qf6.M0(2131746749, null), 5000, false, new cf3(this, (byte) 9));
        J.k(true);
        sl3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

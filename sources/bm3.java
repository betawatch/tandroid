// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bm3 extends dk4 {
    public final /* synthetic */ nm3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm3(nm3 nm3Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.I0 = nm3Var;
    }

    @Override // dk4
    public final void g() {
        nm3 nm3Var = this.I0;
        if (nm3Var.getMessagesController().N3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        e41 J = m41.b0(nm3Var).J(R.raw.filter_reorder, bm.V2(fi6.a0(null, null, 2131748662, fi6.M0(2131750766, null))), fi6.M0(2131746677, null), 5000, false, new xf3(this, (byte) 9));
        J.k(true);
        nm3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

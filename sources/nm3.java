// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nm3 extends bl4 {
    public final /* synthetic */ zm3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm3(zm3 zm3Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.L0 = zm3Var;
    }

    @Override // bl4
    public final void g() {
        zm3 zm3Var = this.L0;
        if (zm3Var.getMessagesController().T3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        n41 J = u41.b0(zm3Var).J(R.raw.filter_reorder, nm.X2(ki6.a0(null, null, 2131748583, ki6.M0(2131750730, null))), ki6.M0(2131746599, null), 5000, false, new ed3(this, (byte) 13));
        J.k(true);
        zm3Var.t3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

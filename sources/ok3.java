// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ok3 extends kh4 {
    public final /* synthetic */ bl3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok3(bl3 bl3Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.I0 = bl3Var;
    }

    @Override // kh4
    public final void g() {
        bl3 bl3Var = this.I0;
        if (bl3Var.getMessagesController().N3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        v31 J = d41.b0(bl3Var).J(R.raw.filter_reorder, hm.S2(nd6.a0(null, null, 2131748666, nd6.M0(2131750740, null))), nd6.M0(2131746730, null), 5000, false, new ke3(this, (byte) 9));
        J.k(true);
        bl3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

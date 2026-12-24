// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bm3 extends ck4 {
    public final /* synthetic */ om3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm3(om3 om3Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.I0 = om3Var;
    }

    @Override // ck4
    public final void g() {
        om3 om3Var = this.I0;
        if (om3Var.getMessagesController().P3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        b41 J = j41.b0(om3Var).J(R.raw.filter_reorder, bm.W2(wi6.a0(null, null, 2131748613, wi6.M0(2131750763, null))), wi6.M0(2131746627, null), 5000, false, new uf3(this, (byte) 9));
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

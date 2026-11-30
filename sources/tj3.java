// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tj3 extends ih4 {
    public final /* synthetic */ gk3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj3(gk3 gk3Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.I0 = gk3Var;
    }

    @Override // ih4
    public final void g() {
        gk3 gk3Var = this.I0;
        if (gk3Var.getMessagesController().M3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        w21 J = e31.b0(gk3Var).J(R.raw.filter_reorder, hl.T2(xd6.a0(null, null, 2131748690, xd6.M0(2131750764, null))), xd6.M0(2131746754, null), 5000, false, new lh3(this, (byte) 7));
        J.k(true);
        gk3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

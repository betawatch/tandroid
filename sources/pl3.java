// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pl3 extends rj4 {
    public final /* synthetic */ bm3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl3(bm3 bm3Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.I0 = bm3Var;
    }

    @Override // rj4
    public final void g() {
        bm3 bm3Var = this.I0;
        if (bm3Var.getMessagesController().N3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        e41 J = m41.b0(bm3Var).J(R.raw.filter_reorder, bm.V2(kh6.a0(null, null, 2131748679, kh6.M0(2131750765, null))), kh6.M0(2131746701, null), 5000, false, new ed3(this, (byte) 11));
        J.k(true);
        bm3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

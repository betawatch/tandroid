// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ll3 extends nj4 {
    public final /* synthetic */ xl3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll3(xl3 xl3Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.I0 = xl3Var;
    }

    @Override // nj4
    public final void g() {
        xl3 xl3Var = this.I0;
        if (xl3Var.getMessagesController().N3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        z31 J = h41.b0(xl3Var).J(R.raw.filter_reorder, ul.U2(fg6.a0(null, null, 2131748688, fg6.M0(2131750765, null))), fg6.M0(2131746710, null), 5000, false, new hf3(this, (byte) 9));
        J.k(true);
        xl3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

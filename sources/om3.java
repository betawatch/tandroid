// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class om3 extends cl4 {
    public final /* synthetic */ an3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om3(an3 an3Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.L0 = an3Var;
    }

    @Override // cl4
    public final void g() {
        an3 an3Var = this.L0;
        if (an3Var.getMessagesController().R3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        o41 J = v41.b0(an3Var).J(R.raw.filter_reorder, nm.X2(fj6.a0(null, null, 2131748580, fj6.M0(2131750730, null))), fj6.M0(2131746566, null), 5000, false, new fd3(this, (byte) 13));
        J.k(true);
        an3Var.t3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

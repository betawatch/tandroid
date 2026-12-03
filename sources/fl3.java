// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fl3 extends aj4 {
    public final /* synthetic */ rl3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl3(rl3 rl3Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.I0 = rl3Var;
    }

    @Override // aj4
    public final void g() {
        rl3 rl3Var = this.I0;
        if (rl3Var.getMessagesController().L3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        t31 J = b41.b0(rl3Var).J(R.raw.filter_reorder, ol.T2(pf6.a0(null, null, 2131748687, pf6.M0(2131750764, null))), pf6.M0(2131746749, null), 5000, false, new bf3(this, (byte) 9));
        J.k(true);
        rl3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

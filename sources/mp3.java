// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mp3 extends ro4 {
    public final /* synthetic */ yp3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp3(yp3 yp3Var, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.L0 = yp3Var;
    }

    @Override // ro4
    public final void g() {
        yp3 yp3Var = this.L0;
        if (yp3Var.getMessagesController().T3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        p51 J = w51.b0(yp3Var).J(R.raw.filter_reorder, an.X2(oo6.a0(null, null, 2131748583, oo6.M0(2131750730, null))), oo6.M0(2131746599, null), 5000, false, new ag3(this, (byte) 13));
        J.k(true);
        yp3Var.t3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

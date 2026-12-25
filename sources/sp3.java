// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sp3 extends ap4 {
    public final /* synthetic */ eq3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp3(eq3 eq3Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.L0 = eq3Var;
    }

    @Override // ap4
    public final void g() {
        eq3 eq3Var = this.L0;
        if (eq3Var.getMessagesController().S3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        u51 J = b61.b0(eq3Var).J(R.raw.filter_reorder, cn.W2(uo6.a0(null, null, 2131748583, uo6.M0(2131750730, null))), uo6.M0(2131746599, null), 5000, false, new hg3(this, (byte) 13));
        J.k(true);
        eq3Var.t3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class up3 extends bp4 {
    public final /* synthetic */ gq3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up3(gq3 gq3Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.L0 = gq3Var;
    }

    @Override // bp4
    public final void g() {
        gq3 gq3Var = this.L0;
        if (gq3Var.getMessagesController().R3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        w51 J = d61.b0(gq3Var).J(R.raw.filter_reorder, cn.W2(xo6.a0(null, null, 2131748580, xo6.M0(2131750730, null))), xo6.M0(2131746596, null), 5000, false, new kg3(this, (byte) 12));
        J.k(true);
        gq3Var.t3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

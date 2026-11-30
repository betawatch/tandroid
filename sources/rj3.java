// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rj3 extends ch4 {
    public final /* synthetic */ dk3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj3(dk3 dk3Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.I0 = dk3Var;
    }

    @Override // ch4
    public final void g() {
        dk3 dk3Var = this.I0;
        if (dk3Var.getMessagesController().M3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        w21 J = e31.b0(dk3Var).J(R.raw.filter_reorder, gl.T2(sc6.a0(null, null, 2131748690, sc6.M0(2131750764, null))), sc6.M0(2131746754, null), 5000, false, new ih3(this, (byte) 7));
        J.k(true);
        dk3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

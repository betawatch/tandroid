// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ol3 extends rj4 {
    public final /* synthetic */ am3 I0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol3(am3 am3Var, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.I0 = am3Var;
    }

    @Override // rj4
    public final void g() {
        am3 am3Var = this.I0;
        if (am3Var.getMessagesController().N3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        e41 J = m41.b0(am3Var).J(R.raw.filter_reorder, am.V2(jh6.a0(null, null, 2131748671, jh6.M0(2131750766, null))), jh6.M0(2131746693, null), 5000, false, new kf3(this, (byte) 9));
        J.k(true);
        am3Var.q3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.I0.p3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}

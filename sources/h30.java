// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h30 extends p7a {
    public final /* synthetic */ p30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h30(p30 p30Var, Activity activity, rxb rxbVar) {
        super(rxbVar, activity, false);
        this.n0 = p30Var;
    }

    @Override // p7a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

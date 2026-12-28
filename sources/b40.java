// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b40 extends a7a {
    public final /* synthetic */ j40 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b40(j40 j40Var, Activity activity, wie wieVar) {
        super(wieVar, activity, false);
        this.q0 = j40Var;
    }

    @Override // a7a
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

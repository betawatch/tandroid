// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q40 extends wfa {
    public final /* synthetic */ y40 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q40(y40 y40Var, Activity activity, bqd bqdVar) {
        super(bqdVar, activity, false);
        this.q0 = y40Var;
    }

    @Override // wfa
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

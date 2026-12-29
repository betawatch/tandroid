// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b40 extends w8a {
    public final /* synthetic */ j40 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b40(j40 j40Var, Activity activity, ule uleVar) {
        super(uleVar, activity, false);
        this.q0 = j40Var;
    }

    @Override // w8a
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

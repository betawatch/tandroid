// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s40 extends dga {
    public final /* synthetic */ a50 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s40(a50 a50Var, Activity activity, z6c z6cVar) {
        super(z6cVar, activity, false);
        this.q0 = a50Var;
    }

    @Override // dga
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

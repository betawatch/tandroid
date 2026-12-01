// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k20 extends o3a {
    public final /* synthetic */ s20 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k20(s20 s20Var, Activity activity, ysb ysbVar) {
        super(ysbVar, activity, false);
        this.n0 = s20Var;
    }

    @Override // o3a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

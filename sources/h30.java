// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h30 extends v7a {
    public final /* synthetic */ p30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h30(p30 p30Var, Activity activity, cyb cybVar) {
        super(cybVar, activity, false);
        this.n0 = p30Var;
    }

    @Override // v7a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

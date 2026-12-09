// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class i30 extends r6a {
    public final /* synthetic */ q30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i30(q30 q30Var, Activity activity, iwb iwbVar) {
        super(iwbVar, activity, false);
        this.n0 = q30Var;
    }

    @Override // r6a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

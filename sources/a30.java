// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a30 extends n1a {
    public final /* synthetic */ i30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a30(i30 i30Var, Activity activity, wqb wqbVar) {
        super(wqbVar, activity, false);
        this.n0 = i30Var;
    }

    @Override // n1a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.A2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class k20 extends p3a {
    public final /* synthetic */ s20 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k20(s20 s20Var, Activity activity, atb atbVar) {
        super(atbVar, activity, false);
        this.n0 = s20Var;
    }

    @Override // p3a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

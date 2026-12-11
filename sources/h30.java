// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h30 extends l6a {
    public final /* synthetic */ p30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h30(p30 p30Var, Activity activity, ewb ewbVar) {
        super(ewbVar, activity, false);
        this.n0 = p30Var;
    }

    @Override // l6a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

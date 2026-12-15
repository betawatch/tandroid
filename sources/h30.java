// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h30 extends t7a {
    public final /* synthetic */ p30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h30(p30 p30Var, Activity activity, ayb aybVar) {
        super(aybVar, activity, false);
        this.n0 = p30Var;
    }

    @Override // t7a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

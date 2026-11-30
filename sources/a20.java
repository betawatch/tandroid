// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a20 extends m2a {
    public final /* synthetic */ i20 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a20(i20 i20Var, Activity activity, trb trbVar) {
        super(trbVar, activity, false);
        this.n0 = i20Var;
    }

    @Override // m2a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.A2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

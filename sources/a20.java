// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class a20 extends f1a {
    public final /* synthetic */ i20 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a20(i20 i20Var, Activity activity, kqb kqbVar) {
        super(kqbVar, activity, false);
        this.n0 = i20Var;
    }

    @Override // f1a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.A2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r30 extends nfa {
    public final /* synthetic */ z30 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r30(z30 z30Var, Activity activity, f6c f6cVar) {
        super(f6cVar, activity, false);
        this.q0 = z30Var;
    }

    @Override // nfa
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

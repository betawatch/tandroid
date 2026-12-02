// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

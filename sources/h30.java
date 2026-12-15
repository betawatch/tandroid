// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class h30 extends s7a {
    public final /* synthetic */ p30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h30(p30 p30Var, Activity activity, yxb yxbVar) {
        super(yxbVar, activity, false);
        this.n0 = p30Var;
    }

    @Override // s7a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

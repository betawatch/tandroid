// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s40 extends dha {
    public final /* synthetic */ a50 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s40(a50 a50Var, Activity activity, h8c h8cVar) {
        super(h8cVar, activity, false);
        this.q0 = a50Var;
    }

    @Override // dha
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

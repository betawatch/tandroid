// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q40 extends vga {
    public final /* synthetic */ y40 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q40(y40 y40Var, Activity activity, krd krdVar) {
        super(krdVar, activity, false);
        this.q0 = y40Var;
    }

    @Override // vga
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}

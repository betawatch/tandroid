// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dxb extends OrientationHelper {
    public final /* synthetic */ fxb a;

    public dxb(fxb fxbVar) {
        this.a = fxbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        fxb fxbVar = this.a;
        if (fxbVar.x) {
            return;
        }
        fxbVar.f();
    }
}

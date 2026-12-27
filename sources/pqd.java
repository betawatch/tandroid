// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pqd extends OrientationHelper {
    public final /* synthetic */ rqd a;

    public pqd(rqd rqdVar) {
        this.a = rqdVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        rqd rqdVar = this.a;
        if (rqdVar.x) {
            return;
        }
        rqdVar.f();
    }
}

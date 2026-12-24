// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ozb extends OrientationHelper {
    public final /* synthetic */ qzb a;

    public ozb(qzb qzbVar) {
        this.a = qzbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        qzb qzbVar = this.a;
        if (qzbVar.x) {
            return;
        }
        qzbVar.f();
    }
}

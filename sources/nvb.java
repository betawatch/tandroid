// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class nvb extends OrientationHelper {
    public final /* synthetic */ pvb a;

    public nvb(pvb pvbVar) {
        this.a = pvbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        pvb pvbVar = this.a;
        if (pvbVar.x) {
            return;
        }
        pvbVar.f();
    }
}

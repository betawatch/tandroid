// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gpd extends OrientationHelper {
    public final /* synthetic */ ipd a;

    public gpd(ipd ipdVar) {
        this.a = ipdVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        ipd ipdVar = this.a;
        if (ipdVar.x) {
            return;
        }
        ipdVar.f();
    }
}

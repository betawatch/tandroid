// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ppb extends OrientationHelper {
    public final /* synthetic */ rpb a;

    public ppb(rpb rpbVar) {
        this.a = rpbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        rpb rpbVar = this.a;
        if (rpbVar.x) {
            return;
        }
        rpbVar.f();
    }
}

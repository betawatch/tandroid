// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class aqb extends OrientationHelper {
    public final /* synthetic */ cqb a;

    public aqb(cqb cqbVar) {
        this.a = cqbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        cqb cqbVar = this.a;
        if (cqbVar.x) {
            return;
        }
        cqbVar.f();
    }
}

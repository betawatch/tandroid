// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kub extends OrientationHelper {
    public final /* synthetic */ mub a;

    public kub(mub mubVar) {
        this.a = mubVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        mub mubVar = this.a;
        if (mubVar.x) {
            return;
        }
        mubVar.f();
    }
}

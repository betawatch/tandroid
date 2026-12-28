// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bie extends OrientationHelper {
    public final /* synthetic */ die a;

    public bie(die dieVar) {
        this.a = dieVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        die dieVar = this.a;
        if (dieVar.x) {
            return;
        }
        dieVar.f();
    }
}

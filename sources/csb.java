// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class csb extends OrientationHelper {
    public final /* synthetic */ esb a;

    public csb(esb esbVar) {
        this.a = esbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        esb esbVar = this.a;
        if (esbVar.x) {
            return;
        }
        esbVar.f();
    }
}

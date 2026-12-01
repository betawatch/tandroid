// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class esb extends OrientationHelper {
    public final /* synthetic */ gsb a;

    public esb(gsb gsbVar) {
        this.a = gsbVar;
    }

    @Override // org.telegram.messenger.voip.OrientationHelper
    public final void onOrientationUpdate(int i) {
        gsb gsbVar = this.a;
        if (gsbVar.x) {
            return;
        }
        gsbVar.f();
    }
}

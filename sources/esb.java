// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

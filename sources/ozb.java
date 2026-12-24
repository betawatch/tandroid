// default package

import org.telegram.messenger.voip.OrientationHelper;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
